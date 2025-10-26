package com.example.demopegasystem.generatedapp.models;

import com.example.demopegasystem.annotations.PegaEntity;

@PegaEntity
public class Bier {
        private String name;
    private String color;
    private Double price;
    private Integer calories;
    private Boolean isActive;
    private Double alcoholParsentage;

    public Bier() { }

        public Bier(String name, String color, Double price, Integer calories, Boolean isActive, Double alcoholParsentage) {
        this.name = name;
        this.color = color;
        this.price = price;
        this.calories = calories;
        this.isActive = isActive;
        this.alcoholParsentage = alcoholParsentage;
    }

    public String getName() {
   return name;
}
public void setName(String name) {
   this.name = name;
}

public String getColor() {
   return color;
}
public void setColor(String color) {
   this.color = color;
}

public Double getPrice() {
   return price;
}
public void setPrice(Double price) {
   this.price = price;
}

public Integer getCalories() {
   return calories;
}
public void setCalories(Integer calories) {
   this.calories = calories;
}

public Boolean getIsActive() {
   return isActive;
}
public void setIsActive(Boolean isActive) {
   this.isActive = isActive;
}

public Double getAlcoholParsentage() {
   return alcoholParsentage;
}
public void setAlcoholParsentage(Double alcoholParsentage) {
   this.alcoholParsentage = alcoholParsentage;
}

}
