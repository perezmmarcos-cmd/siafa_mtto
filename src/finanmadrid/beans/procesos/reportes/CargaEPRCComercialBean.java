package finanmadrid.beans.procesos.reportes;

import java.io.Serializable;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CargaEPRCComercialBean implements Serializable {
	
	private static final long serialVersionUID = 6279022034693999364L;
	
	private Long idPeriodo;
	private Long idOper;
	private Long consecutivo;
	private Long numContratos;
	private Double montoReserva;
	private Double reserva;
	private Long cveClasificacion;
	private Long cveAtrasos;
	private Double saldoCartera;
	private Long plazo;
	private String revocable;
	private Double sp;
	private Double spInicial;
	private Double spAjustada;
	private Double recuperacion;
	private Double cobertura;
	private Double montoCubierto;
	private Double montoExpuesto;
	private Double spCubierta;
	private Double spExpuesta;
	private Long idGarantia;
	private Double ei;
	private Double pi;
	private Long puntajeTotal;
	private Long puntajeCuantitativo;
	private Long puntajeCualitativo;
	private Long menorCol1;
	private Long menorCol2;
	private Long menorCol3;
	private Long menorCol4;
	private Long menorCol5;
	private Long menorCol6;
	private Long menorCol7;
	private Long menorCol8;
	private Long menorCol9;
	private Long menorCol10;
	private Long menorCol11;
	private Long menorCol12;
	private Long menorCol13;
	private Long menorCol14;
	private Long menorCol15;
	private Long menorCol16;
	private Long menorCol17;
	private Long menorCol18;
	private Long mayorCol1;
	private Long mayorCol2;
	private Long mayorCol3;
	private Long mayorCol4;
	private Long mayorCol5;
	private Long mayorCol6;
	private Long mayorCol7;
	private Long mayorCol8;
	private Long mayorCol9;
	private Long mayorCol10;
	private Long mayorCol11;
	private Long mayorCol12;
	private Long mayorCol13;
	private Long mayorCol14;
	private Long mayorCol15;
	private Long mayorCol16;
	private Long mayorCol17;
	private Long mayorCol18;
	private Long mayorCol19;
	private Long mayorCol20;
	private Long mayorCol21;
	
	public CargaEPRCComercialBean() {
		super();
	}
	
	public CargaEPRCComercialBean(Long idPeriodo, Long idOper, Long consecutivo, Long numContratos, Double montoReserva, Double reserva, Long cveClasificacion, Long cveAtrasos, Double saldoCartera,
			Long plazo, String revocable, Double sp, Double spInicial, Double spAjustada, Double recuperacion, Double cobertura, Double montoCubierto, Double montoExpuesto, Double spCubierta,
			Double spExpuesta, Long idGarantia, Double ei, Double pi, Long puntajeTotal, Long puntajeCuantitativo, Long puntajeCualitativo, Long menorCol1, Long menorCol2, Long menorCol3,
			Long menorCol4, Long menorCol5, Long menorCol6, Long menorCol7, Long menorCol8, Long menorCol9, Long menorCol10, Long menorCol11, Long menorCol12, Long menorCol13, Long menorCol14,
			Long menorCol15, Long menorCol16, Long menorCol17, Long menorCol18, Long mayorCol1, Long mayorCol2, Long mayorCol3, Long mayorCol4, Long mayorCol5, Long mayorCol6, Long mayorCol7,
			Long mayorCol8, Long mayorCol9, Long mayorCol10, Long mayorCol11, Long mayorCol12, Long mayorCol13, Long mayorCol14, Long mayorCol15, Long mayorCol16, Long mayorCol17, Long mayorCol18,
			Long mayorCol19, Long mayorCol20, Long mayorCol21) {
		super();
		this.idPeriodo = idPeriodo;
		this.idOper = idOper;
		this.consecutivo = consecutivo;
		this.numContratos = numContratos;
		this.montoReserva = montoReserva;
		this.reserva = reserva;
		this.cveClasificacion = cveClasificacion;
		this.cveAtrasos = cveAtrasos;
		this.saldoCartera = saldoCartera;
		this.plazo = plazo;
		this.revocable = revocable;
		this.sp = sp;
		this.spInicial = spInicial;
		this.spAjustada = spAjustada;
		this.recuperacion = recuperacion;
		this.cobertura = cobertura;
		this.montoCubierto = montoCubierto;
		this.montoExpuesto = montoExpuesto;
		this.spCubierta = spCubierta;
		this.spExpuesta = spExpuesta;
		this.idGarantia = idGarantia;
		this.ei = ei;
		this.pi = pi;
		this.puntajeTotal = puntajeTotal;
		this.puntajeCuantitativo = puntajeCuantitativo;
		this.puntajeCualitativo = puntajeCualitativo;
		this.menorCol1 = menorCol1;
		this.menorCol2 = menorCol2;
		this.menorCol3 = menorCol3;
		this.menorCol4 = menorCol4;
		this.menorCol5 = menorCol5;
		this.menorCol6 = menorCol6;
		this.menorCol7 = menorCol7;
		this.menorCol8 = menorCol8;
		this.menorCol9 = menorCol9;
		this.menorCol10 = menorCol10;
		this.menorCol11 = menorCol11;
		this.menorCol12 = menorCol12;
		this.menorCol13 = menorCol13;
		this.menorCol14 = menorCol14;
		this.menorCol15 = menorCol15;
		this.menorCol16 = menorCol16;
		this.menorCol17 = menorCol17;
		this.menorCol18 = menorCol18;
		this.mayorCol1 = mayorCol1;
		this.mayorCol2 = mayorCol2;
		this.mayorCol3 = mayorCol3;
		this.mayorCol4 = mayorCol4;
		this.mayorCol5 = mayorCol5;
		this.mayorCol6 = mayorCol6;
		this.mayorCol7 = mayorCol7;
		this.mayorCol8 = mayorCol8;
		this.mayorCol9 = mayorCol9;
		this.mayorCol10 = mayorCol10;
		this.mayorCol11 = mayorCol11;
		this.mayorCol12 = mayorCol12;
		this.mayorCol13 = mayorCol13;
		this.mayorCol14 = mayorCol14;
		this.mayorCol15 = mayorCol15;
		this.mayorCol16 = mayorCol16;
		this.mayorCol17 = mayorCol17;
		this.mayorCol18 = mayorCol18;
		this.mayorCol19 = mayorCol19;
		this.mayorCol20 = mayorCol20;
		this.mayorCol21 = mayorCol21;
	}
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getConsecutivo() {
		return consecutivo;
	}
	public void setConsecutivo(Long consecutivo) {
		this.consecutivo = consecutivo;
	}
	public Long getNumContratos() {
		return numContratos;
	}
	public void setNumContratos(Long numContratos) {
		this.numContratos = numContratos;
	}
	public Double getMontoReserva() {
		return montoReserva;
	}
	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}
	public Double getReserva() {
		return reserva;
	}
	public void setReserva(Double reserva) {
		this.reserva = reserva;
	}
	public Long getCveClasificacion() {
		return cveClasificacion;
	}
	public void setCveClasificacion(Long cveClasificacion) {
		this.cveClasificacion = cveClasificacion;
	}
	public Long getCveAtrasos() {
		return cveAtrasos;
	}
	public void setCveAtrasos(Long cveAtrasos) {
		this.cveAtrasos = cveAtrasos;
	}
	public Double getSaldoCartera() {
		return saldoCartera;
	}
	public void setSaldoCartera(Double saldoCartera) {
		this.saldoCartera = saldoCartera;
	}
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public String getRevocable() {
		return revocable;
	}
	public void setRevocable(String revocable) {
		this.revocable = revocable;
	}
	public Double getSp() {
		return sp;
	}
	public void setSp(Double sp) {
		this.sp = sp;
	}
	public Double getSpInicial() {
		return spInicial;
	}
	public void setSpInicial(Double spInicial) {
		this.spInicial = spInicial;
	}
	public Double getSpAjustada() {
		return spAjustada;
	}
	public void setSpAjustada(Double spAjustada) {
		this.spAjustada = spAjustada;
	}
	public Double getRecuperacion() {
		return recuperacion;
	}
	public void setRecuperacion(Double recuperacion) {
		this.recuperacion = recuperacion;
	}
	public Double getCobertura() {
		return cobertura;
	}
	public void setCobertura(Double cobertura) {
		this.cobertura = cobertura;
	}
	public Double getMontoCubierto() {
		return montoCubierto;
	}
	public void setMontoCubierto(Double montoCubierto) {
		this.montoCubierto = montoCubierto;
	}
	public Double getMontoExpuesto() {
		return montoExpuesto;
	}
	public void setMontoExpuesto(Double montoExpuesto) {
		this.montoExpuesto = montoExpuesto;
	}
	public Double getSpCubierta() {
		return spCubierta;
	}
	public void setSpCubierta(Double spCubierta) {
		this.spCubierta = spCubierta;
	}
	public Double getSpExpuesta() {
		return spExpuesta;
	}
	public void setSpExpuesta(Double spExpuesta) {
		this.spExpuesta = spExpuesta;
	}
	public Long getIdGarantia() {
		return idGarantia;
	}
	public void setIdGarantia(Long idGarantia) {
		this.idGarantia = idGarantia;
	}
	public Double getEi() {
		return ei;
	}
	public void setEi(Double ei) {
		this.ei = ei;
	}
	public Double getPi() {
		return pi;
	}
	public void setPi(Double pi) {
		this.pi = pi;
	}
	public Long getPuntajeTotal() {
		return puntajeTotal;
	}
	public void setPuntajeTotal(Long puntajeTotal) {
		this.puntajeTotal = puntajeTotal;
	}
	public Long getPuntajeCuantitativo() {
		return puntajeCuantitativo;
	}
	public void setPuntajeCuantitativo(Long puntajeCuantitativo) {
		this.puntajeCuantitativo = puntajeCuantitativo;
	}
	public Long getPuntajeCualitativo() {
		return puntajeCualitativo;
	}
	public void setPuntajeCualitativo(Long puntajeCualitativo) {
		this.puntajeCualitativo = puntajeCualitativo;
	}
	public Long getMenorCol1() {
		return menorCol1;
	}
	public void setMenorCol1(Long menorCol1) {
		this.menorCol1 = menorCol1;
	}
	public Long getMenorCol2() {
		return menorCol2;
	}
	public void setMenorCol2(Long menorCol2) {
		this.menorCol2 = menorCol2;
	}
	public Long getMenorCol3() {
		return menorCol3;
	}
	public void setMenorCol3(Long menorCol3) {
		this.menorCol3 = menorCol3;
	}
	public Long getMenorCol4() {
		return menorCol4;
	}
	public void setMenorCol4(Long menorCol4) {
		this.menorCol4 = menorCol4;
	}
	public Long getMenorCol5() {
		return menorCol5;
	}
	public void setMenorCol5(Long menorCol5) {
		this.menorCol5 = menorCol5;
	}
	public Long getMenorCol6() {
		return menorCol6;
	}
	public void setMenorCol6(Long menorCol6) {
		this.menorCol6 = menorCol6;
	}
	public Long getMenorCol7() {
		return menorCol7;
	}
	public void setMenorCol7(Long menorCol7) {
		this.menorCol7 = menorCol7;
	}
	public Long getMenorCol8() {
		return menorCol8;
	}
	public void setMenorCol8(Long menorCol8) {
		this.menorCol8 = menorCol8;
	}
	public Long getMenorCol9() {
		return menorCol9;
	}
	public void setMenorCol9(Long menorCol9) {
		this.menorCol9 = menorCol9;
	}
	public Long getMenorCol10() {
		return menorCol10;
	}
	public void setMenorCol10(Long menorCol10) {
		this.menorCol10 = menorCol10;
	}
	public Long getMenorCol11() {
		return menorCol11;
	}
	public void setMenorCol11(Long menorCol11) {
		this.menorCol11 = menorCol11;
	}
	public Long getMenorCol12() {
		return menorCol12;
	}
	public void setMenorCol12(Long menorCol12) {
		this.menorCol12 = menorCol12;
	}
	public Long getMenorCol13() {
		return menorCol13;
	}
	public void setMenorCol13(Long menorCol13) {
		this.menorCol13 = menorCol13;
	}
	public Long getMenorCol14() {
		return menorCol14;
	}
	public void setMenorCol14(Long menorCol14) {
		this.menorCol14 = menorCol14;
	}
	public Long getMenorCol15() {
		return menorCol15;
	}
	public void setMenorCol15(Long menorCol15) {
		this.menorCol15 = menorCol15;
	}
	public Long getMenorCol16() {
		return menorCol16;
	}
	public void setMenorCol16(Long menorCol16) {
		this.menorCol16 = menorCol16;
	}
	public Long getMenorCol17() {
		return menorCol17;
	}
	public void setMenorCol17(Long menorCol17) {
		this.menorCol17 = menorCol17;
	}
	public Long getMenorCol18() {
		return menorCol18;
	}
	public void setMenorCol18(Long menorCol18) {
		this.menorCol18 = menorCol18;
	}
	public Long getMayorCol1() {
		return mayorCol1;
	}
	public void setMayorCol1(Long mayorCol1) {
		this.mayorCol1 = mayorCol1;
	}
	public Long getMayorCol2() {
		return mayorCol2;
	}
	public void setMayorCol2(Long mayorCol2) {
		this.mayorCol2 = mayorCol2;
	}
	public Long getMayorCol3() {
		return mayorCol3;
	}
	public void setMayorCol3(Long mayorCol3) {
		this.mayorCol3 = mayorCol3;
	}
	public Long getMayorCol4() {
		return mayorCol4;
	}
	public void setMayorCol4(Long mayorCol4) {
		this.mayorCol4 = mayorCol4;
	}
	public Long getMayorCol5() {
		return mayorCol5;
	}
	public void setMayorCol5(Long mayorCol5) {
		this.mayorCol5 = mayorCol5;
	}
	public Long getMayorCol6() {
		return mayorCol6;
	}
	public void setMayorCol6(Long mayorCol6) {
		this.mayorCol6 = mayorCol6;
	}
	public Long getMayorCol7() {
		return mayorCol7;
	}
	public void setMayorCol7(Long mayorCol7) {
		this.mayorCol7 = mayorCol7;
	}
	public Long getMayorCol8() {
		return mayorCol8;
	}
	public void setMayorCol8(Long mayorCol8) {
		this.mayorCol8 = mayorCol8;
	}
	public Long getMayorCol9() {
		return mayorCol9;
	}
	public void setMayorCol9(Long mayorCol9) {
		this.mayorCol9 = mayorCol9;
	}
	public Long getMayorCol10() {
		return mayorCol10;
	}
	public void setMayorCol10(Long mayorCol10) {
		this.mayorCol10 = mayorCol10;
	}
	public Long getMayorCol11() {
		return mayorCol11;
	}
	public void setMayorCol11(Long mayorCol11) {
		this.mayorCol11 = mayorCol11;
	}
	public Long getMayorCol12() {
		return mayorCol12;
	}
	public void setMayorCol12(Long mayorCol12) {
		this.mayorCol12 = mayorCol12;
	}
	public Long getMayorCol13() {
		return mayorCol13;
	}
	public void setMayorCol13(Long mayorCol13) {
		this.mayorCol13 = mayorCol13;
	}
	public Long getMayorCol14() {
		return mayorCol14;
	}
	public void setMayorCol14(Long mayorCol14) {
		this.mayorCol14 = mayorCol14;
	}
	public Long getMayorCol15() {
		return mayorCol15;
	}
	public void setMayorCol15(Long mayorCol15) {
		this.mayorCol15 = mayorCol15;
	}
	public Long getMayorCol16() {
		return mayorCol16;
	}
	public void setMayorCol16(Long mayorCol16) {
		this.mayorCol16 = mayorCol16;
	}
	public Long getMayorCol17() {
		return mayorCol17;
	}
	public void setMayorCol17(Long mayorCol17) {
		this.mayorCol17 = mayorCol17;
	}
	public Long getMayorCol18() {
		return mayorCol18;
	}
	public void setMayorCol18(Long mayorCol18) {
		this.mayorCol18 = mayorCol18;
	}
	public Long getMayorCol19() {
		return mayorCol19;
	}
	public void setMayorCol19(Long mayorCol19) {
		this.mayorCol19 = mayorCol19;
	}
	public Long getMayorCol20() {
		return mayorCol20;
	}
	public void setMayorCol20(Long mayorCol20) {
		this.mayorCol20 = mayorCol20;
	}
	public Long getMayorCol21() {
		return mayorCol21;
	}
	public void setMayorCol21(Long mayorCol21) {
		this.mayorCol21 = mayorCol21;
	}
	
}
