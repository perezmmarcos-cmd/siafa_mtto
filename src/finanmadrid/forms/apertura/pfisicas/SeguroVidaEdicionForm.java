package finanmadrid.forms.apertura.pfisicas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.forms.BaseForm;

@SuppressWarnings("unchecked")
public class SeguroVidaEdicionForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	private String txtNombre = null;
	private String txtPaterno = null;
	private String txtMaterno = null;
	private String txtFechaNacimiento = null;
	private String txtRFC = null;
	private String cboSexo = null;
	private String cboParentesco = null;
	private String cboTipoTel = null;
	private String txtLada = null;
	private String txtTelefono = null;
	private String txtExtension = null;
	private String txtEmail = null;
	private String op = null;
	private String idBeneficiario = null;
	private String msg = "";
	
	private List listaTelefonos = null;
	private List listaParentescos = null;

	private Long idUsr;
	private Long idProsOper;
	private String 	 mensajeValidador;
	private String 	 visualizarBotones;
	
	public String getVisualizarBotones() {
		return visualizarBotones;
	}
	public void setVisualizarBotones(String visualizarBotones) {
		this.visualizarBotones = visualizarBotones;
	}
	public String getMensajeValidador() {
		return mensajeValidador;
	}
	public void setMensajeValidador(String mensajeValidador) {
		this.mensajeValidador = mensajeValidador;
	}


	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdUsr() {
		return idUsr;
	}
	public void setIdUsr(Long idUsr) {
		this.idUsr = idUsr;
	}
	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public List getListaParentescos() {
		return listaParentescos;
	}

	public void setListaParentescos(List listaParentescos) {
		this.listaParentescos = listaParentescos;
	}

	public List getListaTelefonos() {
		return listaTelefonos;
	}

	public void setListaTelefonos(List listaTelefonos) {
		this.listaTelefonos = listaTelefonos;
	}

	public String getIdBeneficiario() {
		return idBeneficiario;
	}

	public void setIdBeneficiario(String idBeneficiario) {
		this.idBeneficiario = idBeneficiario;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getCboParentesco() {
		return cboParentesco;
	}

	public void setCboParentesco(String cboParentesco) {
		this.cboParentesco = cboParentesco;
	}

	public String getCboSexo() {
		return cboSexo;
	}

	public void setCboSexo(String cboSexo) {
		this.cboSexo = cboSexo;
	}

	public String getCboTipoTel() {
		return cboTipoTel;
	}

	public void setCboTipoTel(String cboTipoTel) {
		this.cboTipoTel = cboTipoTel;
	}

	public String getTxtEmail() {
		return txtEmail;
	}

	public void setTxtEmail(String txtEmail) {
		this.txtEmail = txtEmail;
	}

	public String getTxtExtension() {
		return txtExtension;
	}

	public void setTxtExtension(String txtExtension) {
		this.txtExtension = txtExtension;
	}

	public String getTxtLada() {
		return txtLada;
	}

	public void setTxtLada(String txtLada) {
		this.txtLada = txtLada;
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

	public String getTxtTelefono() {
		return txtTelefono;
	}

	public void setTxtTelefono(String txtTelefono) {
		this.txtTelefono = txtTelefono;
	}	
	
	public ActionErrors validate(ActionMapping mapping,
			HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);

		return errores;
	}

	public String getTxtFechaNacimiento() {
		return txtFechaNacimiento;
	}

	public void setTxtFechaNacimiento(String txtFechaNacimiento) {
		this.txtFechaNacimiento = txtFechaNacimiento;
	}

}
