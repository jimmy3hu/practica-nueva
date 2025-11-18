package com.example.demo.Controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Modelo.CProveedor;
import com.example.demo.Servicio.ServicioProveedor;


@RestController
@RequestMapping("/Proveedor")


public class ControladorProveedor {
	@Autowired
	ServicioProveedor sp;
	@GetMapping
	private List<CProveedor> ListarTrabajadores(){
		return sp.ListarProveedors();
	}
	//buscar por nro ruc
	@GetMapping("/Ruc/{ruc}")
		private CProveedor BuscarRuc(@PathVariable("ruc") String dato) {
			return sp.BuscarRuc(dato);
			
		}
	//GuardarProveedor
	@PostMapping
	private CProveedor GuardarProveedor(@RequestBody CProveedor pr) {
		return sp.GuardarProveedor(pr);
	}
	//consultar
    @GetMapping("/Fechas/{inicio}/{fin}")
    private List<CProveedor> BuscarPorFechas(@PathVariable("inicio") String inicio, @PathVariable("fin") String fin) {
        return sp.BuscarPorFechas(inicio, fin);
    }
	
    //eliminar por codigo
    @DeleteMapping("/{codigo}")
	private String EliminarProveedor(@PathVariable("codigo") int cod) {
		if( sp.EliminarProveedor(cod))
			return "Se eliminó al proveedor con código => " + cod;
		else
			return "Imposible eliminar el proveedor con código => " + cod;

	}
		//actualizar proveedor
	@PutMapping
	private CProveedor ActualizarProveedor(@RequestBody CProveedor pr) {
		return sp.ActualizarProveedor(pr);
		
	}
}

