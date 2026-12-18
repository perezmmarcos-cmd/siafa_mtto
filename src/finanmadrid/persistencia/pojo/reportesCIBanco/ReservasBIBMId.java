package finanmadrid.persistencia.pojo.reportesCIBanco;


/*** 
 * @author MCHAVEZ
 **/
public class ReservasBIBMId implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8643302142726495618L;
	
	private String	folio;
	private String	tipoGarantia; 
	
	
	public ReservasBIBMId() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getTipoGarantia() {
		return tipoGarantia;
	}

	public void setTipoGarantia(String tipoGarantia) {
		this.tipoGarantia = tipoGarantia;
	}


}
