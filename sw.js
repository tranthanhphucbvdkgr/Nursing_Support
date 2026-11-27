/* Lưu sẵn các file của ứng dụng để mở được khi không có mạng. Đổi số phiên bản khi cập nhật ứng dụng. */
const CACHE = 'dieu-duong-v4';
const ASSETS = ['./', './index.html', './manifest.webmanifest', './icons/icon-192.png', './icons/icon-512.png', './icons/icon-maskable-512.png', './fonts.css', './fonts/barlow-condensed-latin-600-normal.woff2', './fonts/barlow-condensed-latin-700-italic.woff2', './fonts/barlow-condensed-latin-700-normal.woff2', './fonts/barlow-condensed-latin-800-italic.woff2', './fonts/barlow-condensed-latin-800-normal.woff2', './fonts/barlow-condensed-latin-ext-600-normal.woff2', './fonts/barlow-condensed-latin-ext-700-italic.woff2', './fonts/barlow-condensed-latin-ext-700-normal.woff2', './fonts/barlow-condensed-latin-ext-800-italic.woff2', './fonts/barlow-condensed-latin-ext-800-normal.woff2', './fonts/barlow-condensed-vietnamese-600-normal.woff2', './fonts/barlow-condensed-vietnamese-700-italic.woff2', './fonts/barlow-condensed-vietnamese-700-normal.woff2', './fonts/barlow-condensed-vietnamese-800-italic.woff2', './fonts/barlow-condensed-vietnamese-800-normal.woff2', './fonts/be-vietnam-pro-latin-400-normal.woff2', './fonts/be-vietnam-pro-latin-500-normal.woff2', './fonts/be-vietnam-pro-latin-600-normal.woff2', './fonts/be-vietnam-pro-latin-700-normal.woff2', './fonts/be-vietnam-pro-latin-ext-400-normal.woff2', './fonts/be-vietnam-pro-latin-ext-500-normal.woff2', './fonts/be-vietnam-pro-latin-ext-600-normal.woff2', './fonts/be-vietnam-pro-latin-ext-700-normal.woff2', './fonts/be-vietnam-pro-vietnamese-400-normal.woff2', './fonts/be-vietnam-pro-vietnamese-500-normal.woff2', './fonts/be-vietnam-pro-vietnamese-600-normal.woff2', './fonts/be-vietnam-pro-vietnamese-700-normal.woff2'];
self.addEventListener('install', e => {
  e.waitUntil(caches.open(CACHE).then(c => c.addAll(ASSETS)).then(() => self.skipWaiting()));
});
self.addEventListener('activate', e => {
  e.waitUntil(caches.keys().then(ks => Promise.all(ks.filter(k => k !== CACHE).map(k => caches.delete(k)))).then(() => self.clients.claim()));
});
self.addEventListener('fetch', e => {
  if (e.request.method !== 'GET') return;
  e.respondWith(caches.match(e.request).then(hit => hit || fetch(e.request).then(res => {
    if (res && res.status === 200 && new URL(e.request.url).origin === location.origin) {
      const copy = res.clone(); caches.open(CACHE).then(c => c.put(e.request, copy));
    }
    return res;
  }).catch(() => caches.match('./index.html'))));
});
