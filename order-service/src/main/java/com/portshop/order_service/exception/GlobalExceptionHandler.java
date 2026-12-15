//package com.portshop.order_service.exception;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.http.ResponseEntity;
//import org.springframework.http.converter.HttpMessageNotReadableException;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@ControllerAdvice
//public class GlobalExceptionHandler{
//
//    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
//        Map<String, String> errors = new HashMap<>();
//        e.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
//        return ResponseEntity.badRequest().body(errors);
//    }
//
//    @ExceptionHandler(HttpMessageNotReadableException.class)
//    public ResponseEntity<?> handleHttpMessageNotReadableException(HttpMessageNotReadableException e){
//        logger.warn(e.getMessage());
//        Map<String, String> errors = new HashMap<>();
//        errors.put("Error", "Invalid request value");
//        return ResponseEntity.badRequest().body(errors);
//    }
//
//    @ExceptionHandler(ProductNotFoundException.class)
//    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException e){
//        logger.warn("Product not found {}", e.getMessage());
//        Map<String, String> errors = new HashMap<>();
//        errors.put("product", e.getMessage());
//        return ResponseEntity.badRequest().body(errors);
//    }
//
//    @ExceptionHandler(ItemNotFoundException.class)
//    public ResponseEntity<?> handleItemNotFoundException(ItemNotFoundException e){
//        logger.warn("Item not found {}", e.getMessage());
//        Map<String, String> errors = new HashMap<>();
//        errors.put("item", e.getMessage());
//        return ResponseEntity.badRequest().body(errors);
//    }
//
//    @ExceptionHandler(OrderNotFoundException.class)
//    public ResponseEntity<?> handleOrderNotFoundException(HttpMessageNotReadableException e){
//        logger.warn(e.getMessage());
//        Map<String, String> errors = new HashMap<>();
//        errors.put("Order not found {}", e.getMessage());
//        return ResponseEntity.badRequest().body(errors);
//    }
//
//    @ExceptionHandler(ShippingNotFoundException.class)
//    public ResponseEntity<?> handleShippingNotFoundException(ShippingNotFoundException e){
//        logger.warn(e.getMessage());
//        Map<String, String> errors = new HashMap<>();
//        errors.put("Shipment not found {}", e.getMessage());
//        return ResponseEntity.badRequest().body(errors);
//    }
//
//    @ExceptionHandler(OrderAuthException.class)
//    public ResponseEntity<?> handleOrderAuthException(OrderAuthException e){
//        logger.warn(e.getMessage());
//        Map<String, String> errors = new HashMap<>();
//        errors.put("Order not belonging to user {}", e.getMessage());
//        return ResponseEntity.badRequest().body(errors);
//    }
//
//    @ExceptionHandler(ItemReservationException.class)
//    public ResponseEntity<?> handleItemReservationException(ItemReservationException e){
//        logger.warn(e.getMessage());
//        return ResponseEntity.badRequest().body(e.getItemReservation());
//    }
//
//}
