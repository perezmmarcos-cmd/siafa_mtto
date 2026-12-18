package finanmadrid.beans.autorizaciones;

import finanmadrid.beans.PersonaBean;


/**
 * DTO Utiliazdo para mostrar informaion del analista (ej. Catalogo de Analistas)
 * 
 * @version 1.0 04022010 
 * @author amarroqu
 */
public class OperadorBean extends PersonaBean{

	private Long idDatosPerNivel;
    private String usuario;
    private Long limiteFisicas = 0l;
    private Long limiteMorales = 0l;
    private Long idOficina;
    private String oficina;
    private Long cvePerfil;
    private String perfil;
    
	
    public OperadorBean(){
    	super();
    }
    
    public OperadorBean(Long idDatosPerNivel, String nombre, String paterno,
			String materno, String usuario, Long limiteFisicas,
			Long limiteMorales, String oficina,
			Long cvePerfil, String perfil) {
		super();
		this.idDatosPerNivel = idDatosPerNivel;
		setNombre(nombre);
		setPaterno(paterno);
		setMaterno(materno);
		this.usuario = usuario;
		this.limiteFisicas = limiteFisicas;
		this.limiteMorales = limiteMorales;
		this.oficina = oficina;
		this.perfil = perfil;
		this.cvePerfil = cvePerfil;
	}
    
    /**
     * Reinicia todos los atributos a su valor default
     */
	public void reset(){
		super.reset();
		idDatosPerNivel = null;
    	usuario = null;
    	limiteFisicas = 0L;
    	limiteMorales = 0L;
    	idOficina = null;
    	oficina = null;
    	perfil = null;
    	cvePerfil = null;
    	
    }
    
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}
	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}
	
	public Long getLimiteFisicas() {
		return limiteFisicas;
	}

	public void setLimiteFisicas(Long limiteFisicas) {
		this.limiteFisicas = limiteFisicas;
	}

	public Long getLimiteMorales() {
		return limiteMorales;
	}

	public void setLimiteMorales(Long limiteMorales) {
		this.limiteMorales = limiteMorales;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	
	public String getPerfil() {
		return perfil;
	}
	
	public void setPerfil(String perfil) {
		this.perfil = perfil;
	}

	public Long getIdOficina() {
		return idOficina;
	}

	public void setIdOficina(Long idOficina) {
		this.idOficina = idOficina;
	}

	public Long getCvePerfil() {
		return cvePerfil;
	}

	public void setCvePerfil(Long cvePerfil) {
		this.cvePerfil = cvePerfil;
	}    
    
}
