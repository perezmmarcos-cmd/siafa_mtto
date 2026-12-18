package finanmadrid.dominio.activacion;

import java.util.List;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;

public class ActivacionRecaManejador extends SiafaManejador implements ActivacionRecaService {

	@SuppressWarnings("unchecked")
	public String obtenerRECA(Long idProsOper)throws FinanMadridException{
		try {
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Cotizaciones cotizaciones = 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CondicionesTarifa condicionesTarifa = 
				(CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
			
			List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) findByProperties(RelTarifaVariante.class, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());
			
			
			if(!relTarifaVarianteList.isEmpty() ){
				
					Prospecto prospectoMoral = (Prospecto)  findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = 1 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(prospectoMoral != null){
						CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RECA_SUBPRIME_MORALES);
						return catParametros.getValor();
					}else{
						Prospecto prospectoFisico = (Prospecto)  findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 4 and id.catRoles.idRol = 1 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
						Fisicas fisicas = (Fisicas)  findUniqueByProperties(Fisicas.class, " idPersona = ? ",prospectoFisico.getId().getIdPersona());
						if(new Integer(1).equals(fisicas.getActividad())){
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RECA_SUBPRIME_FISICAS_AE);
							return catParametros.getValor();
						}else if(new Integer(2).equals(fisicas.getActividad())){
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RECA_SUBPRIME_FISICAS);
							return catParametros.getValor();
						}else{
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RECA_SUBPRIME_FISICAS);
							return catParametros.getValor();
						}
					}
				
			}else{
				
					Prospecto prospectoMoral = (Prospecto)  findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = 1 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(prospectoMoral != null){
						CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RECA_MORALES);
						return catParametros.getValor();
					}else{
						Prospecto prospectoFisico = (Prospecto)  findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 4 and id.catRoles.idRol = 1 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
						Fisicas fisicas = (Fisicas)  findUniqueByProperties(Fisicas.class, " idPersona = ? ",prospectoFisico.getId().getIdPersona());
						if(new Integer(1).equals(fisicas.getActividad())){
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RECA_FISICAS_AE);
							return catParametros.getValor();
						}else if(new Integer(2).equals(fisicas.getActividad())){
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RECA_FISICAS);
							return catParametros.getValor();
						}else{
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RECA_FISICAS);
							return catParametros.getValor();
						}
					}
				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerRECA.");
		}
		
	}
	
}
