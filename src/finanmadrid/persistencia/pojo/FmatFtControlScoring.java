package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatFtControlScoring implements java.io.Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long   idControlScoring;
	private Date   fecha;
	private FmatFtCatTipoScoring fmatFtCatTipoScoring;
	private ProspectoOperaciones prospectoOperaciones;
	
	public FmatFtControlScoring() {
	
	}

	public FmatFtControlScoring(Long idControlScoring, Date fecha,
			FmatFtCatTipoScoring fmatFtCatTipoScoring, ProspectoOperaciones prospectoOperaciones) {
		super();
		this.idControlScoring = idControlScoring;
		this.fecha = fecha;
		this.fmatFtCatTipoScoring = fmatFtCatTipoScoring;
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Long getIdControlScoring() {
		return idControlScoring;
	}

	public void setIdControlScoring(Long idControlScoring) {
		this.idControlScoring = idControlScoring;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public FmatFtCatTipoScoring getFmatFtCatTipoScoring() {
		return fmatFtCatTipoScoring;
	}

	public void setFmatFtCatTipoScoring(FmatFtCatTipoScoring fmatFtCatTipoScoring) {
		this.fmatFtCatTipoScoring = fmatFtCatTipoScoring;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	
	
}