package biblio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SistemaBiblioteca {
    private Map<String, Material> catalogo = new HashMap<>();
    private Map<String, List<String>> listaEspera = new HashMap<>();
    private Set<String> miembros = new HashSet<>();

    public void registrarMaterial(Material m) {
        catalogo.put(m.getCodigo(), m);
    }

    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo);
    }

    public void mostrarCatalogo() {
        for (Map.Entry<String, Material> entry : catalogo.entrySet()) {
            entry.getValue().mostrarInfo();
        }
    }

    public void agregarEspera(String codigoMaterial, String usuario) {
        if (!listaEspera.containsKey(codigoMaterial)) {
            listaEspera.put(codigoMaterial, new ArrayList<>());
        }
        listaEspera.get(codigoMaterial).add(usuario);
    }

    public String siguienteEnEspera(String codigoMaterial) {
        if (listaEspera.containsKey(codigoMaterial) && !listaEspera.get(codigoMaterial).isEmpty()) {
            return listaEspera.get(codigoMaterial).remove(0);
        }
        return null;
    }

    public boolean registrarMiembro(String usuario) {
        return miembros.add(usuario);
    }

    public boolean tieneMembresia(String usuario) {
        return miembros.contains(usuario);
    }

    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        Libro libro1 = new Libro("LI-01", "Aprendiendo Java", 2023, true, "Tatiana Aparea", "1234567890");
        Libro libro2 = new Libro("LI-02", "Estructuras de Datos", 2022, true, "Juan Lopez Lunia", "0987654321");
        Revista revista1 = new Revista("REV-001", "Tecnologia Hoy", 2024, true, 15, "Tecnologia");
        Revista revista2 = new Revista("REV-002", "Ciencia y Futuro", 2024, true, 8, "Ciencia");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(revista1);
        sistema.registrarMaterial(revista2);

        Material buscado = sistema.buscarMaterial("LI-01");
        if (buscado != null) {
            buscado.mostrarInfo();
        }

        Material inexistente = sistema.buscarMaterial("LI-999");
        System.out.println("Busqueda de material inexistente: " + (inexistente == null ? "No encontrado (null)" : "Encontrado"));

        libro2.setDisponible(false);
        sistema.agregarEspera("LI-02", "Tatiana");
        sistema.agregarEspera("LI-02", "Juan Lopez");
        sistema.agregarEspera("LI-02", "Lunia");

        System.out.println("Siguiente en espera: " + sistema.siguienteEnEspera("LI-02"));
        System.out.println("Siguiente en espera: " + sistema.siguienteEnEspera("LI-02"));

        System.out.println("Registro Ana: " + sistema.registrarMiembro("Ana"));
        System.out.println("Registro Tatiana: " + sistema.registrarMiembro("Tatiana"));
        System.out.println("Registro Juan Lopez: " + sistema.registrarMiembro("Juan Lopez"));
        System.out.println("Registro duplicado Ana: " + sistema.registrarMiembro("Ana"));

        System.out.println("Membresia Tatiana: " + sistema.tieneMembresia("Tatiana"));
        System.out.println("Membresia Pedro: " + sistema.tieneMembresia("Pedro"));

        System.out.println("--- Catalogo Completo ---");
        sistema.mostrarCatalogo();
    }
}