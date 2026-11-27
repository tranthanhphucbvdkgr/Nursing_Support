package vn.ttytgiongrieng.hotrodieuduong;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

/** Mở ứng dụng web (assets/www) trong WebView, chạy hoàn toàn offline. */
public class MainActivity extends Activity {
    private static final int REQ_SAVE = 41;
    private WebView web;
    private byte[] pending;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.setBackgroundColor(0xFFE9EFF8);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setCacheMode(WebSettings.LOAD_NO_CACHE);
        s.setTextZoom(100);
        web.addJavascriptInterface(new Bridge(), "AndroidApp");
        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, String url) {
                if (url.startsWith("file:///android_asset/")) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); } catch (Exception e) { }
                return true;
            }
        });
        if (state != null) web.restoreState(state);
        else web.loadUrl("file:///android_asset/www/index.html");
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack(); else super.onBackPressed();
    }

    private void js(final String msg) {
        runOnUiThread(new Runnable() { public void run() {
            web.evaluateJavascript("window.__appStatus&&window.__appStatus(" + quote(msg) + ")", null);
        }});
    }

    private static String quote(String s) {
        StringBuilder b = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            if (c == '"' || c == '\\') b.append('\\');
            if (c == '\n') { b.append("\\n"); continue; }
            b.append(c);
        }
        return b.append('"').toString();
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != REQ_SAVE) return;
        if (res != RESULT_OK || data == null || data.getData() == null || pending == null) { js("Đã hủy lưu file."); pending = null; return; }
        try {
            OutputStream os = getContentResolver().openOutputStream(data.getData());
            os.write(pending); os.close();
            js("Đã lưu file thành công.");
            Toast.makeText(this, "Đã lưu file", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            js("Không lưu được file: " + e.getMessage());
        }
        pending = null;
    }

    private class Bridge {
        @JavascriptInterface
        public void saveFile(final String name, String b64, final String mime) {
            pending = Base64.decode(b64, Base64.DEFAULT);
            runOnUiThread(new Runnable() { public void run() {
                try {
                    Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                    i.addCategory(Intent.CATEGORY_OPENABLE);
                    i.setType(mime);
                    i.putExtra(Intent.EXTRA_TITLE, name);
                    startActivityForResult(i, REQ_SAVE);
                } catch (Exception e) {
                    shareBytes(name, pending, mime); pending = null;
                }
            }});
        }

        @JavascriptInterface
        public void shareFile(final String name, String b64, final String mime) {
            final byte[] data = Base64.decode(b64, Base64.DEFAULT);
            runOnUiThread(new Runnable() { public void run() { shareBytes(name, data, mime); }});
        }
    }

    private void shareBytes(String name, byte[] data, String mime) {
        try {
            File dir = new File(getCacheDir(), "share");
            dir.mkdirs();
            File[] old = dir.listFiles();
            if (old != null) for (File f : old) f.delete();
            File f = new File(dir, name.replaceAll("[\\\\/:*?\"<>|]", "_"));
            FileOutputStream fo = new FileOutputStream(f); fo.write(data); fo.close();
            Uri uri = Uri.parse("content://" + ShareProvider.AUTH + "/" + Uri.encode(f.getName()));
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType(mime);
            i.putExtra(Intent.EXTRA_STREAM, uri);
            i.putExtra(Intent.EXTRA_SUBJECT, f.getName());
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(Intent.createChooser(i, "Lưu hoặc gửi phiếu"));
        } catch (Exception e) {
            js("Không chia sẻ được file: " + e.getMessage());
        }
    }
}
