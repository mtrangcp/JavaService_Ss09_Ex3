package com.btvn.ss09ex3;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InventoryService {

    public void updateStock(String productId, int qty) {
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);
    }
}