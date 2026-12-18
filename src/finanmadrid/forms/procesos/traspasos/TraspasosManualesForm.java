package finanmadrid.forms.procesos.traspasos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.SqlCuentasContabilidad;

/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class TraspasosManualesForm extends BaseForm {

	private Long idOper;
	private String numeroContrato;
	private Long claveEstatus;
	private CatStatusOperacion statusOperacion;
	private SqlCuentasContabilidad cuentasContabilidad;
	private List<CatStatusOperacion> statusOperacionList;
	private List<SqlCuentasContabilidad> cuentasContabilidadList;
	
	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public CatStatusOperacion getStatusOperacion() {
		if (statusOperacion == null){
			statusOperacion = new CatStatusOperacion();
			statusOperacion.setCveStatus(0l);
		}
		return statusOperacion;
	}

	public void setStatusOperacion(CatStatusOperacion statusOperacion) {
		this.statusOperacion = statusOperacion;
	}

	public List<CatStatusOperacion> getStatusOperacionList() {
		return statusOperacionList;
	}

	public void setStatusOperacionList(List<CatStatusOperacion> statusOperacionList) {
		this.statusOperacionList = statusOperacionList;
	}

	public SqlCuentasContabilidad getCuentasContabilidad() {
		if (cuentasContabilidad == null){
			cuentasContabilidad = new SqlCuentasContabilidad();
		}
		return cuentasContabilidad;
	}

	public void setCuentasContabilidad(SqlCuentasContabilidad cuentasContabilidad) {
		this.cuentasContabilidad = cuentasContabilidad;
	}

	public List<SqlCuentasContabilidad> getCuentasContabilidadList() {
		if (cuentasContabilidadList == null){
			cuentasContabilidadList = new ArrayList<SqlCuentasContabilidad>();
		}
		return cuentasContabilidadList;
	}

	public void setCuentasContabilidadList(List<SqlCuentasContabilidad> cuentasContabilidadList) {
		this.cuentasContabilidadList = cuentasContabilidadList;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Long getClaveEstatus() {
		return claveEstatus;
	}

	public void setClaveEstatus(Long claveEstatus) {
		this.claveEstatus = claveEstatus;
	}

}
