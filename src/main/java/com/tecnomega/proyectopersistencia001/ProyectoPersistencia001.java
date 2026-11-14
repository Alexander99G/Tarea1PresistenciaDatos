package com.tecnomega.proyectopersistencia001;

import com.productos.dao.TecnomegaDAO;
import com.productos.entities.Cliente;
import java.util.List;

/**
 *
 * @author Alex
 */
public class ProyectoPersistencia001 {

    public static void main(String[] args) {
        
        // 1. Primero creamos el objeto "dao" a partir de la clase TecnomegaDAO
TecnomegaDAO dao = new TecnomegaDAO();

// 2. Ahora sí llamamos al método usando el objeto "dao" (en minúscula), no la clase
List<Cliente> clientesGmail = dao.buscarClientesPorEmail("@gmail.com", 0, 10);

// 3. Imprimimos los resultados en la consola de NetBeans para tu captura de la tarea
for (Cliente c : clientesGmail) {
    System.out.println("Cliente encontrado: " + c.getNombre() + " | Correo: " + c.getCorreo());
}
 
    }
}
