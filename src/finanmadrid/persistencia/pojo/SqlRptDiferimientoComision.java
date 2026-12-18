package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlRptDiferimientoComision implements Serializable {

	private Long   idOper;
	private String numero_contrato;
	private String cartera; 
	private String tipo_cartera; 
	private String estatus; 

	private String FECHA_ACTIVACION; 
	private String FECHA_VENCIMIENTO_ACT; 
	private Long tiempo_de_gracia; 
	private String CUANDO_ES_SU_PROXIMO_EXIGIBLE; 

	private Double INSOLUTO_1er_MES; 
	private Double INSOLUTO_2do_MES; 
	private Double INSOLUTO_3er_MES; 
	private Double INSOLUTO_4to_MES; 
	private Double INSOLUTO_5to_MES;
	private Double INSOLUTO_6to_MES;
	
	
	private Double INTERES_PRIMER; 
	private Double INTERES_SEGUNDO; 
	private Double INTERES_TERCER; 
	private Double INTERES_CUARTO; 
	private Double INTERES_QUINTO;
	private Double INTERES_SEXTO;
	
	private Double IVA_INTERES_PRIMER; 
	private Double IVA_INTERES_SEGUNDO; 
	private Double IVA_INTERES_TERCER; 
	private Double IVA_INTERES_CUARTO; 
	private Double IVA_INTERES_QUINTO; 
	private Double IVA_INTERES_SEXTO; 
	
	private Double interes; 
	
	private Double INTERES_DIFERIDO_COBRADO;
	private Double IVA_DIFERIDO_COBRADO;
	private Double interes_vigente_no_exi;
	private Double interes_vigente_exi;
	private Double TRASPS_INTERES_EXIGIBLE_VIGENTE;
	private Double interes_vencido_no_exi;
	private Double interes_vencido_exi;
	private Double TRASPS_INTERES_EXIGIBLE_VENCIDO;
	private Double iva_vigente_no_exi;
	private Double iva_vigente_exi;
	private Double TRASPS_IVA_EXIGIBLE_VIGENTE;
	private Double iva_vencido_no_exi;
	private Double iva_vencido_exi;
	private Double TRASPS_IVA_EXIGIBLE_VENCIDO;
	
	public Double getINSOLUTO_5to_MES() {
		return INSOLUTO_5to_MES;
	}
	public void setINSOLUTO_5to_MES(Double iNSOLUTO_5toMES) {
		INSOLUTO_5to_MES = iNSOLUTO_5toMES;
	}
	public Double getINSOLUTO_6to_MES() {
		return INSOLUTO_6to_MES;
	}
	public void setINSOLUTO_6to_MES(Double iNSOLUTO_6toMES) {
		INSOLUTO_6to_MES = iNSOLUTO_6toMES;
	}
	public Double getINTERES_QUINTO() {
		return INTERES_QUINTO;
	}
	public void setINTERES_QUINTO(Double iNTERESQUINTO) {
		INTERES_QUINTO = iNTERESQUINTO;
	}
	public Double getINTERES_SEXTO() {
		return INTERES_SEXTO;
	}
	public void setINTERES_SEXTO(Double iNTERESSEXTO) {
		INTERES_SEXTO = iNTERESSEXTO;
	}
	public Double getIVA_INTERES_QUINTO() {
		return IVA_INTERES_QUINTO;
	}
	public void setIVA_INTERES_QUINTO(Double iVAINTERESQUINTO) {
		IVA_INTERES_QUINTO = iVAINTERESQUINTO;
	}
	public Double getIVA_INTERES_SEXTO() {
		return IVA_INTERES_SEXTO;
	}
	public void setIVA_INTERES_SEXTO(Double iVAINTERESSEXTO) {
		IVA_INTERES_SEXTO = iVAINTERESSEXTO;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumero_contrato() {
		return numero_contrato;
	}
	public void setNumero_contrato(String numeroContrato) {
		numero_contrato = numeroContrato;
	}
	public String getCartera() {
		return cartera;
	}
	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	public String getTipo_cartera() {
		return tipo_cartera;
	}
	public void setTipo_cartera(String tipoCartera) {
		tipo_cartera = tipoCartera;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getFECHA_ACTIVACION() {
		return FECHA_ACTIVACION;
	}
	public void setFECHA_ACTIVACION(String fECHAACTIVACION) {
		FECHA_ACTIVACION = fECHAACTIVACION;
	}
	public String getFECHA_VENCIMIENTO_ACT() {
		return FECHA_VENCIMIENTO_ACT;
	}
	public void setFECHA_VENCIMIENTO_ACT(String fECHAVENCIMIENTOACT) {
		FECHA_VENCIMIENTO_ACT = fECHAVENCIMIENTOACT;
	}
	public Long getTiempo_de_gracia() {
		return tiempo_de_gracia;
	}
	public void setTiempo_de_gracia(Long tiempoDeGracia) {
		tiempo_de_gracia = tiempoDeGracia;
	}
	public String getCUANDO_ES_SU_PROXIMO_EXIGIBLE() {
		return CUANDO_ES_SU_PROXIMO_EXIGIBLE;
	}
	public void setCUANDO_ES_SU_PROXIMO_EXIGIBLE(String cUANDOESSUPROXIMOEXIGIBLE) {
		CUANDO_ES_SU_PROXIMO_EXIGIBLE = cUANDOESSUPROXIMOEXIGIBLE;
	}
	public Double getINSOLUTO_1er_MES() {
		return INSOLUTO_1er_MES;
	}
	public void setINSOLUTO_1er_MES(Double iNSOLUTO_1erMES) {
		INSOLUTO_1er_MES = iNSOLUTO_1erMES;
	}
	public Double getINSOLUTO_2do_MES() {
		return INSOLUTO_2do_MES;
	}
	public void setINSOLUTO_2do_MES(Double iNSOLUTO_2doMES) {
		INSOLUTO_2do_MES = iNSOLUTO_2doMES;
	}
	public Double getINSOLUTO_3er_MES() {
		return INSOLUTO_3er_MES;
	}
	public void setINSOLUTO_3er_MES(Double iNSOLUTO_3erMES) {
		INSOLUTO_3er_MES = iNSOLUTO_3erMES;
	}
	public Double getINSOLUTO_4to_MES() {
		return INSOLUTO_4to_MES;
	}
	public void setINSOLUTO_4to_MES(Double iNSOLUTO_4toMES) {
		INSOLUTO_4to_MES = iNSOLUTO_4toMES;
	}
	public Double getINTERES_PRIMER() {
		return INTERES_PRIMER;
	}
	public void setINTERES_PRIMER(Double iNTERESPRIMER) {
		INTERES_PRIMER = iNTERESPRIMER;
	}
	public Double getINTERES_SEGUNDO() {
		return INTERES_SEGUNDO;
	}
	public void setINTERES_SEGUNDO(Double iNTERESSEGUNDO) {
		INTERES_SEGUNDO = iNTERESSEGUNDO;
	}
	public Double getINTERES_TERCER() {
		return INTERES_TERCER;
	}
	public void setINTERES_TERCER(Double iNTERESTERCER) {
		INTERES_TERCER = iNTERESTERCER;
	}
	public Double getINTERES_CUARTO() {
		return INTERES_CUARTO;
	}
	public void setINTERES_CUARTO(Double iNTERESCUARTO) {
		INTERES_CUARTO = iNTERESCUARTO;
	}
	public Double getIVA_INTERES_PRIMER() {
		return IVA_INTERES_PRIMER;
	}
	public void setIVA_INTERES_PRIMER(Double iVAINTERESPRIMER) {
		IVA_INTERES_PRIMER = iVAINTERESPRIMER;
	}
	public Double getIVA_INTERES_SEGUNDO() {
		return IVA_INTERES_SEGUNDO;
	}
	public void setIVA_INTERES_SEGUNDO(Double iVAINTERESSEGUNDO) {
		IVA_INTERES_SEGUNDO = iVAINTERESSEGUNDO;
	}
	public Double getIVA_INTERES_TERCER() {
		return IVA_INTERES_TERCER;
	}
	public void setIVA_INTERES_TERCER(Double iVAINTERESTERCER) {
		IVA_INTERES_TERCER = iVAINTERESTERCER;
	}
	public Double getIVA_INTERES_CUARTO() {
		return IVA_INTERES_CUARTO;
	}
	public void setIVA_INTERES_CUARTO(Double iVAINTERESCUARTO) {
		IVA_INTERES_CUARTO = iVAINTERESCUARTO;
	}
	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Double getINTERES_DIFERIDO_COBRADO() {
		return INTERES_DIFERIDO_COBRADO;
	}
	public void setINTERES_DIFERIDO_COBRADO(Double iNTERESDIFERIDOCOBRADO) {
		INTERES_DIFERIDO_COBRADO = iNTERESDIFERIDOCOBRADO;
	}
	public Double getIVA_DIFERIDO_COBRADO() {
		return IVA_DIFERIDO_COBRADO;
	}
	public void setIVA_DIFERIDO_COBRADO(Double iVADIFERIDOCOBRADO) {
		IVA_DIFERIDO_COBRADO = iVADIFERIDOCOBRADO;
	}
	public Double getInteres_vigente_no_exi() {
		return interes_vigente_no_exi;
	}
	public void setInteres_vigente_no_exi(Double interesVigenteNoExi) {
		interes_vigente_no_exi = interesVigenteNoExi;
	}
	public Double getInteres_vigente_exi() {
		return interes_vigente_exi;
	}
	public void setInteres_vigente_exi(Double interesVigenteExi) {
		interes_vigente_exi = interesVigenteExi;
	}
	public Double getTRASPS_INTERES_EXIGIBLE_VIGENTE() {
		return TRASPS_INTERES_EXIGIBLE_VIGENTE;
	}
	public void setTRASPS_INTERES_EXIGIBLE_VIGENTE(
			Double tRASPSINTERESEXIGIBLEVIGENTE) {
		TRASPS_INTERES_EXIGIBLE_VIGENTE = tRASPSINTERESEXIGIBLEVIGENTE;
	}
	public Double getInteres_vencido_no_exi() {
		return interes_vencido_no_exi;
	}
	public void setInteres_vencido_no_exi(Double interesVencidoNoExi) {
		interes_vencido_no_exi = interesVencidoNoExi;
	}
	public Double getInteres_vencido_exi() {
		return interes_vencido_exi;
	}
	public void setInteres_vencido_exi(Double interesVencidoExi) {
		interes_vencido_exi = interesVencidoExi;
	}
	public Double getTRASPS_INTERES_EXIGIBLE_VENCIDO() {
		return TRASPS_INTERES_EXIGIBLE_VENCIDO;
	}
	public void setTRASPS_INTERES_EXIGIBLE_VENCIDO(
			Double tRASPSINTERESEXIGIBLEVENCIDO) {
		TRASPS_INTERES_EXIGIBLE_VENCIDO = tRASPSINTERESEXIGIBLEVENCIDO;
	}
	public Double getIva_vigente_no_exi() {
		return iva_vigente_no_exi;
	}
	public void setIva_vigente_no_exi(Double ivaVigenteNoExi) {
		iva_vigente_no_exi = ivaVigenteNoExi;
	}
	public Double getIva_vigente_exi() {
		return iva_vigente_exi;
	}
	public void setIva_vigente_exi(Double ivaVigenteExi) {
		iva_vigente_exi = ivaVigenteExi;
	}
	public Double getTRASPS_IVA_EXIGIBLE_VIGENTE() {
		return TRASPS_IVA_EXIGIBLE_VIGENTE;
	}
	public void setTRASPS_IVA_EXIGIBLE_VIGENTE(Double tRASPSIVAEXIGIBLEVIGENTE) {
		TRASPS_IVA_EXIGIBLE_VIGENTE = tRASPSIVAEXIGIBLEVIGENTE;
	}
	public Double getIva_vencido_no_exi() {
		return iva_vencido_no_exi;
	}
	public void setIva_vencido_no_exi(Double ivaVencidoNoExi) {
		iva_vencido_no_exi = ivaVencidoNoExi;
	}
	public Double getIva_vencido_exi() {
		return iva_vencido_exi;
	}
	public void setIva_vencido_exi(Double ivaVencidoExi) {
		iva_vencido_exi = ivaVencidoExi;
	}
	public Double getTRASPS_IVA_EXIGIBLE_VENCIDO() {
		return TRASPS_IVA_EXIGIBLE_VENCIDO;
	}
	public void setTRASPS_IVA_EXIGIBLE_VENCIDO(Double tRASPSIVAEXIGIBLEVENCIDO) {
		TRASPS_IVA_EXIGIBLE_VENCIDO = tRASPSIVAEXIGIBLEVENCIDO;
	}

}
