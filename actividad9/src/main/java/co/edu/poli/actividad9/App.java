package co.edu.poli.actividad9;

import src.co.edu.poli.actividad4.servicios.ImplementacionOperacionCRUD;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {

    private static Scene scene; 
    private ImplementacionOperacionCRUD crudService = new ImplementacionOperacionCRUD(10);
    private final String ARCHIVO_DATOS = "medicamentos.dat";

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 800, 600); 
        stage.setTitle("CRUD Medicamentos");
        stage.setScene(scene);
        stage.show();
        
        crudService.loadFromFile(ARCHIVO_DATOS);
    }
    
    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }
    
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
    
    @Override
    public void stop() throws Exception {
        crudService.saveToFile(ARCHIVO_DATOS);
        System.out.println("Aplicación cerrada. Datos guardados.");
        super.stop();
    }

    public static void main(String[] args) {
        launch();
    }
}