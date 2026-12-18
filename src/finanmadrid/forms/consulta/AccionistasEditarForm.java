package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.Morales;

@SuppressWarnings("serial")
public class AccionistasEditarForm extends BaseForm   {
	
	private Long idProsOper;
	private Long idPersona;
	private String mensaje; 
	private List<Fisicas> listaAccionistasFisicas;
	private List<Morales> listaAccionistasMorales;
	private String rfc;
	private List<FmatfTProspectosAccionistas> accionistasList = new ArrayList<FmatfTProspectosAccionistas>();

	public List<FmatfTProspectosAccionistas> getAccionistasList() {
		if(accionistasList ==null) {
			accionistasList = new ArrayList<FmatfTProspectosAccionistas>();
		}
		return accionistasList;
	}

	public void setAccionistasList(List<FmatfTProspectosAccionistas> accionistasList) {
		this.accionistasList = accionistasList;
	}

		public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public List<Fisicas> getListaAccionistasFisicas() {
		if(listaAccionistasFisicas == null) {
			listaAccionistasFisicas = new ArrayList<Fisicas>();
		}
		return listaAccionistasFisicas;
	}

	public void setListaAccionistasFisicas(List<Fisicas> listaAccionistasFisicas) {
		this.listaAccionistasFisicas = listaAccionistasFisicas;
	}

	public List<Morales> getListaAccionistasMorales() {
		if(listaAccionistasMorales == null) {
			listaAccionistasMorales = new ArrayList<Morales>();
		}
		return listaAccionistasMorales;
	}

	public void setListaAccionistasMorales(List<Morales> listaAccionistasMorales) {
		this.listaAccionistasMorales = listaAccionistasMorales;
	}
	
	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
}
