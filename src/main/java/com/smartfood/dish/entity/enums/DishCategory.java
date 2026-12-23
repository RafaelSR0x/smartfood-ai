package com.smartfood.dish.entity.enums;

public enum DishCategory {

    BURGER("burger"),
    PIZZA("pizza"),
    PASTA("pasta"),
    SANDWICH("sandwich"),
    SALAD("salad"),
    MEAT("meat"),
    SEAFOOD("seafood"),
    DESSERT("dessert"),
    SNACK("snack"),
    SIDE_DISH("sideDish"),
    DRINK("drink"),
    OTHER("other");

    private String dishCategory;

    DishCategory(String dishCategory) {
        this.dishCategory = dishCategory;
    }

    public String getDishCategory() {
        return dishCategory;
    }
}
