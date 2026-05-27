package test;

import model.Estudiante;
import service.IService;
import service.IServiceQuery;
import service.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        IService service = new Service();
        Estudiante estudiante = service.findById(UUID.fromString("0052eed6-2945-4393-8c42-ec47a0a72476"), Estudiante.class);
        service.delete(estudiante);
        List<Estudiante> estudiantes = service.findAll("Estudiante.findAll", Estudiante.class);
        estudiantes.forEach(System.out::println);
    }
}
