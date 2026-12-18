package finanmadrid.persistencia.pojo;

import finanmadrid.comun.dominio.catalogos.StringUtils;

/**
 * 
 * @author amarroqu
 */
public class SqlSolicitantes implements java.io.Serializable{
	private static final long serialVersionUID = 5115581950582311089L;

	private SqlSolicitantesId id;
	private Long idPersona;
	private Long tipoPersona;
	private String nombre;
	private String paterno;
	private String materno;
	private Long idAccesorio;
	private Long participacionPorcentaje;// Exclusivo de solicitantes accionistas
	private String relacionConTitular;
	private String cargoPublico;
	private Double capitalEnRiesgo;
	private String estatus;
	
	
	/**
     * Regresa una cadena con el nombre completo del analista en formato:
     * Paterno Materno Nombre(s)
     * @return String
     */
    public String getNombreCompletoP(){
    	StringBuilder nombreBuilder = new StringBuilder();
    	if (StringUtils.isEmpty(paterno) && StringUtils.isEmpty(materno)){
    		nombreBuilder.append(nombre);	
    	}else{
    		nombreBuilder.append(StringUtils.isEmpty(paterno)?"":paterno);
        	nombreBuilder.append(StringUtils.isEmpty(materno)?"":" " + materno);
        	nombreBuilder.append(" " + nombre);
    	}
    	
    	return nombreBuilder.toString();
    }
    
    /**
     * Regresa una cadena con el nombre completo del analista en formato:
     * Nombre(s)Paterno Materno 
     * @return String
     */
    public String getNombreCompletoN(){
    	StringBuilder nombreBuilder = new StringBuilder();
    	if (StringUtils.isEmpty(paterno) && StringUtils.isEmpty(materno)){
    		nombreBuilder.append(nombre);	
    	}else{
    		nombreBuilder.append(StringUtils.isEmpty(nombre)?"":nombre);
        	nombreBuilder.append(StringUtils.isEmpty(paterno)?"":" " + paterno);
        	nombreBuilder.append(" " + materno);
    	}
    	
    	return nombreBuilder.toString();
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
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getRelacionConTitular() {
		return relacionConTitular;
	}
	public void setRelacionConTitular(String relacionConTitular) {
		this.relacionConTitular = relacionConTitular;
	}
	public String getCargoPublico() {
		return cargoPublico;
	}
	public void setCargoPublico(String cargoPublico) {
		this.cargoPublico = cargoPublico;
	}
	public SqlSolicitantesId getId() {
		if (id == null){
			id = new SqlSolicitantesId();
		}
		return id;
	}
	public void setId(SqlSolicitantesId id) {
		this.id = id;
	}
	public long getIdAccesorio() {
		return idAccesorio;
	}
	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	}
	public Long getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getParticipacionPorcentaje() {
		return participacionPorcentaje;
	}

	public void setParticipacionPorcentaje(Long participacionPorcentaje) {
		this.participacionPorcentaje = participacionPorcentaje;
	}

	public Double getCapitalEnRiesgo() {
		return capitalEnRiesgo;
	}

	public void setCapitalEnRiesgo(Double capitalEnRiesgo) {
		this.capitalEnRiesgo = capitalEnRiesgo;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	
}
