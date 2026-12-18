package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatFtRepetitivos implements java.io.Serializable {

	private Long idRepetitivos;
	private ProspectoOperaciones prospectoOperaciones;
	private Fisicas fisicas;
	private Long conteoLiquidado;
	private Long conteoTresMeses;
	private Long conteoSolicitudes;
	private Long conteoAmortizaDoceMeses;
	private String liquidadoResult;
	private String liquidarAntesTresMesesResult;
	private String amortizaAlMenosDoceMesesResult;
	private CatUsuarios catUsuarios;
	private Date fecha;	
	
	public FmatFtRepetitivos() {
		super();
	}
	

	public FmatFtRepetitivos(Long idRepetitivos, ProspectoOperaciones prospectoOperaciones, Fisicas fisicas,
			Long conteoLiquidado, Long conteoTresMeses, Long conteoSolicitudes, Long conteoAmortizaDoceMeses,
			String liquidadoResult, String liquidarAntesTresMesesResult, String amortizaAlMenosDoceMesesResult,
			CatUsuarios catUsuarios, Date fecha) {
		super();
		this.idRepetitivos = idRepetitivos;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fisicas = fisicas;
		this.conteoLiquidado = conteoLiquidado;
		this.conteoTresMeses = conteoTresMeses;
		this.conteoSolicitudes = conteoSolicitudes;
		this.conteoAmortizaDoceMeses = conteoAmortizaDoceMeses;
		this.liquidadoResult = liquidadoResult;
		this.liquidarAntesTresMesesResult = liquidarAntesTresMesesResult;
		this.amortizaAlMenosDoceMesesResult = amortizaAlMenosDoceMesesResult;
		this.catUsuarios = catUsuarios;
		this.fecha = fecha;
	}




	public Long getIdRepetitivos() {
		return idRepetitivos;
	}


	public void setIdRepetitivos(Long idRepetitivos) {
		this.idRepetitivos = idRepetitivos;
	}


	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}


	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}


	public Fisicas getFisicas() {
		return fisicas;
	}


	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}


	public Long getConteoLiquidado() {
		return conteoLiquidado;
	}


	public void setConteoLiquidado(Long conteoLiquidado) {
		this.conteoLiquidado = conteoLiquidado;
	}


	public Long getConteoTresMeses() {
		return conteoTresMeses;
	}


	public void setConteoTresMeses(Long conteoTresMeses) {
		this.conteoTresMeses = conteoTresMeses;
	}


	public Long getConteoSolicitudes() {
		return conteoSolicitudes;
	}


	public void setConteoSolicitudes(Long conteoSolicitudes) {
		this.conteoSolicitudes = conteoSolicitudes;
	}

	public String getLiquidadoResult() {
		return liquidadoResult;
	}


	public void setLiquidadoResult(String liquidadoResult) {
		this.liquidadoResult = liquidadoResult;
	}


	public String getLiquidarAntesTresMesesResult() {
		return liquidarAntesTresMesesResult;
	}


	public void setLiquidarAntesTresMesesResult(String liquidarAntesTresMesesResult) {
		this.liquidarAntesTresMesesResult = liquidarAntesTresMesesResult;
	}


	public String getAmortizaAlMenosDoceMesesResult() {
		return amortizaAlMenosDoceMesesResult;
	}


	public void setAmortizaAlMenosDoceMesesResult(String amortizaAlMenosDoceMesesResult) {
		this.amortizaAlMenosDoceMesesResult = amortizaAlMenosDoceMesesResult;
	}


	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}


	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}


	public Date getFecha() {
		return fecha;
	}


	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}


	public Long getConteoAmortizaDoceMeses() {
		return conteoAmortizaDoceMeses;
	}


	public void setConteoAmortizaDoceMeses(Long conteoAmortizaDoceMeses) {
		this.conteoAmortizaDoceMeses = conteoAmortizaDoceMeses;
	}
	
	
	
		
		
}