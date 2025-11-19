
import controllers.Controller;
import controllers.SearchMethods;
import controllers.SortingMethods;
import views.View;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Estudiante: Xavier Fajardo");
        View view = new View();
        SortingMethods oM = new SortingMethods();
        SearchMethods bM = new SearchMethods();
        Controller controlador = new Controller(view, oM, bM);
        controlador.start();
        
    }
}
