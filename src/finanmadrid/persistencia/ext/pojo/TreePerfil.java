package finanmadrid.persistencia.ext.pojo;

import java.io.Serializable;

public class TreePerfil implements Serializable{

	
	private TreePerfilId id;
	private String nombreModulo;
	private String nombrePantalla;
	private String descripcionPantalla;
	private String nombreObjeto;
	private String descripcionObjeto;
	private Long pantallaAnt;
	private boolean existe;
	public void setExiste(boolean existe) {
		this.existe = existe;
	}

	private Long idPerfilObjeto;

	public TreePerfil(){
		
	}
	
	public TreePerfil(TreePerfilId id,String nombreModulo ){
		this.id=id;
		this.nombreModulo=nombreModulo;
	}

	
	public TreePerfil(TreePerfilId id,String nombreModulo,String nombrePantalla,Long pantallaAnt ){
		this.id=id;
		this.nombreModulo=nombreModulo;
		this.nombrePantalla=nombrePantalla;
		this.pantallaAnt=pantallaAnt;
	}
	
	public TreePerfil(TreePerfilId id,String nombreModulo,String nombrePantalla,String nombreObjeto ){
		this.id=id;
		this.nombreModulo=nombreModulo;
		this.nombrePantalla=nombrePantalla;
		this.nombreObjeto=nombreObjeto;
	}
	public String getNombreModulo() {
		return nombreModulo;
	}
	
	public void setNombreModulo(String nombreModulo) {
		this.nombreModulo = nombreModulo;
	}

	public String getNombrePantalla() {
		return nombrePantalla;
	}

	public void setNombrePantalla(String nombrePantalla) {
		this.nombrePantalla = nombrePantalla;
	}

	public String getDescripcionPantalla() {
		return descripcionPantalla;
	}

	public void setDescripcionPantalla(String descripcionPantalla) {
		this.descripcionPantalla = descripcionPantalla;
	}

	public String getNombreObjeto() {
		return nombreObjeto;
	}

	public void setNombreObjeto(String nombreObjeto) {
		this.nombreObjeto = nombreObjeto;
	}

	public String getDescripcionObjeto() {
		return descripcionObjeto;
	}

	public void setDescripcionObjeto(String descripcionObjeto) {
		this.descripcionObjeto = descripcionObjeto;
	}

	public Long getPantallaAnt() {
		return pantallaAnt;
	}

	public void setPantallaAnt(Long pantallaAnt) {
		this.pantallaAnt = pantallaAnt;
	}

	public boolean getExiste() {
		return existe;
	}

	public Long getIdPerfilObjeto() {
		return idPerfilObjeto;
	}


	public void setIdPerfilObjeto(Long idPerfilObjeto) {
		this.idPerfilObjeto = idPerfilObjeto;
	}
	public TreePerfilId getId() {
		return id;
	}

	public void setId(TreePerfilId id) {
		this.id = id;
	}

}
