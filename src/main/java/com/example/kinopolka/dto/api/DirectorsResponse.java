package com.example.kinopolka.dto.api;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "directors")
public class DirectorsResponse {

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "director")
    private List<DirectorDto> directors;

    public DirectorsResponse() {}

    public DirectorsResponse(List<DirectorDto> directors) {
        this.directors = directors;
    }

    public List<DirectorDto> getDirectors() { return directors; }
    public void setDirectors(List<DirectorDto> directors) { this.directors = directors; }
}
