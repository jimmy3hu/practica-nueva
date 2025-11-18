package com.example.demo.Interfaz;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.Modelo.CProveedor;


public interface IProveedor extends JpaRepository<CProveedor,Integer> {
    
    //PARA BUSCAR LO QUE NOS PIDE SE PONE Aqui
    Optional<CProveedor> findByRucpro(String ruc);
	@Query("select p from CProveedor p where p.frepro between ?1 and ?2")
    List<CProveedor> BuscarPorFechas(String inicio, String fin);
	

}
