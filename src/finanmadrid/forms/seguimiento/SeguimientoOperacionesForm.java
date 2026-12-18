package finanmadrid.forms.seguimiento;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTBitacoraSeguimOper;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTCatObs;
import finanmadrid.persistencia.pojo.wfSeguimiento.SQLBitacoraSeguimiento;

public class SeguimientoOperacionesForm extends BaseForm 
{
/**
	 * 
	 */
	private static final long serialVersionUID = -6826868148668257309L;
	private String 	op;
	private FormFile archivoSeguimiento;
	private Long  	idProsOper;
	private Long idBitSeg;
	private boolean	mostrarCompleto;
	private String observacion;
	private List<FmatfTCatObs> lstCategoObserva = new ArrayList<FmatfTCatObs>();
	private List<FmatfTBitacoraSeguimOper> lstHistObservaciones  = new ArrayList<FmatfTBitacoraSeguimOper>();
	private Long cboCatObservacion;
	private String mensaje;
	private String radDevuelveOp;
	private String conteoOperaciones;
	private String mostrarRepetitivos;
	
	public String getConteoOperaciones() {
		return conteoOperaciones;
	}

	public void setConteoOperaciones(String conteoOperaciones) {
		this.conteoOperaciones = conteoOperaciones;
	}

	/*nueva seccion*/
	private List <SQLBitacoraSeguimiento> lstSeguimiento = new ArrayList<SQLBitacoraSeguimiento>();
	/*nueva seccion*/

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public List<SQLBitacoraSeguimiento> getLstSeguimiento() {
		return lstSeguimiento;
	}

	public void setLstSeguimiento(List<SQLBitacoraSeguimiento> lstSeguimiento) {
		this.lstSeguimiento = lstSeguimiento;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public List<FmatfTCatObs> getLstCategoObserva() {
		return lstCategoObserva;
	}

	public void setLstCategoObserva(List<FmatfTCatObs> lstCategoObserva) {
		this.lstCategoObserva = lstCategoObserva;
	}

	public Long getCboCatObservacion() {
		return cboCatObservacion;
	}

	public void setCboCatObservacion(Long cboCatObservacion) {
		this.cboCatObservacion = cboCatObservacion;
	}

	public Long getIdBitSeg() {
		return idBitSeg;
	}

	public void setIdBitSeg(Long idBitSeg) {
		this.idBitSeg = idBitSeg;
	}

	public boolean isMostrarCompleto() {
		return mostrarCompleto;
	}

	public void setMostrarCompleto(boolean mostrarCompleto) {
		this.mostrarCompleto = mostrarCompleto;
	}

	public List<FmatfTBitacoraSeguimOper> getLstHistObservaciones() {
		return lstHistObservaciones;
	}

	public void setLstHistObservaciones(
			List<FmatfTBitacoraSeguimOper> lstHistObservaciones) {
		this.lstHistObservaciones = lstHistObservaciones;
	}

	public String getRadDevuelveOp() {
		return radDevuelveOp;
	}

	public void setRadDevuelveOp(String radDevuelveOp) {
		this.radDevuelveOp = radDevuelveOp;
	}

	public FormFile getArchivoSeguimiento() {
		return archivoSeguimiento;
	}

	public void setArchivoSeguimiento(FormFile archivoSeguimiento) {
		this.archivoSeguimiento = archivoSeguimiento;
	}

	public String getMostrarRepetitivos() {
		return mostrarRepetitivos;
	}

	public void setMostrarRepetitivos(String mostrarRepetitivos) {
		this.mostrarRepetitivos = mostrarRepetitivos;
	}
	
}
