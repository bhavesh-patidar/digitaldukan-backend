package com.digitaldukan.digitaldukan.service;

import com.digitaldukan.digitaldukan.entity.Shop;

import java.util.List;

public interface ShopService {
    Shop createShop(Shop shop);
    Shop getShopById(Long id);
    List<Shop> getAllShops();
    void deleteShop(Long id);
    Shop updateShop(Long id, Shop shop);


}
