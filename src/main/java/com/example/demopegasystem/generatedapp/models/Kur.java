package com.example.demopegasystem.generatedapp.models;

import com.example.demopegasystem.annotations.PegaEntity;

@PegaEntity
public class Kur {
        private Double length;
    private Double girth;
    private String functionality;
    private Integer type;
    private Integer status;

    public Kur() { }

        public Kur(Double length, Double girth, String functionality, Integer type, Integer status) {
        this.length = length;
        this.girth = girth;
        this.functionality = functionality;
        this.type = type;
        this.status = status;
    }

    public Double getLength() {
   return length;
}
public void setLength(Double length) {
   this.length = length;
}

public Double getGirth() {
   return girth;
}
public void setGirth(Double girth) {
   this.girth = girth;
}

public String getFunctionality() {
   return functionality;
}
public void setFunctionality(String functionality) {
   this.functionality = functionality;
}

public Integer getType() {
   return type;
}
public void setType(Integer type) {
   this.type = type;
}

public Integer getStatus() {
   return status;
}
public void setStatus(Integer status) {
   this.status = status;
}

}
