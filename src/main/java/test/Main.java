package test;

import model.Estudiante;
import service.IService;
import service.IServiceQuery;
import service.Service;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        IService service = new Service();
        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Erving");
        estudiante.setApellido("Miranda");
        estudiante.setCif("25010330");
        estudiante.setEmail("ervingmr@uamv.edu.ni");
        //service.insert(estudiante);
        List<Estudiante> estudiantes = service.findAll("Estudiante.findAll", Estudiante.class);
        estudiantes.forEach(System.out::println);
    }
}
