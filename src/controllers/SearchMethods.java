package controllers;

import models.Person;

public class SearchMethods {

    public Person binarySearchByAge(Person[] personas,int age){
        int bajo = 0;
        int alto = personas.length - 1;

        while(bajo <= alto){
            int centro = (bajo + alto) / 2;
            int valorCentro = personas[centro].getAge();

            if(valorCentro == age){
                int first = centro;
                while(first > 0 && personas[first - 1].getAge() == age){
                    first--;
                }
                return personas[first];
            }

            if(valorCentro < age){
                bajo = centro + 1;
            }else{
                alto = centro - 1;
            }
        }

        return null;
        
    }
    public Person binarySearchByName(Person[] personas,String name){
        int izquierda = 0;
        int derecha = personas.length - 1;

        while(izquierda <= derecha){
            int medio = izquierda + (derecha - izquierda) / 2;
            String medioNombre = personas[medio].getName();

            int comparacion = medioNombre.compareTo(name);

            if(comparacion == 0){
                return personas[medio];
            }
            if(comparacion < 0){
                izquierda = medio + 1;
            }else{
                derecha = medio - 1;
            }
        }
        return null;

    }
    public boolean isSortedByAge(Person[] personas){
        int n = personas.length;
        for(int i = 0; i < n - 1; i++){
            if(personas[i].getAge() > personas[i+1].getAge()){
                return false;
            }
        }
        return true;

    }
    public boolean isSortedByName(Person[] personas){
        int n = personas.length;
        for(int i = 0; i < n - 1; i++){
            if(personas[i].getName().compareTo(personas[i+1].getName()) > 0){
                return false;
            }
        }
        return true;
        
    }
    
}
