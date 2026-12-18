package finanmadrid.persistencia.pojo;

import java.util.Date;


public class FmatfTBitEvaluacionAnalisis implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Long idBitEvaluacion;
	private FmatfTCatCausaAval fmatfTCatCausaAval;
	private FmatfTCatEstudio fmatfTCatEstudio;
	private FmatfTCatVisitaOcular fmatfTCatVisitaOcular;
	private FmatfTCatCausaRechazo fmatfTCatCausaRechazo;
	private FmatfTCatQuienRecomienda fmatfTCatQuienRecomienda;
	private FmatfTCatCausaIncompleto fmatfTCatCausaIncompleto;
	private FmatfTCatAtribuibleComercial fmatfTCatAtribuibleComercial;
	private ProspectoOperaciones prospectoOperaciones;
	private Date fecha;
	
	public FmatfTBitEvaluacionAnalisis() {
	}

	public FmatfTBitEvaluacionAnalisis(Long idBitEvaluacion,
			FmatfTCatCausaAval fmatfTCatCausaAval,
			FmatfTCatEstudio fmatfTCatEstudio,
			FmatfTCatVisitaOcular fmatfTCatVisitaOcular,
			FmatfTCatCausaRechazo fmatfTCatCausaRechazo,
			FmatfTCatQuienRecomienda fmatfTCatQuienRecomienda,
			FmatfTCatCausaIncompleto fmatfTCatCausaIncompleto,
			FmatfTCatAtribuibleComercial fmatfTCatAtribuibleComercial,
			ProspectoOperaciones prospectoOperaciones, Date fecha) {
		super();
		this.idBitEvaluacion = idBitEvaluacion;
		this.fmatfTCatCausaAval = fmatfTCatCausaAval;
		this.fmatfTCatEstudio = fmatfTCatEstudio;
		this.fmatfTCatVisitaOcular = fmatfTCatVisitaOcular;
		this.fmatfTCatCausaRechazo = fmatfTCatCausaRechazo;
		this.fmatfTCatQuienRecomienda = fmatfTCatQuienRecomienda;
		this.fmatfTCatCausaIncompleto = fmatfTCatCausaIncompleto;
		this.fmatfTCatAtribuibleComercial = fmatfTCatAtribuibleComercial;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fecha = fecha;
	}






	public FmatfTCatAtribuibleComercial getFmatfTCatAtribuibleComercial() {
		return fmatfTCatAtribuibleComercial;
	}






	public void setFmatfTCatAtribuibleComercial(
			FmatfTCatAtribuibleComercial fmatfTCatAtribuibleComercial) {
		this.fmatfTCatAtribuibleComercial = fmatfTCatAtribuibleComercial;
	}






	public FmatfTCatCausaIncompleto getFmatfTCatCausaIncompleto() {
		return fmatfTCatCausaIncompleto;
	}




	public void setFmatfTCatCausaIncompleto(
			FmatfTCatCausaIncompleto fmatfTCatCausaIncompleto) {
		this.fmatfTCatCausaIncompleto = fmatfTCatCausaIncompleto;
	}




	public Long getIdBitEvaluacion() {
		return idBitEvaluacion;
	}

	public void setIdBitEvaluacion(Long idBitEvaluacion) {
		this.idBitEvaluacion = idBitEvaluacion;
	}

	
	public FmatfTCatCausaAval getFmatfTCatCausaAval() {
		return fmatfTCatCausaAval;
	}

	public void setFmatfTCatCausaAval(FmatfTCatCausaAval fmatfTCatCausaAval) {
		this.fmatfTCatCausaAval = fmatfTCatCausaAval;
	}

	public FmatfTCatEstudio getFmatfTCatEstudio() {
		return fmatfTCatEstudio;
	}

	public void setFmatfTCatEstudio(FmatfTCatEstudio fmatfTCatEstudio) {
		this.fmatfTCatEstudio = fmatfTCatEstudio;
	}

	public FmatfTCatVisitaOcular getFmatfTCatVisitaOcular() {
		return fmatfTCatVisitaOcular;
	}

	public void setFmatfTCatVisitaOcular(FmatfTCatVisitaOcular fmatfTCatVisitaOcular) {
		this.fmatfTCatVisitaOcular = fmatfTCatVisitaOcular;
	}

	public FmatfTCatCausaRechazo getFmatfTCatCausaRechazo() {
		return fmatfTCatCausaRechazo;
	}

	public void setFmatfTCatCausaRechazo(FmatfTCatCausaRechazo fmatfTCatCausaRechazo) {
		this.fmatfTCatCausaRechazo = fmatfTCatCausaRechazo;
	}

	public FmatfTCatQuienRecomienda getFmatfTCatQuienRecomienda() {
		return fmatfTCatQuienRecomienda;
	}

	public void setFmatfTCatQuienRecomienda(
			FmatfTCatQuienRecomienda fmatfTCatQuienRecomienda) {
		this.fmatfTCatQuienRecomienda = fmatfTCatQuienRecomienda;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
}