package com.example.demopegasystem.generatedapp.models;

import com.example.demopegasystem.annotations.PegaEntity;

@PegaEntity
public class Employee {
        private String name;
    private String position;
    private Double salary;
    private Integer stars;
    private Boolean isOnBoard;

    public Employee() { }

        public Employee(String name, String position, Double salary, Integer stars, Boolean isOnBoard) {
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.stars = stars;
        this.isOnBoard = isOnBoard;
    }

    public String getName() {
   return name;
}
public void setName(String name) {
   this.name = name;
}

public String getPosition() {
   return position;
}
public void setPosition(String position) {
   this.position = position;
}

public Double getSalary() {
   return salary;
}
public void setSalary(Double salary) {
   this.salary = salary;
}

public Integer getStars() {
   return stars;
}
public void setStars(Integer stars) {
   this.stars = stars;
}

public Boolean getIsOnBoard() {
   return isOnBoard;
}
public void setIsOnBoard(Boolean isOnBoard) {
   this.isOnBoard = isOnBoard;
}

}
