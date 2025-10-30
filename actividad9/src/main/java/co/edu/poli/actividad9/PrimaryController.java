package co.edu.poli.actividad9;

import src.co.edu.poli.actividad4.servicios.ImplementacionOperacionCRUD;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;

public class PrimaryController implements Initializable {

    private ImplementacionOperacionCRUD crudService = new ImplementacionOperacionCRUD(10);
    private final String ARCHIVO_DATOS = "medicamentos.dat";

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        crudService.loadFromFile(ARCHIVO_DATOS);
        
    }
}