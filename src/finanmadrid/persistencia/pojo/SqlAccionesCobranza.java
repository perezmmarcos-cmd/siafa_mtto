package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.beans.cobranza.Cobrable;

/**
 * AccionesCobranza entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class SqlAccionesCobranza implements Serializable, Cobrable 
{
	// Fields
	private SqlAccionesCobranzaId id;
	private DetCobros detCobros;
	private AccionesCobranza accionesCobranza;
	private RelDetalleCartera relDetalleCartera;
	private EmpresasCartera empresasCartera;
	private Date fecha;
	private String activa;
	// Constructors

	

	/** default constructor */
	public SqlAccionesCobranza() {
	}

	public SqlAccionesCobranza(SqlAccionesCobranzaId id, DetCobros detCobros,
			AccionesCobranza accionesCobranza,
			RelDetalleCartera relDetalleCartera,
			EmpresasCartera empresasCartera, Date fecha,String activa) {
		super();
		this.id = id;
		this.detCobros = detCobros;
		this.accionesCobranza = accionesCobranza;
		this.relDetalleCartera = relDetalleCartera;
		this.empresasCartera = empresasCartera;
		this.fecha = fecha;
		this.activa=activa;
	}

	public SqlAccionesCobranza(SqlAccionesCobranzaId id, DetCobros detCobros,
			AccionesCobranza accionesCobranza,
			RelDetalleCartera relDetalleCartera, Date fecha,String activa) {
		super();
		this.id = id;
		this.detCobros = detCobros;
		this.accionesCobranza = accionesCobranza;
		this.relDetalleCartera = relDetalleCartera;
		this.fecha = fecha;
		this.activa=activa;
	}
	
	public String getLnkUser()
	{
		if(accionesCobranza != null && accionesCobranza.getCatUsuarios() != null && accionesCobranza.getCatUsuarios().getUsuario() != null)
			return accionesCobranza.getCatUsuarios().getUsuario();
		return "";
	}

	public String getLnkActividad()
	{
		if(accionesCobranza != null && accionesCobranza.getCatActividadCobranza() != null && 
			accionesCobranza.getCatActividadCobranza().getDescripcion() != null)
			return accionesCobranza.getCatActividadCobranza().getDescripcion();
		return "";
	}
	
	public String getLnkResp()
	{
		if(accionesCobranza != null && accionesCobranza.getCatRespuestaCliente() != null && 
			accionesCobranza.getCatRespuestaCliente().getDescripcion() != null)
			return accionesCobranza.getCatRespuestaCliente().getDescripcion();
		return "";
	}

	public String getLnkSeg()
	{
		if(accionesCobranza != null && accionesCobranza.getCatSeguimientoCobranza() != null && 
			accionesCobranza.getCatSeguimientoCobranza().getDescripcion() != null)
			return accionesCobranza.getCatSeguimientoCobranza().getDescripcion();
		return "";
	}

	public String getLnkComent()
	{
		if(accionesCobranza != null)
		{
			if(accionesCobranza.getComentario() != null)
				return accionesCobranza.getComentario();
			//if(accionesCobranza.getCatActividadCobranza() != null && accionesCobranza.getCatActividadCobranza().getIdActividad() != null &&accionesCobranza.getCatActividadCobranza().getIdActividad().intValue() == 1)return "";
		}
		if(detCobros != null && detCobros.getCatTipoAplicacionCobro() != null && 
			detCobros.getCatTipoAplicacionCobro().getDescripcion() != null)
		{
			return detCobros.getCatTipoAplicacionCobro().getDescripcion();
		}
		
		return ""; //Nuevos Impagados por Reversos";
	}

	public RelDetalleCartera getRelDetalleCartera() {
		return this.relDetalleCartera;
	}

	public void setRelDetalleCartera(RelDetalleCartera relDetalleCartera) {
		this.relDetalleCartera = relDetalleCartera;
	}

	public Date getFecha() {
		return this.fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public SqlAccionesCobranzaId getId() {
		return id;
	}

	public void setId(SqlAccionesCobranzaId id) {
		this.id = id;
	}

	public DetCobros getDetCobros() {
		return detCobros;
	}

	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}

	public AccionesCobranza getAccionesCobranza() {
		return accionesCobranza;
	}

	public void setAccionesCobranza(AccionesCobranza accionesCobranza) {
		this.accionesCobranza = accionesCobranza;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}

	public EmpresasCartera getEmpresasCartera() {
		return empresasCartera;
	}
	public String getActiva() {
		return activa;
	}

	public void setActiva(String activa) {
		this.activa = activa;
	}

}