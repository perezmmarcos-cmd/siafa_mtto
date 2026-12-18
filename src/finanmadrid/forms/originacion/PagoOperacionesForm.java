package finanmadrid.forms.originacion;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.procesos.ProcesosSiafaForm;
import finanmadrid.persistencia.pojo.SqlFormatoPago;
import finanmadrid.persistencia.pojo.wfSeguimiento.SQLBitacoraSeguimiento;

@SuppressWarnings("serial")
public class PagoOperacionesForm extends ProcesosSiafaForm {

	private Long idProsOper;
	private String contrato;
	private String cliente;

	private Long idOficina;
	private List<ClaveDescripcion> oficinasList = new ArrayList<ClaveDescripcion>();

	private List<SqlFormatoPago> operacionesPendientesList = new ArrayList<SqlFormatoPago>();
	private List<SQLBitacoraSeguimiento> lstSeguimiento = new ArrayList<SQLBitacoraSeguimiento>();
	
	private Long[] solicitudesArray;
	private String radBanco;

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public Long getIdOficina() {
		return idOficina;
	}

	public void setIdOficina(Long idOficina) {
		this.idOficina = idOficina;
	}

	public List<ClaveDescripcion> getOficinasList() {
		return oficinasList;
	}

	public void setOficinasList(List<ClaveDescripcion> oficinasList) {
		this.oficinasList = oficinasList;
	}

	public List<SqlFormatoPago> getOperacionesPendientesList() {
		return operacionesPendientesList;
	}

	public void setOperacionesPendientesList(
			List<SqlFormatoPago> operacionesPendientesList) {
		this.operacionesPendientesList = operacionesPendientesList;
	}

	public List<SQLBitacoraSeguimiento> getLstSeguimiento() {
		return lstSeguimiento;
	}

	public void setLstSeguimiento(List<SQLBitacoraSeguimiento> lstSeguimiento) {
		this.lstSeguimiento = lstSeguimiento;
	}

	public Long[] getSolicitudesArray() {
		return solicitudesArray;
	}

	public void setSolicitudesArray(Long[] solicitudesArray) {
		this.solicitudesArray = solicitudesArray;
	}

	public String getRadBanco() {
		return radBanco;
	}

	public void setRadBanco(String radBanco) {
		this.radBanco = radBanco;
	}

}