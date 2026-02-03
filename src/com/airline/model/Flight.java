package com.airline.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Flight {
    private int id;
    private String flightNumber;
    private String sourceCode;
    private String destinationCode;
    private Timestamp departureTime;
    private Timestamp arrivalTime;
    private int economySeatsTotal;
    private int businessSeatsTotal;
    private BigDecimal priceEconomy;
    private BigDecimal priceBusiness;

    // Transient fields for easy display or calculation
    private String sourceCity;
    private String destinationCity;

    public Flight() {
    }

    public Flight(int id, String flightNumber, String sourceCode, String destinationCode,
            Timestamp departureTime, Timestamp arrivalTime, int economySeatsTotal,
            int businessSeatsTotal, BigDecimal priceEconomy, BigDecimal priceBusiness) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.sourceCode = sourceCode;
        this.destinationCode = destinationCode;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.economySeatsTotal = economySeatsTotal;
        this.businessSeatsTotal = businessSeatsTotal;
        this.priceEconomy = priceEconomy;
        this.priceBusiness = priceBusiness;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getSourceCode() {
        return sourceCode;
    }

    public void setSourceCode(String sourceCode) {
        this.sourceCode = sourceCode;
    }

    public String getDestinationCode() {
        return destinationCode;
    }

    public void setDestinationCode(String destinationCode) {
        this.destinationCode = destinationCode;
    }

    public Timestamp getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Timestamp departureTime) {
        this.departureTime = departureTime;
    }

    public Timestamp getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Timestamp arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getEconomySeatsTotal() {
        return economySeatsTotal;
    }

    public void setEconomySeatsTotal(int economySeatsTotal) {
        this.economySeatsTotal = economySeatsTotal;
    }

    public int getBusinessSeatsTotal() {
        return businessSeatsTotal;
    }

    public void setBusinessSeatsTotal(int businessSeatsTotal) {
        this.businessSeatsTotal = businessSeatsTotal;
    }

    public BigDecimal getPriceEconomy() {
        return priceEconomy;
    }

    public void setPriceEconomy(BigDecimal priceEconomy) {
        this.priceEconomy = priceEconomy;
    }

    public BigDecimal getPriceBusiness() {
        return priceBusiness;
    }

    public void setPriceBusiness(BigDecimal priceBusiness) {
        this.priceBusiness = priceBusiness;
    }

    public String getSourceCity() {
        return sourceCity;
    }

    public void setSourceCity(String sourceCity) {
        this.sourceCity = sourceCity;
    }

    public String getDestinationCity() {
        return destinationCity;
    }

    public void setDestinationCity(String destinationCity) {
        this.destinationCity = destinationCity;
    }

    @Override
    public String toString() {
        return flightNumber + " [" + sourceCode + " -> " + destinationCode + "] Dep: " + departureTime;
    }
}
