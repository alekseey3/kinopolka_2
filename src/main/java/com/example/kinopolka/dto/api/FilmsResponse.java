package com.example.kinopolka.dto.api;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "films")
public class FilmsResponse {

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "film")
    private List<FilmDto> films;

    public FilmsResponse() {}

    public FilmsResponse(List<FilmDto> films) {
        this.films = films;
    }

    public List<FilmDto> getFilms() { return films; }
    public void setFilms(List<FilmDto> films) { this.films = films; }
}
