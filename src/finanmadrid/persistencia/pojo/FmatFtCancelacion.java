package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatFtCancelacion implements java.io.Serializable {

	private Long idCancelacion;
	private ProspectoOperaciones prospectoOperaciones;
	private CatCausasCancelacion idOrdenCliente;
	private CatCausasCancelacion idPorTiempo;
	private CatCausasCancelacion idOtraOperacion;
	private CatCausasCancelacion idNoEntregoDocumentos;
	private CatCausasCancelacion idDatosIncorrectos;
	private CatUsuarios catUsuarios;
	private Date fecha;
	
	public FmatFtCancelacion() {
		super();
	}
	
	public FmatFtCancelacion(Long idCancelacion, ProspectoOperaciones prospectoOperaciones,
			CatCausasCancelacion idOrdenCliente, CatCausasCancelacion idPorTiempo, CatCausasCancelacion idOtraOperacion,
			CatCausasCancelacion idNoEntregoDocumentos, CatCausasCancelacion idDatosIncorrectos,
			CatUsuarios catUsuarios, Date fecha) {
		super();
		this.idCancelacion = idCancelacion;
		this.prospectoOperaciones = prospectoOperaciones;
		this.idOrdenCliente = idOrdenCliente;
		this.idPorTiempo = idPorTiempo;
		this.idOtraOperacion = idOtraOperacion;
		this.idNoEntregoDocumentos = idNoEntregoDocumentos;
		this.idDatosIncorrectos = idDatosIncorrectos;
		this.catUsuarios = catUsuarios;
		this.fecha = fecha;
	}



	public Long getIdCancelacion() {
		return idCancelacion;
	}
	public void setIdCancelacion(Long idCancelacion) {
		this.idCancelacion = idCancelacion;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public CatCausasCancelacion getIdOrdenCliente() {
		return idOrdenCliente;
	}

	public void setIdOrdenCliente(CatCausasCancelacion idOrdenCliente) {
		this.idOrdenCliente = idOrdenCliente;
	}

	public CatCausasCancelacion getIdPorTiempo() {
		return idPorTiempo;
	}

	public void setIdPorTiempo(CatCausasCancelacion idPorTiempo) {
		this.idPorTiempo = idPorTiempo;
	}

	public CatCausasCancelacion getIdOtraOperacion() {
		return idOtraOperacion;
	}

	public void setIdOtraOperacion(CatCausasCancelacion idOtraOperacion) {
		this.idOtraOperacion = idOtraOperacion;
	}

	public CatCausasCancelacion getIdNoEntregoDocumentos() {
		return idNoEntregoDocumentos;
	}

	public void setIdNoEntregoDocumentos(CatCausasCancelacion idNoEntregoDocumentos) {
		this.idNoEntregoDocumentos = idNoEntregoDocumentos;
	}

	public CatCausasCancelacion getIdDatosIncorrectos() {
		return idDatosIncorrectos;
	}

	public void setIdDatosIncorrectos(CatCausasCancelacion idDatosIncorrectos) {
		this.idDatosIncorrectos = idDatosIncorrectos;
	}
	
		
}