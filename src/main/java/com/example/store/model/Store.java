package com.example.store.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.Arrays;

public class Store {

	@NotBlank
    private String name;

	@NotBlank
    @JsonProperty("phone_number") // field name used in the brief
    private String phoneNumber;

	@NotEmpty
    private String[] localities = new String[0];

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String[] getLocalities() { return localities; }
    public void setLocalities(String[] localities) {
        this.localities = localities != null ? localities : new String[0];
    }

    @Override
    public String toString() {
        return "Store{name='" + name + "', phoneNumber='" + phoneNumber
                + "', localities=" + Arrays.toString(localities) + "}";
    }
}