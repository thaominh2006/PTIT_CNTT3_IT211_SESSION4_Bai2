package ra.edu.bai2_session4.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    public static class CreateOrderRequest {
        private String customerName;
        private String address;
        private String productId;
        private int quantity;

        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    public static class OrderResponse {
        private String orderId;
        private String customerName;
        private String address;
        private String productId;
        private int quantity;

        public OrderResponse(String orderId, String customerName, String address, String productId, int quantity) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.address = address;
            this.productId = productId;
            this.quantity = quantity;
        }

        public String getOrderId() { return orderId; }
        public String getCustomerName() { return customerName; }
        public String getAddress() { return address; }
        public String getProductId() { return productId; }
        public int getQuantity() { return quantity; }
    }

    @PostMapping("/orders")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        String orderId = UUID.randomUUID().toString();

        OrderResponse newOrder = new OrderResponse(
                orderId,
                request.getCustomerName(),
                request.getAddress(),
                request.getProductId(),
                request.getQuantity()
        );
        // trả về HTTP 201 Created cùng với order đã tạo
        return ResponseEntity.status(HttpStatus.CREATED).body(newOrder);
    }
}
