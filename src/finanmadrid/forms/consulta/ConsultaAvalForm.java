package finanmadrid.forms.consulta;

import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.ext.pojo.AvalesPojo;
import finanmadrid.persistencia.pojo.VwConsultaAvalesId;

@SuppressWarnings("unchecked")
public class ConsultaAvalForm extends ValidatorForm implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private Long idOper;
	
	private String txtIdPersona;
	private String txtNombre;
	private String txtTipo;
		
	private List lstTablaAval;
	private String usr;
	private String idUser;
	
	private VwConsultaAvalesId arrayAva[];
	private AvalesPojo arrayAva2[];
	
	public VwConsultaAvalesId[] getArrayAva() {
		return arrayAva;
	}
	public void setArrayAva(VwConsultaAvalesId[] arrayAva) {
		this.arrayAva = arrayAva;
	}
	public String getTxtIdPersona() {
		return txtIdPersona;
	}
	public void setTxtIdPersona(String txtIdPersona) {
		this.txtIdPersona = txtIdPersona;
	}
	public String getTxtNombre() {
		return txtNombre;
	}
	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}
	public String getTxtTipo() {
		return txtTipo;
	}
	public void setTxtTipo(String txtTipo) {
		this.txtTipo = txtTipo;
	}
	public List getLstTablaAval() {
		return lstTablaAval;
	}
	public void setLstTablaAval(List lstTablaAval) {
		this.lstTablaAval = lstTablaAval;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getUsr() {
		return usr;
	}
	public void setUsr(String usr) {
		this.usr = usr;
	}
	public String getIdUser() {
		return idUser;
	}
	public void setIdUser(String idUser) {
		this.idUser = idUser;
	}
	public AvalesPojo[] getArrayAva2() {
		return arrayAva2;
	}
	public void setArrayAva2(AvalesPojo[] arrayAva2) {
		this.arrayAva2 = arrayAva2;
	}
}
