package views;

import java.util.Scanner;

import models.Person;

public class View {

    private Scanner scanner;


    public View(){
        System.out.println("--App de Metodos de Ordameinto y Busqueda--");
        this.scanner = new Scanner(System.in);
    }

    public int showMenu(){
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1 -> Ingresar personas");
        System.out.println("2 -> Añadir persona");
        System.out.println("3 -> Ordenar");
        System.out.println("4 -> Buscar");
        System.out.println("5 -> Mostrar personas");
        System.out.println("6 -> Salir");
        System.out.print("Seleccione una opción: ");
        return inputOption(6);   
    }

    public Person inputPerson(){
        System.out.println("\n--- Ingresar Persona ---");
        String name = inputName();
        int age = inputAge();
        return new Person(name, age);
        
    }

    public int selectSortingMethod(){
        System.out.println("\n--- Seleccione el método de ordenamiento ---");
        System.out.println("1 -> Burbuja por nombre");
        System.out.println("2 -> Selección por nombre descendente");
        System.out.println("3 -> Inserción por edad");
        System.out.println("4 -> Inserción por nombre");
        System.out.print("Seleccione una opción: ");
        return inputOption(4);

    }
    public int selectSearchCriterion(){
        System.out.println("\n--- Seleccione criterio de búsqueda ---");
        System.out.println("1 -> Buscar por edad");
        System.out.println("2 -> Buscar por nombre");
        System.out.print("Seleccione una opción: ");
        return inputOption(2);

    }
    public void displayPersons(Person[] personas){
        System.out.println("\n--- LISTA DE PERSONAS ---");
        if (personas.length == 0) {
            System.out.println("No hay personas registradas.");
            return;
        }

        for (int i = 0; i < personas.length; i++) {
            System.out.println((i + 1) + ". Nombre: " + personas[i].getName()
                    + " | Edad: " + personas[i].getAge());
        }

    }
    public void displaySearchResult(Person personas){
        if (personas == null) {
            System.out.println("Persona no encontrada.");
        } else {
            System.out.println("Persona encontrada:");
            System.out.println("Nombre: " + personas.getName() + ", Edad: " + personas.getAge());
        }

    }
    public int inputAge(){
        System.out.print("Ingrese edad: ");
        while (true) {
            if (scanner.hasNextInt()) {
                int age = scanner.nextInt();
                if (age >= 0) return age;
            } else {
                scanner.next();
            }
            System.out.print("Error al ingresar edad. Ingrese nuevamente: ");
        }

    }
    public String inputName(){
        System.out.print("Ingrese nombre: ");
        while (true) {
            String name = scanner.next();
            if (!name.isEmpty()) return name;
            System.out.print("Error al ingresar el nombre. Ingrese nuevamente: ");
        }
        
    }
    public int inputOption(int max){
        int option = -1;
        while (true) {
            if (scanner.hasNextInt()) {
                option = scanner.nextInt();
                if (option >= 1 && option <= max) break;
            } else {
                scanner.next();
            }
            System.out.print("Error. Escoja segun se indique. Intente de nuevo: ");
        }
        return option;
    }
    
}
