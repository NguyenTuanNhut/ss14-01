package com.ss14_01.service;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.data.jpa.provider.HibernateUtils;


public class PaymentService {
//    public void processPayment(Long orderId, Long walletId, double totalAmount) {
//
//        Session session = HibernateUtils.getSessionFactory().openSession();
//        Transaction tx = null;
//
//        try {
//
//            // Bắt đầu transaction
//            tx = session.beginTransaction();
//
//            // 1. Lấy đơn hàng
//            Order order = session.get(Order.class, orderId);
//
//            // 2. Lấy ví khách hàng
//            Wallet wallet = session.get(Wallet.class, walletId);
//
//            // 3. Kiểm tra số dư
//            if (wallet.getBalance() < totalAmount) {
//                throw new RuntimeException("Ví không đủ số dư!");
//            }
//
//            // 4. Trừ tiền ví
//            wallet.setBalance(wallet.getBalance() - totalAmount);
//            session.update(wallet);
//
//            // 5. Cập nhật trạng thái đơn hàng
//            order.setStatus("PAID");
//            session.update(order);
//
//            // Giả lập lỗi hệ thống
//            // if (true) throw new RuntimeException("Lỗi kết nối!");
//
//            // Commit nếu mọi thứ thành công
//            tx.commit();
//
//            System.out.println("Thanh toán thành công!");
//
//        } catch (Exception e) {
//
//            // Rollback nếu có lỗi
//            if (tx != null) {
//                tx.rollback();
//            }
//
//            System.out.println("Thanh toán thất bại: " + e.getMessage());
//
//        } finally {
//
//            session.close();
//        }
//    }
}



//
//Trace luồng chạy của code
//public void processPayment(Long orderId, Long walletId, double totalAmount) {
//    Session session = HibernateUtils.getSessionFactory().openSession();
//    Mở Session
//    Nhưng chưa tạo Transaction
//    Order order = session.get(Order.class, orderId);
//    order.setStatus("PAID");
//    session.update(order);
//    Đơn hàng được đổi trạng thái thành "PAID"
//    Hibernate đưa entity vào Persistence Context
//    Khi session.close() hoặc flush xảy ra, dữ liệu có thể bị đồng bộ xuống DB
//    if (true) throw new RuntimeException("Kết nối đến cổng thanh toán thất bại!");
//    Lỗi xảy ra trước bước trừ tiền ví
//catch (Exception e) {
//        System.out.println("Lỗi hệ thống: " + e.getMessage());
//    }
//    Chỉ bắt lỗi rồi in ra
//    Không rollback dữ liệu
//finally {
//        session.close();
//    }
//    Session đóng lại
//    Hibernate có thể flush thay đổi của Order xuống database trước khi đóng session
//
//    Kết quả:
//
//✅ Đơn hàng bị cập nhật thành "PAID"
//❌ Ví chưa bị trừ tiền
//
//            => Dữ liệu bị mất tính toàn vẹn (Inconsistent Data)
//
//    Nguyên nhân chính
//
//    Code đang thiếu Transaction nên:
//
//    Không có cơ chế commit/rollback
//    Hai thao tác không nằm trong cùng một giao dịch
//    Khi lỗi xảy ra giữa chừng, Hibernate không biết phải hoàn tác thay đổi nào
//    Các lệnh Transaction bị thiếu
//    Thiếu 1: beginTransaction()
//
//    Dùng để bắt đầu giao dịch:
//
//    Transaction tx = session.beginTransaction();
//    Thiếu 2: commit()
//
//    Chỉ lưu dữ liệu khi toàn bộ xử lý thành công:
//
//    tx.commit();
//    Thiếu 3: rollback()
//
//    Nếu xảy ra lỗi phải hoàn tác toàn bộ thay đổi:
//
//    tx.rollback();