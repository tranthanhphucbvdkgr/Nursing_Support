# Nursing_Support
Ứng dụng tính nhanh hỗ trợ Điều dưỡng — Trần Thanh Phúc, Khoa Mắt, Trung tâm Y tế Giồng Riềng.

**Mở ứng dụng:** https://tranthanhphucbvdkgr.github.io/Nursing_Support/

**Tải app Android (APK, chạy offline):** https://tranthanhphucbvdkgr.github.io/Nursing_Support/android/HoTroDieuDuong.apk

## Chức năng
- Công cụ tính: tốc độ/thời gian/lượng dịch truyền, đổi đường huyết, độ lọc cầu thận, BMI, dịch vào–ra, liều thuốc, MAP, lượng oxy đã thở.
- **Tra cứu mã bệnh ICD-10** (15.844 mã, tên tiếng Việt + tiếng Anh) theo Thông tư 06/2026/TT-BYT của Bộ Y tế, hiệu lực từ 01/7/2026.
- Đánh giá người bệnh:
  - Ngày sinh gõ 8 số tự định dạng (01122008 → 01/12/2008); trẻ dưới 3 tuổi tự tính tuổi bằng tháng.
  - Chẩn đoán ICD-10 ngay trong thông tin người bệnh: tìm theo mã, tên bệnh hoặc triệu chứng; nhiều mã cách nhau bằng ";"; nội dung chẩn đoán tự điền theo danh mục Bộ Y tế, sửa được.
  - Hướng điều trị và chăm sóc tự gợi ý theo nhóm chẩn đoán, sửa và bổ sung được.
  - Sinh hiệu, Glasgow, đau, cân nặng/chiều cao lý tưởng; xuất phiếu Word (.docx).
- **Tab Chẩn đoán điều dưỡng:** từ mã ICD-10 đã nhập, tự gợi ý 3–4 chẩn đoán điều dưỡng thiết yếu kèm mục tiêu chăm sóc (dùng 88 chẩn đoán mã CĐĐD-VN theo NANDA-I 2021–2023 và danh mục khoa Mắt). Sửa, xóa, thêm dòng trống hoặc thêm từ danh mục đầy đủ của mọi chuyên khoa; các dòng được đưa vào phiếu Word.
- **Tab Tương tác thuốc:** kiểm tra thuốc – thuốc, thuốc – thực phẩm (bưởi, rượu, sữa…), thuốc – bệnh nền (lấy mã ICD từ "Đánh giá người bệnh"), theo tuổi và thai kỳ; ô hỏi nhanh bằng câu tự nhiên; khi có mạng tự đối chiếu tờ HDSD của FDA Mỹ (openFDA); nút Hỏi ChatGPT/Claude soạn sẵn câu hỏi kèm bằng chứng. Dữ liệu do trợ lý AI biên soạn, chưa qua thẩm định của Hội đồng Thuốc và Điều trị, chỉ để tham khảo.
- Chạy offline: phông chữ, danh mục ICD-10 và mọi chức năng đều nằm sẵn trong ứng dụng (riêng phần đối chiếu tờ HDSD FDA và nút hỏi AI cần mạng).

## Cài lên điện thoại
- **Android:** tải file APK ở trên, mở file, cho phép cài từ nguồn không xác định. Nếu Play Protect cảnh báo, chọn "Vẫn cài đặt".
- **Android / iPhone (PWA):** mở link ứng dụng trên Chrome (Android) hoặc Safari (iPhone) → "Thêm vào màn hình chính".

Xem thêm `HUONG-DAN.txt`. Mã nguồn app Android nằm trong thư mục `android/` (đóng gói bằng `android/build.sh`).

Ứng dụng chỉ hỗ trợ tính nhanh; luôn đối chiếu y lệnh và quy trình chuyên môn.
