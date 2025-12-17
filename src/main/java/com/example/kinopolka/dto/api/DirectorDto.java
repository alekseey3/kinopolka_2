package com.example.kinopolka.dto.api;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement(localName = "director")
public class DirectorDto {
    private Long id;
    private String fullName;
    private String country;
    private Integer birthYear;

    public DirectorDto() {}

    public DirectorDto(Long id, String fullName, String country, Integer birthYear) {
        this.id = id;
        this.fullName = fullName;
        this.country = country;
        this.birthYear = birthYear;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public Integer getBirthYear() { return birthYear; }
    public void setBirthYear(Integer birthYear) { this.birthYear = birthYear; }
}
