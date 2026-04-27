package com.solocar.main;

import com.solocar.dao.CotizacionDAO;
import com.solocar.model.Cotizacion;
import com.solocar.util.DatabaseConnection;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static CotizacionDAO dao = new CotizacionDAO();
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE COTIZACIONES - SOLOCAR S.A.S. ===\n");
        int opcion;
        do {
            System.out.println("1. Insertar cotización");
            System.out.println("2. Listar cotizaciones");
            System.out.println("3. Buscar cotización por ID");
            System.out.println("4. Actualizar cotización");
            System.out.println("5. Eliminar cotización");
            System.out.println("6. Salir");
            System.out.print("Elija una opción: ");
            opcion = Integer.parseInt(sc.nextLine());
            
            switch (opcion) {
                case 1: insertar(); break;
                case 2: listar(); break;
                case 3: buscar(); break;
                case 4: actualizar(); break;
                case 5: eliminar(); break;
                case 6: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida");
            }
        } while (opcion != 6);
        DatabaseConnection.closeConnection();
        sc.close();
    }
    
    private static void insertar() {
        Cotizacion c = new Cotizacion();
        System.out.print("Tipo cliente (persona/empresa): "); c.setTipoCliente(sc.nextLine());
        System.out.print("Documento: "); c.setDocumento(sc.nextLine());
        System.out.print("Nombre: "); c.setNombre(sc.nextLine());
        System.out.print("Email: "); c.setEmail(sc.nextLine());
        System.out.print("Teléfono: "); c.setTelefono(sc.nextLine());
        System.out.print("Producto: "); c.setProducto(sc.nextLine());
        System.out.print("Descripción: "); c.setDescripcion(sc.nextLine());
        System.out.print("Fecha estimada (YYYY-MM-DD) o Enter: "); 
        String fecha = sc.nextLine();
        if (!fecha.isEmpty()) c.setFechaEstimada(LocalDate.parse(fecha));
        c.setFechaCreacion(LocalDate.now());
        if (dao.insertar(c)) System.out.println("✅ Insertada con ID: " + c.getId());
        else System.out.println("❌ Error al insertar");
    }
    
    private static void listar() {
        List<Cotizacion> lista = dao.listarTodas();
        if (lista.isEmpty()) System.out.println("No hay cotizaciones");
        else for (Cotizacion c : lista)
            System.out.println(c.getId() + " - " + c.getNombre() + " - " + c.getProducto());
    }
    
    private static void buscar() {
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());
        Cotizacion c = dao.buscarPorId(id);
        if (c == null) System.out.println("No encontrado");
        else System.out.println("ID: " + c.getId() + " | Nombre: " + c.getNombre() + " | Producto: " + c.getProducto());
    }
    
    private static void actualizar() {
        System.out.print("ID a actualizar: ");
        int id = Integer.parseInt(sc.nextLine());
        Cotizacion c = dao.buscarPorId(id);
        if (c == null) { System.out.println("No existe"); return; }
        System.out.print("Nuevo nombre (" + c.getNombre() + "): ");
        String nombre = sc.nextLine();
        if (!nombre.isEmpty()) c.setNombre(nombre);
        if (dao.actualizar(c)) System.out.println("✅ Actualizado");
        else System.out.println("❌ Error");
    }
    
    private static void eliminar() {
        System.out.print("ID a eliminar: ");
        int id = Integer.parseInt(sc.nextLine());
        if (dao.eliminar(id)) System.out.println("✅ Eliminado");
        else System.out.println("❌ Error");
    }
}