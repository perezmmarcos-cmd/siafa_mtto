package finanmadrid.forms.apertura.pmorales.accionistas;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.forms.apertura.AperturaBaseForm;

/**
 *
 * @author amarroquin
 * @version 0.0.1
 */
/**
 * @author ermucino
 *
 */
public class DatosGeneralesAccionistaForm extends AperturaBaseForm 
{
	private static final long serialVersionUID = 1L;
	
	//VARIABLES DE CONTEXTO
	private String idPersonaAccionista;
	private String hdDatosNvl;	
	
	//ACCIONISTA
    private String txtCliRfc;
    private String txtPaterno;
    private String txtMaterno;
    private String txtNombre;
    private String txtFechaNacimiento;
    
  //PROSPECTO ACCIONISTA
    private String txtParticipacionPesos;
    private String txtParticipacionPropor;
    private String txtCargoPublico;
    private String cboCargoPublico= "N";
    

	private Long idUsr;
	
	public Long getIdUsr() {
		return idUsr;
	}
	public void setIdUsr(Long idUsr) {
		this.idUsr = idUsr;
	}

    public void reset(){
    	idPersonaAccionista = "";
    	txtCliRfc = "";
	    txtPaterno = "";;
	    txtMaterno = "";;
	    txtNombre = "";;
	    txtFechaNacimiento = "";;
	    
	  //PROSPECTO ACCIONISTA
	    txtParticipacionPesos = "";;
	    txtParticipacionPropor = "";;
	    txtCargoPublico = "";;
	    cboCargoPublico= "N";
    }
    /**
     * 
     * @param mapping 
     * @param request 
     * @return 
     */
    public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
        ActionErrors errors = new ActionErrors();
        return errors;
    }
/*
	public CatUsuarios getUser() {
		return user;
	}

	public void setUser(CatUsuarios user) {
		this.user = user;
	}
*/

	public String getIdPersonaAccionista() {
		return idPersonaAccionista;
	}

	public void setIdPersonaAccionista(String idPersonaAccionista) {
		this.idPersonaAccionista = idPersonaAccionista;
	}

	public String getHdDatosNvl() {
		return hdDatosNvl;
	}

	public void setHdDatosNvl(String hdDatosNvl) {
		this.hdDatosNvl = hdDatosNvl;
	}

	public String getTxtCliRfc() {
		return txtCliRfc;
	}

	public void setTxtCliRfc(String txtCliRfc) {
		this.txtCliRfc = txtCliRfc;
	}

	public String getTxtCargoPublico() {
		return txtCargoPublico;
	}

	public void setTxtCargoPublico(String txtCargoPublico) {
		this.txtCargoPublico = txtCargoPublico;
	}

	public String getCboCargoPublico() {
		return cboCargoPublico;
	}

	public void setCboCargoPublico(String cboCargoPublico) {
		this.cboCargoPublico = cboCargoPublico;
	}
/*
	public String getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
*/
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

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtFechaNacimiento() {
		return txtFechaNacimiento;
	}

	public void setTxtFechaNacimiento(String txtFechaNacimiento) {
		this.txtFechaNacimiento = txtFechaNacimiento;
	}

	public String getTxtParticipacionPesos() {
		return txtParticipacionPesos;
	}

	public void setTxtParticipacionPesos(String txtParticipacionPesos) {
		this.txtParticipacionPesos = txtParticipacionPesos;
	}

	public String getTxtParticipacionPropor() {
		return txtParticipacionPropor;
	}

	public void setTxtParticipacionPropor(String txtParticipacionPropor) {
		this.txtParticipacionPropor = txtParticipacionPropor;
	}
	
}
