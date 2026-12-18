package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

public class ActividadEmpresarialForm extends BaseForm {

	private Long idProsOper;
	private String nombreCliente;
	private String mensaje;

	private String cboRamoBanxico;
	private String cboDescBanxico;
	private String isActividadEmpresarial;
	private List<NombreValor> listRamoBanxico;
	private List<NombreValor> listDescBanxico;
	private String  nombreAval;
	
	private String  informacionActividadTitular;
	private String  informacionActividadAval;
	
	
	
	public ActividadEmpresarialForm() {
		super();
	}
	
	
	public String getInformacionActividadTitular() {
		return informacionActividadTitular;
	}

	public void setInformacionActividadTitular(String informacionActividadTitular) {
		this.informacionActividadTitular = informacionActividadTitular;
	}

	public String getInformacionActividadAval() {
		return informacionActividadAval;
	}

	public void setInformacionActividadAval(String informacionActividadAval) {
		this.informacionActividadAval = informacionActividadAval;
	}

	public String getNombreAval() {
		return nombreAval;
	}

	public void setNombreAval(String nombreAval) {
		this.nombreAval = nombreAval;
	}

	public String getCboDescBanxico() {
		return cboDescBanxico;
	}

	public void setCboDescBanxico(String cboDescBanxico) {
		this.cboDescBanxico = cboDescBanxico;
	}



	
	public List<NombreValor> getListRamoBanxico() {
		return listRamoBanxico;
	}
	public void setListRamoBanxico(List<NombreValor> listRamoBanxico) {
		this.listRamoBanxico = listRamoBanxico;
	}
	public List<NombreValor> getListDescBanxico() {
		return listDescBanxico;
	}
	public void setListDescBanxico(List<NombreValor> listDescBanxico) {
		this.listDescBanxico = listDescBanxico;
	}
	public String getCboRamoBanxico() {
		return cboRamoBanxico;
	}

	public void setCboRamoBanxico(String cboRamoBanxico) {
		this.cboRamoBanxico = cboRamoBanxico;
	}

	
	public String getIsActividadEmpresarial() {
		return isActividadEmpresarial;
	}

	public void setIsActividadEmpresarial(String isActividadEmpresarial) {
		this.isActividadEmpresarial = isActividadEmpresarial;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	
	
}
