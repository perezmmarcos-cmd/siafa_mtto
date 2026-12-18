package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlProveedoresPago implements Serializable 
{
	private SqlProveedoresPagoId id;
	private Long ctaProvedores;
	
	public SqlProveedoresPago() {
		super();
	}
	public SqlProveedoresPago(SqlProveedoresPagoId id, Long ctaProvedores) {
		super();
		this.id = id;
		this.ctaProvedores = ctaProvedores;
	}
	public SqlProveedoresPagoId getId() {
		return id;
	}
	public void setId(SqlProveedoresPagoId id) {
		this.id = id;
	}
	public Long getCtaProvedores() {
		return ctaProvedores;
	}
	public void setCtaProvedores(Long ctaProvedores) {
		this.ctaProvedores = ctaProvedores;
	}
}
