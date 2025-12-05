package com.example.Ecommerce_Demo.Service;
import com.example.Ecommerce_Demo.Dto.OrderItemsDto;
import com.example.Ecommerce_Demo.Dto.OrdersDto;
import com.example.Ecommerce_Demo.Model.OrderItems;
import com.example.Ecommerce_Demo.Model.Orders;
import com.example.Ecommerce_Demo.Model.Product;
import com.example.Ecommerce_Demo.Model.User;
import com.example.Ecommerce_Demo.Repository.OrdersRepo;
import com.example.Ecommerce_Demo.Repository.ProductRepo;
import com.example.Ecommerce_Demo.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private OrdersRepo ordersRepo;

    @Autowired
    private ProductRepo productRepo;




    public OrdersDto createOrder(Long userId, Map<Long, Integer> productQuantities, double totalPrice) {

        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));

        Orders orders=new Orders();
        orders.setUser(user);
        orders.setStatus("pending");
        orders.setOrderDate(new Date());
        orders.setTotalAmount(totalPrice);

        List<OrderItems>orderItemsList=new ArrayList<>();
        List<OrderItemsDto> orderItemsDtos=new ArrayList<>();

        for(Map.Entry<Long,Integer> entry:productQuantities.entrySet()){

            Product product = productRepo.findById(entry.getKey())
                    .orElseThrow(() -> new RuntimeException("product not found"));

            OrderItems orderItems=new OrderItems();

            OrderItems orderItems1 = new OrderItems();
            orderItems1.setProduct(product);
            orderItems1.setQuantity(entry.getValue());
            orderItems1.setOrders(orders);
            orderItems1.setAmount(product.getPrice() * entry.getValue()); // ⚡ important



            orderItemsList.add(orderItems1);

            orderItemsDtos.add(new OrderItemsDto(product.getName(),product.getPrice(),entry.getValue()));



        }

        orders.setOrderItems(orderItemsList);
        ordersRepo.save(orders);

        return new OrdersDto(orders.getId(),
                orders.getTotalAmount(),orders.getStatus(),
                orders.getOrderDate(),orderItemsDtos);

    }

    public List<OrdersDto> getAllOrder() {

        List<Orders> allOrdersWithUser = ordersRepo.findAllOrdersWithUser();

        return allOrdersWithUser.stream().map(this::convertToDto).collect(Collectors.toList());



    }

    private OrdersDto convertToDto(Orders orders) {

        List<OrderItemsDto> list = orders.getOrderItems().stream().map(item -> new OrderItemsDto(
                item.getProduct().getName(),
                item.getProduct().getPrice(),
                item.getQuantity()

        )).toList();

        return new OrdersDto(
                orders.getId(),
                orders.getTotalAmount(),
                orders.getStatus(),
                orders.getOrderDate(),
                orders.getUser().getName(),
                orders.getUser().getEmail(),
                list);



    }


    public List<OrdersDto> getorderByUser(Long userId){

        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("user not found......."));

        List<Orders> orders = ordersRepo.findByUser(user);

        List<OrdersDto> list = orders.stream().map(this::convertToDto).toList();

        return list;


    }


    public void deleteById(Long userId) {

        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));

        ordersRepo.deleteByUser(user);

    }

    public OrdersDto updateById(Long userId, OrdersDto ordersDto) {

        Orders orders = ordersRepo.findById(userId).orElseThrow(() -> new RuntimeException("orders not found......"));

        orders.setTotalAmount(ordersDto.getTotalAmount());
        orders.setStatus(ordersDto.getStatus());
        orders.setOrderDate(ordersDto.getOrderDate());
        User user = orders.getUser();
        if (ordersDto.getUsername() != null && !ordersDto.getUsername().isEmpty()) {
            user.setName(ordersDto.getUsername());
        }

        if (ordersDto.getEmail() != null && !ordersDto.getEmail().isEmpty()) {
            user.setEmail(ordersDto.getEmail());
        }

        orders.getOrderItems().clear();

        List<OrderItems>orderItemsList=new ArrayList<>();
        for(OrderItemsDto itemDto : ordersDto.getOrderItemsDtos()){


            Product product = productRepo.findByName(itemDto.getProductName())
                    .orElseThrow(() -> new RuntimeException("product not found"));

            OrderItems newItem = new OrderItems();
            newItem.setProduct(product);
            newItem.setQuantity(itemDto.getQuantity());
            newItem.setOrders(orders);
            newItem.setAmount(product.getPrice() * itemDto.getQuantity());


            orderItemsList.add(newItem);


        }

        orders.setOrderItems(orderItemsList);
        ordersRepo.save(orders);

        return convertToDto(orders);

    }
}
