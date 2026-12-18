package finanmadrid.forms.procesos.estadoCuenta;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.procesos.ProcesosSiafaForm;

public class ConsultaEstadoCuentaForm extends ProcesosSiafaForm implements ValueObject {	

	private static final long serialVersionUID = -4051400664208189560L;
	
	private String contratosFaltantes;
	private String periodoEdoCuenta;
	private Date ultimaActualizacion;
	private Long conteoEstados;
	private Long comboCartera;
	private List<ClaveDescripcion> listaCartera =  new ArrayList<ClaveDescripcion>(); 
	
	
	public Long getComboCartera() {
		return comboCartera;
	}

	public void setComboCartera(Long comboCartera) {
		this.comboCartera = comboCartera;
	}

	public List<ClaveDescripcion> getListaCartera() {
		return listaCartera;
	}

	public void setListaCartera(List<ClaveDescripcion> listaCartera) {
		this.listaCartera = listaCartera;
	}

	public String getPeriodoEdoCuenta() {
		return periodoEdoCuenta;
	}

	public void setPeriodoEdoCuenta(String periodoEdoCuenta) {
		this.periodoEdoCuenta = periodoEdoCuenta;
	}

	public String getContratosFaltantes() {
		return contratosFaltantes;
	}

	public void setContratosFaltantes(String contratosFaltantes) {
		this.contratosFaltantes = contratosFaltantes;
	}

	public Date getUltimaActualizacion() {
		return ultimaActualizacion;
	}

	public void setUltimaActualizacion(Date ultimaActualizacion) {
		this.ultimaActualizacion = ultimaActualizacion;
	}

	public Long getConteoEstados() {
		return conteoEstados;
	}

	public void setConteoEstados(Long conteoEstados) {
		this.conteoEstados = conteoEstados;
	}

}
