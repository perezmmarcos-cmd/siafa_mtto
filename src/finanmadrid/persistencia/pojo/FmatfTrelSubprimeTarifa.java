package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

@SuppressWarnings("serial")
public class FmatfTrelSubprimeTarifa implements java.io.Serializable {

	private Long idRelSubprimeTarifa;
	private Date fecha;
	private ProspectoOperaciones prospectoOperaciones;
	private CatUsuarios catUsuarios;
	private CatTarifas catTarifas;
	private FmatfCatTipoCondicionSubprime fmatfCatTipoCondicionSubprime;
	private FmatfCatTipoPlanSubprime fmatfCatTipoPlanSubprime;


	public FmatfTrelSubprimeTarifa() {
	
	}

		
	public FmatfTrelSubprimeTarifa(Long idRelSubprimeTarifa, Date fecha,
			ProspectoOperaciones prospectoOperaciones, CatUsuarios catUsuarios,
			CatTarifas catTarifas,
			FmatfCatTipoCondicionSubprime fmatfCatTipoCondicionSubprime,
			FmatfCatTipoPlanSubprime fmatfCatTipoPlanSubprime) {
		super();
		this.idRelSubprimeTarifa = idRelSubprimeTarifa;
		this.fecha = fecha;
		this.prospectoOperaciones = prospectoOperaciones;
		this.catUsuarios = catUsuarios;
		this.catTarifas = catTarifas;
		this.fmatfCatTipoCondicionSubprime = fmatfCatTipoCondicionSubprime;
		this.fmatfCatTipoPlanSubprime = fmatfCatTipoPlanSubprime;
	}



	public FmatfCatTipoCondicionSubprime getFmatfCatTipoCondicionSubprime() {
		return fmatfCatTipoCondicionSubprime;
	}



	public void setFmatfCatTipoCondicionSubprime(
			FmatfCatTipoCondicionSubprime fmatfCatTipoCondicionSubprime) {
		this.fmatfCatTipoCondicionSubprime = fmatfCatTipoCondicionSubprime;
	}



	public FmatfCatTipoPlanSubprime getFmatfCatTipoPlanSubprime() {
		return fmatfCatTipoPlanSubprime;
	}



	public void setFmatfCatTipoPlanSubprime(
			FmatfCatTipoPlanSubprime fmatfCatTipoPlanSubprime) {
		this.fmatfCatTipoPlanSubprime = fmatfCatTipoPlanSubprime;
	}



	public Long getIdRelSubprimeTarifa() {
		return idRelSubprimeTarifa;
	}

	public void setIdRelSubprimeTarifa(Long idRelSubprimeTarifa) {
		this.idRelSubprimeTarifa = idRelSubprimeTarifa;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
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

	public CatTarifas getCatTarifas() {
		return catTarifas;
	}

	public void setCatTarifas(CatTarifas catTarifas) {
		this.catTarifas = catTarifas;
	}
	
}