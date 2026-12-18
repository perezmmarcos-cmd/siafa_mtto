package finanmadrid.persistencia.pojo;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class SqlConsultaBitacoraXOper implements GuiableOperacion {

	private SqlConsultaBitacoraIvaXOperId id;
	private Long idOper;
	private Long numeroRecibo;
	private Double valor;
	private Double mensualidad;
	private Integer plazo;

	
	public SqlConsultaBitacoraIvaXOperId getId() {
		return id;
	}

	public void setId(SqlConsultaBitacoraIvaXOperId id) {
		this.id = id;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

@Override
	public Long getReferencia() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		// TODO Auto-generated method stub
		return null;
	}

	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public Integer getPlazo() {
		return plazo;
	}

	public void setPlazo(Integer plazo) {
		this.plazo = plazo;
	}

	@Override
	public Long getIdBanco() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getIdEstatusCartera() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getIdTipoCartera() {
		// TODO Auto-generated method stub
		return null;
	}

	
}
