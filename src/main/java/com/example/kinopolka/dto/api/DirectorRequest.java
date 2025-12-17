package com.example.kinopolka.dto.api;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@JacksonXmlRootElement(localName = "director")
public class DirectorRequest {

    @NotBlank
    @Size(max = 200)
    private String fullName;

    @Size(max = 100)
    private String country;

    private Integer birthYear;

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public Integer getBirthYear() { return birthYear; }
    public void setBirthYear(Integer birthYear) { this.birthYear = birthYear; }
}
