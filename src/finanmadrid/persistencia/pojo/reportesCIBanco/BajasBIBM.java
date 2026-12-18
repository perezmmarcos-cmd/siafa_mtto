package finanmadrid.persistencia.pojo.reportesCIBanco;


/***
 *  
 * @author MCHAVEZ
 * Actualización 26/04/2024
 * 
 **/
public class BajasBIBM {
	private String	folioContrato; 			// (1) - Folio del Contrato	
	private String	tipoCredito;			// (2) - Tipo de credito 				
	private String	fechaBaja;				// (3) - Fecha baja
	private String	tipoBajaCredito;		// (4) - Tipo de baja de credito 
	private String	montoCqc;				// (5) - Monto de quitas, condonaciones, bonificaciones y descuentos
	private String	montoBd;				// (5) - Monto de Bonificaciones y Descuentos
	
	public BajasBIBM() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getFolioContrato() {
		return folioContrato;
	}

	public void setFolioContrato(String folioContrato) {
		this.folioContrato = folioContrato;
	}

	public String getTipoCredito() {
		return tipoCredito;
	}

	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}

	public String getFechaBaja() {
		return fechaBaja;
	}

	public void setFechaBaja(String fechaBaja) {
		this.fechaBaja = fechaBaja;
	}

	public String getTipoBajaCredito() {
		return tipoBajaCredito;
	}

	public void setTipoBajaCredito(String tipoBajaCredito) {
		this.tipoBajaCredito = tipoBajaCredito;
	}

	public String getMontoCqc() {
		return montoCqc;
	}

	public void setMontoCqc(String montoCqc) {
		this.montoCqc = montoCqc;
	}

	public String getMontoBd() {
		return montoBd;
	}

	public void setMontoBd(String montoBd) {
		this.montoBd = montoBd;
	}

	public CharSequence toStringPlain() {
		// TODO Auto-generated method stub
		return null;
	}


	
}
