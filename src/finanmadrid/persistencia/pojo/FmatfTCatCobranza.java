package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Set;

/**
 * FmatfTCatCobranza entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTCatCobranza implements Serializable 
{
	private Short tipoCobranza; 
	private String descripcion;
	private Set<RelDetalleCartera> relDetalleCarteras;
	
	// Constructors
	
	public FmatfTCatCobranza (Short tipoCobranza)
	{
		this.tipoCobranza = tipoCobranza;	
	}

	public Short getTipoCobranza() {
		return tipoCobranza;
	}

	public void setTipoCobranza(Short tipoCobranza) {
		this.tipoCobranza = tipoCobranza;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<RelDetalleCartera> getRelDetalleCarteras() {
		return relDetalleCarteras;
	}

	public void setRelDetalleCarteras(Set<RelDetalleCartera> relDetalleCarteras) {
		this.relDetalleCarteras = relDetalleCarteras;
	}

	/** default constructor */
	public FmatfTCatCobranza() {
	}

	public FmatfTCatCobranza(Short tipoCobranza, String descripcion,
			Set<RelDetalleCartera> relDetalleCarteras) {
		super();
		this.tipoCobranza = tipoCobranza;
		this.descripcion = descripcion;
		this.relDetalleCarteras = relDetalleCarteras;
	}
}
