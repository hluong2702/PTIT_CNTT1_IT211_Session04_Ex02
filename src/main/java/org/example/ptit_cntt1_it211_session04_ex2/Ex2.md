Phần 1 – Lý thuyết
So sánh POST vs PUT
Tiêu chíPOSTPUTMục đíchTạo tài nguyên mớiThay thế/cập nhật tài nguyên đã tồn tạiIdempotent
Không – gọi N lần → tạo N đơn hàng khác nhau
Có – gọi N lần → kết quả giống nhauClient biết ID?Không – server tự sinhCó – client chỉ định ID trong URL (e.g. PUT /orders/123)Khi nào dùngTạo mới, submit form, uploadCập nhật toàn bộ resource đã biết ID
Ai đúng?
Đồng nghiệp B đúng – dùng POST /api/v1/orders.
Lý do đồng nghiệp A sai: PUT yêu cầu client biết trước URI của resource (e.g. PUT /orders/uuid-123). Ở đây orderId do server tự sinh bằng UUID – client không thể biết trước. Ngoài ra PUT phải idempotent, nhưng mỗi lần gọi nên tạo một đơn hàng mới → bản chất non-idempotent → đúng chuẩn POST.