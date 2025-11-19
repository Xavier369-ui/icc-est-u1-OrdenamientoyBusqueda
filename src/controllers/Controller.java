package controllers;

import models.Person;
import views.View;

public class Controller {

    private View view;
    private Person[] persons;
    private SortingMethods sortingMethods;
    private SearchMethods searchMethods;


    public Controller(View view, SortingMethods sortingMethods, SearchMethods searchMethods) {
        this.view = view;
        this.sortingMethods = sortingMethods;
        this.searchMethods = searchMethods;
        this.persons = new Person[0];
    }

    public void start(){
        while(true){
            int opcion = view.showMenu();

            switch(opcion){
                case 1: inputPersons(); break;
                case 2: addPerson(); break;
                case 3: sortPersons(); break;
                case 4: searchPerson(); break;
                case 5: view.displayPersons(persons); break;
                case 6: return;
            }
        }
    }
    public void inputPersons(){
        System.out.print("¿Cuantas personas desea ingresar?: ");
        int cantidad = view.inputOption(10000);

        persons = new Person[cantidad];

        for(int i = 0; i < cantidad; i++){
            System.out.println("\nPersona " + (i + 1));
            persons[i] = view.inputPerson();
        }
    }
    public void addPerson(){
        Person nuevaPerson = view.inputPerson();

        Person[] temp = new Person[persons.length + 1];

        for(int i = 0; i < persons.length; i++){
            temp[i] = persons[i];
        }

        temp[persons.length] = nuevaPerson;
        persons = temp;
    }
    public void sortPersons(){
        if(persons.length == 0){
            System.out.println("No hay persons ingresadas para ordenar.");
            return;
        }

        int opcion = view.selectSortingMethod();

        switch(opcion){
            case 1: sortingMethods.sortByNameWithBubble(persons); break;
            case 2: sortingMethods.sortByNameWithSeleccion(persons); break;
            case 3: sortingMethods.sortByAgeWithInsertion(persons); break;
            case 4: sortingMethods.sortByNameWithInsertion(persons); break;
        }

        System.out.println("Personas ordenadas correctamente.");
    }
    public void searchPerson(){
        if(persons.length == 0){
            System.out.println("No hay personas para buscar.");
            return;
        }

        int criterio = view.selectSearchCriterion();

        if(criterio == 1){ 
            if(!searchMethods.isSortedByAge(persons)){
                System.out.println("El arreglo no esta ordenado por edad. Ordenando.");
                sortingMethods.sortByAgeWithInsertion(persons);
            }

            int edad = view.inputAge();
            Person resultado = searchMethods.binarySearchByAge(persons, edad);
            view.displaySearchResult(resultado);
        }
        else{ 
            if(!searchMethods.isSortedByName(persons)){
                System.out.println("El arreglo no está ordenado por nombre. Ordenando...");
                sortingMethods.sortByNameWithInsertion(persons);
            }

            String nombre = view.inputName();
            Person resultado = searchMethods.binarySearchByName(persons, nombre);
            view.displaySearchResult(resultado);
        }

    }

  
}
