package service;

import exception.InvalidInventoryOperation;
import exception.ProductException;
import models.Product;
import java.util.HashMap;
import java.util.Map;

public class InventoryManagementService {
    private static Map<Long, Map<Product, Integer>> inventoryMap = new HashMap<>();


    public static void addOrUpdateInventory(Product product, int numberOfUnits) throws ProductException {
        if(!inventoryMap.containsKey(product.getProductId())) {

            HashMap<Product, Integer> productMap = new HashMap<>();
            productMap.put(product, numberOfUnits);
            inventoryMap.put(product.getProductId(), productMap);
        } else {
            Map<Product, Integer> productMap = inventoryMap.get(product.getProductId());
            productMap.put(product, productMap.get(product)+numberOfUnits);
            inventoryMap.put(product.getProductId(), productMap);
        }
    }

    public static void deleteProductsFromInventory(Product product, int numberOfUnits) throws InvalidInventoryOperation {
        if(!inventoryMap.containsKey(product.getProductId())) {
            throw new InvalidInventoryOperation("There is no item present for this Product. Invalid operation!!");
        }

        Map<Product, Integer> productMap = inventoryMap.get(product.getProductId());
        productMap.put(product, productMap.get(product)-numberOfUnits);
        inventoryMap.put(product.getProductId(), productMap);
    }

    public static int getAvailableInventory(Product product) throws ProductException {
        if(!inventoryMap.containsKey(product.getProductId())) {
            throw new ProductException("This product is not present in the inventory");
        }

        return inventoryMap.get(product.getProductId()).get(product);
    }

    private static void addToShelf(Product product, int numberOfUnits) {
        //There will be an algoithm to place the object optimally on the shelf with given size

    }

}
