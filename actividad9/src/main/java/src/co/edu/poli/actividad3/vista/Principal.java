package src.co.edu.poli.actividad3.vista;

import src.co.edu.poli.actividad3.modelo.*;
import src.co.edu.poli.actividad4.servicios.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OperacionCRUD crud = new ImplementacionOperacionCRUD(10);
        String archivo = "medicamentos.dat";
        int opcion = 0;

        do {
            System.out.println("=== MENU CRUD MEDICAMENTOS ===");
            System.out.println("1. Crear medicamento");
            System.out.println("2. Listar todos");
            System.out.println("3. Listar un medicamento por ID");
            System.out.println("4. Guardar archivo");
            System.out.println("5. Cargar archivo");
            System.out.println("6. Modificar medicamento");
            System.out.println("7. Eliminar medicamento");
            System.out.println("8. Salir");

            try {
                System.out.print("Seleccione opcion:");
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Dato invalido. Ingrese un numero valido.");
                sc.nextLine();
                continue;
            }

            try {
                switch (opcion) {
                    case 1: {
                        int id = leerEntero(sc, "ID: ");
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        int anio = leerEntero(sc, "Anio de creacion: ");
                        System.out.print("Laboratorio: ");
                        String lab = sc.nextLine();
                        Medicamento m = new MedicamentoGenerico(id, nombre, anio, lab);
                        crud.create(m);
                        break;
                    }

                    case 2:
                        crud.listAll();
                        break;

                    case 3: {
                        int id = leerEntero(sc, "Ingrese ID: ");
                        Medicamento m = crud.read(id);
                        if (m != null)
                            System.out.println(m);
                        else
                            System.out.println("Medicamento no encontrado.");
                        break;
                    }

                    case 4:
                        crud.saveToFile(archivo);
                        break;

                    case 5:
                        crud.loadFromFile(archivo);
                        break;

                    case 6: {
                        int id = leerEntero(sc, "ID a modificar: ");
                        System.out.print("Nuevo nombre: ");
                        String nombre = sc.nextLine();
                        int anio = leerEntero(sc, "Nuevo anio: ");
                        System.out.print("Nuevo laboratorio: ");
                        String lab = sc.nextLine();
                        Medicamento actualizado = new MedicamentoGenerico(id, nombre, anio, lab);
                        crud.update(id, actualizado);
                        break;
                    }

                    case 7: {
                        int id = leerEntero(sc, "ID a eliminar: ");
                        crud.delete(id);
                        break;
                    }

                    case 8:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opcion invalida. Intente nuevamente.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Dato ingresado no valido. Intente nuevamente.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Ocurrio un error: " + e.getMessage());
            }

        } while (opcion != 8);

        sc.close();
    }
    
    private static int leerEntero(Scanner sc, String mensaje) {
        int valor;
        while (true) {
            try {
                System.out.print(mensaje);
                valor = sc.nextInt();
                sc.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Dato invalido. Ingrese un numero entero valido.");
                sc.nextLine();
            }
        }
    }
}
