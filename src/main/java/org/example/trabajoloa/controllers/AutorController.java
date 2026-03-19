package org.example.trabajoloa.controllers;

import org.example.trabajoloa.models.Autor;
import org.example.trabajoloa.models.Libro;
import org.example.trabajoloa.repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class AutorController {

    @Autowired
    private AutorRepository repository;

    // Punto 1: Nombres de todos los autores separados por coma
    @GetMapping("/peticion1")
    public String peticion1(Model model) {
        String nombresSeparados = repository.obtenerTodos().stream()
                .map(Autor::getNombreCompleto)
                .collect(Collectors.joining(", "));

        model.addAttribute("resultado", nombresSeparados);
        return "peticion1";
    }

    @GetMapping("/peticion2")
    public String mostrarPeticion2(Model model) {
        // 1. Aquí obtienes tus datos (ejemplo con una lista)
        List<Integer> lista = Arrays.asList(10, 20, 30, 40, 50);

        // 2. Calculas las estadísticas
        IntSummaryStatistics stats = lista.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();

        // 3. PASO CRUCIAL: Enviamos datos simples uno por uno
        // Los nombres en comillas deben coincidir con el HTML
        model.addAttribute("t_count", stats.getCount());
        model.addAttribute("t_sum", stats.getSum());
        model.addAttribute("t_avg", stats.getAverage());
        model.addAttribute("t_max", stats.getMax());
        model.addAttribute("t_min", stats.getMin());

        return "peticion2";
    }

    // Punto 3: Lista de todos los libros -> Lista de títulos
    @GetMapping("/peticion3")
    public String peticion3(Model model) {
        // Obtenemos primero la lista de todos los objetos Libro
        List<Libro> todosLosLibros = repository.obtenerTodos().stream()
                .flatMap(autor -> autor.getLibros().stream())
                .collect(Collectors.toList());

        // De esa lista, extraemos solo los nombres (títulos) de los libros
        List<String> titulosLibros = todosLosLibros.stream()
                .map(Libro::getTitulo)
                .collect(Collectors.toList());

        model.addAttribute("titulos", titulosLibros);
        return "peticion3";
    }

    // Punto 4: Consultas con anyMatch y noneMatch
    @GetMapping("/peticion4")
    public String peticion4(Model model) {
        // ¿Hay autores que no han escrito ningún libro?
        boolean haySinLibros = repository.obtenerTodos().stream()
                .anyMatch(a -> a.getLibros().isEmpty());

        // ¿Hay autores que han escrito más de un libro?
        boolean hayConVarios = repository.obtenerTodos().stream()
                .anyMatch(a -> a.getLibros().size() > 1);

        // ¿Ningún autor ha escrito más de tres libros?
        boolean ningunoMasDeTres = repository.obtenerTodos().stream()
                .noneMatch(a -> a.getLibros().size() > 3);

        model.addAttribute("res1", haySinLibros);
        model.addAttribute("res2", hayConVarios);
        model.addAttribute("res3", ningunoMasDeTres);
        return "peticion4";
    }

    // Punto 5: Libro con más páginas
    @GetMapping("/peticion5")
    public String peticion5(Model model) {
        List<Libro> todosLosLibros = repository.obtenerTodos().stream()
                .flatMap(autor -> autor.getLibros().stream())
                .collect(Collectors.toList());

        Libro libroMasLargo = todosLosLibros.stream()
                .max(Comparator.comparingInt(Libro::getPaginas))
                .orElse(null);

        model.addAttribute("libro", libroMasLargo);
        return "peticion5";
    }
}
