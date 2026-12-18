package hildebrando.framework.util.remote;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosManejador;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.servicios.CatalogosService;

public class RVehiculoBean {
	
	private CatalogosService catalogosService;
	private VehiculosManejador vehiculosManejador;
	
	public List<ClaveDescripcion> mkYears(int tp, int ramo, String usado) {
		try {
			List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();
			hand = vehiculosManejador.consultaAnios(ramo, usado);
			//DatosVehiculoManejador hand = new DatosVehiculoManejador();
			//return hand.mkCboAnios(ramo, usado);
			return hand;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public List<ClaveDescripcion> mkUso(int tipoVehiculo, Long broker) {
		try {
			List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();

			if(tipoVehiculo != 0){
				if (!broker.equals(TipoBroker.MAPFRE.getId()))// AperturaConstantes.ID_TIPO_BROKER_LORANT)
					hand = vehiculosManejador.consultarUsos(broker,tipoVehiculo);
				else
					hand = vehiculosManejador.consultarUsosMpafre();				
			}

			return hand;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public List<ClaveDescripcion> mkUsoTarifa(int tipoVehiculo) {
		try {
			List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();

			if(tipoVehiculo != 0){
				hand = vehiculosManejador.consultarUsosTarifas(tipoVehiculo);
//				if (!broker.equals(TipoBroker.MAPFRE.getId()))// AperturaConstantes.ID_TIPO_BROKER_LORANT)
//					hand = vehiculosManejador.consultarUsos(broker,tipoVehiculo);
//				else
//					hand = vehiculosManejador.consultarUsosMpafre();				
			}

			return hand;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<ClaveDescripcion> mkMarcas(int ramo, int year) {
		//MACA 30/Ene/2014 Nueva Arquitectura
		try {
			Long cveRamo = new Long(ramo);
			Long anio = new Long(year);
			List<ClaveDescripcion> cata = new ArrayList<ClaveDescripcion>();
			cata = vehiculosManejador.consultarMarcasParametros(cveRamo, anio);
			return cata;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public List<ClaveDescripcion> mkMarcasAP(int ramo, int year,int cveMarca) {
		//MACA 30/Ene/2014 Nueva Arquitectura
		try {
			Long cveRamo = new Long(ramo);
			Long anio = new Long(year);
			Long marca = new Long (cveMarca);
			List<ClaveDescripcion> cata = new ArrayList<ClaveDescripcion>();
			cata = vehiculosManejador.consultarMarcasParametrosAP(cveRamo, anio,  marca);
			return cata;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<ClaveDescripcion> mkModels(int year, int ramo, int marca, int broker) {
		Long cveRamo = new Long(ramo);
		Long anio = new Long(year);
		Long cveMarca = new Long(marca);
		Long idTipoBroker = new Long (broker);
		List<ClaveDescripcion> cata = new ArrayList<ClaveDescripcion>();
		List<CatModelos> catMod = new ArrayList<CatModelos>();
		try {
			if(idTipoBroker.equals( TipoBroker.MAPFRE.getId() )){
				catMod = (List<CatModelos>)vehiculosManejador.consultarModelos(cveRamo, cveMarca, anio);
				
			}else{
				catMod = (List<CatModelos>)vehiculosManejador.consultaModelosBroker(cveRamo, cveMarca, anio, idTipoBroker);	
			}
				
			
			for(CatModelos catModelos : catMod){
				cata.add(new ClaveDescripcion(catModelos.getId().getCveModelo(), catModelos.getDescripcion()));
			}
			Collections.sort(cata);
			return cata;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<ClaveDescripcion> mkCboTpVehiculo(int ramo) {
		//MACA 30/Ene/2014 Nueva Arquitectura
		try {
			Long cveRamo = new Long(ramo);
			List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();
			hand = catalogosService.getCatalogoComoClaveDescripcion(CatTipoVehiculo.class, "cveTipoVehiculo", "descripcion", true, "catTiposRamo.cveRamo", cveRamo);
			return hand;
			//DatosVehiculoManejador hand = new DatosVehiculoManejador();
			//return hand.mkCboTpVehiculo(new Long(ramo));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/*public String[] mkRange(String idProsOper, int tar) throws FinanMadridException {
		CotizadorManejador hand = new CotizadorManejador();
		return hand.mkRange(Parser.mkLong(idProsOper), new Long(tar));
	}*/

	// public String[] mkRangeS(int year, int tar, String use)
	// {
	// CotizadorManejador hand = new CotizadorManejador();
	// return hand.mkRange(new Long(year), new Long(tar), use);
	// }
	// * * * * Extensión de función anterior
	public String[] mkRangeS(int year, int tar, String use) throws Exception{
		// identifica tipo de tarifa
		try {
			Long anio = new Long(year);
			Long tarifa = new Long(tar);
			String[] s = { "", "" };
			
			CatTarifas tarifaC =(CatTarifas) vehiculosManejador.findById(tarifa, CatTarifas.class);
//			System.out.println("tarifa:" + tarifaC.getCatTipoAutoTarifa().getDescripcion());
//			System.out.println("tipo auto:" + use);
			if(tarifaC != null){
				if(tarifaC.getCatTipoAutoTarifa().getDescripcion().equals("AMBOS")||
						   tarifaC.getCatTipoAutoTarifa().getDescripcion().equals("NUEVO") && use.contains("N")||
						   tarifaC.getCatTipoAutoTarifa().getDescripcion().equals("USADO") && use.contains("S")
						   ){
					Long [] plazos =  vehiculosManejador.mkObtienePlazos(anio, tarifa, use);
					
					if(plazos == null && use.contains("S")){
						s[0]="No se definieron plazos máximos en tarifa";
						s[1]="";
					}
					if (plazos == null && use.contains("N")){
						s[0]="La tarifa seleccionada no cumple con las condiciones de tipo de auto, año o plazos. Verificar";
						s[1]="";
					}
					if(plazos!= null){
						s[0] = plazos[0].toString();
						s[1] = plazos[1].toString();	
					}	
				}else{
					s[0]="La tarifa seleccionada no corresponde con el tipo de auto a cotizar.";
					s[1]= "";
				}
			}
			
			return s;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	
	public String mkValidaMarca(String cveMarca) throws Exception{
		String respuesta="";
		try {
			CatMarcas marca = new CatMarcas();
			
			marca = (CatMarcas) vehiculosManejador.findUniqueByProperty("cveMarca", new Long(cveMarca),CatMarcas.class);
				if(marca.getBloqueado()==null ||marca.getBloqueado()==false)
					respuesta="";
				else {
					respuesta="Marca Bloqueada";
				}
			return respuesta;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
/*
	public String[] mkRange(Long year, Long tar, String use) throws FinanMadridException{
		
		String cade[] = { "0", "0" };
		if (year == null || tar == null)
			return cade;
		Long lr[] = vehiculosManejador.mkPlazo(tar, vehiculosManejador.plazoAge(year, use));//ya no se valida sobre Cat_antiguedad_plazo
		if (lr[0] != null)
			cade[0] = lr[0].toString();
		if (lr[1] != null)
			cade[1] = lr[1].toString();
		return cade;
		
	}	*/
	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setVehiculosManejador(VehiculosManejador vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}
	
}
