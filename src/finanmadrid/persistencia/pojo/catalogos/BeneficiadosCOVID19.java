package finanmadrid.persistencia.pojo.catalogos;

import java.util.Date;

import javax.validation.constraints.NotNull;

import finanmadrid.persistencia.pojo.CatStatusUsuario;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * FmatfTRechazadosHacienda entity. @author MyEclipse Persistence Tools
 */

public class BeneficiadosCOVID19 implements java.io.Serializable {

	private static final long serialVersionUID = 5810602961434591104L;
	
	@NotNull(message="Es requerido")
	private String contrato;
	private String meses;

	// Constructors

	/** default constructor */
	public BeneficiadosCOVID19() {
		
	}

	public BeneficiadosCOVID19(String contrato, String meses) {
		super();
		this.contrato = contrato;
		this.meses = meses;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getMeses() {
		return meses;
	}

	public void setMeses(String meses) {
		this.meses = meses;
	}

}