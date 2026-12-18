package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 20/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioSegurosOrigen implements Serializable {

	private String origen;
	private String aseguradora;
	private Long numeroPolizas;

	
	public SeguimientoComercialDiarioSegurosOrigen() {
		super();
	}

	public SeguimientoComercialDiarioSegurosOrigen(String origen,
			String aseguradora, Long numeroPolizas) {
		super();
		this.origen = origen;
		this.aseguradora = aseguradora;
		this.numeroPolizas = numeroPolizas;
	}

	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	public String getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}

	public Long getNumeroPolizas() {
		return numeroPolizas;
	}

	public void setNumeroPolizas(Long numeroPolizas) {
		this.numeroPolizas = numeroPolizas;
	}

}
