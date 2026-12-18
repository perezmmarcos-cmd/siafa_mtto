package finanmadrid.forms.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.catalogos.CatalogosSiafaForm;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

/**
 * 
 * @author AMARROQUIN
 * @since 20170912
 * 
 */
@SuppressWarnings("serial")
public class TarifasForm extends CatalogosSiafaForm {

	private Long cveTarifa;
	private Long idCondicion;
	private String nombre;
	private String txtFechaIni;
	private String txtFechaFin;
	private String txtFechaIniTmp; 
	private String txtFechaFinTmp; 
	private Long idTipoPersonaTarifa;
	private Long idVariante;
	private Long idTipoAutoTarifa;
	private Long idClienteEmpleado;
	private Long idEstatusTarifa;
	private Long antiguedad;

	private List<VwTarifas> lstTarifas = new ArrayList<VwTarifas>();
//	private List<ClaveDescripcion> lstTasas = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoPersona = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoPlan = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoAuto = new ArrayList<ClaveDescripcion>();
	
	private List<ClaveDescripcion> lstPlazoCarencia = new ArrayList<ClaveDescripcion>();
	private Long comboPlazoCarencia;
	
	public void reset(){
		super.reset();
		cveTarifa = null;
		idCondicion = null;
		nombre = null;
		txtFechaIni = null;
		txtFechaFin = null;
		txtFechaIniTmp = null; 
		txtFechaFinTmp = null; 
		idTipoPersonaTarifa = null;
		idVariante = null;
		idTipoAutoTarifa = null;
		idClienteEmpleado = null;
		idEstatusTarifa = null;
		antiguedad = null;
	}
	
	
	
	
	public Long getComboPlazoCarencia() {
		return comboPlazoCarencia;
	}




	public void setComboPlazoCarencia(Long comboPlazoCarencia) {
		this.comboPlazoCarencia = comboPlazoCarencia;
	}




	public List<ClaveDescripcion> getLstPlazoCarencia() {
		if(lstPlazoCarencia==null){
			lstPlazoCarencia = new ArrayList<ClaveDescripcion>();	
		}
		return lstPlazoCarencia;
	}




	public void setLstPlazoCarencia(List<ClaveDescripcion> lstPlazoCarencia) {
		this.lstPlazoCarencia = lstPlazoCarencia;
	}




	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	public Long getIdCondicion() {
		return idCondicion;
	}

	public void setIdCondicion(Long idCondicion) {
		this.idCondicion = idCondicion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTxtFechaIni() {
		return txtFechaIni;
	}

	public void setTxtFechaIni(String txtFechaIni) {
		this.txtFechaIni = txtFechaIni;
	}

	public String getTxtFechaFin() {
		return txtFechaFin;
	}

	public void setTxtFechaFin(String txtFechaFin) {
		this.txtFechaFin = txtFechaFin;
	}

	public String getTxtFechaIniTmp() {
		return txtFechaIniTmp;
	}

	public void setTxtFechaIniTmp(String txtFechaIniTmp) {
		this.txtFechaIniTmp = txtFechaIniTmp;
	}

	public String getTxtFechaFinTmp() {
		return txtFechaFinTmp;
	}

	public void setTxtFechaFinTmp(String txtFechaFinTmp) {
		this.txtFechaFinTmp = txtFechaFinTmp;
	}

	public Long getIdTipoPersonaTarifa() {
		return idTipoPersonaTarifa;
	}

	public void setIdTipoPersonaTarifa(Long idTipoPersonaTarifa) {
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
	}

	public Long getIdVariante() {
		return idVariante;
	}

	public void setIdVariante(Long idVariante) {
		this.idVariante = idVariante;
	}

	public Long getIdTipoAutoTarifa() {
		return idTipoAutoTarifa;
	}

	public void setIdTipoAutoTarifa(Long idTipoAutoTarifa) {
		this.idTipoAutoTarifa = idTipoAutoTarifa;
	}

	public Long getIdClienteEmpleado() {
		return idClienteEmpleado;
	}

	public void setIdClienteEmpleado(Long idClienteEmpleado) {
		this.idClienteEmpleado = idClienteEmpleado;
	}

	public Long getIdEstatusTarifa() {
		return idEstatusTarifa;
	}

	public void setIdEstatusTarifa(Long idEstatusTarifa) {
		this.idEstatusTarifa = idEstatusTarifa;
	}

	public List<VwTarifas> getLstTarifas() {
		return lstTarifas;
	}

	public void setLstTarifas(List<VwTarifas> lstTarifas) {
		this.lstTarifas = lstTarifas;
	}

	public List<ClaveDescripcion> getLstTipoPersona() {
		return lstTipoPersona;
	}

	public void setLstTipoPersona(List<ClaveDescripcion> lstTipoPersona) {
		this.lstTipoPersona = lstTipoPersona;
	}

	public List<ClaveDescripcion> getLstTipoPlan() {
		return lstTipoPlan;
	}

	public void setLstTipoPlan(List<ClaveDescripcion> lstTipoPlan) {
		this.lstTipoPlan = lstTipoPlan;
	}

	public List<ClaveDescripcion> getLstTipoAuto() {
		return lstTipoAuto;
	}

	public void setLstTipoAuto(List<ClaveDescripcion> lstTipoAuto) {
		this.lstTipoAuto = lstTipoAuto;
	}

	public Long getAntiguedad() {
		return antiguedad;
	}

	public void setAntiguedad(Long antiguedad) {
		this.antiguedad = antiguedad;
	}

}
