package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoras;

@SuppressWarnings("serial")
public class FmatfTSeguroExterno implements java.io.Serializable {
	private Long idSeguroExterno;
	private ProspectoOperaciones prospectoOperaciones;
	private FmatfCatBrokerSeguroExterno fmatfCatBrokerSeguroExterno;
	private FmatfCatOrigenSeguroExterno fmatfCatOrigenSeguroExterno;
	private FmatfTCatAseguradoras fmatfTCatAseguradoras;
	private Date fecha;
    private CatUsuarios catUsuarios;
    
	public FmatfTSeguroExterno() {
		super();
	}
	
	public FmatfTSeguroExterno(Long idSeguroExterno,
			ProspectoOperaciones prospectoOperaciones,
			FmatfCatBrokerSeguroExterno fmatfCatBrokerSeguroExterno,
			FmatfCatOrigenSeguroExterno fmatfCatOrigenSeguroExterno,
			FmatfTCatAseguradoras fmatfTCatAseguradoras, Date fecha,
			CatUsuarios catUsuarios) {
		super();
		this.idSeguroExterno = idSeguroExterno;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatfCatBrokerSeguroExterno = fmatfCatBrokerSeguroExterno;
		this.fmatfCatOrigenSeguroExterno = fmatfCatOrigenSeguroExterno;
		this.fmatfTCatAseguradoras = fmatfTCatAseguradoras;
		this.fecha = fecha;
		this.catUsuarios = catUsuarios;
	}





	public Long getIdSeguroExterno() {
		return idSeguroExterno;
	}

	public void setIdSeguroExterno(Long idSeguroExterno) {
		this.idSeguroExterno = idSeguroExterno;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public FmatfCatBrokerSeguroExterno getFmatfCatBrokerSeguroExterno() {
		return fmatfCatBrokerSeguroExterno;
	}

	public void setFmatfCatBrokerSeguroExterno(
			FmatfCatBrokerSeguroExterno fmatfCatBrokerSeguroExterno) {
		this.fmatfCatBrokerSeguroExterno = fmatfCatBrokerSeguroExterno;
	}

	public FmatfCatOrigenSeguroExterno getFmatfCatOrigenSeguroExterno() {
		return fmatfCatOrigenSeguroExterno;
	}

	public void setFmatfCatOrigenSeguroExterno(
			FmatfCatOrigenSeguroExterno fmatfCatOrigenSeguroExterno) {
		this.fmatfCatOrigenSeguroExterno = fmatfCatOrigenSeguroExterno;
	}

	public FmatfTCatAseguradoras getFmatfTCatAseguradoras() {
		return fmatfTCatAseguradoras;
	}

	public void setFmatfTCatAseguradoras(FmatfTCatAseguradoras fmatfTCatAseguradoras) {
		this.fmatfTCatAseguradoras = fmatfTCatAseguradoras;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	
	
    



	
	
}