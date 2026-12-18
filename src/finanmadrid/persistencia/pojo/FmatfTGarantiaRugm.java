package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTGarantiaRugm entity. @author MyEclipse Persistence Tools
 */
public class FmatfTGarantiaRugm {

	// Fields

	/**
	 * 
	 */
	private FmatfTGarantiaRugmId id;
	private Long idOper;
	private Integer vigencia;
	private Date fechaAsiento;
	private Long cadenaUnicaDatos;
	private String otorganteFolioe;
	private Integer periodo;
	private String curp;

//    private Integer idGarantia;
    private String folioElectronico;
    private String claveRastreo;
//    private Integer statusGarantia;
	// Constructors

	/** default constructor */
	public FmatfTGarantiaRugm() {
	}
	
	/** full constructor */
	public FmatfTGarantiaRugm(Long idOper, Integer vigencia, Date fechaAsiento, Long cadenaUnicaDatos, String otorganteFolioe,
			Integer periodo,FmatfTGarantiaRugmId id/*, Integer status*/) {
		this.idOper = idOper;
		this.vigencia = vigencia;
		this.fechaAsiento = fechaAsiento;
		this.cadenaUnicaDatos = cadenaUnicaDatos;
		this.otorganteFolioe = otorganteFolioe;
		this.periodo = periodo;
		this.id = id;
//		this.statusGarantia = status;
	}

	
//	public Integer getIdGarantia() {
//		return idGarantia;
//	}
//
//	public void setIdGarantia(Integer idGarantia) {
//		this.idGarantia = idGarantia;
//	}

	public FmatfTGarantiaRugmId getId() {
		return id;
	}

	public void setId(FmatfTGarantiaRugmId id) {
		this.id = id;
	}

	public String getFolioElectronico() {
		return folioElectronico;
	}

	public void setFolioElectronico(String folioElectronico) {
		this.folioElectronico = folioElectronico;
	}

	public String getClaveRastreo() {
		return claveRastreo;
	}

	public void setClaveRastreo(String claveRastreo) {
		this.claveRastreo = claveRastreo;
	}

	// Property accessors
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Integer getVigencia() {
		return this.vigencia;
	}

	public void setVigencia(Integer vigencia) {
		this.vigencia = vigencia;
	}

	public Date getFechaAsiento() {
		/*
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date fecha = null;
		try {
			fecha = sdf.parse(this.fechaAsiento);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		return this.fechaAsiento;
	}

	public void setFechaAsiento(Date fechaAsiento) {
		this.fechaAsiento = fechaAsiento;
	}

	public Long getCadenaUnicaDatos() {
		return this.cadenaUnicaDatos;
	}

	public void setCadenaUnicaDatos(Long cadenaUnicaDatos) {
		this.cadenaUnicaDatos = cadenaUnicaDatos;
	}

	public String getOtorganteFolioe() {
		return this.otorganteFolioe;
	}

	public void setOtorganteFolioe(String otorganteFolioe) {
		this.otorganteFolioe = otorganteFolioe;
	}

	public Integer getPeriodo() {
		return this.periodo;
	}

	public void setPeriodo(Integer periodo) {
		this.periodo = periodo;
	}
    public String getCurp() {
        return this.curp;
    }
    
    public void setCurp(String curp) {
        this.curp = curp;
    }

//	public Integer getStatusGarantia() {
//		return statusGarantia;
//	}
//
//	public void setStatusGarantia(Integer statusGarantia) {
//		this.statusGarantia = statusGarantia;
//	}


	@Override
	public String toString() {
		return "FmatfTGarantiaRugm [idOper=" + idOper + ", vigencia="
				+ vigencia + ", fechaAsiento=" + fechaAsiento
				+ ", cadenaUnicaDatos=" + cadenaUnicaDatos
				+ ", otorganteFolioe=" + otorganteFolioe + ", periodo="
				+ periodo + ", curp=" + curp //+ ", idGarantia=" + idGarantia
				+ ", folioElectronico=" + folioElectronico + ", claveRastreo="
				+ claveRastreo +/* ", statusGarantia=" + statusGarantia + */"]";
	}

}
