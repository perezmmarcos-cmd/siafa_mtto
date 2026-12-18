package finanmadrid.forms.comision;

import finanmadrid.forms.BaseForm;

public class BaremoForm extends BaseForm{
	
	private Double desde1;
	private Double desde2;
	private Double desde3;
	private Double desde4;
	private Double desde5;
	private Double desde6;
	private Double desde7;
	private Double desde8;
	private Double desde9;
	private Double desde10;
	
	private Double hasta1;
	private Double hasta2;
	private Double hasta3;
	private Double hasta4;
	private Double hasta5;
	private Double hasta6;
	private Double hasta7;
	private Double hasta8;
	private Double hasta9;
	private Double hasta10;
	
	private Double porcentaje1;
	private Double porcentaje2;
	private Double porcentaje3;
	private Double porcentaje4;
	private Double porcentaje5;
	private Double porcentaje6;
	private Double porcentaje7;
	private Double porcentaje8;
	private Double porcentaje9;
	private Double porcentaje10;
	
	private Double sueldoFijoA1;
	private Double sueldoFijoA2;
	private Double sueldoFijoA3;
	private Double sueldoFijoA4;
	private Double sueldoFijoA5;
	private Double sueldoFijoA6;
	private Double sueldoFijoA7;
	private Double sueldoFijoA8;
	private Double sueldoFijoA9;
	
	private Double sueldoFijoB1;
	private Double sueldoFijoB2;
	private Double sueldoFijoB3;
	private Double sueldoFijoB4;
	private Double sueldoFijoB5;
	private Double sueldoFijoB6;
	private Double sueldoFijoB7;
	private Double sueldoFijoB8;
	private Double sueldoFijoB9;
	
	private Double complemento1;
	private Double complemento2;
	private Double complemento3;
	private Double complemento4;
	private Double complemento5;
	private Double complemento6;
	private Double complemento7;
	private Double complemento8;
	private Double complemento9;
	
	private Double hastaB1;
	private Double hastaB2;
	private Double hastaB3;
	private Double hastaB4;
	private Double hastaB5;
	private Double hastaB6;
	private Double hastaB7;
	private Double hastaB8;
	private Double hastaB9;
	private Double hastaB10;
	
	private Double gasolina1;
	private Double gasolina2;
	private Double gasolina3;
	private Double gasolina4;
	private Double gasolina5;
	private Double gasolina6;
	private Double gasolina7;
	private Double gasolina8;
	private Double gasolina9;
	
	private String oficina1;
	private String oficina2;
	private String oficina3;
	private String oficina4;
	private String oficina5;
	private String oficina6;
	private String oficina7;
	private String oficina8;
	private String oficina9;
	
	
	private Double incentivoTrimestral1;
	private Double incentivoTrimestral2;
	private Double incentivoTrimestral3;
	private Double incentivoTrimestral4;
	private Double incentivoTrimestral5;
	
	private Double gasolinaMes1;
	private Double gasolinaMes2;
	private Double gasolinaMes3;
	private Double gasolinaMes4;
	private Double gasolinaMes5;
	
	private Double asesores;
	private Double coordinadores;
	
	private String usuario;
	private String password;
	
	private String periodoActivoImporteFinanciado;
	private String periodoActivoOperaciones;
	private String periodoActivoLocalizadores;
	private String periodoActivoGarantiaEstetica;
	private String periodoActivoBeneficia;
	
	private String mensajeExitoPantalla;
	
	private String fechaInicial;
	private String fechaFinal;
	private Double presupuestoVariable;

	private Double porcentajePenetracion1;
	private Double porcentajePenetracion2;
	private Double porcentajePenetracion3;
	private Double porcentajePenetracion4;
	private Double porcentajePenetracion5;
	
	private Double porcentajePenetracionB1;
	private Double porcentajePenetracionB2;
	private Double porcentajePenetracionB3;
	private Double porcentajePenetracionB4;
	private Double porcentajePenetracionB5;
	
	private String porcentajePeriodo;
	private String coordinaPeriodo;
	private String directPeriodo;
	
	
	public String getPorcentajePeriodo() {
		return porcentajePeriodo;
	}
	public void setPorcentajePeriodo(String porcentajePeriodo) {
		this.porcentajePeriodo = porcentajePeriodo;
	}
	public String getCoordinaPeriodo() {
		return coordinaPeriodo;
	}
	public void setCoordinaPeriodo(String coordinaPeriodo) {
		this.coordinaPeriodo = coordinaPeriodo;
	}
	public String getDirectPeriodo() {
		return directPeriodo;
	}
	public void setDirectPeriodo(String directPeriodo) {
		this.directPeriodo = directPeriodo;
	}
	public Double getIncentivoTrimestral1() {
		return incentivoTrimestral1;
	}
	public void setIncentivoTrimestral1(Double incentivoTrimestral1) {
		this.incentivoTrimestral1 = incentivoTrimestral1;
	}
	public Double getIncentivoTrimestral2() {
		return incentivoTrimestral2;
	}
	public void setIncentivoTrimestral2(Double incentivoTrimestral2) {
		this.incentivoTrimestral2 = incentivoTrimestral2;
	}
	public Double getIncentivoTrimestral3() {
		return incentivoTrimestral3;
	}
	public void setIncentivoTrimestral3(Double incentivoTrimestral3) {
		this.incentivoTrimestral3 = incentivoTrimestral3;
	}
	public Double getIncentivoTrimestral4() {
		return incentivoTrimestral4;
	}
	public void setIncentivoTrimestral4(Double incentivoTrimestral4) {
		this.incentivoTrimestral4 = incentivoTrimestral4;
	}
	public Double getIncentivoTrimestral5() {
		return incentivoTrimestral5;
	}
	public void setIncentivoTrimestral5(Double incentivoTrimestral5) {
		this.incentivoTrimestral5 = incentivoTrimestral5;
	}
	public Double getGasolinaMes1() {
		return gasolinaMes1;
	}
	public void setGasolinaMes1(Double gasolinaMes1) {
		this.gasolinaMes1 = gasolinaMes1;
	}
	public Double getGasolinaMes2() {
		return gasolinaMes2;
	}
	public void setGasolinaMes2(Double gasolinaMes2) {
		this.gasolinaMes2 = gasolinaMes2;
	}
	public Double getGasolinaMes3() {
		return gasolinaMes3;
	}
	public void setGasolinaMes3(Double gasolinaMes3) {
		this.gasolinaMes3 = gasolinaMes3;
	}
	public Double getGasolinaMes4() {
		return gasolinaMes4;
	}
	public void setGasolinaMes4(Double gasolinaMes4) {
		this.gasolinaMes4 = gasolinaMes4;
	}
	
	public Double getGasolinaMes5() {
		return gasolinaMes5;
	}
	public void setGasolinaMes5(Double gasolinaMes5) {
		this.gasolinaMes5 = gasolinaMes5;
	}
	public Double getPorcentajePenetracion1() {
		return porcentajePenetracion1;
	}
	public void setPorcentajePenetracion1(Double porcentajePenetracion1) {
		this.porcentajePenetracion1 = porcentajePenetracion1;
	}
	public Double getPorcentajePenetracion2() {
		return porcentajePenetracion2;
	}
	public void setPorcentajePenetracion2(Double porcentajePenetracion2) {
		this.porcentajePenetracion2 = porcentajePenetracion2;
	}
	public Double getPorcentajePenetracion3() {
		return porcentajePenetracion3;
	}
	public void setPorcentajePenetracion3(Double porcentajePenetracion3) {
		this.porcentajePenetracion3 = porcentajePenetracion3;
	}
	public Double getPorcentajePenetracion4() {
		return porcentajePenetracion4;
	}
	public void setPorcentajePenetracion4(Double porcentajePenetracion4) {
		this.porcentajePenetracion4 = porcentajePenetracion4;
	}
	public Double getPorcentajePenetracion5() {
		return porcentajePenetracion5;
	}
	public void setPorcentajePenetracion5(Double porcentajePenetracion5) {
		this.porcentajePenetracion5 = porcentajePenetracion5;
	}
	public Double getPorcentajePenetracionB1() {
		return porcentajePenetracionB1;
	}
	public void setPorcentajePenetracionB1(Double porcentajePenetracionB1) {
		this.porcentajePenetracionB1 = porcentajePenetracionB1;
	}
	public Double getPorcentajePenetracionB2() {
		return porcentajePenetracionB2;
	}
	public void setPorcentajePenetracionB2(Double porcentajePenetracionB2) {
		this.porcentajePenetracionB2 = porcentajePenetracionB2;
	}
	public Double getPorcentajePenetracionB3() {
		return porcentajePenetracionB3;
	}
	public void setPorcentajePenetracionB3(Double porcentajePenetracionB3) {
		this.porcentajePenetracionB3 = porcentajePenetracionB3;
	}
	public Double getPorcentajePenetracionB4() {
		return porcentajePenetracionB4;
	}
	public void setPorcentajePenetracionB4(Double porcentajePenetracionB4) {
		this.porcentajePenetracionB4 = porcentajePenetracionB4;
	}
	public Double getPorcentajePenetracionB5() {
		return porcentajePenetracionB5;
	}
	public void setPorcentajePenetracionB5(Double porcentajePenetracionB5) {
		this.porcentajePenetracionB5 = porcentajePenetracionB5;
	}
	public String getOficina1() {
		return oficina1;
	}
	public void setOficina1(String oficina1) {
		this.oficina1 = oficina1;
	}
	public String getOficina2() {
		return oficina2;
	}
	public void setOficina2(String oficina2) {
		this.oficina2 = oficina2;
	}
	public String getOficina3() {
		return oficina3;
	}
	public void setOficina3(String oficina3) {
		this.oficina3 = oficina3;
	}
	public String getOficina4() {
		return oficina4;
	}
	public void setOficina4(String oficina4) {
		this.oficina4 = oficina4;
	}
	public String getOficina5() {
		return oficina5;
	}
	public void setOficina5(String oficina5) {
		this.oficina5 = oficina5;
	}
	public String getOficina6() {
		return oficina6;
	}
	public void setOficina6(String oficina6) {
		this.oficina6 = oficina6;
	}
	public String getOficina7() {
		return oficina7;
	}
	public void setOficina7(String oficina7) {
		this.oficina7 = oficina7;
	}
	public String getOficina8() {
		return oficina8;
	}
	public void setOficina8(String oficina8) {
		this.oficina8 = oficina8;
	}
	public String getOficina9() {
		return oficina9;
	}
	public void setOficina9(String oficina9) {
		this.oficina9 = oficina9;
	}
	public Double getPresupuestoVariable() {
		return presupuestoVariable;
	}
	public void setPresupuestoVariable(Double presupuestoVariable) {
		this.presupuestoVariable = presupuestoVariable;
	}
	public String getFechaInicial() {
		return fechaInicial;
	}
	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}
	public String getFechaFinal() {
		return fechaFinal;
	}
	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	public String getPeriodoActivoImporteFinanciado() {
		return periodoActivoImporteFinanciado;
	}
	public void setPeriodoActivoImporteFinanciado(
			String periodoActivoImporteFinanciado) {
		this.periodoActivoImporteFinanciado = periodoActivoImporteFinanciado;
	}
	public String getPeriodoActivoOperaciones() {
		return periodoActivoOperaciones;
	}
	public void setPeriodoActivoOperaciones(String periodoActivoOperaciones) {
		this.periodoActivoOperaciones = periodoActivoOperaciones;
	}
	public String getPeriodoActivoLocalizadores() {
		return periodoActivoLocalizadores;
	}
	public void setPeriodoActivoLocalizadores(String periodoActivoLocalizadores) {
		this.periodoActivoLocalizadores = periodoActivoLocalizadores;
	}
	public String getPeriodoActivoGarantiaEstetica() {
		return periodoActivoGarantiaEstetica;
	}
	public void setPeriodoActivoGarantiaEstetica(
			String periodoActivoGarantiaEstetica) {
		this.periodoActivoGarantiaEstetica = periodoActivoGarantiaEstetica;
	}
	public String getPeriodoActivoBeneficia() {
		return periodoActivoBeneficia;
	}
	public void setPeriodoActivoBeneficia(String periodoActivoBeneficia) {
		this.periodoActivoBeneficia = periodoActivoBeneficia;
	}
	public String getMensajeExitoPantalla() {
		return mensajeExitoPantalla;
	}
	public void setMensajeExitoPantalla(String mensajeExitoPantalla) {
		this.mensajeExitoPantalla = mensajeExitoPantalla;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Double getAsesores() {
		return asesores;
	}
	public void setAsesores(Double asesores) {
		this.asesores = asesores;
	}
	public Double getCoordinadores() {
		return coordinadores;
	}
	public void setCoordinadores(Double coordinadores) {
		this.coordinadores = coordinadores;
	}
	public Double getSueldoFijoA1() {
		return sueldoFijoA1;
	}
	public void setSueldoFijoA1(Double sueldoFijoA1) {
		this.sueldoFijoA1 = sueldoFijoA1;
	}
	public Double getSueldoFijoA2() {
		return sueldoFijoA2;
	}
	public void setSueldoFijoA2(Double sueldoFijoA2) {
		this.sueldoFijoA2 = sueldoFijoA2;
	}
	public Double getSueldoFijoA3() {
		return sueldoFijoA3;
	}
	public void setSueldoFijoA3(Double sueldoFijoA3) {
		this.sueldoFijoA3 = sueldoFijoA3;
	}
	public Double getSueldoFijoA4() {
		return sueldoFijoA4;
	}
	public void setSueldoFijoA4(Double sueldoFijoA4) {
		this.sueldoFijoA4 = sueldoFijoA4;
	}
	public Double getSueldoFijoA5() {
		return sueldoFijoA5;
	}
	public void setSueldoFijoA5(Double sueldoFijoA5) {
		this.sueldoFijoA5 = sueldoFijoA5;
	}
	public Double getSueldoFijoA6() {
		return sueldoFijoA6;
	}
	public void setSueldoFijoA6(Double sueldoFijoA6) {
		this.sueldoFijoA6 = sueldoFijoA6;
	}
	public Double getSueldoFijoA7() {
		return sueldoFijoA7;
	}
	public void setSueldoFijoA7(Double sueldoFijoA7) {
		this.sueldoFijoA7 = sueldoFijoA7;
	}
	public Double getSueldoFijoA8() {
		return sueldoFijoA8;
	}
	public void setSueldoFijoA8(Double sueldoFijoA8) {
		this.sueldoFijoA8 = sueldoFijoA8;
	}
	public Double getSueldoFijoA9() {
		return sueldoFijoA9;
	}
	public void setSueldoFijoA9(Double sueldoFijoA9) {
		this.sueldoFijoA9 = sueldoFijoA9;
	}
	public Double getSueldoFijoB1() {
		return sueldoFijoB1;
	}
	public void setSueldoFijoB1(Double sueldoFijoB1) {
		this.sueldoFijoB1 = sueldoFijoB1;
	}
	public Double getSueldoFijoB2() {
		return sueldoFijoB2;
	}
	public void setSueldoFijoB2(Double sueldoFijoB2) {
		this.sueldoFijoB2 = sueldoFijoB2;
	}
	public Double getSueldoFijoB3() {
		return sueldoFijoB3;
	}
	public void setSueldoFijoB3(Double sueldoFijoB3) {
		this.sueldoFijoB3 = sueldoFijoB3;
	}
	public Double getSueldoFijoB4() {
		return sueldoFijoB4;
	}
	public void setSueldoFijoB4(Double sueldoFijoB4) {
		this.sueldoFijoB4 = sueldoFijoB4;
	}
	public Double getSueldoFijoB5() {
		return sueldoFijoB5;
	}
	public void setSueldoFijoB5(Double sueldoFijoB5) {
		this.sueldoFijoB5 = sueldoFijoB5;
	}
	public Double getSueldoFijoB6() {
		return sueldoFijoB6;
	}
	public void setSueldoFijoB6(Double sueldoFijoB6) {
		this.sueldoFijoB6 = sueldoFijoB6;
	}
	public Double getSueldoFijoB7() {
		return sueldoFijoB7;
	}
	public void setSueldoFijoB7(Double sueldoFijoB7) {
		this.sueldoFijoB7 = sueldoFijoB7;
	}
	public Double getSueldoFijoB8() {
		return sueldoFijoB8;
	}
	public void setSueldoFijoB8(Double sueldoFijoB8) {
		this.sueldoFijoB8 = sueldoFijoB8;
	}
	public Double getSueldoFijoB9() {
		return sueldoFijoB9;
	}
	public void setSueldoFijoB9(Double sueldoFijoB9) {
		this.sueldoFijoB9 = sueldoFijoB9;
	}
	public Double getComplemento1() {
		return complemento1;
	}
	public void setComplemento1(Double complemento1) {
		this.complemento1 = complemento1;
	}
	public Double getComplemento2() {
		return complemento2;
	}
	public void setComplemento2(Double complemento2) {
		this.complemento2 = complemento2;
	}
	public Double getComplemento3() {
		return complemento3;
	}
	public void setComplemento3(Double complemento3) {
		this.complemento3 = complemento3;
	}
	public Double getComplemento4() {
		return complemento4;
	}
	public void setComplemento4(Double complemento4) {
		this.complemento4 = complemento4;
	}
	public Double getComplemento5() {
		return complemento5;
	}
	public void setComplemento5(Double complemento5) {
		this.complemento5 = complemento5;
	}
	public Double getComplemento6() {
		return complemento6;
	}
	public void setComplemento6(Double complemento6) {
		this.complemento6 = complemento6;
	}
	public Double getComplemento7() {
		return complemento7;
	}
	public void setComplemento7(Double complemento7) {
		this.complemento7 = complemento7;
	}
	public Double getComplemento8() {
		return complemento8;
	}
	public void setComplemento8(Double complemento8) {
		this.complemento8 = complemento8;
	}
	public Double getComplemento9() {
		return complemento9;
	}
	public void setComplemento9(Double complemento9) {
		this.complemento9 = complemento9;
	}
	public Double getGasolina1() {
		return gasolina1;
	}
	public void setGasolina1(Double gasolina1) {
		this.gasolina1 = gasolina1;
	}
	public Double getGasolina2() {
		return gasolina2;
	}
	public void setGasolina2(Double gasolina2) {
		this.gasolina2 = gasolina2;
	}
	public Double getGasolina3() {
		return gasolina3;
	}
	public void setGasolina3(Double gasolina3) {
		this.gasolina3 = gasolina3;
	}
	public Double getGasolina4() {
		return gasolina4;
	}
	public void setGasolina4(Double gasolina4) {
		this.gasolina4 = gasolina4;
	}
	public Double getGasolina5() {
		return gasolina5;
	}
	public void setGasolina5(Double gasolina5) {
		this.gasolina5 = gasolina5;
	}
	public Double getGasolina6() {
		return gasolina6;
	}
	public void setGasolina6(Double gasolina6) {
		this.gasolina6 = gasolina6;
	}
	public Double getGasolina7() {
		return gasolina7;
	}
	public void setGasolina7(Double gasolina7) {
		this.gasolina7 = gasolina7;
	}
	public Double getGasolina8() {
		return gasolina8;
	}
	public void setGasolina8(Double gasolina8) {
		this.gasolina8 = gasolina8;
	}
	public Double getGasolina9() {
		return gasolina9;
	}
	public void setGasolina9(Double gasolina9) {
		this.gasolina9 = gasolina9;
	}
	public Double getDesde1() {
		return desde1;
	}
	public void setDesde1(Double desde1) {
		this.desde1 = desde1;
	}
	public Double getDesde2() {
		return desde2;
	}
	public void setDesde2(Double desde2) {
		this.desde2 = desde2;
	}
	public Double getDesde3() {
		return desde3;
	}
	public void setDesde3(Double desde3) {
		this.desde3 = desde3;
	}
	public Double getDesde4() {
		return desde4;
	}
	public void setDesde4(Double desde4) {
		this.desde4 = desde4;
	}
	public Double getDesde5() {
		return desde5;
	}
	public void setDesde5(Double desde5) {
		this.desde5 = desde5;
	}
	public Double getDesde6() {
		return desde6;
	}
	public void setDesde6(Double desde6) {
		this.desde6 = desde6;
	}
	public Double getDesde7() {
		return desde7;
	}
	public void setDesde7(Double desde7) {
		this.desde7 = desde7;
	}
	public Double getDesde8() {
		return desde8;
	}
	public void setDesde8(Double desde8) {
		this.desde8 = desde8;
	}
	public Double getDesde9() {
		return desde9;
	}
	public void setDesde9(Double desde9) {
		this.desde9 = desde9;
	}
	public Double getHasta1() {
		return hasta1;
	}
	public void setHasta1(Double hasta1) {
		this.hasta1 = hasta1;
	}
	public Double getHasta2() {
		return hasta2;
	}
	public void setHasta2(Double hasta2) {
		this.hasta2 = hasta2;
	}
	public Double getHasta3() {
		return hasta3;
	}
	public void setHasta3(Double hasta3) {
		this.hasta3 = hasta3;
	}
	public Double getHasta4() {
		return hasta4;
	}
	public void setHasta4(Double hasta4) {
		this.hasta4 = hasta4;
	}
	public Double getHasta5() {
		return hasta5;
	}
	public void setHasta5(Double hasta5) {
		this.hasta5 = hasta5;
	}
	public Double getHasta6() {
		return hasta6;
	}
	public void setHasta6(Double hasta6) {
		this.hasta6 = hasta6;
	}
	public Double getHasta7() {
		return hasta7;
	}
	public void setHasta7(Double hasta7) {
		this.hasta7 = hasta7;
	}
	public Double getHasta8() {
		return hasta8;
	}
	public void setHasta8(Double hasta8) {
		this.hasta8 = hasta8;
	}
	public Double getHasta9() {
		return hasta9;
	}
	public void setHasta9(Double hasta9) {
		this.hasta9 = hasta9;
	}
	public Double getPorcentaje1() {
		return porcentaje1;
	}
	public void setPorcentaje1(Double porcentaje1) {
		this.porcentaje1 = porcentaje1;
	}
	public Double getPorcentaje2() {
		return porcentaje2;
	}
	public void setPorcentaje2(Double porcentaje2) {
		this.porcentaje2 = porcentaje2;
	}
	public Double getPorcentaje3() {
		return porcentaje3;
	}
	public void setPorcentaje3(Double porcentaje3) {
		this.porcentaje3 = porcentaje3;
	}
	public Double getPorcentaje4() {
		return porcentaje4;
	}
	public void setPorcentaje4(Double porcentaje4) {
		this.porcentaje4 = porcentaje4;
	}
	public Double getPorcentaje5() {
		return porcentaje5;
	}
	public void setPorcentaje5(Double porcentaje5) {
		this.porcentaje5 = porcentaje5;
	}
	public Double getPorcentaje6() {
		return porcentaje6;
	}
	public void setPorcentaje6(Double porcentaje6) {
		this.porcentaje6 = porcentaje6;
	}
	public Double getPorcentaje7() {
		return porcentaje7;
	}
	public void setPorcentaje7(Double porcentaje7) {
		this.porcentaje7 = porcentaje7;
	}
	public Double getPorcentaje8() {
		return porcentaje8;
	}
	public void setPorcentaje8(Double porcentaje8) {
		this.porcentaje8 = porcentaje8;
	}
	public Double getPorcentaje9() {
		return porcentaje9;
	}
	public void setPorcentaje9(Double porcentaje9) {
		this.porcentaje9 = porcentaje9;
	}
	public Double getDesde10() {
		return desde10;
	}
	public void setDesde10(Double desde10) {
		this.desde10 = desde10;
	}
	public Double getHasta10() {
		return hasta10;
	}
	public void setHasta10(Double hasta10) {
		this.hasta10 = hasta10;
	}
	public Double getPorcentaje10() {
		return porcentaje10;
	}
	public void setPorcentaje10(Double porcentaje10) {
		this.porcentaje10 = porcentaje10;
	}
	public Double getHastaB1() {
		return hastaB1;
	}
	public void setHastaB1(Double hastaB1) {
		this.hastaB1 = hastaB1;
	}
	public Double getHastaB2() {
		return hastaB2;
	}
	public void setHastaB2(Double hastaB2) {
		this.hastaB2 = hastaB2;
	}
	public Double getHastaB3() {
		return hastaB3;
	}
	public void setHastaB3(Double hastaB3) {
		this.hastaB3 = hastaB3;
	}
	public Double getHastaB4() {
		return hastaB4;
	}
	public void setHastaB4(Double hastaB4) {
		this.hastaB4 = hastaB4;
	}
	public Double getHastaB5() {
		return hastaB5;
	}
	public void setHastaB5(Double hastaB5) {
		this.hastaB5 = hastaB5;
	}
	public Double getHastaB6() {
		return hastaB6;
	}
	public void setHastaB6(Double hastaB6) {
		this.hastaB6 = hastaB6;
	}
	public Double getHastaB7() {
		return hastaB7;
	}
	public void setHastaB7(Double hastaB7) {
		this.hastaB7 = hastaB7;
	}
	public Double getHastaB8() {
		return hastaB8;
	}
	public void setHastaB8(Double hastaB8) {
		this.hastaB8 = hastaB8;
	}
	public Double getHastaB9() {
		return hastaB9;
	}
	public void setHastaB9(Double hastaB9) {
		this.hastaB9 = hastaB9;
	}
	public Double getHastaB10() {
		return hastaB10;
	}
	public void setHastaB10(Double hastaB10) {
		this.hastaB10 = hastaB10;
	}
	
	
}
