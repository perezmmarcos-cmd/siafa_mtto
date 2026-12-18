package finanmadrid.dominio.servicios.wsRest.pojo;

import java.io.Serializable;
import java.util.List;

import finanmadrid.persistencia.pojo.VwConsultaContratos;

public class ContratosRes implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -968587014839966690L;
	
	private List<VwConsultaContratos> lstContratos;
	private Respuesta respuesta;

	public List<VwConsultaContratos> getLstContratos() {
		return lstContratos;
	}
	public void setLstContratos(List<VwConsultaContratos> lstContratos) {
		this.lstContratos = lstContratos;
	}
	public Respuesta getRespuesta() {
		return respuesta;
	}
	public void setRespuesta(Respuesta respuesta) {
		this.respuesta = respuesta;
	}

}
