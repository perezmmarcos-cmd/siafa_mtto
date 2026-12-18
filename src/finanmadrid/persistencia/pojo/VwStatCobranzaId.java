package finanmadrid.persistencia.pojo;

import java.io.Serializable;
@SuppressWarnings("serial")
public class VwStatCobranzaId implements Serializable{
	private Amortizaciones amortizaciones;
	private VwClientesProspecto vwClientesProspecto; //id_pros_oper,
	
	public VwStatCobranzaId() {
		super();
	}

	public VwStatCobranzaId(Amortizaciones amortizaciones,
			VwClientesProspecto vwClientesProspecto) {
		super();
		this.amortizaciones = amortizaciones;
		this.vwClientesProspecto = vwClientesProspecto;
	}

	public Amortizaciones getAmortizaciones() {
		return amortizaciones;
	}

	public void setAmortizaciones(Amortizaciones amortizaciones) {
		this.amortizaciones = amortizaciones;
	}

	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}

	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((amortizaciones == null) ? 0 : amortizaciones.hashCode());
		result = prime
				* result
				+ ((vwClientesProspecto == null) ? 0 : vwClientesProspecto
						.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VwStatCobranzaId other = (VwStatCobranzaId) obj;
		if (amortizaciones == null) {
			if (other.amortizaciones != null)
				return false;
		} else if (!amortizaciones.equals(other.amortizaciones))
			return false;
		if (vwClientesProspecto == null) {
			if (other.vwClientesProspecto != null)
				return false;
		} else if (!vwClientesProspecto.equals(other.vwClientesProspecto))
			return false;
		return true;
	}
}
