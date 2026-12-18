package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.VwInsolvencias;

/**
 * VwInsolvencias entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwInsolvenciasExt extends VwInsolvencias {
	public enum CamposVwInsolvencias {
		ID_OPER("idOper"),
		ULTIMO_PAGO("ultimoPago"),
		PORCENTAJE("porcentaje"),
		INSOLUTO("insoluto"),
		CODIGO_INSOLVENCIA("codigoInsolvencia"),
		DESCRIPCION_INSOLV("descripcionInsolv"),
		MONTO("monto"),
		SALDO_INSOLVENCIA("saldoInsolvencia"),
		MESES_VENCIMIENTO("mesesVencimiento"),
		CAPITAL_EXIGIBLE("capitalExigible"),
		CAPITAL_NO_EXIGIBLE("capitalNoExigible"),
		IVA("iva"),
		TIPO_PERSONA("tipoPersona"),
		STATUS("status"),
		IMPAGADOS("impagados");
		String atributo;

		private CamposVwInsolvencias(String atributo) {
			this.atributo = atributo;
		}

		public String getAtributo() {
			return atributo;
		}

	} 
	
}