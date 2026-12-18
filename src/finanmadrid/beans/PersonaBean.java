package finanmadrid.beans;

import java.util.Date;

import finanmadrid.beans.apertura.Personable;
import finanmadrid.comun.dominio.catalogos.StringUtils;

public class PersonaBean implements Personable{
	
	private Long idPersona;
	private String rfc;
	private String nombre;
	private String paterno;
	private String materno;
	private Date fechaNacimiento;
	private String fechaNacimientoStr;
	
	
	
	public PersonaBean() {
		super();
	}


	public PersonaBean(Long idPersona, String rfc, String nombre, String paterno, String materno) {
		super();
		this.idPersona = idPersona;
		this.rfc = rfc;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
	}


	public PersonaBean(Long idPersona, String rfc, String nombre, String paterno, String materno, Date fechaNacimiento) {
		super();
		this.idPersona = idPersona;
		this.rfc = rfc;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.fechaNacimiento = fechaNacimiento;
	}


	/**
     * Reinicia todos los atributos a su valor default
     */
	public void reset(){
		this.idPersona = null;
		this.rfc = null; 
		this.nombre = null;
		this.paterno = null;
		this.materno = null;
		this.fechaNacimiento = null;
    }
	
	
	/**
     * Regresa una cadena con el nombre completo del analista en formato:
     * Paterno Materno Nombre(s)
     * @return String
     */
    public String getNombreCompletoP(){
    	StringBuilder nombreBuilder = new StringBuilder();
    		nombreBuilder.append(StringUtils.isEmpty(paterno)?"":paterno);
        	nombreBuilder.append(StringUtils.isEmpty(materno)?"":" " + materno);
        	nombreBuilder.append(StringUtils.isEmpty(nombre)?"":" " + nombre);
    	return nombreBuilder.toString();
    }
    
    /**
     * Regresa una cadena con el nombre completo del analista en formato:
     * Nombre(s)Paterno Materno 
     * @return String
     */
    public String getNombreCompletoN(){
    	StringBuilder nombreBuilder = new StringBuilder();
    		nombreBuilder.append(StringUtils.isEmpty(nombre)?"":nombre);
        	nombreBuilder.append(StringUtils.isEmpty(paterno)?"":" " + paterno);
        	nombreBuilder.append(StringUtils.isEmpty(materno)?"":" " + materno);
    	return nombreBuilder.toString();
    }
    
    
	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String apeidoPaterno) {
		this.paterno = apeidoPaterno;
	}
	
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String apeidoMaterno) {
		this.materno = apeidoMaterno;
	}
	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getFechaNacimientoStr() {
		return fechaNacimientoStr;
	}
	public void setFechaNacimientoStr(String fechaNacimientoStr) {
		this.fechaNacimientoStr = fechaNacimientoStr;
	}
	
}
