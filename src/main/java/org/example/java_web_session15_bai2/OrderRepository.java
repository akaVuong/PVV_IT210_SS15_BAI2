package org.example.java_web_session15_bai2;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId")
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}

//UPDATE không chạy?
//@Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId")
//void cancelFraudulentOrder(@Param("orderId") Long orderId);

// cơ chế của Spring Data JPA:
//Thiếu @Modifying
//Mặc định @Query được hiểu là SELECT
//Nhưng UPDATE -> Spring không thực thi câu lệnh thay đổi dữ liệu

//Thiếu Transaction (@Transactional)
//UPDATE cần chạy trong transaction
//Nếu không có -> thay đổi không được commit xuống DB

// => Kết quả
//Không lỗi compile
//Không exception runtime
//Nhưng DB không thay đổi