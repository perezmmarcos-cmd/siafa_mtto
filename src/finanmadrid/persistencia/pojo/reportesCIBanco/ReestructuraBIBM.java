package finanmadrid.persistencia.pojo.reportesCIBanco;

/*** 
 * @author jeanvega
 **/
public class ReestructuraBIBM {
	private String	folioCredito; 			// (1) - Folio de crédito	
	private String	fechaReestructura;		// (2) - Fecha Reestructura 				
	private String	tipoReestructura;		// (3) - Tipo Reestructura
	private String	montoCqc;				// (4) - Monto Quitas/Condonaciones
	private String	montoBd;				// (5) - Monto Modificaciones/Descuentos
	private String	montoReestructura;		// (6) - Monto Reestructura
	private String	nuevoFolio;				// (7) - nuevo Folio asignado al crédito
	

	
	public ReestructuraBIBM() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getFolioCredito() {
		return folioCredito;
	}



	public void setFolioCredito(String folioCredito) {
		this.folioCredito = folioCredito;
	}



	public String getFechaReestructura() {
		return fechaReestructura;
	}



	public void setFechaReestructura(String fechaReestructura) {
		this.fechaReestructura = fechaReestructura;
	}



	public String getTipoReestructura() {
		return tipoReestructura;
	}



	public void setTipoReestructura(String tipoReestructura) {
		this.tipoReestructura = tipoReestructura;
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



	public String getMontoReestructura() {
		return montoReestructura;
	}



	public void setMontoReestructura(String montoReestructura) {
		this.montoReestructura = montoReestructura;
	}



	public String getNuevoFolio() {
		return nuevoFolio;
	}



	public void setNuevoFolio(String nuevoFolio) {
		this.nuevoFolio = nuevoFolio;
	}



	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ReestructuraBIBM [folioCredito=" + folioCredito
			+ ", fechaReestructura=" + fechaReestructura
			+ ", tipoReestructura=" + tipoReestructura 
			+ ", montoCqc="	+ montoCqc 
			+ ", montoBd=" + montoBd 
			+ ", montoReestructura=" + montoReestructura 
			+ ", nuevoFolio=" + nuevoFolio + "]";
	}


	public String toStringPlain() {
		return 
			folioCredito 			
		+ ";" + fechaReestructura	 				
		+ ";" + tipoReestructura	
		+ ";" + montoCqc			
		+ ";" + montoBd				
		+ ";" + montoReestructura	
		+ ";" + nuevoFolio					
		+ ";";
	}
}
