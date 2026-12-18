package finanmadrid.beans.apertura.cotizador;


public class SqlAccesorioFinanciadoGenerico implements java.io.Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3062060614931996626L;
	
	private SqlAccesorioFinanciadoGenericoId id;
	
	private Long idCotizacion;
	private Double monto;
	private String descripcionAccesorio;
	
	
	public SqlAccesorioFinanciadoGenericoId getId() {
		return id;
	}
	public void setId(SqlAccesorioFinanciadoGenericoId id) {
		this.id = id;
	}
	public Long getIdCotizacion() {
		return idCotizacion;
	}
	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public String getDescripcionAccesorio() {
		return descripcionAccesorio;
	}
	public void setDescripcionAccesorio(String descripcionAccesorio) {
		this.descripcionAccesorio = descripcionAccesorio;
	}
	
}
