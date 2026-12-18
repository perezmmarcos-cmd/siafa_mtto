package finanmadrid.forms.catalogos;

import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;

public class CatCanalesForm extends ValidatorForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	
	private Long idCanal;			 
	private String cboCanal;		 
	private String cboTarifa;		 
	private String cboTarifa2;		 
	private String idUsuario;
	private String op;
	private String hidLstTarifas;	
	private List<NombreValor> lstTarifa;			 
	private List<NombreValor> lstTarifa2;		 
	private List<NombreValor> lstCanal;
	private String msg;
	
	
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	public String getHidLstTarifas() {
		return hidLstTarifas;
	}
	public void setHidLstTarifas(String hidLstTarifas) {
		this.hidLstTarifas = hidLstTarifas;
	}
	public String getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}
	public Long getIdCanal() {
		return idCanal;
	}
	public void setIdCanal(Long idCanal) {
		this.idCanal = idCanal;
	}
	public String getCboCanal() {
		return cboCanal;
	}
	public void setCboCanal(String cboCanal) {
		this.cboCanal = cboCanal;
	}
	public List<NombreValor> getLstTarifa() {
		return lstTarifa;
	}
	public void setLstTarifa(List<NombreValor> lstTarifa) {
		this.lstTarifa = lstTarifa;
	}
	public List<NombreValor> getLstTarifa2() {
		return lstTarifa2;
	}
	public void setLstTarifa2(List<NombreValor> lstTarifa2) {
		this.lstTarifa2 = lstTarifa2;
	}
	public List<NombreValor> getLstCanal() {
		return lstCanal;
	}
	public void setLstCanal(List<NombreValor> lstCanal) {
		this.lstCanal = lstCanal;
	}
	public String getCboTarifa() {
		return cboTarifa;
	}
	public void setCboTarifa(String cboTarifa) {
		this.cboTarifa = cboTarifa;
	}
	public String getCboTarifa2() {
		return cboTarifa2;
	}
	public void setCboTarifa2(String cboTarifa2) {
		this.cboTarifa2 = cboTarifa2;
	}

	
}
