package com.interview.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Value;

import java.util.Date;

@Entity
public class Rates {

   @NotBlank(message = "type must be either BUY or SELL")
   @Value("${trade.action}")
  private  String type;

   @Id
   Integer userid;

   private String fromLocation;

    private String toLocation;

    private Date validFrom;
    private  Date validTo;

    @Positive
    private Integer price;

    private String currency;

    @Positive
    private Integer transitDays;

    @OneToOne
    @JoinTable(name = "User_id")
    private Users user;

    public Rates(){}

    public Rates(Integer userid,String type,String  toLocation,String fromLocation,Date validFrom,Date validTo,Integer price,String currency,Integer transitDays,Users user){
        this.type = type;
        this.toLocation = toLocation;
        this.fromLocation = fromLocation;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.currency = currency;
        this.transitDays = transitDays;
        this.price = price;
        this.user =  user;
        this.userid = userid;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(Date validFrom) {
        this.validFrom = validFrom;
    }

    public Date getValidTo() {
        return validTo;
    }
    public void setValidTo(Date validTo) {
        this.validTo = validTo;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Integer getTransitDays() {
        return transitDays;
    }

    public void setTransitDays(Integer transitDays) {
        this.transitDays = transitDays;
    }

    public String getFromLocation() {
        return fromLocation;
    }

    public void setFromLocation(String fromLocation) {
        this.fromLocation = fromLocation;
    }

    public String getToLocation() {
        return toLocation;
    }

    public void setToLocation(String toLocation) {
        this.toLocation = toLocation;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }
}
