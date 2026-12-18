package finanmadrid.forms.apertura.consultas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.forms.apertura.AperturaBaseForm;

public class MenuAvalesForm extends AperturaBaseForm 
{
	private static final long serialVersionUID = 1L;
	
	private String idPersonaAval = null;
	private String txtNombre = null;
	private String txtPaterno = null;
	private String txtMaterno = null;
	private String txtRFC = null;
	private String cboTipoPersona = "1";
	private String activo = null;
	private List<TipoPersona> listTipoPersona = null;
	
	
	private Serializable aval;
	
	public Serializable getAval() {
		return aval;
	}

	public void setAval(Serializable aval) {
		this.aval = aval;
	}

	public void resetValues(){
		idPersonaAval = "";
		txtNombre = "";
		txtPaterno = "";
		txtMaterno = "";
		txtRFC = "";
		cboTipoPersona = "";
		activo = "";
	}
	
	public String getCboTipoPersona() {
		return cboTipoPersona;
	}

	public void setCboTipoPersona(String cboTipoPersona) {
		this.cboTipoPersona = cboTipoPersona;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtPaterno() {
		return txtPaterno;
	}

	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}

	public String getTxtRFC() {
		return txtRFC;
	}

	public void setTxtRFC(String txtRFC) {
		this.txtRFC = txtRFC;
	}

	public ActionErrors validate(ActionMapping mapping,
			HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);

		return errores;
	}

	public String getActivo() {
		return activo;
	}


	public void setActivo(String activo) {
		this.activo = activo;
	}

	public String getIdPersonaAval() {
		return idPersonaAval;
	}

	public void setIdPersonaAval(String idPersonaAval) {
		this.idPersonaAval = idPersonaAval;
	}

	public List<TipoPersona> getListTipoPersona() {
		if (listTipoPersona == null){
			listTipoPersona = new ArrayList<TipoPersona>();
		}
		return listTipoPersona;
	}

	public void setListTipoPersona(List<TipoPersona> listTipoPersona) {
		this.listTipoPersona = listTipoPersona;
	}

}
