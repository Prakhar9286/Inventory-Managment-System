package service;

import exception.InvalidInventoryOperation;
import exception.ProductException;
import models.Order;
import models.OrderStatus;
import models.Product;

import java.util.*;

public class CreateOrder {
    private static Map<Long, Map<Product, Integer>> unavailableItemQueue = new HashMap<>();
    private static Map<Long, Map<Product, Integer>> finalCart = new HashMap<>();
    private static Map<Long, Map<Product, Integer>> tempProductCart = new HashMap<>();
    private static Map<Long, Map<Product, Integer>> productBlockedQueue = new HashMap<>();
    private static Long productNumberInCart = 0L;

    public static Map<Long, Map<Product, Integer>> addToCart(Product product, int numberOfUnits) throws ProductException {
        if(InventoryManagementService.getAvailableInventory(product) < numberOfUnits) {
            System.out.println("Sorry!!" + product.getDescription() + " is not available at this moment. Try sometime later");
        } else {
            productNumberInCart += 1;

            if(tempProductCart.get(productNumberInCart).get(product) == 0) {
                Map<Product, Integer> tempMap = new HashMap<>();
                tempMap.put(product, numberOfUnits);
                tempProductCart.put(productNumberInCart, tempMap);
            } else {
                Map<Product, Integer> tempMap = tempProductCart.get(productNumberInCart);
                tempMap.put(product, tempMap.get(product) + numberOfUnits);
                tempProductCart.put(productNumberInCart, tempMap);
            }
        }

        return tempProductCart;
    }

    public static Map<Long, Map<Product, Integer>> createOrder(Order order, Map<Long, Map<Product, Integer>> tempProductCart) throws ProductException, InvalidInventoryOperation {
        Map<Product, Integer> unAvailableItems = new HashMap<>();
        Map<Product, Integer> finalProductCart = new HashMap<>();

        for(Map<Product, Integer> map : tempProductCart.values()) {

            for(Product product : map.keySet()) {

                if(InventoryManagementService.getAvailableInventory(product) < map.get(product)) {
                    unAvailableItems.put(product, map.get(product));
                } else {
                    finalProductCart.put(product, map.get(product));
                    InventoryManagementService.deleteProductsFromInventory(product, map.get(product));
                    productBlockedQueue.put(order.getOrderId(), map);
                }
            }
        }

        finalCart.put(order.getOrderId(), finalProductCart);
        unavailableItemQueue.put(order.getOrderId(), unAvailableItems);

        return finalCart;
    }

    public void executeOrder(Order order) throws ProductException {
        if(placeOrder(order).equals(OrderStatus.SUCCESS)) {
            System.out.println("We have got your order");
            order.setOrderStatus(OrderStatus.IN_TRANSIT);
        } else {
            System.out.println("Session time out!!!");
            for(Map<Product, Integer> map : productBlockedQueue.values()) {

                for(Product product : map.keySet()) {
                    InventoryManagementService.addOrUpdateInventory(product, map.get(product));
                }
            }

            productBlockedQueue.clear();
        }
    }

    private OrderStatus placeOrder(Order order) {
        //If Payment Done within 10 mins set Order status as SUCCESS
        //else set order status as TIMED_OUT
        return OrderStatus.SUCCESS;
    }


}
