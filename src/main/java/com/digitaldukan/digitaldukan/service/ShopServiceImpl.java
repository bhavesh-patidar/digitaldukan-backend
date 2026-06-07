package com.digitaldukan.digitaldukan.service;

import com.digitaldukan.digitaldukan.entity.Shop;
import com.digitaldukan.digitaldukan.exception.ShopNotFoundException;
import com.digitaldukan.digitaldukan.repository.ShopRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopServiceImpl implements ShopService {
    private final ShopRepository shopRepository;

    public ShopServiceImpl(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    @Override
    public Shop createShop(Shop shop)
    {
        return shopRepository.save(shop);
    }


    @Override
    public Shop getShopById(Long id) {
        return shopRepository.findById(id)
                .orElseThrow(() ->
                        new ShopNotFoundException("Shop not found with id: " + id));
    }


    @Override
    public List<Shop> getAllShops()
    {
        return shopRepository.findAll();

    }

    @Override
    public Shop updateShop(Long id, Shop shop){
        Shop existingShop = getShopById(id);
        existingShop.setName(shop.getName());
        existingShop.setOwnerName(shop.getOwnerName());
        existingShop.setActive(shop.isActive());

        return shopRepository.save(existingShop);
    }
    @Override
    public void deleteShop(Long id) {
        if (!shopRepository.existsById(id)) {
            throw new RuntimeException("Shop not found with id " + id);
        }
        shopRepository.deleteById(id);
    }
}
