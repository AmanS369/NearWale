package com.example.nearwale.shop.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Category {
    PHARMACY("pharmacy"),
    VEGETABLE("vegetable"),
    SUPERMARKET("supermarket"),
    ELECTRONICS("electronics"),
    CLOTHING("clothing"),
    RESTAURANT("restaurant");

    private final String value;
}
