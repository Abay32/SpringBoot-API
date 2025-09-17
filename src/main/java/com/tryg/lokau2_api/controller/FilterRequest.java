package com.tryg.lokau2_api.controller; 

public class FilterRequest {
    private String type;
    private String segment;
    private String selskapsKode;
    private Integer lukket;

    // Getters and setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getSelskapsKode() {
        return selskapsKode;
    }

    public void setSelskapsKode(String selskapsKode) {
        this.selskapsKode = selskapsKode;
    }

    public Integer getLukket(){
        return lukket;
    }

    public void setLukket(Integer lukket){
        this.lukket = lukket;
    }
     
}

