package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.ScoringReglas;

/**
 * 
 * @author amarroqu
 *
 */
public class ScoringRelgasElicitadasForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 1L;
	
	private Long idScoringPerfil;
	private List<ScoringReglas> scoringReglases = new ArrayList<ScoringReglas>(0);

	public Long getIdScoringPerfil() {
		return idScoringPerfil;
	}
	public void setIdScoringPerfil(Long idScoringPerfil) {
		this.idScoringPerfil = idScoringPerfil;
	}
	public List<ScoringReglas> getScoringReglases() {
		if (scoringReglases == null){
			scoringReglases = new ArrayList<ScoringReglas>();
		}
		return scoringReglases;
	}
	public void setScoringReglases(List<ScoringReglas> scoringReglases) {
		this.scoringReglases = scoringReglases;
	}
	
}
