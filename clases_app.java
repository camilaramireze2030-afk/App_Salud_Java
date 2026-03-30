// 1. Definición de la Clase Usuario (Atributos y Métodos)
class Usuario {
    // Atributos
    String nombre = "Estudiante 11vo";
    int edad = 17;
    double peso = 65.5;

    // Métodos (Acciones)
    void registrar() {
        System.out.println("Registrando al usuario: " + nombre);
    }

    void actualizarDatos() {
        System.out.println("Los datos de peso (" + peso + " kg) han sido actualizados.");
    }
}

// 2. Definición de la Clase Actividad Física
class ActividadFisica {
    // Atributos
    String fecha = "30/03/2026";
    int conteoPasos = 8500;
    int metaDiaria = 10000;

    // Métodos
    void mostrarProgreso() {
        System.out.println("Progreso de hoy: " + conteoPasos + " de " + metaDiaria + " pasos.");
    }
}

// 3. Definición de la Clase Historial de Comidas
class HistorialComidas {
    // Atributos
    String alimento = "Manzana";
    int calorias = 95;

    // Métodos
    void agregarAlimento() {
        System.out.println("Se ha agregado " + alimento + " (" + calorias + " kcal) al historial.");
    }
}

// 4. Ejecución Básica e Instancias (Punto principal de la actividad)
public class Main {
    public static void main(String[] args) {
        
        System.out.println("--- INICIANDO SISTEMA DE SALUD ---");

        // Creación de Instancias (Objetos creados a partir de las clases)
        Usuario miPerfil = new Usuario();
        ActividadFisica miEntrenamiento = new ActividadFisica();
        HistorialComidas miDieta = new HistorialComidas();

        // Ejecución de los métodos (Simulación de funcionamiento)
        miPerfil.registrar();
        miEntrenamiento.mostrarProgreso();
        miDieta.agregarAlimento();
        miPerfil.actualizarDatos();

        System.out.println("--- EJECUCIÓN FINALIZADA CON ÉXITO ---");
    }
}
