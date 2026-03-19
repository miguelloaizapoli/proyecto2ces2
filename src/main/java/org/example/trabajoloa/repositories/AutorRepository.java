package org.example.trabajoloa.repositories;

import org.example.trabajoloa.models.Autor;
import org.example.trabajoloa.models.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class AutorRepository {
    private List<Autor> listaAutores = new ArrayList<>();

    public AutorRepository() {
        // 1. Autor con varios libros
        listaAutores.add(new Autor("Gabriel García Márquez", 87, "Colombiano",
                Arrays.asList(new Libro("Cien años de soledad", 471, 25.0), new Libro("El Coronel", 110, 15.0))));

        // 2. Autor con un solo libro
        listaAutores.add(new Autor("Isabel Allende", 81, "Chilena",
                Arrays.asList(new Libro("La casa de los espíritus", 450, 22.0))));

        // 3. Autor sin libros (Lista vacía como pide el taller)
        listaAutores.add(new Autor("Escritor Novato", 20, "Mexicano", new ArrayList<>()));

        // ... Llenar hasta los 20 con un bucle simple para no escribir tanto
        for (int i = 4; i <= 20; i++) {
            listaAutores.add(new Autor("Autor " + i, 25 + i, "País " + i,
                    Arrays.asList(new Libro("Libro Genérico " + i, 100 + i, 10.0))));
        }
    }

    public List<Autor> obtenerTodos() {
        return listaAutores;
    }
}
