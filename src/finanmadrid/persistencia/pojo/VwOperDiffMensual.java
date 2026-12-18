package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class VwOperDiffMensual implements Serializable {
	private VwOperDiffMensualId id;
	private Long meses;
	private Long end;
	private Long init;
	private Date fechaFin;
	private Date fechaIni;

	public VwOperDiffMensual(VwOperDiffMensualId id, Long meses, Long end,
			Long init, Date fechaFin, Date fechaIni) {
		super();
		this.id = id;
		this.meses = meses;
		this.end = end;
		this.init = init;
		this.fechaFin = fechaFin;
		this.fechaIni = fechaIni;
	}
	public VwOperDiffMensualId getId() {
		return id;
	}
	public VwOperDiffMensual() {
		super();
	}
	public VwOperDiffMensual(VwOperDiffMensualId id, Long meses, Date fechaFin,
			Date fechaIni) {
		super();
		this.id = id;
		this.meses = meses;
		this.fechaFin = fechaFin;
		this.fechaIni = fechaIni;
	}
	public void setId(VwOperDiffMensualId id) {
		this.id = id;
	}
	public Long getMeses() {
		return meses;
	}
	public void setMeses(Long meses) {
		this.meses = meses;
	}
	public Date getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public Date getFechaIni() {
		return fechaIni;
	}
	public void setFechaIni(Date fechaIni) {
		this.fechaIni = fechaIni;
	}
	public Long getEnd() {
		return end;
	}
	public void setEnd(Long end) {
		this.end = end;
	}
	public Long getInit() {
		return init;
	}
	public void setInit(Long init) {
		this.init = init;
	}
}
