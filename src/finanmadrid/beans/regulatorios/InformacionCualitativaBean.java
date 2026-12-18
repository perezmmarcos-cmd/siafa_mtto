package finanmadrid.beans.regulatorios;

import java.io.Serializable;
import java.util.Date;

public class InformacionCualitativaBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3999712974665193552L;
	
	private Long	idPersona;
	private Long 	tipoPersona;
	private Long	idPeriodo;
	private Long	agenciasCalif;
	private Integer	estabEconomica;
	private Long	caractCompeten;
	private Long	concentrClientes;
	private Long	concentrProveedor;
	private Long	independConsejoAdmn;
	private Long	estructuraOrga;
	private Long	compAccionaria;
	private Date 	fechaCreacion;	
	private Long 	idUsuario;
	private Long	financierosAuditados;

	
	public InformacionCualitativaBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public InformacionCualitativaBean(Long idPersona, Long tipoPersona,
			Long idPeriodo, Long agenciasCalif, Integer estabEconomica,
			Long caractCompeten, Long concentrClientes, Long concentrProveedor,
			Long independConsejoAdmn, Long estructuraOrga, Long compAccionaria,
			Date fechaCreacion, Long idUsuario, Long financierosAuditados) {
		super();
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.idPeriodo = idPeriodo;
		this.agenciasCalif = agenciasCalif;
		this.estabEconomica = estabEconomica;
		this.caractCompeten = caractCompeten;
		this.concentrClientes = concentrClientes;
		this.concentrProveedor = concentrProveedor;
		this.independConsejoAdmn = independConsejoAdmn;
		this.estructuraOrga = estructuraOrga;
		this.compAccionaria = compAccionaria;
		this.fechaCreacion = fechaCreacion;
		this.idUsuario = idUsuario;
		this.financierosAuditados = financierosAuditados;
	}



	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getAgenciasCalif() {
		return agenciasCalif;
	}

	public void setAgenciasCalif(Long agenciasCalif) {
		this.agenciasCalif = agenciasCalif;
	}

	public Integer getEstabEconomica() {
		return estabEconomica;
	}

	public void setEstabEconomica(Integer estabEconomica) {
		this.estabEconomica = estabEconomica;
	}

	public Long getCaractCompeten() {
		return caractCompeten;
	}

	public void setCaractCompeten(Long caractCompeten) {
		this.caractCompeten = caractCompeten;
	}

	public Long getConcentrClientes() {
		return concentrClientes;
	}

	public void setConcentrClientes(Long concentrClientes) {
		this.concentrClientes = concentrClientes;
	}

	public Long getConcentrProveedor() {
		return concentrProveedor;
	}

	public void setConcentrProveedor(Long concentrProveedor) {
		this.concentrProveedor = concentrProveedor;
	}

	public Long getIndependConsejoAdmn() {
		return independConsejoAdmn;
	}

	public void setIndependConsejoAdmn(Long independConsejoAdmn) {
		this.independConsejoAdmn = independConsejoAdmn;
	}

	public Long getEstructuraOrga() {
		return estructuraOrga;
	}

	public void setEstructuraOrga(Long estructuraOrga) {
		this.estructuraOrga = estructuraOrga;
	}

	public Long getCompAccionaria() {
		return compAccionaria;
	}

	public void setCompAccionaria(Long compAccionaria) {
		this.compAccionaria = compAccionaria;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Long getFinancierosAuditados() {
		return financierosAuditados;
	}

	public void setFinancierosAuditados(Long financierosAuditados) {
		this.financierosAuditados = financierosAuditados;
	}





}

