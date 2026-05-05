package com.example.bai05.model.entity;

import java.util.List;

public class Combo {
    private String name;
    private List<String> itemList;
    private String bannerPath;

    public Combo(String name, List<String> itemList, String bannerPath) {
        this.name = name;
        this.itemList = itemList;
        this.bannerPath = bannerPath;
    }

    public String getName() { return name; }
    public List<String> getItemList() { return itemList; }
    public String getBannerPath() { return bannerPath; }
}