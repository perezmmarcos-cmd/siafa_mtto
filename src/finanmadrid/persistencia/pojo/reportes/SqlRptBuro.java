package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 
 * 
 */
@SuppressWarnings("serial")
public class SqlRptBuro implements Serializable {

	String numContrato;
	String numero_cuentas;
	Date fecha_alta_buro;
	String bc_score; 
	Date fecha_apertura_ant;
	Long conteo_cuentas;
	Long numero_cuentas_abiertas;
	Long saldo_cuentas_abiertas;
	Long numero_cuentas_cerradas;
	Long numero_cuentas_automo;
	Long numero_cuentas_automo_abier;
	Long numero_cuentas_automo_cerra;
	Long numero_cuentas_arre;
	Long numero_cuentas_arre_abier;
	Long numero_cuentas_arre_cerra;
	Long numero_cuentas_hipo;
	Long numero_cuentas_hipo_abier;
	Long numero_cuentas_hipo_cerra;
	Long total_pagos_fijos;
	Long total_pagos_revolventes;
	Long total_cuentas_comunica;
	Double monto_otorgante;
	String tipo_otorgante; 
	Long consulta_ultimo_mes;
	Long conteo_ultimo_mes;
	Long consulta_ultimos_tres;
	Long consulta_ultimos_tres_abi;
	Long consulta_ultimos_doce;
	Long consulta_ultimos_doce_abi;
	Long conteo_consumidor_final;
	Long conteo_microfinancieras;
	Long conteo_servicios_generales;
	Long conteo_saldo_vencido;
	Long conteo_quitas;
	Long idProsOper;
	Double uso_revolventes;
	
	public SqlRptBuro() {
		super();
	}
	
	public SqlRptBuro(String numContrato, String numeroCuentas,
			Date fechaAltaBuro, String bcScore, Date fechaAperturaAnt,
			Long conteoCuentas, Long numeroCuentasAbiertas,
			Long saldoCuentasAbiertas, Long numeroCuentasCerradas,
			Long numeroCuentasAutomo, Long numeroCuentasAutomoAbier,
			Long numeroCuentasAutomoCerra, Long numeroCuentasArre,
			Long numeroCuentasArreAbier, Long numeroCuentasArreCerra,
			Long numeroCuentasHipo, Long numeroCuentasHipoAbier,
			Long numeroCuentasHipoCerra, Long totalPagosFijos,
			Long totalPagosRevolventes, Long totalCuentasComunica,
			Double montoOtorgante, String tipoOtorgante,
			Long consultaUltimoMes, Long conteoUltimoMes,
			Long consultaUltimosTres, Long consultaUltimosTresAbi,
			Long consultaUltimosDoce, Long consultaUltimosDoceAbi,
			Long conteoConsumidorFinal, Long conteoMicrofinancieras,
			Long conteoServiciosGenerales, Long conteoSaldoVencido,
			Long conteoQuitas, Long idProsOper, Double usoRevolventes) {
		super();
		this.numContrato = numContrato;
		numero_cuentas = numeroCuentas;
		fecha_alta_buro = fechaAltaBuro;
		bc_score = bcScore;
		fecha_apertura_ant = fechaAperturaAnt;
		conteo_cuentas = conteoCuentas;
		numero_cuentas_abiertas = numeroCuentasAbiertas;
		saldo_cuentas_abiertas = saldoCuentasAbiertas;
		numero_cuentas_cerradas = numeroCuentasCerradas;
		numero_cuentas_automo = numeroCuentasAutomo;
		numero_cuentas_automo_abier = numeroCuentasAutomoAbier;
		numero_cuentas_automo_cerra = numeroCuentasAutomoCerra;
		numero_cuentas_arre = numeroCuentasArre;
		numero_cuentas_arre_abier = numeroCuentasArreAbier;
		numero_cuentas_arre_cerra = numeroCuentasArreCerra;
		numero_cuentas_hipo = numeroCuentasHipo;
		numero_cuentas_hipo_abier = numeroCuentasHipoAbier;
		numero_cuentas_hipo_cerra = numeroCuentasHipoCerra;
		total_pagos_fijos = totalPagosFijos;
		total_pagos_revolventes = totalPagosRevolventes;
		total_cuentas_comunica = totalCuentasComunica;
		monto_otorgante = montoOtorgante;
		tipo_otorgante = tipoOtorgante;
		consulta_ultimo_mes = consultaUltimoMes;
		conteo_ultimo_mes = conteoUltimoMes;
		consulta_ultimos_tres = consultaUltimosTres;
		consulta_ultimos_tres_abi = consultaUltimosTresAbi;
		consulta_ultimos_doce = consultaUltimosDoce;
		consulta_ultimos_doce_abi = consultaUltimosDoceAbi;
		conteo_consumidor_final = conteoConsumidorFinal;
		conteo_microfinancieras = conteoMicrofinancieras;
		conteo_servicios_generales = conteoServiciosGenerales;
		conteo_saldo_vencido = conteoSaldoVencido;
		conteo_quitas = conteoQuitas;
		this.idProsOper = idProsOper;
		uso_revolventes = usoRevolventes;
	}





	public Double getUso_revolventes() {
		return uso_revolventes;
	}

	public void setUso_revolventes(Double usoRevolventes) {
		uso_revolventes = usoRevolventes;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Double getMonto_otorgante() {
		return monto_otorgante;
	}

	public void setMonto_otorgante(Double montoOtorgante) {
		monto_otorgante = montoOtorgante;
	}

	public String getTipo_otorgante() {
		return tipo_otorgante;
	}

	public void setTipo_otorgante(String tipoOtorgante) {
		tipo_otorgante = tipoOtorgante;
	}

	public String getNumContrato() {
		return numContrato;
	}

	public void setNumContrato(String numContrato) {
		this.numContrato = numContrato;
	}

	public String getNumero_cuentas() {
		return numero_cuentas;
	}

	public void setNumero_cuentas(String numeroCuentas) {
		numero_cuentas = numeroCuentas;
	}

	public Date getFecha_alta_buro() {
		return fecha_alta_buro;
	}

	public void setFecha_alta_buro(Date fechaAltaBuro) {
		fecha_alta_buro = fechaAltaBuro;
	}

	public String getBc_score() {
		return bc_score;
	}

	public void setBc_score(String bcScore) {
		bc_score = bcScore;
	}

	public Date getFecha_apertura_ant() {
		return fecha_apertura_ant;
	}

	public void setFecha_apertura_ant(Date fechaAperturaAnt) {
		fecha_apertura_ant = fechaAperturaAnt;
	}

	public Long getConteo_cuentas() {
		return conteo_cuentas;
	}

	public void setConteo_cuentas(Long conteoCuentas) {
		conteo_cuentas = conteoCuentas;
	}

	public Long getNumero_cuentas_abiertas() {
		return numero_cuentas_abiertas;
	}

	public void setNumero_cuentas_abiertas(Long numeroCuentasAbiertas) {
		numero_cuentas_abiertas = numeroCuentasAbiertas;
	}

	public Long getSaldo_cuentas_abiertas() {
		return saldo_cuentas_abiertas;
	}

	public void setSaldo_cuentas_abiertas(Long saldoCuentasAbiertas) {
		saldo_cuentas_abiertas = saldoCuentasAbiertas;
	}

	public Long getNumero_cuentas_cerradas() {
		return numero_cuentas_cerradas;
	}

	public void setNumero_cuentas_cerradas(Long numeroCuentasCerradas) {
		numero_cuentas_cerradas = numeroCuentasCerradas;
	}

	public Long getNumero_cuentas_automo() {
		return numero_cuentas_automo;
	}

	public void setNumero_cuentas_automo(Long numeroCuentasAutomo) {
		numero_cuentas_automo = numeroCuentasAutomo;
	}

	public Long getNumero_cuentas_automo_abier() {
		return numero_cuentas_automo_abier;
	}

	public void setNumero_cuentas_automo_abier(Long numeroCuentasAutomoAbier) {
		numero_cuentas_automo_abier = numeroCuentasAutomoAbier;
	}

	public Long getNumero_cuentas_automo_cerra() {
		return numero_cuentas_automo_cerra;
	}

	public void setNumero_cuentas_automo_cerra(Long numeroCuentasAutomoCerra) {
		numero_cuentas_automo_cerra = numeroCuentasAutomoCerra;
	}

	public Long getNumero_cuentas_arre() {
		return numero_cuentas_arre;
	}

	public void setNumero_cuentas_arre(Long numeroCuentasArre) {
		numero_cuentas_arre = numeroCuentasArre;
	}

	public Long getNumero_cuentas_arre_abier() {
		return numero_cuentas_arre_abier;
	}

	public void setNumero_cuentas_arre_abier(Long numeroCuentasArreAbier) {
		numero_cuentas_arre_abier = numeroCuentasArreAbier;
	}

	public Long getNumero_cuentas_arre_cerra() {
		return numero_cuentas_arre_cerra;
	}

	public void setNumero_cuentas_arre_cerra(Long numeroCuentasArreCerra) {
		numero_cuentas_arre_cerra = numeroCuentasArreCerra;
	}

	public Long getNumero_cuentas_hipo() {
		return numero_cuentas_hipo;
	}

	public void setNumero_cuentas_hipo(Long numeroCuentasHipo) {
		numero_cuentas_hipo = numeroCuentasHipo;
	}

	public Long getNumero_cuentas_hipo_abier() {
		return numero_cuentas_hipo_abier;
	}

	public void setNumero_cuentas_hipo_abier(Long numeroCuentasHipoAbier) {
		numero_cuentas_hipo_abier = numeroCuentasHipoAbier;
	}

	public Long getNumero_cuentas_hipo_cerra() {
		return numero_cuentas_hipo_cerra;
	}

	public void setNumero_cuentas_hipo_cerra(Long numeroCuentasHipoCerra) {
		numero_cuentas_hipo_cerra = numeroCuentasHipoCerra;
	}

	public Long getTotal_pagos_fijos() {
		return total_pagos_fijos;
	}

	public void setTotal_pagos_fijos(Long totalPagosFijos) {
		total_pagos_fijos = totalPagosFijos;
	}

	public Long getTotal_pagos_revolventes() {
		return total_pagos_revolventes;
	}

	public void setTotal_pagos_revolventes(Long totalPagosRevolventes) {
		total_pagos_revolventes = totalPagosRevolventes;
	}

	public Long getTotal_cuentas_comunica() {
		return total_cuentas_comunica;
	}

	public void setTotal_cuentas_comunica(Long totalCuentasComunica) {
		total_cuentas_comunica = totalCuentasComunica;
	}

	public Long getConsulta_ultimo_mes() {
		return consulta_ultimo_mes;
	}

	public void setConsulta_ultimo_mes(Long consultaUltimoMes) {
		consulta_ultimo_mes = consultaUltimoMes;
	}

	public Long getConteo_ultimo_mes() {
		return conteo_ultimo_mes;
	}

	public void setConteo_ultimo_mes(Long conteoUltimoMes) {
		conteo_ultimo_mes = conteoUltimoMes;
	}

	public Long getConsulta_ultimos_tres() {
		return consulta_ultimos_tres;
	}

	public void setConsulta_ultimos_tres(Long consultaUltimosTres) {
		consulta_ultimos_tres = consultaUltimosTres;
	}

	public Long getConsulta_ultimos_tres_abi() {
		return consulta_ultimos_tres_abi;
	}

	public void setConsulta_ultimos_tres_abi(Long consultaUltimosTresAbi) {
		consulta_ultimos_tres_abi = consultaUltimosTresAbi;
	}

	public Long getConsulta_ultimos_doce() {
		return consulta_ultimos_doce;
	}

	public void setConsulta_ultimos_doce(Long consultaUltimosDoce) {
		consulta_ultimos_doce = consultaUltimosDoce;
	}

	public Long getConsulta_ultimos_doce_abi() {
		return consulta_ultimos_doce_abi;
	}

	public void setConsulta_ultimos_doce_abi(Long consultaUltimosDoceAbi) {
		consulta_ultimos_doce_abi = consultaUltimosDoceAbi;
	}

	public Long getConteo_consumidor_final() {
		return conteo_consumidor_final;
	}

	public void setConteo_consumidor_final(Long conteoConsumidorFinal) {
		conteo_consumidor_final = conteoConsumidorFinal;
	}

	public Long getConteo_microfinancieras() {
		return conteo_microfinancieras;
	}

	public void setConteo_microfinancieras(Long conteoMicrofinancieras) {
		conteo_microfinancieras = conteoMicrofinancieras;
	}

	public Long getConteo_servicios_generales() {
		return conteo_servicios_generales;
	}

	public void setConteo_servicios_generales(Long conteoServiciosGenerales) {
		conteo_servicios_generales = conteoServiciosGenerales;
	}

	public Long getConteo_saldo_vencido() {
		return conteo_saldo_vencido;
	}

	public void setConteo_saldo_vencido(Long conteoSaldoVencido) {
		conteo_saldo_vencido = conteoSaldoVencido;
	}

	public Long getConteo_quitas() {
		return conteo_quitas;
	}

	public void setConteo_quitas(Long conteoQuitas) {
		conteo_quitas = conteoQuitas;
	}
	
	
	
	

	
}
