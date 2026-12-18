package finanmadrid.forms.apertura.cotizador;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;

public interface Carable extends ValueObject
{
	public String getCboAnio();
	public void setCboAnio(String cboAnio);
	public String getCboCiudad();
	public void setCboCiudad(String cboCiudad);
	public String getCboEstado();
	public void setCboEstado(String cboEstado);
	public String getCboMarca();
	public void setCboMarca(String cboMarca);
	public String getCboModelo();
	public void setCboModelo(String cboModelo);
	public String getCboRamo();
	public void setCboRamo(String cboRamo);
	public String getCboTipoVehiculo();
	public void setCboTipoVehiculo(String cboTipoVehiculo);
	public String getCboUsoVehiculo();
	public void setCboUsoVehiculo(String cboUsoVehiculo);
	public String getRadUsado();
	public void setRadUsado(String radUsado);
	public String getHdidvehiculo();
	public void setHdidvehiculo(String hdidvehiculo);
	public List<NombreValor> getListaAnio();
	public void setListaAnio(List<NombreValor> listaAnio);
	public List<NombreValor> getListaCiudad();
	public void setListaCiudad(List<NombreValor> listaCiudad);
	public List<NombreValor> getListaEstado();
	public void setListaEstado(List<NombreValor> listaEstado);
	public List<NombreValor> getListaMarca();
	public void setListaMarca(List<NombreValor> listaMarca);
	public List<NombreValor> getListaModelo();
	public void setListaModelo(List<NombreValor> listaModelo);
	public List<NombreValor> getListaTipoVehiculo();
	public void setListaTipoVehiculo(List<NombreValor> listaTipoVehiculo);
	public List<NombreValor> getListaUsoVehiculo();
	public void setListaUsoVehiculo(List<NombreValor> listaUsoVehiculo);
	public String getTipoPersona();
	//public void setHdtipousuario(String hdtipousuario);
	public List<NombreValor> getListaRamo();
	public String getHdusado();
	public void setListaRamo(List<NombreValor> listaRamo);
	public void setHdusado(String hdusado);
}
