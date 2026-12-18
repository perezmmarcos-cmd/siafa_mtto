package finanmadrid.forms.originacion;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.procesos.ProcesosSiafaForm;
import finanmadrid.persistencia.pojo.SqlFormatoPago;

@SuppressWarnings("serial")
public class ActivacionesForm extends ProcesosSiafaForm {

	private Long idProsOper;
	private Long idOper;
	private String contrato;
	private String cliente;

	private Long idOficina;
	private List<ClaveDescripcion> oficinasList = new ArrayList<ClaveDescripcion>();
	private List<SqlFormatoPago> operacionesPagadasList = new ArrayList<SqlFormatoPago>();

	private Long[] solicitudesArray;

	{
		setNombrePantallaActiva("Activaciones");
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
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

	public List<SqlFormatoPago> getOperacionesPagadasList() {
		return operacionesPagadasList;
	}

	public void setOperacionesPagadasList(
			List<SqlFormatoPago> operacionesPagadasList) {
		this.operacionesPagadasList = operacionesPagadasList;
	}

	public Long[] getSolicitudesArray() {
		return solicitudesArray;
	}

	public void setSolicitudesArray(Long[] solicitudesArray) {
		this.solicitudesArray = solicitudesArray;
	}

}
