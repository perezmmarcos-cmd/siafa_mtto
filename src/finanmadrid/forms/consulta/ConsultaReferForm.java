package finanmadrid.forms.consulta;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.ext.pojo.ReferConsPojo;

public class ConsultaReferForm extends ValidatorForm implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Long idProsOper = null;
	private Long idOper;
	private String usr;
	private String idUser;
	
	ReferConsPojo [] arrayRefer;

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


	public ReferConsPojo[] getArrayRefer() {
		return arrayRefer;
	}

	public void setArrayRefer(ReferConsPojo[] arrayRefer) {
		this.arrayRefer = arrayRefer;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	

}
