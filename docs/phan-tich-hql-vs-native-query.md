# Phân tích HQL và Native Query

## 1. So sánh HQL và Native Query

**HQL (Hibernate Query Language)** là ngôn ngữ truy vấn làm việc trên entity Java và thuộc tính của entity. Ví dụ: `FROM Medicine m WHERE m.expiryDate < :currentDate` truy vấn theo class `Medicine` và field `expiryDate`.

**Native Query** là SQL thuần làm việc trực tiếp với bảng và cột trong database. Ví dụ: `SELECT * FROM medicines WHERE expiry_date < ?` phụ thuộc trực tiếp vào tên bảng `medicines` và tên cột `expiry_date`.

## 2. Vì sao HQL an toàn hơn khi cấu hình Database thay đổi?

HQL giúp mã nguồn Java ít phụ thuộc trực tiếp vào cấu trúc vật lý của database. Code repository chỉ dùng tên entity và tên thuộc tính Java, còn việc ánh xạ sang bảng/cột thật được đặt trong annotation như `@Table` và `@Column`.

Ví dụ nếu cột trong database đổi từ `expiry_date` sang `expired_at`, ta chỉ cần sửa mapping trong entity:

```java
@Column(name = "expired_at")
private LocalDate expiryDate;
```

Truy vấn HQL trong repository vẫn giữ nguyên:

```java
FROM Medicine m WHERE m.expiryDate < :currentDate
```

Nhờ vậy, thay đổi tên bảng hoặc tên cột trong database không làm hỏng hàng loạt câu SQL nằm rải rác trong code Java.

## 3. Truyền tham số an toàn

Repository nên dùng named parameter như `:currentDate` và truyền giá trị bằng `setParameter`. Cách này giúp Hibernate bind tham số an toàn, tránh nối chuỗi trực tiếp vào câu truy vấn và giảm nguy cơ SQL Injection.
