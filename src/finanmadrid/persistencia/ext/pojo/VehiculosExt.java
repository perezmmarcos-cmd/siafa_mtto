package finanmadrid.persistencia.ext.pojo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.DAO.RelModalidadTipoDAO;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.RelModalidadTipo;
import finanmadrid.persistencia.pojo.Vehiculos;

public class VehiculosExt 
{
	private Vehiculos vehi;
	private SimpleDateFormat sInsure = new SimpleDateFormat("ddMMyyyy");	
	
	public VehiculosExt( Vehiculos vehi)
	{
		this.vehi = vehi;
	}
    public String getFechaFactura() {
    	if(vehi.getFechaFactura()== null)
    		return "";
    	return Parser.shDate(vehi.getFechaFactura());
    }
    
    public String getUsado() {
    	if(vehi.getUsado()== null)
    		return "";
    	if(vehi.getUsado().equals("S"))
    		return "NO";
    	return "SI";
    }
    
    public String getUsadoContrato() {
    	if(vehi.getUsado()== null)
    		return "";
    	if(vehi.getUsado().equals("S"))
    		return "Nuevo ( ) Seminuevo(X )";
    	return "Nuevo (X) Seminuevo( )";
    }

    public String getUsadoSh() {
    	if(vehi.getUsado()== null)
    		return "";
    	return vehi.getUsado();
    }

    public String getSerie() {
    	if(vehi.getSerie()== null)
    		return "";
    	return vehi.getSerie();
    }
    public String getPlacas() {
    	if(vehi.getPlacas()== null)
    		return "";
    	return vehi.getPlacas();
    }    
    public String getNumMotor() {
    	if(vehi.getNumMotor()== null)
    		return "";
    	return vehi.getNumMotor();
    }
    
    public String getAnio() 
    {
    	if(vehi.getCatModelos() == null)
    		return "";
    	return vehi.getCatModelos().getId().getAnio().toString();
    }

    public String getCveCarga() {
    	if(vehi.getCatCarga() == null)
    		return "";
    	return vehi.getCatCarga().getCveCarga().toString();
    }

    public String getCveRamo() {
    	if(vehi.getCatModelos() == null)
    		return "";
    	return vehi.getCatModelos().getId().getCatTiposRamo().getCveRamo().toString();
    }

    public String getCveTipoVehiculo() {
    	if(vehi.getCatTipoVehiculo() == null)
    		return "";
    	return vehi.getCatTipoVehiculo().getCveTipoVehiculo() + "";
    }
    
    public String getCveTipoVehiculoDescripcion() {
    	if(vehi.getCatTipoVehiculo() == null)
    		return "";
    	return vehi.getCatTipoVehiculo().getDescripcion() + "";
    }
    
    public String getCveEstado() {
    	if(vehi.getCatEstados() == null)
    		return "";
    	return vehi.getCatEstados().getCveEstado().toString();
    }

    public String getCveCiudad() {
    	if(vehi.getCatCiudades()== null)
    		return "";
    	return vehi.getCatCiudades().getCveCiudad().toString();
    }
    private CatMarcas mkMarca()
    {
    	if( vehi.getCatModelos()== null)
    		return null;
    	return vehi.getCatModelos().getId().getCatMarcas();
    }
    public String getMarca() 
    {	
    	CatMarcas mar =mkMarca();
    	if(mar == null)
    		return "";
    	return mar.getDescripcion();
    }
    
    public String getModelo() 
    {
    	if(vehi.getCatModelos()== null)
    		return "";
    	return vehi.getCatModelos().getDescripcion();
    }
    public String getCveMarca() 
    {
    	if(vehi.getCatModelos() == null)
    		return "";
    	return vehi.getCatModelos().getId().getCatMarcas().getCveMarca().toString();
    }
    
    public String getCveModelo() 
    {
    	if(vehi.getCatModelos() == null)
    		return "";
    	return vehi.getCatModelos().getId().getCveModelo().toString();
    }
//    public String getCveUsoVehiculo() {
//    	if(vehi.getCatUsoVehiculo() == null || vehi.getCatUsoVehiculo().getCveUsoVehiculo() == null)
//    		return "";
//    	return vehi.getCatUsoVehiculo().getCveUsoVehiculo().toString();
//    }
//    
    public String getFFactureSeg() 
    {
    	if(vehi.getUsado()== null)
    		return "";
    	if(vehi.getUsado().equals("N"))
    		return sInsure.format(new Date()); 
    	if(vehi.getFechaFactura() == null)
    		return "";
    	return sInsure.format(vehi.getFechaFactura());
    }

	public Vehiculos getVehi() {
		return vehi;
	}
	public void setVehi(Vehiculos vehi) {
		this.vehi = vehi;
	}
	
	public String getModalidad()
	{
		if(vehi == null || vehi.getCatTipoVehiculo() == null)
			return "";
		RelModalidadTipoDAO rmtDAO = new RelModalidadTipoDAO();
		List<RelModalidadTipo> rmts = rmtDAO.findByProperty("id.catTipoVehiculo", vehi.getCatTipoVehiculo());
		for(RelModalidadTipo rmt : rmts)
		{
			return rmt.getId().getCatModalidades().getCveModalidad();
		}
		return "";
	}
}
