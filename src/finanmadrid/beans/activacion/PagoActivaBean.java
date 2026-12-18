package finanmadrid.beans.activacion;

import java.util.Calendar;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.PagosActivacion;
import finanmadrid.persistencia.pojo.VwActivacionPago;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;

public class PagoActivaBean 
{
	private VwActivacionPago pagoPend;
	private PagosActivacion pagoActiva;
	private VwClientesProspecto clientesPros;
	private VwMontoFinanciado montoFinan;
	private Fisicas fisicas;
	
	public VwMontoFinanciado getMontoFinan() {
		return montoFinan;
	}
	public void setMontoFinan(VwMontoFinanciado montoFinan) {
		this.montoFinan = montoFinan;
	}
	public VwActivacionPago getPagoPend() {
		return pagoPend;
	}
	public void setPagoPend(VwActivacionPago pagoPend) {
		this.pagoPend = pagoPend;
	}
	public PagosActivacion getPagoActiva() {
		return pagoActiva;
	}
	public void setPagoActiva(PagosActivacion pagoActiva) {
		this.pagoActiva = pagoActiva;
	}
	
	public Long getBanco()
	{
		if(pagoPend == null || pagoPend.getId() == null || pagoPend.getId().getRelPagoProveedor() == null || 
			pagoPend.getId().getRelPagoProveedor().getId() == null || 
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores() == null ||
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta() == null)
			return null;	
		String prex = pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta().substring(0,3);
		if(prex.equals("012"))
			return 3L; //bancomer
		return 0L; 
	}
	
	public String getCveBanco()
	{
		if(pagoPend == null || pagoPend.getId() == null || pagoPend.getId().getRelPagoProveedor() == null || 
			pagoPend.getId().getRelPagoProveedor().getId() == null || 
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores() == null ||
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta() == null)
			return null;	
		return pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta().substring(0,3);
	
	}

	public String getCtaClabe()
	{
		if(pagoPend == null || pagoPend.getId() == null || pagoPend.getId().getRelPagoProveedor() == null || 
			pagoPend.getId().getRelPagoProveedor().getId() == null || 
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores() == null ||
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta() == null || 
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta().length() < 18)
			return "";	
		return pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta();
	}
	
	public String getMonto()
	{
		//Parser.strXL();
		return pagoPend.getId().getRelPagoProveedor().getId().getResidenciaMovtosCotizacion().getMonto() + "MXP"; 	
	}
	
	public Double getMontoProv(){
		
		
		return null;
	}
	
	public Long getCalculaEdad(){
		if (getTipoPersona()==1){
			Long edad = new Long(0);
			Calendar FechaNac = Calendar.getInstance();
			fisicas.setIdPersona(clientesPros.getIdPersona());
			FechaNac.setTime(fisicas.getFechaNacimiento());
			edad = Parser.calcularEdad(FechaNac);		
			return edad;
		}else return new Long(0);
	}
	
	public String getNameClie()
	{
      if(pagoPend == null || pagoPend.getId() == null || pagoPend.getId().getRelPagoProveedor() == null || 
			pagoPend.getId().getRelPagoProveedor().getId() == null || 
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores() == null ||
			pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta() == null)
			return null;
	  String   name = Decora.getFullName(clientesPros).replaceAll("ñ", "n");
		       name = Decora.getFullName(clientesPros).replaceAll("Ñ", "N");
		return name;
	}
	
	public String getNameProv()
	{
		if(pagoPend == null || pagoPend.getId() == null || pagoPend.getId().getRelPagoProveedor() == null || 
				pagoPend.getId().getRelPagoProveedor().getId() == null || 
				pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores() == null ||
				pagoPend.getId().getRelPagoProveedor().getId().getCatProveedores().getNumCuenta() == null)
				return null;
		
		String name = Decora.getFullName(clientesPros).replaceAll("ñ", "n");
		       name = Decora.getFullName(clientesPros).replaceAll("Ñ", "N");
		
		return name;
	}
	
	public Long getTipoPersona(){
		return clientesPros.getTp();
	}
	
	public Double getFinanciado(){
		return montoFinan.getMonto();
	}
	
	public VwClientesProspecto getClientesPros() {
		return clientesPros;
	}
	public void setClientesPros(VwClientesProspecto clientesPros) {
		this.clientesPros = clientesPros;
	}
	public Fisicas getFisicas() {
		return fisicas;
	}
	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}
	
}
