package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class CatalogoScoringAdminForm extends BaseForm {

	private Long idProsOper;
	private String nombreCompleto;
	private String tipoScooring;
	private List<ClaveDescripcion> tipoScoringList; 
	private Long comboCatTipoScoring;
	private String mensajeSalida;

	public CatalogoScoringAdminForm() {

	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getTipoScooring() {
		return tipoScooring;
	}

	public void setTipoScooring(String tipoScooring) {
		this.tipoScooring = tipoScooring;
	}

	public List<ClaveDescripcion> getTipoScoringList() {
		return tipoScoringList;
	}

	public void setTipoScoringList(List<ClaveDescripcion> tipoScoringList) {
		this.tipoScoringList = tipoScoringList;
	}

	public Long getComboCatTipoScoring() {
		return comboCatTipoScoring;
	}

	public void setComboCatTipoScoring(Long comboCatTipoScoring) {
		this.comboCatTipoScoring = comboCatTipoScoring;
	}

	public String getMensajeSalida() {
		return mensajeSalida;
	}

	public void setMensajeSalida(String mensajeSalida) {
		this.mensajeSalida = mensajeSalida;
	}
	
}
