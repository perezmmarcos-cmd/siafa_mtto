package finanmadrid.comun.dominio.buroCredito.scoring;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class DatosScoringVO implements Serializable {

	private static final long serialVersionUID = -7952144598728416296L;

	public DatosScoringVO() {
		super();
		this.solicitantes = new ArrayList<DatosSolicitanteVO>();
	}
	
	private List<DatosSolicitanteVO> solicitantes;
	private ProspectoOperaciones prospectoOperaciones;
	private Double mensualidad; 

	public List<DatosSolicitanteVO> getSolicitantes() {
		return solicitantes;
	}

	public void setSolicitantes(List<DatosSolicitanteVO> solicitantes) {
		this.solicitantes = solicitantes;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	
	
	
}
