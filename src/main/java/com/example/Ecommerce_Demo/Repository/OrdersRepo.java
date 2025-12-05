package com.example.Ecommerce_Demo.Repository;
import com.example.Ecommerce_Demo.Model.Orders;
import com.example.Ecommerce_Demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrdersRepo extends JpaRepository<Orders,Long> {

    @Query("Select o from Orders o join FETCH o.user")
    List<Orders> findAllOrdersWithUser();


    List<Orders> findByUser(User user);

    List<Orders> deleteByUser(User user);
}
