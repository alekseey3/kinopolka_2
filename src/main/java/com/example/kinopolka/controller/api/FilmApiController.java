package com.example.kinopolka.controller.api;

import com.example.kinopolka.dto.FilmForm;
import com.example.kinopolka.dto.api.*;
import com.example.kinopolka.model.Director;
import com.example.kinopolka.model.Film;
import com.example.kinopolka.service.DirectorService;
import com.example.kinopolka.service.FilmService;
import com.example.kinopolka.util.XmlWithXsl;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/films")
public class FilmApiController {

    private final FilmService filmService;
    private final DirectorService directorService;
    private final XmlWithXsl xml;

    public FilmApiController(FilmService filmService, DirectorService directorService, XmlWithXsl xml) {
        this.filmService = filmService;
        this.directorService = directorService;
        this.xml = xml;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public FilmsResponse listJson() {
        List<FilmDto> list = filmService.findAll().stream()
                .map(this::toDto)
                .toList();
        return new FilmsResponse(list);
    }

    @GetMapping(produces = MediaType.APPLICATION_XML_VALUE)
    public String listXml() {
        return xml.wrap(listJson(), "/xsl/films.xsl");
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public FilmDto getJson(@PathVariable Long id) {
        return toDto(filmService.findById(id));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_XML_VALUE)
    public String getXml(@PathVariable Long id) {
        return xml.wrap(getJson(id), "/xsl/film.xsl");
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public FilmDto createJson(@Valid @RequestBody FilmRequest req) {
        // проверим, что режиссёр существует
        directorService.findById(req.getDirectorId());

        Film saved = filmService.createFromForm(toForm(req));
        return toDto(saved);
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public String createXml(@Valid @RequestBody FilmRequest req) {
        return xml.wrap(createJson(req), "/xsl/film.xsl");
    }

    @PutMapping(
            value = "/{id}",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public FilmDto updateJson(@PathVariable Long id, @Valid @RequestBody FilmRequest req) {
        Film updated = filmService.updateFromForm(id, toForm(req));
        return toDto(updated);
    }

    @PutMapping(
            value = "/{id}",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public String updateXml(@PathVariable Long id, @Valid @RequestBody FilmRequest req) {
        return xml.wrap(updateJson(id, req), "/xsl/film.xsl");
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        filmService.deleteById(id);
    }

    private FilmDto toDto(Film f) {
        FilmDto dto = new FilmDto();
        dto.setId(f.getId());
        dto.setTitle(f.getTitle());
        dto.setReleaseYear(f.getReleaseYear());
        dto.setDurationMin(f.getDurationMin());
        dto.setRating(f.getRating());            // <-- BigDecimal
        dto.setDescription(f.getDescription());

        Director d = f.getDirector();
        if (d != null) {
            dto.setDirector(new DirectorDto(d.getId(), d.getFullName(), d.getCountry(), d.getBirthYear()));
        }
        return dto;
    }

    private FilmForm toForm(FilmRequest req) {
        FilmForm form = new FilmForm();
        form.setTitle(req.getTitle());
        form.setReleaseYear(req.getReleaseYear());
        form.setDurationMin(req.getDurationMin());
        form.setRating(req.getRating());         // <-- BigDecimal в BigDecimal
        form.setDescription(req.getDescription());
        form.setDirectorId(req.getDirectorId());
        return form;
    }
}
