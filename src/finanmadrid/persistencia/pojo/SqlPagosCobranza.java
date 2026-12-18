package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlPagosCobranza implements Serializable {
	private SqlPagosCobranzaId id;
	private Double vencido;
	private String usuario;

	public SqlPagosCobranza(SqlPagosCobranzaId id, Double vencido) {
		super();
		this.id = id;
		this.vencido = vencido;
	}

	public SqlPagosCobranza() {
		super();
	}
	
	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public SqlPagosCobranzaId getId() {
		return id;
	}

	public void setId(SqlPagosCobranzaId id) {
		this.id = id;
	}

	public Double getVencido() {
		return vencido;
	}

	public void setVencido(Double vencido) {
		this.vencido = vencido;
	}

	public String getGestion() {
		if (id.getDetalleCobro().getFechaAplicacion() == null) {
			return "Pendiente";
		}
		if (id.getDetalleCobro().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 13) {
			return "Reverso";
		}
		if (vencido == null || vencido.doubleValue() == 0) {
			return "Pago corriente";
		}
		return "Pago parcial";
	}
}
