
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
    // abrir la concexion con persistence.xml
    private EntityManagerFactory emf =  Persistence.createEntityManagerFactory("com.tecnomega_ProyectoPersistencia001_jar_1.0-SNAPSHOTPU");
    
    // Consulta 1: Buscar productos
    public List<Producto> buscarProductosPorPrecio(Double precioMinimo, int paginaInicio, int cantidadporPagina){
        EntityManager em = emf.createEntityManager();
        try {
            String jpql = "SELECT p FROM Producto p" + "WHERE p.precio >= :minimo " + "ORDER BY p.precio DESC";
            TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);
            query.setParameter("minimo", precioMinimo);
            
            query.setFirstResult(0);
            query.setMaxResults(5);
            
            return query.getResultList();
            
        }finally{
            em.close();
        }
    }
    public List<Factura> buscarFacturasPorCedula(Double montoMinimo, int inicioFactura, int maxFactura){
        EntityManager em = emf.createEntityManager();
        try{
            String jpql = "SELECT f FROM Factura f" + "WHERE f.cliente.cedula = :numCedula AND f.valorTotal > :montoMinimo "
                          + "ORDER BY f.fecha DESC ";
            
            TypedQuery<Factura> query = em.createQuery(jpql, Factura.class);
            query.setParameter("numCedula", "1751265008");
            query.setParameter("montoMinimo", montoMinimo);
            
            query.setFirstResult(inicioFactura);
            query.setMaxResults(maxFactura);
            
            return query.getResultList();
        }finally{
            em.close();
        }
    }

        public List<Cliente> buscarClientesPorEmail(String correoCliente, int inicioCliente, int maxCliente){
        EntityManager em = emf.createEntityManager();
        try{
            String jpql = "SELECT c FROM Cliente c " + "WHERE c.correo LIKE :dominio "
                          + "ORDER BY c.nombre DESC ";
            
            TypedQuery<Cliente> query = em.createQuery(jpql, Cliente.class);
            query.setParameter("dominio", "% " + correoCliente);
            
            query.setFirstResult(inicioCliente);
            query.setMaxResults(maxCliente);
            
            return query.getResultList();
        }finally{
            em.close();
        }
    }
}
