package finanmadrid.dominio.solicitud.solicitante.fisico;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatfTParametrosScoring;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

/**
 * 
 * @author cchora
 * @author amarroqu
 *
 */
public class InformacionEconomicaManejador extends SiafaManejador implements InformacionEconomicaService {
	private static Log log = LogFactory.getLog(InformacionEconomicaManejador.class);
	
	private ProspectoService prospectoManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.InformacionEconomicaService#consultarInfomacionEconomica(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, java.lang.Long)
	 */
	@Override
	public InfEconomicaFisica consultarInfomacionEconomica(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException {
		log.debug("Consultando información económica de la persona física "+idPersona+ " en la solicitud " + prospectoOperacion.getIdProsOper());
		
		try {
			InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.FISICA.getId(), null, TipoAccesorio.INFORMACION_ECONOMICA_FISICA.getIdLong(), idRol, AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoManejador.findUniqueByEntity(prospecto);
			if (prospecto != null){
				infEconomicaFisica = (InfEconomicaFisica) findById(prospecto.getId().getIdAccesorio(), InfEconomicaFisica.class);
			}
			return infEconomicaFisica;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar información económica de la persona física "+idPersona+ " en la solicitud " + prospectoOperacion.getIdProsOper());
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.InformacionEconomicaService#consultarInfomacionEconomicaMoral(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, java.lang.Long)
	 */
	@Override
	public InfEconomicaMoral consultarInfomacionEconomicaMoral(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException {
		log.debug("Consultando información económica de la persona moral "+idPersona+ " en la solicitud " + prospectoOperacion.getIdProsOper());
		
		try {
			InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.MORAL.getId(), null, TipoAccesorio.INFORMACION_ECONOMICA_MORAL.getIdLong(), idRol, AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoManejador.findUniqueByEntity(prospecto);
			if (prospecto != null){
				infEconomicaMoral = (InfEconomicaMoral) findById(prospecto.getId().getIdAccesorio(), InfEconomicaMoral.class);
			}
			return infEconomicaMoral;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar información económica de la persona moral "+idPersona+ " en la solicitud " + prospectoOperacion.getIdProsOper());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.InformacionEconomicaService#consultarInfomacionEconomicaMoral(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, java.lang.Long)
	 */
	@Override
	public Double consultarMensualidad(Long idProsOper) {
		Double mensualidad =0.0;
		try {
		
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion) findUniqueByProperty("idProsOper", idProsOper, VwProsVehiculoCotizacion.class);
		mensualidad =vwProsVehiculoCotizacion.getCotizaciones().getMensualidad(); 
		return mensualidad;
		
			
		} catch (Exception e) {
//			throw new FinanMadridException(e,"error.general","Error al consultar información económica de la persona moral  en la solicitud " );
			return null;
		}
	}
	public String generaAtributoColorCP( Double capacidadPago){
		FmatfTParametrosScoring parametrosScoring = this.obtenerParametrosScoring();
		capacidadPago = 		Math.floor(capacidadPago * 100) / 100;
		
		if(capacidadPago.floatValue() < parametrosScoring.getCapacidadPago()){
			 return "color:red";
		}else if(capacidadPago.floatValue() ==parametrosScoring.getCapacidadPago() ){
			return "color:yellow";
		}else if(capacidadPago.floatValue() >parametrosScoring.getCapacidadPago() ){
			return "color:green";
		}else return "";
	}
	private FmatfTParametrosScoring obtenerParametrosScoring(){
		FmatfTParametrosScoring parametros = (FmatfTParametrosScoring) findById(2L, FmatfTParametrosScoring.class);
		FmatfTParametrosScoring resultado  = new FmatfTParametrosScoring();
		
		resultado.setCapacidadPago(parametros.getCapacidadPago());
		resultado.setIngresosMinimos(parametros.getIngresosMinimos());
		resultado.setMontoCredCtasPre(parametros.getMontoCredCtasPre());
		resultado.setPctMinAmex(parametros.getPctMinAmex()/100);
		resultado.setPctMinHipotecario(parametros.getPctMinHipotecario()/100);
		resultado.setPctMinPagosFijos(parametros.getPctMinPagosFijos()/100);
		resultado.setPctMinRevolvente(parametros.getPctMinRevolvente()/100);
		resultado.setPctNumCuentasRech(parametros.getPctNumCuentasRech()/100);
		resultado.setPctRiesgoVivoRech(parametros.getPctRiesgoVivoRech()/100);
		return resultado;
	}
	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}


}
