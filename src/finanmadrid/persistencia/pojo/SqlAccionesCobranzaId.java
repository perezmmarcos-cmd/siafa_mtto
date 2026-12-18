package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlAccionesCobranzaId implements Serializable 
{
	private Operaciones operaciones;
	private Long kidDetCobro;
	private Long kidAccionCobranza;
	
	public SqlAccionesCobranzaId() {
		super();
	}
	public SqlAccionesCobranzaId(Operaciones operaciones, Long kidDetCobro,
			Long kidAccionCobranza) {
		super();
		this.operaciones = operaciones;
		this.kidDetCobro = kidDetCobro;
		this.kidAccionCobranza = kidAccionCobranza;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public Long getKidDetCobro() {
		return kidDetCobro;
	}
	public void setKidDetCobro(Long kidDetCobro) {
		this.kidDetCobro = kidDetCobro;
	}
	public Long getKidAccionCobranza() {
		return kidAccionCobranza;
	}
	public void setKidAccionCobranza(Long kidAccionCobranza) {
		this.kidAccionCobranza = kidAccionCobranza;
	}
	
}
