package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlVisitados implements Serializable  {
	private static final long serialVersionUID = 1L;

	
	private Long idRelDetalleCartera;
	private Long idCobrador; 

	private RelDetalleCartera detalle;
	private Operaciones operaciones;
	private Cobradores cobradores;
	private FmatfTCatCobranza fmatfTCatCobranza;
	private String nameComplete;
	private Double importe;
	
	
	
	
	public Double getImporte() {
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public Long getIdCobrador() {
		return idCobrador;
	}

	public void setIdCobrador(Long idCobrador) {
		this.idCobrador = idCobrador;
	}

	public String getNameComplete() {
		return nameComplete;
	}

	public void setNameComplete(String nameComplete) {
		this.nameComplete = nameComplete;
	}

	public Long getIdRelDetalleCartera() {
		return idRelDetalleCartera;
	}

	public void setIdRelDetalleCartera(Long idRelDetalleCartera) {
		this.idRelDetalleCartera = idRelDetalleCartera;
	}
/*	public static String getNameFull(String nombre,String paterno, String materno )
	{
		String name = "";
		if(nombre == null)
			return name;
		if(Parser.isCad(nombre))
			name += nombre;
		if(Parser.isCad(paterno))
			name += " " + paterno;
		if(Parser.isCad(materno))
			name += " " + materno;
		return name;
	}
*/
	public RelDetalleCartera getDetalle() {
		if(detalle == null)
			detalle = new RelDetalleCartera();
		return detalle;
	}

	public void setDetalle(RelDetalleCartera detalle) {
		this.detalle = detalle;
	}

	public Operaciones getOperaciones() {
		if(operaciones == null)
			operaciones = new Operaciones();
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public Cobradores getCobradores() {
		if(cobradores == null)
			cobradores = new Cobradores();
		return cobradores;
	}
	public void setCobradores(Cobradores cobradores) {
		this.cobradores = cobradores;
	}
	public FmatfTCatCobranza getFmatfTCatCobranza() {
		if(fmatfTCatCobranza == null)
			fmatfTCatCobranza = new FmatfTCatCobranza();
		return fmatfTCatCobranza;
	}
	public void setFmatfTCatCobranza(FmatfTCatCobranza fmatfTCatCobranza) {
		this.fmatfTCatCobranza = fmatfTCatCobranza;
	}	
	
}
