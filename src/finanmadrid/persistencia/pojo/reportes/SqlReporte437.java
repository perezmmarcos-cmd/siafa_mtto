package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 24/05/2024
 *
 */
public class SqlReporte437 implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5707076313805870845L;

	//private Integer	numeroSecuencia;
	private Long 	reporte;
	private String 	idacreditado;	
	private String 	nombreacreditado;
	private String 	rfcacreditado;

	private String	probabilidadincumplimiento;
	private Long	puntajetotal;
	private Long	puntajecuantitativo;
	private Long	credreportadosic;
	private Long	sicregresoreporte;
	private Long	fechaconsultasic;
	private Long	fechaedosfinancieros; 
	private Long	mesestranspi100;
	private Long	identifcarterariesgo;
	private Long	gtialeygeneral;
	private Long	lugardonderadica;
	private Long	acreditadodomextr;
	private Long	scian;
	
	private Long	puntajepctpagosb;
	private Long	puntajepctpagosnb;
	private Long	puntajepresquitas;
	private Long	puntajemaxda;
	private Long	puntajeprommoras;
	
	private Float	pctpagosban;
	private Float	pctpagosnban;
	private Long	existenciaquitas;
	private Long	maxnumdiasatraso;
	private Float	promediodiasmora;
	private Double	ventasnetasanuales;
	private Long	indicadorcreditoscalif;
	
	public SqlReporte437() {
		super();
	}

	public SqlReporte437(Long reporte, String idacreditado, String nombreacreditado,
			String rfcacreditado, String probabilidadincumplimiento, Long puntajetotal, Long puntajecuantitativo,
			Long credreportadosic, Long sicregresoreporte, Long fechaconsultasic, Long fechaedosfinancieros,
			Long mesestranspi100, Long identifcarterariesgo, Long gtialeygeneral, Long lugardonderadica,
			Long acreditadodomextr, Long scian, Long puntajepctpagosb, Long puntajepctpagosnb, Long puntajepresquitas,
			Long puntajemaxda, Long puntajeprommoras, Float pctpagosban, Float pctpagosnban, Long existenciaquitas,
			Long maxnumdiasatraso, Float promediodiasmora, Double ventasnetasanuales, Long indicadorcreditoscalif) {
		super();
		//this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idacreditado = idacreditado;
		this.nombreacreditado = nombreacreditado;
		this.rfcacreditado = rfcacreditado;
		this.probabilidadincumplimiento = probabilidadincumplimiento;
		this.puntajetotal = puntajetotal;
		this.puntajecuantitativo = puntajecuantitativo;
		this.credreportadosic = credreportadosic;
		this.sicregresoreporte = sicregresoreporte;
		this.fechaconsultasic = fechaconsultasic;
		this.fechaedosfinancieros = fechaedosfinancieros;
		this.mesestranspi100 = mesestranspi100;
		this.identifcarterariesgo = identifcarterariesgo;
		this.gtialeygeneral = gtialeygeneral;
		this.lugardonderadica = lugardonderadica;
		this.acreditadodomextr = acreditadodomextr;
		this.scian = scian;
		this.puntajepctpagosb = puntajepctpagosb;
		this.puntajepctpagosnb = puntajepctpagosnb;
		this.puntajepresquitas = puntajepresquitas;
		this.puntajemaxda = puntajemaxda;
		this.puntajeprommoras = puntajeprommoras;
		this.pctpagosban = pctpagosban;
		this.pctpagosnban = pctpagosnban;
		this.existenciaquitas = existenciaquitas;
		this.maxnumdiasatraso = maxnumdiasatraso;
		this.promediodiasmora = promediodiasmora;
		this.ventasnetasanuales = ventasnetasanuales;
		this.indicadorcreditoscalif = indicadorcreditoscalif;
	}

	/*public Integer getNumeroSecuencia() {
		return numeroSecuencia;
	}

	public void setNumeroSecuencia(Integer numeroSecuencia) {
		this.numeroSecuencia = numeroSecuencia;
	}*/

	public Long getReporte() {
		return reporte;
	}

	public void setReporte(Long reporte) {
		this.reporte = reporte;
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

	public String getProbabilidadincumplimiento() {
		return probabilidadincumplimiento;
	}

	public void setProbabilidadincumplimiento(String probabilidadincumplimiento) {
		this.probabilidadincumplimiento = probabilidadincumplimiento;
	}

	public Long getPuntajetotal() {
		return puntajetotal;
	}

	public void setPuntajetotal(Long puntajetotal) {
		this.puntajetotal = puntajetotal;
	}

	public Long getPuntajecuantitativo() {
		return puntajecuantitativo;
	}

	public void setPuntajecuantitativo(Long puntajecuantitativo) {
		this.puntajecuantitativo = puntajecuantitativo;
	}

	public Long getCredreportadosic() {
		return credreportadosic;
	}

	public void setCredreportadosic(Long credreportadosic) {
		this.credreportadosic = credreportadosic;
	}

	public Long getSicregresoreporte() {
		return sicregresoreporte;
	}

	public void setSicregresoreporte(Long sicregresoreporte) {
		this.sicregresoreporte = sicregresoreporte;
	}

	public Long getFechaconsultasic() {
		return fechaconsultasic;
	}

	public void setFechaconsultasic(Long fechaconsultasic) {
		this.fechaconsultasic = fechaconsultasic;
	}

	public Long getFechaedosfinancieros() {
		return fechaedosfinancieros;
	}

	public void setFechaedosfinancieros(Long fechaedosfinancieros) {
		this.fechaedosfinancieros = fechaedosfinancieros;
	}

	public Long getMesestranspi100() {
		return mesestranspi100;
	}

	public void setMesestranspi100(Long mesestranspi100) {
		this.mesestranspi100 = mesestranspi100;
	}

	public Long getIdentifcarterariesgo() {
		return identifcarterariesgo;
	}

	public void setIdentifcarterariesgo(Long identifcarterariesgo) {
		this.identifcarterariesgo = identifcarterariesgo;
	}

	public Long getGtialeygeneral() {
		return gtialeygeneral;
	}

	public void setGtialeygeneral(Long gtialeygeneral) {
		this.gtialeygeneral = gtialeygeneral;
	}

	public Long getLugardonderadica() {
		return lugardonderadica;
	}

	public void setLugardonderadica(Long lugardonderadica) {
		this.lugardonderadica = lugardonderadica;
	}

	public Long getAcreditadodomextr() {
		return acreditadodomextr;
	}

	public void setAcreditadodomextr(Long acreditadodomextr) {
		this.acreditadodomextr = acreditadodomextr;
	}

	public Long getScian() {
		return scian;
	}

	public void setScian(Long scian) {
		this.scian = scian;
	}

	public Long getPuntajepctpagosb() {
		return puntajepctpagosb;
	}

	public void setPuntajepctpagosb(Long puntajepctpagosb) {
		this.puntajepctpagosb = puntajepctpagosb;
	}

	public Long getPuntajepctpagosnb() {
		return puntajepctpagosnb;
	}

	public void setPuntajepctpagosnb(Long puntajepctpagosnb) {
		this.puntajepctpagosnb = puntajepctpagosnb;
	}

	public Long getPuntajepresquitas() {
		return puntajepresquitas;
	}

	public void setPuntajepresquitas(Long puntajepresquitas) {
		this.puntajepresquitas = puntajepresquitas;
	}

	public Long getPuntajemaxda() {
		return puntajemaxda;
	}

	public void setPuntajemaxda(Long puntajemaxda) {
		this.puntajemaxda = puntajemaxda;
	}

	public Long getPuntajeprommoras() {
		return puntajeprommoras;
	}

	public void setPuntajeprommoras(Long puntajeprommoras) {
		this.puntajeprommoras = puntajeprommoras;
	}

	public Float getPctpagosban() {
		return pctpagosban;
	}

	public void setPctpagosban(Float pctpagosban) {
		this.pctpagosban = pctpagosban;
	}

	public Float getPctpagosnban() {
		return pctpagosnban;
	}

	public void setPctpagosnban(Float pctpagosnban) {
		this.pctpagosnban = pctpagosnban;
	}

	public Long getExistenciaquitas() {
		return existenciaquitas;
	}

	public void setExistenciaquitas(Long existenciaquitas) {
		this.existenciaquitas = existenciaquitas;
	}

	public Long getMaxnumdiasatraso() {
		return maxnumdiasatraso;
	}

	public void setMaxnumdiasatraso(Long maxnumdiasatraso) {
		this.maxnumdiasatraso = maxnumdiasatraso;
	}

	public Float getPromediodiasmora() {
		return promediodiasmora;
	}

	public void setPromediodiasmora(Float promediodiasmora) {
		this.promediodiasmora = promediodiasmora;
	}

	public Double getVentasnetasanuales() {
		return ventasnetasanuales;
	}

	public void setVentasnetasanuales(Double ventasnetasanuales) {
		this.ventasnetasanuales = ventasnetasanuales;
	}

	public Long getIndicadorcreditoscalif() {
		return indicadorcreditoscalif;
	}

	public void setIndicadorcreditoscalif(Long indicadorcreditoscalif) {
		this.indicadorcreditoscalif = indicadorcreditoscalif;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
