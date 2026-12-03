package com.productos.dao;

import com.productos.entities.Cliente;
import com.productos.entities.Factura;
import com.productos.entities.Producto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class TecnomegaDAO {
    // static final para que se cree una sola vez (Buena práctica JPA)
    private static final EntityManagerFactory emf = 
            Persistence.createEntityManagerFactory("com.tecnomega_ProyectoPersistencia001_jar_1.0-SNAPSHOTPU");
    
    // Consulta 1: Buscar productos por precio mínimo (Filtrado + Ordenamiento + Paginación)
    public List<Producto> buscarProductosPorPrecio(Double precioMinimo, int paginaInicio, int cantidadPorPagina) {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT p FROM Producto p WHERE p.precio >= :minimo ORDER BY p.precio DESC";
            TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);
            query.setParameter("minimo", precioMinimo);
            
            query.setFirstResult(paginaInicio);
            query.setMaxResults(cantidadPorPagina);
            
            return query.getResultList();
        }
    }

    // Consulta 2: Buscar facturas por cédula y monto mínimo
    public List<Factura> buscarFacturasPorCedula(String numCedula, Double montoMinimo, int inicioFactura, int maxFactura) {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT f FROM Factura f WHERE f.cliente.cedula = :numCedula AND f.valorTotal > :montoMinimo ORDER BY f.fecha DESC";
            TypedQuery<Factura> query = em.createQuery(jpql, Factura.class);
            query.setParameter("numCedula", numCedula);
            query.setParameter("montoMinimo", montoMinimo);
            
            query.setFirstResult(inicioFactura);
            query.setMaxResults(maxFactura);
            
            return query.getResultList();
        }
    }

    // Consulta 3: Buscar clientes por dominio de email (ej: "gmail.com")
    public List<Cliente> buscarClientesPorEmail(String correoCliente, int inicioCliente, int maxCliente) {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT c FROM Cliente c WHERE c.correo LIKE :dominio ORDER BY c.nombre DESC";
            TypedQuery<Cliente> query = em.createQuery(jpql, Cliente.class);
            query.setParameter("dominio", "%" + correoCliente + "%"); // Sin espacio después del %
            
            query.setFirstResult(inicioCliente);
            query.setMaxResults(maxCliente);
            
            return query.getResultList();
        }
    }
}