package com.example.Ecommerce_Demo.Controller;

import com.example.Ecommerce_Demo.Dto.OrdersDto;
import com.example.Ecommerce_Demo.Model.OrderRequest;
import com.example.Ecommerce_Demo.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/createOrder/{userId}")
    public ResponseEntity<OrdersDto> createOrder(@PathVariable Long userId, @RequestBody OrderRequest orderRequest){

        Double totalPrice = orderRequest.getTotalPrice() != null ? orderRequest.getTotalPrice() : 0.0;

        OrdersDto createOrder=orderService.createOrder(userId,orderRequest.getProductQuantities(),totalPrice);

        return new ResponseEntity<>(createOrder, HttpStatus.CREATED);
    }

    @GetMapping("/getAllOrder")
    public ResponseEntity<List<OrdersDto>> getAllOrder(){

        List<OrdersDto> createOrder=orderService.getAllOrder();

        return new ResponseEntity<>(createOrder, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long userId){

        orderService.deleteById(userId);

        return new ResponseEntity<>( HttpStatus.NOT_FOUND);
    }

    @PutMapping("/updateUser/{id}")
    public ResponseEntity<OrdersDto> updateById(@PathVariable Long userId,@RequestBody OrdersDto ordersDto ){

       OrdersDto updateById = orderService.updateById(userId,ordersDto);

        return new ResponseEntity<>(updateById, HttpStatus.OK);
    }


}
