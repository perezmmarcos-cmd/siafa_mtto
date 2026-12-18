package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 14/08/2024
 *
 */
public class SqlReporte440 implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7206939587795786967L;

	private Long	reporte;
	private Long	numerosecuencia;

	private String	idacreditado;
	private String 	nombreacreditado;
	private String 	rfcacreditado;

	private String 	idcreditoasignado;
	private String 	numdisposicion;
	private Long 	ajustesp;

	private String 	identificadorrug;
	private Long 	tipogarantia;
	private String 	fechaultmactgtia;

	private Long 	monedagtiafin;
	private Long 	gradoprelacionfin;
	private Float 	montogtiafin;
	private Long 	pctgtizadocredgtiafin;
	private String 	folioffgtia;

	private Long 	monedagtianfin;
	private Long 	gradoprelacionnfin;
	private Float 	montogtianfin;
	private Float 	pctgtizadocredgtianfin;
	private String 	numregpub;
	private String 	numregunico;
	private String 	numregunicooblg;
	private String 	numregoblg;
	private String 	fechaultavaluo;
	private String 	fechainscrprpp;
	private String 	fechainscrprug;
	private String 	fechainscrpruobl;
	private String 	fechainscrpobl;
	private String 	folioffgtianfin;
	private String 	localidaddombien;
	private Long 	municipiodombien;
	private Long 	estadodombien;

	private String 	nombreotorgantesgtia;
	private String 	rfcotorgantegtia;
	private String 	acteconotorg;
	private String 	localidaddomotorg;
	private Long 	municipiodomotorg;
	private Long 	esstadodomotorg;
	private Float 	montogp;
	private Float 	pctgtizadocredgp;
	private Long 	aspicalculoreservas;
	private Float 	piotorggp;
	
	
	public SqlReporte440() {
		super();
	}

	public SqlReporte440(Long reporte, Long numerosecuencia, String idacreditado, String nombreacreditado,
			String rfcacreditado, String idcreditoasignado, String numdisposicion, Long ajustesp,
			String identificadorrug, Long tipogarantia, String fechaultmactgtia, Long monedagtiafin,
			Long gradoprelacionfin, Float montogtiafin, Long pctgtizadocredgtiafin, String folioffgtia,
			Long monedagtianfin, Long gradoprelacionnfin, Float montogtianfin, Float pctgtizadocredgtianfin,
			String numregpub, String numregunico, String numregunicooblg, String numregoblg, String fechaultavaluo,
			String fechainscrprpp, String fechainscrprug, String fechainscrpruobl, String fechainscrpobl,
			String folioffgtianfin, String localidaddombien, Long municipiodombien, Long estadodombien,
			String nombreotorgantesgtia, String rfcotorgantegtia, String acteconotorg, String localidaddomotorg,
			Long municipiodomotorg, Long esstadodomotorg, Float montogp, Float pctgtizadocredgp,
			Long aspicalculoreservas, Float piotorggp) {
		super();
		this.reporte = reporte;
		this.numerosecuencia = numerosecuencia;
		this.idacreditado = idacreditado;
		this.nombreacreditado = nombreacreditado;
		this.rfcacreditado = rfcacreditado;
		this.idcreditoasignado = idcreditoasignado;
		this.numdisposicion = numdisposicion;
		this.ajustesp = ajustesp;
		this.identificadorrug = identificadorrug;
		this.tipogarantia = tipogarantia;
		this.fechaultmactgtia = fechaultmactgtia;
		this.monedagtiafin = monedagtiafin;
		this.gradoprelacionfin = gradoprelacionfin;
		this.montogtiafin = montogtiafin;
		this.pctgtizadocredgtiafin = pctgtizadocredgtiafin;
		this.folioffgtia = folioffgtia;
		this.monedagtianfin = monedagtianfin;
		this.gradoprelacionnfin = gradoprelacionnfin;
		this.montogtianfin = montogtianfin;
		this.pctgtizadocredgtianfin = pctgtizadocredgtianfin;
		this.numregpub = numregpub;
		this.numregunico = numregunico;
		this.numregunicooblg = numregunicooblg;
		this.numregoblg = numregoblg;
		this.fechaultavaluo = fechaultavaluo;
		this.fechainscrprpp = fechainscrprpp;
		this.fechainscrprug = fechainscrprug;
		this.fechainscrpruobl = fechainscrpruobl;
		this.fechainscrpobl = fechainscrpobl;
		this.folioffgtianfin = folioffgtianfin;
		this.localidaddombien = localidaddombien;
		this.municipiodombien = municipiodombien;
		this.estadodombien = estadodombien;
		this.nombreotorgantesgtia = nombreotorgantesgtia;
		this.rfcotorgantegtia = rfcotorgantegtia;
		this.acteconotorg = acteconotorg;
		this.localidaddomotorg = localidaddomotorg;
		this.municipiodomotorg = municipiodomotorg;
		this.esstadodomotorg = esstadodomotorg;
		this.montogp = montogp;
		this.pctgtizadocredgp = pctgtizadocredgp;
		this.aspicalculoreservas = aspicalculoreservas;
		this.piotorggp = piotorggp;
	}

	public Long getReporte() {
		return reporte;
	}

	public void setReporte(Long reporte) {
		this.reporte = reporte;
	}

	public Long getNumerosecuencia() {
		return numerosecuencia;
	}

	public void setNumerosecuencia(Long numerosecuencia) {
		this.numerosecuencia = numerosecuencia;
	}

	public String getIdacreditado() {
		return idacreditado;
	}

	public void setIdacreditado(String idacreditado) {
		this.idacreditado = idacreditado;
	}

	public String getNombreacreditado() {
		return nombreacreditado;
	}

	public void setNombreacreditado(String nombreacreditado) {
		this.nombreacreditado = nombreacreditado;
	}

	public String getRfcacreditado() {
		return rfcacreditado;
	}

	public void setRfcacreditado(String rfcacreditado) {
		this.rfcacreditado = rfcacreditado;
	}

	public String getIdcreditoasignado() {
		return idcreditoasignado;
	}

	public void setIdcreditoasignado(String idcreditoasignado) {
		this.idcreditoasignado = idcreditoasignado;
	}

	public String getNumdisposicion() {
		return numdisposicion;
	}

	public void setNumdisposicion(String numdisposicion) {
		this.numdisposicion = numdisposicion;
	}

	public Long getAjustesp() {
		return ajustesp;
	}

	public void setAjustesp(Long ajustesp) {
		this.ajustesp = ajustesp;
	}

	public String getIdentificadorrug() {
		return identificadorrug;
	}

	public void setIdentificadorrug(String identificadorrug) {
		this.identificadorrug = identificadorrug;
	}

	public Long getTipogarantia() {
		return tipogarantia;
	}

	public void setTipogarantia(Long tipogarantia) {
		this.tipogarantia = tipogarantia;
	}

	public String getFechaultmactgtia() {
		return fechaultmactgtia;
	}

	public void setFechaultmactgtia(String fechaultmactgtia) {
		this.fechaultmactgtia = fechaultmactgtia;
	}

	public Long getMonedagtiafin() {
		return monedagtiafin;
	}

	public void setMonedagtiafin(Long monedagtiafin) {
		this.monedagtiafin = monedagtiafin;
	}

	public Long getGradoprelacionfin() {
		return gradoprelacionfin;
	}

	public void setGradoprelacionfin(Long gradoprelacionfin) {
		this.gradoprelacionfin = gradoprelacionfin;
	}

	public Float getMontogtiafin() {
		return montogtiafin;
	}

	public void setMontogtiafin(Float montogtiafin) {
		this.montogtiafin = montogtiafin;
	}

	public Long getPctgtizadocredgtiafin() {
		return pctgtizadocredgtiafin;
	}

	public void setPctgtizadocredgtiafin(Long pctgtizadocredgtiafin) {
		this.pctgtizadocredgtiafin = pctgtizadocredgtiafin;
	}

	public String getFolioffgtia() {
		return folioffgtia;
	}

	public void setFolioffgtia(String folioffgtia) {
		this.folioffgtia = folioffgtia;
	}

	public Long getMonedagtianfin() {
		return monedagtianfin;
	}

	public void setMonedagtianfin(Long monedagtianfin) {
		this.monedagtianfin = monedagtianfin;
	}

	public Long getGradoprelacionnfin() {
		return gradoprelacionnfin;
	}

	public void setGradoprelacionnfin(Long gradoprelacionnfin) {
		this.gradoprelacionnfin = gradoprelacionnfin;
	}

	public Float getMontogtianfin() {
		return montogtianfin;
	}

	public void setMontogtianfin(Float montogtianfin) {
		this.montogtianfin = montogtianfin;
	}

	public Float getPctgtizadocredgtianfin() {
		return pctgtizadocredgtianfin;
	}

	public void setPctgtizadocredgtianfin(Float pctgtizadocredgtianfin) {
		this.pctgtizadocredgtianfin = pctgtizadocredgtianfin;
	}

	public String getNumregpub() {
		return numregpub;
	}

	public void setNumregpub(String numregpub) {
		this.numregpub = numregpub;
	}

	public String getNumregunico() {
		return numregunico;
	}

	public void setNumregunico(String numregunico) {
		this.numregunico = numregunico;
	}

	public String getNumregunicooblg() {
		return numregunicooblg;
	}

	public void setNumregunicooblg(String numregunicooblg) {
		this.numregunicooblg = numregunicooblg;
	}

	public String getNumregoblg() {
		return numregoblg;
	}

	public void setNumregoblg(String numregoblg) {
		this.numregoblg = numregoblg;
	}

	public String getFechaultavaluo() {
		return fechaultavaluo;
	}

	public void setFechaultavaluo(String fechaultavaluo) {
		this.fechaultavaluo = fechaultavaluo;
	}

	public String getFechainscrprpp() {
		return fechainscrprpp;
	}

	public void setFechainscrprpp(String fechainscrprpp) {
		this.fechainscrprpp = fechainscrprpp;
	}

	public String getFechainscrprug() {
		return fechainscrprug;
	}

	public void setFechainscrprug(String fechainscrprug) {
		this.fechainscrprug = fechainscrprug;
	}

	public String getFechainscrpruobl() {
		return fechainscrpruobl;
	}

	public void setFechainscrpruobl(String fechainscrpruobl) {
		this.fechainscrpruobl = fechainscrpruobl;
	}

	public String getFechainscrpobl() {
		return fechainscrpobl;
	}

	public void setFechainscrpobl(String fechainscrpobl) {
		this.fechainscrpobl = fechainscrpobl;
	}

	public String getFolioffgtianfin() {
		return folioffgtianfin;
	}

	public void setFolioffgtianfin(String folioffgtianfin) {
		this.folioffgtianfin = folioffgtianfin;
	}

	public String getLocalidaddombien() {
		return localidaddombien;
	}

	public void setLocalidaddombien(String localidaddombien) {
		this.localidaddombien = localidaddombien;
	}

	public Long getMunicipiodombien() {
		return municipiodombien;
	}

	public void setMunicipiodombien(Long municipiodombien) {
		this.municipiodombien = municipiodombien;
	}

	public Long getEstadodombien() {
		return estadodombien;
	}

	public void setEstadodombien(Long estadodombien) {
		this.estadodombien = estadodombien;
	}

	public String getNombreotorgantesgtia() {
		return nombreotorgantesgtia;
	}

	public void setNombreotorgantesgtia(String nombreotorgantesgtia) {
		this.nombreotorgantesgtia = nombreotorgantesgtia;
	}

	public String getRfcotorgantegtia() {
		return rfcotorgantegtia;
	}

	public void setRfcotorgantegtia(String rfcotorgantegtia) {
		this.rfcotorgantegtia = rfcotorgantegtia;
	}

	public String getActeconotorg() {
		return acteconotorg;
	}

	public void setActeconotorg(String acteconotorg) {
		this.acteconotorg = acteconotorg;
	}

	public String getLocalidaddomotorg() {
		return localidaddomotorg;
	}

	public void setLocalidaddomotorg(String localidaddomotorg) {
		this.localidaddomotorg = localidaddomotorg;
	}

	public Long getMunicipiodomotorg() {
		return municipiodomotorg;
	}

	public void setMunicipiodomotorg(Long municipiodomotorg) {
		this.municipiodomotorg = municipiodomotorg;
	}

	public Long getEsstadodomotorg() {
		return esstadodomotorg;
	}

	public void setEsstadodomotorg(Long esstadodomotorg) {
		this.esstadodomotorg = esstadodomotorg;
	}

	public Float getMontogp() {
		return montogp;
	}

	public void setMontogp(Float montogp) {
		this.montogp = montogp;
	}

	public Float getPctgtizadocredgp() {
		return pctgtizadocredgp;
	}

	public void setPctgtizadocredgp(Float pctgtizadocredgp) {
		this.pctgtizadocredgp = pctgtizadocredgp;
	}

	public Long getAspicalculoreservas() {
		return aspicalculoreservas;
	}

	public void setAspicalculoreservas(Long aspicalculoreservas) {
		this.aspicalculoreservas = aspicalculoreservas;
	}

	public Float getPiotorggp() {
		return piotorggp;
	}

	public void setPiotorggp(Float piotorggp) {
		this.piotorggp = piotorggp;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
