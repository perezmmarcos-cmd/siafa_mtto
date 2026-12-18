package finanmadrid.beans.cobranza;

import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class CarteraBean 
{
	private VwClientesProspecto client;
	private Cartera cartera;
	private SaldosImpagados impa;   
	private CatEstados zona;
	private CatCiudades subzona;
	
	private EmpresasCartera empresa;
	private Cobradores cobra;
	
	//db properties
	private RelDetalleCartera rdc;
	
	//bussines
	public Long[] mkINivel()
	{
		Long solve[] = {null,null,null};
		if(cartera != null && cartera.getIdCartera() != null)
			solve[0] = cartera.getIdCartera().longValue();
		if(zona != null && zona.getCveEstado() != null)
			solve[1] = zona.getCveEstado();
		if(subzona != null && subzona.getCveCiudad() != null)
			solve[2] = subzona.getCveCiudad();
		return solve;
	}
	
	public Operaciones getOper() {
		if(impa == null)
			return null;
		return impa.getOperaciones();
	}
	public CatStatusOperacion getStatus() {
		if(impa == null || impa.getOperaciones() == null || impa.getOperaciones().getProspectoOperaciones() == null)
			return null;
		return impa.getOperaciones().getProspectoOperaciones().getCatStatusOperacion();
	}
	public double getMonto() {
		if(impa == null || impa.getSaldosImpagados() == null)
			return 0;
		return impa.getSaldosImpagados().doubleValue();
	}
	
	public Long getImpagados() {
		if(impa == null || impa.getRecibosImpagados() == null)
			return 0L;
		return impa.getRecibosImpagados().longValue();
	}
	
	//accesors
	public Cartera getCartera() {
		return cartera;
	}
	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}
	public CatEstados getZona() {
		return zona;
	}
	public void setZona(CatEstados zona) {
		this.zona = zona;
	}
	public CatCiudades getSubzona() {
		return subzona;
	}
	public void setSubzona(CatCiudades subzona) {
		this.subzona = subzona;
	}
	public EmpresasCartera getEmpresa() {
		if(empresa == null)
			empresa = new EmpresasCartera();
		return empresa;
	}
	public void setEmpresa(EmpresasCartera empresa) {
		this.empresa = empresa;
	}
	public Cobradores getCobra() {
		if(cobra == null)
			cobra = new Cobradores();
		return cobra;
	}
	public void setCobra(Cobradores cobra) {
		this.cobra = cobra;
	}

	public SaldosImpagados getImpa() {
		if(impa == null)
			impa = new SaldosImpagados();
		return impa;
	}

	public void setImpa(SaldosImpagados impa) {
		this.impa = impa;
	}
	public RelDetalleCartera getRdc() {
		return rdc;
	}

	public void setRdc(RelDetalleCartera rdc) {
		this.rdc = rdc;
	}

	public VwClientesProspecto getClient() {
		return client;
	}

	public void setClient(VwClientesProspecto client) {
		this.client = client;
	}
}
