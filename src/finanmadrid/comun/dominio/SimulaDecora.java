package finanmadrid.comun.dominio;

import java.util.List;

import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.cotizador.AccesFinanciaManejador;
import finanmadrid.dominio.apertura.cotizador.DatosVehiculoManejador;
import finanmadrid.persistencia.pojo.Vehiculos;

public class SimulaDecora  
{	
	private Vehiculos vehiculo;
	private List<AccesorioFinanciableBean> accs;
 
	public List<AccesorioFinanciableBean> getAccs() {
		return accs;
	}

	public void setAccs(List<AccesorioFinanciableBean> accs) {
		this.accs = accs;
	}

	public Vehiculos getVehiculo() {
		return vehiculo;
	}

	public void setVehiculo(Vehiculos vehiculo) {
		this.vehiculo = vehiculo;
	}
	
	public String getAccFP(AccesorioFinanciableBean acc, int fp) //get accesorio financiado by way to pay
	{
		if(( acc.getFinan() == null && fp == 1) || fp == 1 && acc.getFinan().equals("S") || ( acc.getFinan() == null && fp == 2) || 
			fp == 2 && acc.getFinan().equals("N"))
		{
			return Str.toMoneda(acc.getMonto());
		}
		return Str.toMoneda(0);
	}
	
	public void mkVehi(String idMod, String idMarca, String anio, String idRamo)
	{
		if(!Parser.isCad(idMod) || !Parser.isCad(idMarca) || !Parser.isCad(anio) || !Parser.isCad(idRamo))
		{
			vehiculo = null;
			return;
		}
		DatosVehiculoManejador hand = new DatosVehiculoManejador();
		vehiculo = hand.mkVehi(idMod, idMarca, anio, idRamo);
	}
	
	public AccesorioFinanciableBean getAccFinan(int tp)
	{
		if(accs == null)
			return new AccesorioFinanciableBean();
		for(AccesorioFinanciableBean acc : accs)
		{
			if(acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == tp)
				return acc;
		}
		return new AccesorioFinanciableBean();
	}
	
	public double getMontoTp(int tp)
	{
		if(accs == null)
			return 0;
		AccesFinanciaManejador handler = new AccesFinanciaManejador();
		return handler.mkMontoTp(accs,tp);
	}
}
