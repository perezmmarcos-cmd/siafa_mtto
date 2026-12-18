package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class VwPagoComisiones implements Serializable {
	private Long idPagoComision;
	private PagoComisiones pagoComisiones;
	private VwClientesProspecto vwClientesProspecto;

	public VwPagoComisiones(){
		super();
	}
	
	public VwPagoComisiones(Long idPagoComision, Long idProsOper) {
		super();
		this.idPagoComision = idPagoComision;
		this.vwClientesProspecto = new VwClientesProspecto(idProsOper);
	}

	public Long getIdPagoComision() {
		return idPagoComision;
	}

	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}

	public PagoComisiones getPagoComisiones() {
		return pagoComisiones;
	}

	public void setPagoComisiones(PagoComisiones pagoComisiones) {
		this.pagoComisiones = pagoComisiones;
	}

	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}

	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}
}
