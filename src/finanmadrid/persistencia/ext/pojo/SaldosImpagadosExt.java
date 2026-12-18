package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.SaldosImpagados;


/**
 * SaldosImpagados entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class SaldosImpagadosExt extends SaldosImpagados {
	
	public enum CamposSaldosImpagados {
		ID_OPER("idOper"),
		SALDOS_IMPAGADOS("saldosImpagados"),
		RECIBOS_IMPAGADOS("recibosImpagados"),
		NUM_RECIBO_RIA("numReciboRia");
		
		String atributo;

		private CamposSaldosImpagados(String atributo) {
			this.atributo = atributo;
		}

		public String getAtributo() {
			return atributo;
		}

	} 

}