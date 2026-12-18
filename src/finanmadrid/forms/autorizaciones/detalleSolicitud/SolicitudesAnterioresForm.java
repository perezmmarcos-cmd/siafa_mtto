package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.pojo.SqlSolicitantes;


/**
 * 
 * @author flagunas
 *
 */
public class SolicitudesAnterioresForm extends DetalleSolicitudForm {

	private static final long serialVersionUID = 1L;
	
	private List<SolicitudesAnteriores> solicitudesAnterioresList;
	private String fnacim;
	private SqlSolicitantes solicitante;
	
	public List<SolicitudesAnteriores> getSolicitudesAnterioresList() {
		if (solicitudesAnterioresList == null){
			solicitudesAnterioresList = new ArrayList<SolicitudesAnteriores>();
		}
		return solicitudesAnterioresList;
	}

	public void setSolicitudesAnterioresList(List<SolicitudesAnteriores> solicitudesAnterioresList) {
		this.solicitudesAnterioresList = solicitudesAnterioresList;
	}

	public String getFnacim() {
		return fnacim;
	}

	public void setFnacim(String fnacim) {
		this.fnacim = fnacim;
	}

	public SqlSolicitantes getSolicitante() {
		if (solicitante == null){
			solicitante = new SqlSolicitantes();
		}
		return solicitante;
	}
	
	public void setSolicitante(SqlSolicitantes solicitante) {
		this.solicitante = solicitante;
	}
}
