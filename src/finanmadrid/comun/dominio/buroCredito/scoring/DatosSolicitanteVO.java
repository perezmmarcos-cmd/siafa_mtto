package finanmadrid.comun.dominio.buroCredito.scoring;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.apertura.CtasScoringBean;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatNvoDictamen;


public class DatosSolicitanteVO implements Serializable {
	private static final long serialVersionUID = -7952144598728416296L;

	public DatosSolicitanteVO() {
		super();
		this.cuentas = new ArrayList<CuentasSolicitanteVO>();
		this.mejorScoring = false;
		this.rfc="";
		this.attrColor="";
		this.attrColorCP="";
		this.mensSugerida=0.0;
		this.idScoringIndividual =0L;
		this.rol = new CatRoles();
		this.nombreCompleto = "";
	}
	private String antiguedadResidencia;
	private String antiguedadEmpleo;
	private Double ingresosNetos;
	private Double compromisosMensuales;
	private List<CuentasSolicitanteVO> cuentas;
	private FmatfTCatNvoDictamen dictamen;
	private FmatfTCatNvoDictamen dictamenInicial;
	private String rfc; 
	private CatRoles rol;
	private Double mensualidad;
	private Double capacidadPago;
	private Fisicas solicitante;
	private Integer bcScore;
	private boolean mejorScoring;
	private String arraigoDomicilio;
	private String arraigoEmpleo;
	private String attrColor;
	private Double totalSaldoVencido;
	private List<CtasScoringBean> listCtasVenc = new ArrayList<CtasScoringBean>();
	private Double mensSugerida;
	private Long idScoringIndividual;
	private String nombreCompleto;
	private String attrColorCP;
	private String attrColorDicIni;
	private Long numeroControlBC;
	private Date FechaRegistroBuro;
	private Integer numConsultas12m;
	private Integer numConsConsumidorFinal;

	public String getAntiguedadResidencia() {
		return antiguedadResidencia;
	}
	public void setAntiguedadResidencia(String antiguedadResidencia) {
		this.antiguedadResidencia = antiguedadResidencia;
	}
	public String getAntiguedadEmpleo() {
		return antiguedadEmpleo;
	}
	public void setAntiguedadEmpleo(String antiguedadEmpleo) {
		this.antiguedadEmpleo = antiguedadEmpleo;
	}

	public Double getCompromisosMensuales() {
		return compromisosMensuales;
	}
	public void setCompromisosMensuales(Double compromisosMensuales) {
		this.compromisosMensuales = compromisosMensuales;
	}
	public List<CuentasSolicitanteVO> getCuentas() {
		return cuentas;
	}
	public void setCuentas(List<CuentasSolicitanteVO> cuentas) {
		this.cuentas = cuentas;
	}
	public FmatfTCatNvoDictamen getDictamen() {
		return dictamen;
	}
	public void setDictamen(FmatfTCatNvoDictamen dictamen) {
		this.dictamen = dictamen;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public CatRoles getRol() {
		return rol;
	}
	public void setRol(CatRoles rol) {
		this.rol = rol;
	}

	public Fisicas getSolicitante() {
		return solicitante;
	}
	public void setSolicitante(Fisicas solicitante) {
		this.solicitante = solicitante;
	}
	public Double getIngresosNetos() {
		return ingresosNetos;
	}
	public void setIngresosNetos(Double ingresosNetos) {
		this.ingresosNetos = ingresosNetos;
	}
	public Double getMensualidad() {
		return mensualidad;
	}
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public Double getCapacidadPago() {
		return capacidadPago;
	}
	public void setCapacidadPago(Double capacidadPago) {
		this.capacidadPago = capacidadPago;
	}
	public Integer getBcScore() {
		return bcScore;
	}
	public void setBcScore(Integer bcScore) {
		this.bcScore = bcScore;
	}
	public boolean isMejorScoring() {
		return mejorScoring;
	}
	public void setMejorScoring(boolean mejorScoring) {
		this.mejorScoring = mejorScoring;
	}
	public String getArraigoDomicilio() {
		if(this.getAntiguedadResidencia()==null)
			return "";
		if(Integer.parseInt(this.getAntiguedadResidencia()) == 1)
			this.arraigoDomicilio = "Igual a un año ";
		else if(Integer.parseInt(this.getAntiguedadResidencia()) < 1)
			this.arraigoDomicilio = "menor a un año";
		else
			this.arraigoDomicilio = "mayor a un año";
		
		return arraigoDomicilio;
	}
	public void setArraigoDomicilio(String arraigoDomicilio) {
		this.arraigoDomicilio = arraigoDomicilio;
	}
	public String getArraigoEmpleo() {
		if(this.getAntiguedadEmpleo()==null)
			return "";
		if(Integer.parseInt(this.getAntiguedadEmpleo()) == 1)
			this.arraigoEmpleo = "Igual a un año ";
		else if(Integer.parseInt(this.getAntiguedadEmpleo()) < 1)
			this.arraigoEmpleo = "menor a un año";
		else
			this.arraigoEmpleo = "mayor a un año";
		
		return arraigoEmpleo;
	}
	public void setArraigoEmpleo(String arraigoEmpleo) {
		this.arraigoEmpleo = arraigoEmpleo;
	}
	public String getAttrColor() {
		return attrColor;
	}
	public void setAttrColor(String attrColor) {
		this.attrColor = attrColor;
	}
	public Double getTotalSaldoVencido() {
		return totalSaldoVencido;
	}
	public void setTotalSaldoVencido(Double totalSaldoVencido) {
		this.totalSaldoVencido = totalSaldoVencido;
	}
	public List<CtasScoringBean> getListCtasVenc() {
		return listCtasVenc;
	}
	public void setListCtasVenc(List<CtasScoringBean> listCtasVenc) {
		this.listCtasVenc = listCtasVenc;
	}
	public Double getMensSugerida() {
		return mensSugerida;
	}
	public void setMensSugerida(Double mensSugerida) {
		this.mensSugerida = mensSugerida;
	}
	public Long getIdScoringIndividual() {
		return idScoringIndividual;
	}
	public void setIdScoringIndividual(Long idScoringIndividual) {
		this.idScoringIndividual = idScoringIndividual;
	}
	public String getNombreCompleto() {
		return nombreCompleto;
	}
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
	public String getAttrColorCP() {
		return attrColorCP;
	}
	public void setAttrColorCP(String attrColorCP) {
		this.attrColorCP = attrColorCP;
	}
	public FmatfTCatNvoDictamen getDictamenInicial() {
		return dictamenInicial;
	}
	public void setDictamenInicial(FmatfTCatNvoDictamen dictamenInicial) {
		this.dictamenInicial = dictamenInicial;
	}
	public DatosSolicitanteVO(String attrColorDicIni) {
		super();
		this.attrColorDicIni = attrColorDicIni;
	}
	public String getAttrColorDicIni() {
		return attrColorDicIni;
	}
	public void setAttrColorDicIni(String attrColorDicIni) {
		this.attrColorDicIni = attrColorDicIni;
	}
	public Long getNumeroControlBC() {
		return numeroControlBC;
	}
	public void setNumeroControlBC(Long numeroControlBC) {
		this.numeroControlBC = numeroControlBC;
	}
	public Date getFechaRegistroBuro() {
		return FechaRegistroBuro;
	}
	public void setFechaRegistroBuro(Date fechaRegistroBuro) {
		FechaRegistroBuro = fechaRegistroBuro;
	}
	public Integer getNumConsultas12m() {
		return numConsultas12m;
	}
	public void setNumConsultas12m(Integer numConsultas12m) {
		this.numConsultas12m = numConsultas12m;
	}
	public Integer getNumConsConsumidorFinal() {
		return numConsConsumidorFinal;
	}
	public void setNumConsConsumidorFinal(Integer numConsConsumidorFinal) {
		this.numConsConsumidorFinal = numConsConsumidorFinal;
	}
	
}
