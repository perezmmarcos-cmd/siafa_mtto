package finanmadrid.beans.consulta;

public class RepartoCobranzaBean implements Comparable<RepartoCobranzaBean> {

	private Long idRelDetalleCartera;
	private Long idCobradores;
	private Long idEmpresasCartera;
	private Long idFmatfTCatCobranza;
	private Long idOper;
	private Long idCobranza;
	
	private String monto; 
	  
	public Long getIdRelDetalleCartera() {
		return idRelDetalleCartera;
	}

	public void setIdRelDetalleCartera(Long idRelDetalleCartera) {
		this.idRelDetalleCartera = idRelDetalleCartera;
	}

	public Long getIdCobradores() {
		return idCobradores;
	}

	public void setIdCobradores(Long idCobradores) {
		this.idCobradores = idCobradores;
	}

	public Long getIdEmpresasCartera() {
		return idEmpresasCartera;
	}

	public void setIdEmpresasCartera(Long idEmpresasCartera) {
		this.idEmpresasCartera = idEmpresasCartera;
	}

	public Long getIdFmatfTCatCobranza() {
		return idFmatfTCatCobranza;
	}

	public void setIdFmatfTCatCobranza(Long idFmatfTCatCobranza) {
		this.idFmatfTCatCobranza = idFmatfTCatCobranza;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdCobranza() {
		return idCobranza;
	}

	public void setIdCobranza(Long idCobranza) {
		this.idCobranza = idCobranza;
	}

	public String getMonto() {
		return monto;
	}

	public void setMonto(String monto) {
		this.monto = monto;
	}

	@Override
	public int compareTo(RepartoCobranzaBean o) {
			return monto.compareToIgnoreCase(o.getMonto());		
	}
	
}
