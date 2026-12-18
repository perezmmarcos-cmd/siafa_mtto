package finanmadrid.beans.procesos.conta;

import java.util.Date;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.CatGuias;

public class TablaBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private CatGuias guia = null;
	private Date fecha = null;
	private Long numContrato = null;
	private double importe = 0;

	/**
	 * @return the guia
	 */
	public CatGuias getGuia() {
		return guia;
	}

	/**
	 * @param guia the guia to set
	 */
	public void setGuia(CatGuias guia) {
		this.guia = guia;
	}

	/**
	 * @return the fecha
	 */
	public Date getFecha() {
		return fecha;
	}

	/**
	 * @param fecha the fecha to set
	 */
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	/**
	 * @return the numContrato
	 */
	public Long getNumContrato() {
		return numContrato;
	}

	/**
	 * @param numContrato the numContrato to set
	 */
	public void setNumContrato(Long numContrato) {
		this.numContrato = numContrato;
	}

	/**
	 * @return the importe
	 */
	public double getImporte() {
		return importe;
	}

	/**
	 * @param importe the importe to set
	 */
	public void setImporte(double importe) {
		this.importe = importe;
	}
	
	

}
