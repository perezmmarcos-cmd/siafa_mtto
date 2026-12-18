package finanmadrid.persistencia.pojo;
import java.util.Date;

/**
 * 
 */
public class FmatfTCatCostoCeroDeducible implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -5590569548907408702L;
	private Long idDeducible ;
	private Long idPlazo;
	private Long tipoAuto;
	private Float costoTotalPLazo;
	private Float importeSinIva;
	private Float ivaCeroDeducible;
	private Float comisionNeta;
	private Date fechaIniVig;
	private Date fechaFinVig;

	private Float pctComision;
	
	public FmatfTCatCostoCeroDeducible(){}
	


	public FmatfTCatCostoCeroDeducible(Long idDeducible, Long idPlazo,
			Long tipoAuto, Float costoTotalPLazo, Float importeSinIva,
			Float ivaCeroDeducible, Float comisionNeta, Date fechaIniVig,
			Date fechaFinVig, Float pctComision) {
		super();
		this.idDeducible = idDeducible;
		this.idPlazo = idPlazo;
		this.tipoAuto = tipoAuto;
		this.costoTotalPLazo = costoTotalPLazo;
		this.importeSinIva = importeSinIva;
		this.ivaCeroDeducible = ivaCeroDeducible;
		this.comisionNeta = comisionNeta;
		this.fechaIniVig = fechaIniVig;
		this.fechaFinVig = fechaFinVig;
		this.pctComision = pctComision;
	}



	public Float getCostoTotalPLazo() {
		return costoTotalPLazo;
	}

	public void setCostoTotalPLazo(Float costoTotalPLazo) {
		this.costoTotalPLazo = costoTotalPLazo;
	}



	public Float getPctComision() {
		return pctComision;
	}

	public void setPctComision(Float pctComision) {
		this.pctComision = pctComision;
	}






	public Float getImporteSinIva() {
		return importeSinIva;
	}






	public void setImporteSinIva(Float importeSinIva) {
		this.importeSinIva = importeSinIva;
	}






	public Float getIvaCeroDeducible() {
		return ivaCeroDeducible;
	}






	public void setIvaCeroDeducible(Float ivaCeroDeducible) {
		this.ivaCeroDeducible = ivaCeroDeducible;
	}






	public Float getComisionNeta() {
		return comisionNeta;
	}






	public void setComisionNeta(Float comisionNeta) {
		this.comisionNeta = comisionNeta;
	}


	public Long getIdDeducible() {
		return idDeducible;
	}


	public void setIdDeducible(Long idDeducible) {
		this.idDeducible = idDeducible;
	}


	public Long getIdPlazo() {
		return idPlazo;
	}


	public void setIdPlazo(Long idPlazo) {
		this.idPlazo = idPlazo;
	}


	public Long getTipoAuto() {
		return tipoAuto;
	}


	public void setTipoAuto(Long tipoAuto) {
		this.tipoAuto = tipoAuto;
	}



	public Date getFechaIniVig() {
		return fechaIniVig;
	}



	public void setFechaIniVig(Date fechaIniVig) {
		this.fechaIniVig = fechaIniVig;
	}



	public Date getFechaFinVig() {
		return fechaFinVig;
	}



	public void setFechaFinVig(Date fechaFinVig) {
		this.fechaFinVig = fechaFinVig;
	}


	
}