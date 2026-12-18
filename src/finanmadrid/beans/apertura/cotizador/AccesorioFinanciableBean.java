package finanmadrid.beans.apertura.cotizador;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatFrecuencias;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.CatTiposPago;

public class AccesorioFinanciableBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private CatProveedores suplier;
	private String monto = "0.0";//monto
	private String finan = null;//financiado (S/N)
	private CatTiposPago catTiposPago = new CatTiposPago();
	private CatAccesoriosFinanciados catAccesoriosFinanciados = new CatAccesoriosFinanciados();
	private List<CatFrecuencias> frecuencias = new ArrayList<CatFrecuencias>();
	private List<ClaveDescripcion> proveedores = new ArrayList<ClaveDescripcion>();

	public String getFinan() {
		return finan;
	}
	public void setFinan(String finan) {
		this.finan = finan;
	}
	public CatTiposPago getCatTiposPago() {
		return catTiposPago;
	}
	public void setCatTiposPago(CatTiposPago catTiposPago) {
		this.catTiposPago = catTiposPago;
	}
	public List<CatFrecuencias> getFrecuencias() {
		return frecuencias;
	}
	public void setFrecuencias(List<CatFrecuencias> frecuencias) {
		this.frecuencias = frecuencias;
	}
	public CatAccesoriosFinanciados getCatAccesoriosFinanciados() {
		return catAccesoriosFinanciados;
	}
	public void setCatAccesoriosFinanciados(
			CatAccesoriosFinanciados catAccesoriosFinanciados) {
		this.catAccesoriosFinanciados = catAccesoriosFinanciados;
	}
	public String getMonto() {
		return monto;
	}
	public void setMonto(String monto) {
		this.monto = monto;
	}
	public String getLabelFinan()
	{
		if(finan == null || finan == "N") 
			return "NO";
		else if(finan == "S")
			return "SI";
		else{
			return "";
		}
		
	}
	public List<ClaveDescripcion> getProveedores() {
		return proveedores;
	}
	public void setProveedores(List<ClaveDescripcion> proveedores) {
		this.proveedores = proveedores;
	}
	public String getProveedor() {
		if(suplier == null)
			return "";
		return suplier.getIdProveedor() + "";
	}
	
	public void setProveedor(String idProvee) 
	{
		if(!Parser.isCad(idProvee))
			return;
		Long id = Parser.mkLong(idProvee);
		if(id == null)
			return;
		if(suplier == null)
			suplier = new CatProveedores();
		suplier.setIdProveedor(id);
	}
	public CatProveedores getSuplier() {
		return suplier;
	}
	public void setSuplier(CatProveedores suplier) {
		this.suplier = suplier;
	}
	
	public String getDescAcc()
	{
		if(catAccesoriosFinanciados == null || catAccesoriosFinanciados.getDescripcion() == null)
		{
			return "";
		}
		return catAccesoriosFinanciados.getDescripcion();
	}
}
