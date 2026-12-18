package finanmadrid.forms.apertura.consultas;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;

@SuppressWarnings("unchecked")
public class MenuAccionistasForm extends AperturaBaseForm 
{
	private static final long serialVersionUID = 1L;
	
	private String idPersonaAccionista;
    private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private String txtRFC;
	private String idUser;
	
	private Morales titular = null; 
	private Fisicas accionista = null;
	private List accionistasList = new ArrayList();
	
	private Long idPersonaPuente;
	
	public Long getIdPersonaPuente() {
		return idPersonaPuente;
	}

	public void setIdPersonaPuente(Long idPersonaPuente) {
		this.idPersonaPuente = idPersonaPuente;
	}

	/**
	 * Asigna valor default a todos los atributos de la forma
	 */
	public void resetAll(){
		super.resetValues();		
		resetValues();
	}
	
	/**
	 * Asigna valor default a los atributos de la forma que tienen un binding con el jsp
	 */
	public void resetValues(){
		idPersonaAccionista = "";
	    txtNombre = "";
		txtPaterno = "";
		txtMaterno = "";
		txtRFC = "";
		accionistasList = new ArrayList();
	}

	public ActionErrors validate(ActionMapping mapping,
			HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);

		return errores;
	}

	public String getIdPersonaAccionista() {
		return idPersonaAccionista;
	}

	public void setIdPersonaAccionista(String idPersonaAccionista) {
		this.idPersonaAccionista = idPersonaAccionista;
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

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}

	public String getTxtRFC() {
		return txtRFC;
	}

	public void setTxtRFC(String txtRFC) {
		this.txtRFC = txtRFC;
	}

	public List getAccionistasList() {
		return accionistasList;
	}

	public void setAccionistasList(List accionistasList) {
		this.accionistasList = accionistasList;
	}

	public Morales getTitular() {
		return titular;
	}

	public void setTitular(Morales titular) {
		this.titular = titular;
	}

	public Fisicas getAccionista() {
		return accionista;
	}

	public void setAccionista(Fisicas accionista) {
		this.accionista = accionista;
	}

	public String getIdUser() {
		return idUser;
	}

	public void setIdUser(String idUser) {
		this.idUser = idUser;
	}
	
	private Long idUsr;
	
	public Long getIdUsr() {
		return idUsr;
	}
	public void setIdUsr(Long idUsr) {
		this.idUsr = idUsr;
	}
		
}
