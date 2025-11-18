package com.example.demo.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Interfaz.IProveedor;
import com.example.demo.Modelo.CProveedor;


@Service
public class ServicioProveedor {
    @Autowired
    IProveedor ipro;

    //
	public List<CProveedor> ListarProveedors(){
		return ipro.findAll();
	}
	
	// para buscar por numero de ruc
	public CProveedor BuscarRuc(String ruc) {
		Optional<CProveedor> reg = ipro.findByRucpro(ruc);
		if (reg.isPresent())
			return reg.get();
		else {
			return null;
		}
	}

    // para guardar Proveedor

	public CProveedor GuardarProveedor(CProveedor t) {
		try {
			return ipro.save(t);
			
		} catch (Exception e) {
			return null;
		}
		
	}
    //actualizar
    public List<CProveedor> BuscarPorFechas(String inicio, String fin) {
        return ipro.BuscarPorFechas(inicio, fin);
    }
	// para eliminar por ruc
	public boolean EliminarProveedor(int codigo) {
		Optional<CProveedor> reg=ipro.findById(codigo);
		if(reg.isPresent()) {
			try {
				ipro.deleteById(codigo);
				return true;
				
			} catch (Exception e) {
				return false;
			}
		}
		else
			return false;
	}
    //para actualizar proveedor
    public CProveedor ActualizarProveedor(CProveedor ob) {
		if (ipro.findById(ob.getCodpro()).isPresent()) {
			CProveedor ac=ipro.findById(ob.getCodpro()).get();
            if(ob.getRzpro()==null) ob.setRzpro(ac.getRzpro());
			if(ob.getRucpro()==null) ob.setRucpro(ac.getRucpro());
			if(ob.getDirpro()==null) ob.setDirpro(ac.getDirpro());
            if(ob.getReplpro()==null) ob.setReplpro(ac.getReplpro());
            if(ob.getCorpro()==null) ob.setCorpro(ac.getCorpro());
			if(ob.getTelpro()==null) ob.setTelpro(ac.getTelpro());
            if(ob.getFrepro()==null) ob.setFrepro(ac.getFrepro());
			return ipro.save(ob);
		}
		else
			return null;
	}

    

}

