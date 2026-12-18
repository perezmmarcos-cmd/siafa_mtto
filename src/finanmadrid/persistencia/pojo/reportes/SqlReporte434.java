package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 23/05/2024
 */
public class SqlReporte434 implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5592355482139566654L;

	private Integer	numeroSecuencia;
	private Long 	reporte;
	
	private String 	idAcreditado;
	private String 	nombreAcreditado;
	private String 	rfcAcreditado;
	
	private String 	idCreditoAsignado;
	private String 	numDisposicion;
	private Long	numDiasAtraso;
	private Float 	spTotal;
	
	private Float 	spParteExpuesta;
	private Float 	spExpuesta;
	private String 	eiTotal;
	
	private Long 	numGtiasReales;
	private Float 	pctBrutoCobGtiaReal;
	private Float 	factorAjusteHe;
	private Float 	factorAjusteHfx; 
	private Float 	factorAjusteHc;
	private Double 	valorContGtiaReal;
	private Float 	spAjustadaGtiaReal;
	private Double 	eiAjustadaGtiaReal;

	private Long	numGtiaRealesNoFinan;
	private Float 	pctgtiarealnofinan;
	private Double 	valorgtiadercob;
	private Double 	valorgtiabienesinmb;
	private String	valorgtiabienenmbl;
	private Double 	valorgtiafideicompf;
	private Double 	valorgtiafideicomip;
	private Double 	valorgtiaotrasgtias;
	private Double 	flujoestimado;
	private Float 	spajustadadc;
	private Float 	spajustadabi;
	private Float 	spajustadabm;
	private Float 	spajustadafideigtiapf;
	private Float 	spajustadafideigtiaip;
	private Float 	spajustadaotrasgtias;
	private Float 	totalspajustadagtiasreales;
	
	private Long 	numgtiaspersonales;
	private Float	pctcubgtiaspersonales;
	private Float 	pctcubobligadosolidario;
	private String 	nombreobligadosolidario;
	private String 	rfcobligadosolidario;
	private Long 	tipoobligadosolidario;
	private Double 	montocubgtiapersonal;
	private Double 	valuacionmercadodc;
	private Long	monedagtiapersonal;
	
	private String 	nombregaranteesquema;
	private String	nombregarentepp;
	private Float 	pctcubesquemapm;
	private Float 	pctcubesquemapp;
	private Double 	montocubesquemapm;
	private Double 	montocubesquemapp;
	private String 	identportafoliopm;
	private String 	identportafoliopp;
	private Long 	clasifcreditosefm;
	private Long 	indicadordeudaestgarant;
	private Double 	fondoreservacreditosestr;
	private Double 	razoncoberturaserviciodeuda;
	private Long 	agenciacalifcreditoestr;
	private Long 	calificacioncreditoestr;
	private Float 	perdidaesperadacreditosestr;

	public SqlReporte434() {
		super();
	}

	public SqlReporte434(Integer numeroSecuencia, Long reporte, String idAcreditado, String nombreAcreditado,
			String rfcAcreditado, String idCreditoAsignado, String numDisposicion, Long numDiasAtraso, Float spTotal,
			Float spParteExpuesta, Float spExpuesta, String eiTotal, Long numGtiasReales, Float pctBrutoCobGtiaReal,
			Float factorAjusteHe, Float factorAjusteHfx, Float factorAjusteHc, Double valorContGtiaReal,
			Float spAjustadaGtiaReal, Double eiAjustadaGtiaReal, Long numGtiaRealesNoFinan, Float pctgtiarealnofinan,
			Double valorgtiadercob, Double valorgtiabienesinmb, String valorgtiabienenmbl, Double valorgtiafideicompf,
			Double valorgtiafideicomip, Double valorgtiaotrasgtias, Double flujoestimado, Float spajustadadc,
			Float spajustadabi, Float spajustadabm, Float spajustadafideigtiapf, Float spajustadafideigtiaip,
			Float spajustadaotrasgtias, Float totalspajustadagtiasreales, Long numgtiaspersonales,
			Float pctcubgtiaspersonales, Float pctcubobligadosolidario, String nombreobligadosolidario,
			String rfcobligadosolidario, Long tipoobligadosolidario, Double montocubgtiapersonal,
			Double valuacionmercadodc, Long monedagtiapersonal, String nombregaranteesquema, String nombregarentepp,
			Float pctcubesquemapm, Float pctcubesquemapp, Double montocubesquemapm, Double montocubesquemapp,
			String identportafoliopm, String identportafoliopp, Long clasifcreditosefm, Long indicadordeudaestgarant,
			Double fondoreservacreditosestr, Double razoncoberturaserviciodeuda, Long agenciacalifcreditoestr,
			Long calificacioncreditoestr, Float perdidaesperadacreditosestr) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idAcreditado = idAcreditado;
		this.nombreAcreditado = nombreAcreditado;
		this.rfcAcreditado = rfcAcreditado;
		this.idCreditoAsignado = idCreditoAsignado;
		this.numDisposicion = numDisposicion;
		this.numDiasAtraso = numDiasAtraso;
		this.spTotal = spTotal;
		this.spParteExpuesta = spParteExpuesta;
		this.spExpuesta = spExpuesta;
		this.eiTotal = eiTotal;
		this.numGtiasReales = numGtiasReales;
		this.pctBrutoCobGtiaReal = pctBrutoCobGtiaReal;
		this.factorAjusteHe = factorAjusteHe;
		this.factorAjusteHfx = factorAjusteHfx;
		this.factorAjusteHc = factorAjusteHc;
		this.valorContGtiaReal = valorContGtiaReal;
		this.spAjustadaGtiaReal = spAjustadaGtiaReal;
		this.eiAjustadaGtiaReal = eiAjustadaGtiaReal;
		this.numGtiaRealesNoFinan = numGtiaRealesNoFinan;
		this.pctgtiarealnofinan = pctgtiarealnofinan;
		this.valorgtiadercob = valorgtiadercob;
		this.valorgtiabienesinmb = valorgtiabienesinmb;
		this.valorgtiabienenmbl = valorgtiabienenmbl;
		this.valorgtiafideicompf = valorgtiafideicompf;
		this.valorgtiafideicomip = valorgtiafideicomip;
		this.valorgtiaotrasgtias = valorgtiaotrasgtias;
		this.flujoestimado = flujoestimado;
		this.spajustadadc = spajustadadc;
		this.spajustadabi = spajustadabi;
		this.spajustadabm = spajustadabm;
		this.spajustadafideigtiapf = spajustadafideigtiapf;
		this.spajustadafideigtiaip = spajustadafideigtiaip;
		this.spajustadaotrasgtias = spajustadaotrasgtias;
		this.totalspajustadagtiasreales = totalspajustadagtiasreales;
		this.numgtiaspersonales = numgtiaspersonales;
		this.pctcubgtiaspersonales = pctcubgtiaspersonales;
		this.pctcubobligadosolidario = pctcubobligadosolidario;
		this.nombreobligadosolidario = nombreobligadosolidario;
		this.rfcobligadosolidario = rfcobligadosolidario;
		this.tipoobligadosolidario = tipoobligadosolidario;
		this.montocubgtiapersonal = montocubgtiapersonal;
		this.valuacionmercadodc = valuacionmercadodc;
		this.monedagtiapersonal = monedagtiapersonal;
		this.nombregaranteesquema = nombregaranteesquema;
		this.nombregarentepp = nombregarentepp;
		this.pctcubesquemapm = pctcubesquemapm;
		this.pctcubesquemapp = pctcubesquemapp;
		this.montocubesquemapm = montocubesquemapm;
		this.montocubesquemapp = montocubesquemapp;
		this.identportafoliopm = identportafoliopm;
		this.identportafoliopp = identportafoliopp;
		this.clasifcreditosefm = clasifcreditosefm;
		this.indicadordeudaestgarant = indicadordeudaestgarant;
		this.fondoreservacreditosestr = fondoreservacreditosestr;
		this.razoncoberturaserviciodeuda = razoncoberturaserviciodeuda;
		this.agenciacalifcreditoestr = agenciacalifcreditoestr;
		this.calificacioncreditoestr = calificacioncreditoestr;
		this.perdidaesperadacreditosestr = perdidaesperadacreditosestr;
	}

	public Integer getNumeroSecuencia() {
		return numeroSecuencia;
	}

	public void setNumeroSecuencia(Integer numeroSecuencia) {
		this.numeroSecuencia = numeroSecuencia;
	}

	public Long getReporte() {
		return reporte;
	}

	public void setReporte(Long reporte) {
		this.reporte = reporte;
	}

	public String getIdAcreditado() {
		return idAcreditado;
	}

	public void setIdAcreditado(String idAcreditado) {
		this.idAcreditado = idAcreditado;
	}

	public String getNombreAcreditado() {
		return nombreAcreditado;
	}

	public void setNombreAcreditado(String nombreAcreditado) {
		this.nombreAcreditado = nombreAcreditado;
	}

	public String getRfcAcreditado() {
		return rfcAcreditado;
	}

	public void setRfcAcreditado(String rfcAcreditado) {
		this.rfcAcreditado = rfcAcreditado;
	}

	public String getIdCreditoAsignado() {
		return idCreditoAsignado;
	}

	public void setIdCreditoAsignado(String idCreditoAsignado) {
		this.idCreditoAsignado = idCreditoAsignado;
	}

	public String getNumDisposicion() {
		return numDisposicion;
	}

	public void setNumDisposicion(String numDisposicion) {
		this.numDisposicion = numDisposicion;
	}

	public Long getNumDiasAtraso() {
		return numDiasAtraso;
	}

	public void setNumDiasAtraso(Long numDiasAtraso) {
		this.numDiasAtraso = numDiasAtraso;
	}

	public Float getSpTotal() {
		return spTotal;
	}

	public void setSpTotal(Float spTotal) {
		this.spTotal = spTotal;
	}

	public Float getSpParteExpuesta() {
		return spParteExpuesta;
	}

	public void setSpParteExpuesta(Float spParteExpuesta) {
		this.spParteExpuesta = spParteExpuesta;
	}

	public Float getSpExpuesta() {
		return spExpuesta;
	}

	public void setSpExpuesta(Float spExpuesta) {
		this.spExpuesta = spExpuesta;
	}

	public String getEiTotal() {
		return eiTotal;
	}

	public void setEiTotal(String eiTotal) {
		this.eiTotal = eiTotal;
	}

	public Long getNumGtiasReales() {
		return numGtiasReales;
	}

	public void setNumGtiasReales(Long numGtiasReales) {
		this.numGtiasReales = numGtiasReales;
	}

	public Float getPctBrutoCobGtiaReal() {
		return pctBrutoCobGtiaReal;
	}

	public void setPctBrutoCobGtiaReal(Float pctBrutoCobGtiaReal) {
		this.pctBrutoCobGtiaReal = pctBrutoCobGtiaReal;
	}

	public Float getFactorAjusteHe() {
		return factorAjusteHe;
	}

	public void setFactorAjusteHe(Float factorAjusteHe) {
		this.factorAjusteHe = factorAjusteHe;
	}

	public Float getFactorAjusteHfx() {
		return factorAjusteHfx;
	}

	public void setFactorAjusteHfx(Float factorAjusteHfx) {
		this.factorAjusteHfx = factorAjusteHfx;
	}

	public Float getFactorAjusteHc() {
		return factorAjusteHc;
	}

	public void setFactorAjusteHc(Float factorAjusteHc) {
		this.factorAjusteHc = factorAjusteHc;
	}

	public Double getValorContGtiaReal() {
		return valorContGtiaReal;
	}

	public void setValorContGtiaReal(Double valorContGtiaReal) {
		this.valorContGtiaReal = valorContGtiaReal;
	}

	public Float getSpAjustadaGtiaReal() {
		return spAjustadaGtiaReal;
	}

	public void setSpAjustadaGtiaReal(Float spAjustadaGtiaReal) {
		this.spAjustadaGtiaReal = spAjustadaGtiaReal;
	}

	public Double getEiAjustadaGtiaReal() {
		return eiAjustadaGtiaReal;
	}

	public void setEiAjustadaGtiaReal(Double eiAjustadaGtiaReal) {
		this.eiAjustadaGtiaReal = eiAjustadaGtiaReal;
	}

	public Long getNumGtiaRealesNoFinan() {
		return numGtiaRealesNoFinan;
	}

	public void setNumGtiaRealesNoFinan(Long numGtiaRealesNoFinan) {
		this.numGtiaRealesNoFinan = numGtiaRealesNoFinan;
	}

	public Float getPctgtiarealnofinan() {
		return pctgtiarealnofinan;
	}

	public void setPctgtiarealnofinan(Float pctgtiarealnofinan) {
		this.pctgtiarealnofinan = pctgtiarealnofinan;
	}

	public Double getValorgtiadercob() {
		return valorgtiadercob;
	}

	public void setValorgtiadercob(Double valorgtiadercob) {
		this.valorgtiadercob = valorgtiadercob;
	}

	public Double getValorgtiabienesinmb() {
		return valorgtiabienesinmb;
	}

	public void setValorgtiabienesinmb(Double valorgtiabienesinmb) {
		this.valorgtiabienesinmb = valorgtiabienesinmb;
	}

	public String getValorgtiabienenmbl() {
		return valorgtiabienenmbl;
	}

	public void setValorgtiabienenmbl(String valorgtiabienenmbl) {
		this.valorgtiabienenmbl = valorgtiabienenmbl;
	}

	public Double getValorgtiafideicompf() {
		return valorgtiafideicompf;
	}

	public void setValorgtiafideicompf(Double valorgtiafideicompf) {
		this.valorgtiafideicompf = valorgtiafideicompf;
	}

	public Double getValorgtiafideicomip() {
		return valorgtiafideicomip;
	}

	public void setValorgtiafideicomip(Double valorgtiafideicomip) {
		this.valorgtiafideicomip = valorgtiafideicomip;
	}

	public Double getValorgtiaotrasgtias() {
		return valorgtiaotrasgtias;
	}

	public void setValorgtiaotrasgtias(Double valorgtiaotrasgtias) {
		this.valorgtiaotrasgtias = valorgtiaotrasgtias;
	}

	public Double getFlujoestimado() {
		return flujoestimado;
	}

	public void setFlujoestimado(Double flujoestimado) {
		this.flujoestimado = flujoestimado;
	}

	public void setValuacionmercadodc(Double valuacionmercadodc) {
		this.valuacionmercadodc = valuacionmercadodc;
	}

	public Float getSpajustadadc() {
		return spajustadadc;
	}

	public void setSpajustadadc(Float spajustadadc) {
		this.spajustadadc = spajustadadc;
	}

	public Float getSpajustadabi() {
		return spajustadabi;
	}

	public void setSpajustadabi(Float spajustadabi) {
		this.spajustadabi = spajustadabi;
	}

	public Float getSpajustadabm() {
		return spajustadabm;
	}

	public void setSpajustadabm(Float spajustadabm) {
		this.spajustadabm = spajustadabm;
	}

	public Float getSpajustadafideigtiapf() {
		return spajustadafideigtiapf;
	}

	public void setSpajustadafideigtiapf(Float spajustadafideigtiapf) {
		this.spajustadafideigtiapf = spajustadafideigtiapf;
	}

	public Float getSpajustadafideigtiaip() {
		return spajustadafideigtiaip;
	}

	public void setSpajustadafideigtiaip(Float spajustadafideigtiaip) {
		this.spajustadafideigtiaip = spajustadafideigtiaip;
	}

	public Float getSpajustadaotrasgtias() {
		return spajustadaotrasgtias;
	}

	public void setSpajustadaotrasgtias(Float spajustadaotrasgtias) {
		this.spajustadaotrasgtias = spajustadaotrasgtias;
	}

	public Float getTotalspajustadagtiasreales() {
		return totalspajustadagtiasreales;
	}

	public void setTotalspajustadagtiasreales(Float totalspajustadagtiasreales) {
		this.totalspajustadagtiasreales = totalspajustadagtiasreales;
	}

	public Long getNumgtiaspersonales() {
		return numgtiaspersonales;
	}

	public void setNumgtiaspersonales(Long numgtiaspersonales) {
		this.numgtiaspersonales = numgtiaspersonales;
	}

	public Float getPctcubgtiaspersonales() {
		return pctcubgtiaspersonales;
	}

	public void setPctcubgtiaspersonales(Float pctcubgtiaspersonales) {
		this.pctcubgtiaspersonales = pctcubgtiaspersonales;
	}

	public Float getPctcubobligadosolidario() {
		return pctcubobligadosolidario;
	}

	public void setPctcubobligadosolidario(Float pctcubobligadosolidario) {
		this.pctcubobligadosolidario = pctcubobligadosolidario;
	}

	public String getNombreobligadosolidario() {
		return nombreobligadosolidario;
	}

	public void setNombreobligadosolidario(String nombreobligadosolidario) {
		this.nombreobligadosolidario = nombreobligadosolidario;
	}

	public String getRfcobligadosolidario() {
		return rfcobligadosolidario;
	}

	public void setRfcobligadosolidario(String rfcobligadosolidario) {
		this.rfcobligadosolidario = rfcobligadosolidario;
	}

	public Long getTipoobligadosolidario() {
		return tipoobligadosolidario;
	}

	public void setTipoobligadosolidario(Long tipoobligadosolidario) {
		this.tipoobligadosolidario = tipoobligadosolidario;
	}

	public Double getMontocubgtiapersonal() {
		return montocubgtiapersonal;
	}

	public void setMontocubgtiapersonal(Double montocubgtiapersonal) {
		this.montocubgtiapersonal = montocubgtiapersonal;
	}

	public Double getValuacionmercadodc() {
		return valuacionmercadodc;
	}

	public Long getMonedagtiapersonal() {
		return monedagtiapersonal;
	}

	public void setMonedagtiapersonal(Long monedagtiapersonal) {
		this.monedagtiapersonal = monedagtiapersonal;
	}

	public String getNombregaranteesquema() {
		return nombregaranteesquema;
	}

	public void setNombregaranteesquema(String nombregaranteesquema) {
		this.nombregaranteesquema = nombregaranteesquema;
	}

	public String getNombregarentepp() {
		return nombregarentepp;
	}

	public void setNombregarentepp(String nombregarentepp) {
		this.nombregarentepp = nombregarentepp;
	}

	public Float getPctcubesquemapm() {
		return pctcubesquemapm;
	}

	public void setPctcubesquemapm(Float pctcubesquemapm) {
		this.pctcubesquemapm = pctcubesquemapm;
	}

	public Float getPctcubesquemapp() {
		return pctcubesquemapp;
	}

	public void setPctcubesquemapp(Float pctcubesquemapp) {
		this.pctcubesquemapp = pctcubesquemapp;
	}

	public Double getMontocubesquemapm() {
		return montocubesquemapm;
	}

	public void setMontocubesquemapm(Double montocubesquemapm) {
		this.montocubesquemapm = montocubesquemapm;
	}

	public Double getMontocubesquemapp() {
		return montocubesquemapp;
	}

	public void setMontocubesquemapp(Double montocubesquemapp) {
		this.montocubesquemapp = montocubesquemapp;
	}

	public String getIdentportafoliopm() {
		return identportafoliopm;
	}

	public void setIdentportafoliopm(String identportafoliopm) {
		this.identportafoliopm = identportafoliopm;
	}

	public String getIdentportafoliopp() {
		return identportafoliopp;
	}

	public void setIdentportafoliopp(String identportafoliopp) {
		this.identportafoliopp = identportafoliopp;
	}

	public Long getClasifcreditosefm() {
		return clasifcreditosefm;
	}

	public void setClasifcreditosefm(Long clasifcreditosefm) {
		this.clasifcreditosefm = clasifcreditosefm;
	}

	public Long getIndicadordeudaestgarant() {
		return indicadordeudaestgarant;
	}

	public void setIndicadordeudaestgarant(Long indicadordeudaestgarant) {
		this.indicadordeudaestgarant = indicadordeudaestgarant;
	}

	public Double getFondoreservacreditosestr() {
		return fondoreservacreditosestr;
	}

	public void setFondoreservacreditosestr(Double fondoreservacreditosestr) {
		this.fondoreservacreditosestr = fondoreservacreditosestr;
	}

	public Double getRazoncoberturaserviciodeuda() {
		return razoncoberturaserviciodeuda;
	}

	public void setRazoncoberturaserviciodeuda(Double razoncoberturaserviciodeuda) {
		this.razoncoberturaserviciodeuda = razoncoberturaserviciodeuda;
	}

	public Long getAgenciacalifcreditoestr() {
		return agenciacalifcreditoestr;
	}

	public void setAgenciacalifcreditoestr(Long agenciacalifcreditoestr) {
		this.agenciacalifcreditoestr = agenciacalifcreditoestr;
	}

	public Long getCalificacioncreditoestr() {
		return calificacioncreditoestr;
	}

	public void setCalificacioncreditoestr(Long calificacioncreditoestr) {
		this.calificacioncreditoestr = calificacioncreditoestr;
	}

	public Float getPerdidaesperadacreditosestr() {
		return perdidaesperadacreditosestr;
	}

	public void setPerdidaesperadacreditosestr(Float perdidaesperadacreditosestr) {
		this.perdidaesperadacreditosestr = perdidaesperadacreditosestr;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}
