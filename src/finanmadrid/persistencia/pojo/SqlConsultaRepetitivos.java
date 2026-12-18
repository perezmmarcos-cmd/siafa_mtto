package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlConsultaRepetitivos implements Serializable {
	
	
	private Long   idPersona;
	
    private Long conteoLiquida;
    private Long conteoTresMeses;
    private Long contarSolicitudes;
    private Long conteoAmortizaMasDeDoce;
    
    private String conteoLiquidaResult;
    private String conteoTresMesesResult;
    private String doceMesesResult;
    
    public SqlConsultaRepetitivos() {
		super();
	}


	public SqlConsultaRepetitivos(Long idPersona, Long conteoLiquida, Long conteoTresMeses, Long contarSolicitudes,
			Long conteoAmortizaMasDeDoce, String conteoLiquidaResult, String conteoTresMesesResult,
			String doceMesesResult) {
		super();
		this.idPersona = idPersona;
		this.conteoLiquida = conteoLiquida;
		this.conteoTresMeses = conteoTresMeses;
		this.contarSolicitudes = contarSolicitudes;
		this.conteoAmortizaMasDeDoce = conteoAmortizaMasDeDoce;
		this.conteoLiquidaResult = conteoLiquidaResult;
		this.conteoTresMesesResult = conteoTresMesesResult;
		this.doceMesesResult = doceMesesResult;
	}


	public Long getIdPersona() {
		return idPersona;
	}


	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}


	public Long getConteoLiquida() {
		return conteoLiquida;
	}


	public void setConteoLiquida(Long conteoLiquida) {
		this.conteoLiquida = conteoLiquida;
	}


	public Long getConteoTresMeses() {
		return conteoTresMeses;
	}


	public void setConteoTresMeses(Long conteoTresMeses) {
		this.conteoTresMeses = conteoTresMeses;
	}


	public Long getContarSolicitudes() {
		return contarSolicitudes;
	}


	public void setContarSolicitudes(Long contarSolicitudes) {
		this.contarSolicitudes = contarSolicitudes;
	}


	public Long getConteoAmortizaMasDeDoce() {
		return conteoAmortizaMasDeDoce;
	}


	public void setConteoAmortizaMasDeDoce(Long conteoAmortizaMasDeDoce) {
		this.conteoAmortizaMasDeDoce = conteoAmortizaMasDeDoce;
	}


	public String getConteoLiquidaResult() {
		return conteoLiquidaResult;
	}


	public void setConteoLiquidaResult(String conteoLiquidaResult) {
		this.conteoLiquidaResult = conteoLiquidaResult;
	}


	public String getConteoTresMesesResult() {
		return conteoTresMesesResult;
	}


	public void setConteoTresMesesResult(String conteoTresMesesResult) {
		this.conteoTresMesesResult = conteoTresMesesResult;
	}


	public String getDoceMesesResult() {
		return doceMesesResult;
	}


	public void setDoceMesesResult(String doceMesesResult) {
		this.doceMesesResult = doceMesesResult;
	}
	
	
	
}
