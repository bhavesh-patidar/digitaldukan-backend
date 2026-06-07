package com.digitaldukan.digitaldukan.controller;

import com.digitaldukan.digitaldukan.dto.request.CreateShopRequest;
import com.digitaldukan.digitaldukan.dto.request.UpdateShopRequest;
import com.digitaldukan.digitaldukan.dto.response.ShopResponse;
import com.digitaldukan.digitaldukan.entity.Shop;
import com.digitaldukan.digitaldukan.service.ShopService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/shops")
public class AdminShopController {

    private final ShopService shopService;

    public AdminShopController(ShopService shopService) {
        this.shopService = shopService;
    }

    // CREATE SHOP
    @PostMapping
    public ResponseEntity<ShopResponse> createShop(
            @Valid @RequestBody CreateShopRequest request) {

        Shop shop = new Shop();
        shop.setName(request.getName());
        shop.setOwnerName(request.getOwnerName());
        shop.setActive(request.getActive());

        Shop savedShop = shopService.createShop(shop);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(savedShop));
    }

    // GET SHOP BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ShopResponse> getShopById(@PathVariable Long id) {
        Shop shop = shopService.getShopById(id);
        return ResponseEntity.ok(toResponse(shop));
    }

    // GET ALL SHOPS
    @GetMapping
    public ResponseEntity<List<ShopResponse>> getAllShops() {
        List<ShopResponse> responses = shopService.getAllShops()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    // UPDATE SHOP
    @PutMapping("/{id}")
    public ResponseEntity<ShopResponse> updateShop(
            @PathVariable Long id,
            @Valid @RequestBody UpdateShopRequest request) {

        Shop shop = new Shop();
        shop.setName(request.getName());
        shop.setOwnerName(request.getOwnerName());
        shop.setActive(request.getActive());

        Shop updatedShop = shopService.updateShop(id, shop);
        return ResponseEntity.ok(toResponse(updatedShop));
    }

    // DELETE SHOP
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShop(@PathVariable Long id) {
        shopService.deleteShop(id);
        return ResponseEntity.noContent().build();
    }

    // ENTITY → RESPONSE DTO MAPPER
    private ShopResponse toResponse(Shop shop) {
        ShopResponse response = new ShopResponse();
        response.setId(shop.getId());
        response.setName(shop.getName());
        response.setOwnerName(shop.getOwnerName());
        response.setActive(shop.getActive());
        return response;
    }
}