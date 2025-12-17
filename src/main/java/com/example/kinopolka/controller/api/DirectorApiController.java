package com.example.kinopolka.controller.api;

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
@RequestMapping("/api/directors")
public class DirectorApiController {

    private final DirectorService directorService;
    private final FilmService filmService;
    private final XmlWithXsl xml;

    public DirectorApiController(DirectorService directorService, FilmService filmService, XmlWithXsl xml) {
        this.directorService = directorService;
        this.filmService = filmService;
        this.xml = xml;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public DirectorsResponse listJson() {
        List<DirectorDto> list = directorService.findAll().stream()
                .map(this::toDto)
                .toList();
        return new DirectorsResponse(list);
    }

    @GetMapping(produces = MediaType.APPLICATION_XML_VALUE)
    public String listXml() {
        return xml.wrap(listJson(), "/xsl/directors.xsl");
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public DirectorDto getJson(@PathVariable Long id) {
        return toDto(directorService.findById(id));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_XML_VALUE)
    public String getXml(@PathVariable Long id) {
        return xml.wrap(getJson(id), "/xsl/director.xsl");
    }

    @GetMapping(value = "/{id}/films", produces = MediaType.APPLICATION_JSON_VALUE)
    public FilmsResponse filmsByDirectorJson(@PathVariable Long id) {
        directorService.findById(id); // чтобы 404 если нет режиссёра

        List<FilmDto> films = filmService.findByDirector(id).stream()
                .map(this::toFilmDto)
                .toList();
        return new FilmsResponse(films);
    }

    @GetMapping(value = "/{id}/films", produces = MediaType.APPLICATION_XML_VALUE)
    public String filmsByDirectorXml(@PathVariable Long id) {
        return xml.wrap(filmsByDirectorJson(id), "/xsl/films.xsl");
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_JSON_VALUE)
    public DirectorDto createJson(@Valid @RequestBody DirectorRequest req) {
        Director d = new Director();
        d.setFullName(req.getFullName());
        d.setCountry(req.getCountry());
        d.setBirthYear(req.getBirthYear());
        return toDto(directorService.save(d));
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_XML_VALUE)
    public String createXml(@Valid @RequestBody DirectorRequest req) {
        return xml.wrap(createJson(req), "/xsl/director.xsl");
    }

    @PutMapping(value = "/{id}",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_JSON_VALUE)
    public DirectorDto updateJson(@PathVariable Long id, @Valid @RequestBody DirectorRequest req) {
        Director d = directorService.findById(id);
        d.setFullName(req.getFullName());
        d.setCountry(req.getCountry());
        d.setBirthYear(req.getBirthYear());
        return toDto(directorService.save(d));
    }

    @PutMapping(value = "/{id}",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_XML_VALUE)
    public String updateXml(@PathVariable Long id, @Valid @RequestBody DirectorRequest req) {
        return xml.wrap(updateJson(id, req), "/xsl/director.xsl");
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        directorService.deleteById(id);
    }

    private DirectorDto toDto(Director d) {
        return new DirectorDto(d.getId(), d.getFullName(), d.getCountry(), d.getBirthYear());
    }

    private FilmDto toFilmDto(Film f) {
        FilmDto dto = new FilmDto();
        dto.setId(f.getId());
        dto.setTitle(f.getTitle());
        dto.setReleaseYear(f.getReleaseYear());
        dto.setDurationMin(f.getDurationMin());
        dto.setRating(f.getRating()); // BigDecimal
        dto.setDescription(f.getDescription());

        Director dir = f.getDirector();
        if (dir != null) {
            dto.setDirector(new DirectorDto(dir.getId(), dir.getFullName(), dir.getCountry(), dir.getBirthYear()));
        }
        return dto;
    }
}
