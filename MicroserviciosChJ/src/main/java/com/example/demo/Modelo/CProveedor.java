package com.example.demo.Modelo;

import jakarta.persistence.*;


@Entity
@Table(name = "Proveedor")
public class CProveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Código de proveedor
    @Column(columnDefinition = "int")
	int codpro;	
	//razon social
    @Column(columnDefinition = "varchar(100)", nullable = false)
	String rzpro;
    //numero de ruc
    @Column(columnDefinition = "varchar(11)", unique = true, nullable = false)
	String rucpro;
    //dirección
    @Column(columnDefinition = "varchar(80)", nullable = false)
	String dirpro;
	//representante legal
	@Column(columnDefinition = "varchar(100)", nullable = false)
	String replpro;
    // telefono
    @Column(columnDefinition = "varchar(20)", nullable = true)
	String telpro;
	//correo electronico
	@Column( columnDefinition = "varchar(30)", nullable = false)
	String corpro;
	//fecha de regusitro del proveedor
	@Column( columnDefinition = "date", nullable = false)
	String frepro;
	// Constructores com tods los parametros
	public CProveedor(int codpro, String rzpro, String rucpro, String dirpro, String replpro, String telpro,
			String corpro, String frepro) {
		super();
		this.codpro = codpro;
		this.rzpro = rzpro;
		this.rucpro = rucpro;
		this.dirpro = dirpro;
		this.replpro = replpro;
		this.telpro = telpro;
		this.corpro = corpro;
		this.frepro = frepro;
	}
	//conto sin marcar los parametros
	public CProveedor() {
		super();
	}
	// Getters y Setters
	public int getCodpro() {
		return codpro;
	}
	public void setCodpro(int codpro) {
		this.codpro = codpro;
	}
	public String getRzpro() {
		return rzpro;
	}
	public void setRzpro(String rzpro) {
		this.rzpro = rzpro;
	}
	public String getRucpro() {
		return rucpro;
	}
	public void setRucpro(String rucpro) {
		this.rucpro = rucpro;
	}
	public String getDirpro() {
		return dirpro;
	}
	public void setDirpro(String dirpro) {
		this.dirpro = dirpro;
	}
	public String getReplpro() {
		return replpro;
	}
	public void setReplpro(String replpro) {
		this.replpro = replpro;
	}
	public String getTelpro() {
		return telpro;
	}
	public void setTelpro(String telpro) {
		this.telpro = telpro;
	}
	public String getCorpro() {
		return corpro;
	}
	public void setCorpro(String corpro) {
		this.corpro = corpro;
	}
	public String getFrepro() {
		return frepro;
	}
	public void setFrepro(String frepro) {
		this.frepro = frepro;
	}
	
	///////////////
	
	
}