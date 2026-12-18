package finanmadrid.dominio.calidad;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCalidadBitacora;
import finanmadrid.persistencia.pojo.FmatfTCatStatusCalidad;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class CalidadDatosManejador extends SiafaManejador implements CalidadDatosService {
	private static final Log log = LogFactory.getLog(CalidadDatosManejador.class);
	private FilterService filterService;
	private CalificarService calificarManejador;

	@Override
	public void guardarEstatusCalidad(Long idProsOper, Long idEstatusCalidad, Long idUsuario) throws FinanMadridException {
		log.debug("guardarTipoPersonaFisica...");
		try {
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
			if("ACTIVO".equals(catParametros.getValor())) {
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
				if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
					if(SiafaConstantes.CALIDAD_APROBADO.equals(idEstatusCalidad)) {
						ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
						prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.APROBADO.getClave()));
						guardar(prospectoOperaciones);
					}
					
					CatUsuarios catUsuarios = (CatUsuarios) findUniqueByProperties(CatUsuarios.class, "idUsuario = ? ", idUsuario);
					calificarManejador.enviarCorreoContrato(idProsOper,catUsuarios.getUsuario());	
				}		
			}
						
			FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(fmatfTCalidadBitacora == null){
				FmatfTCalidadBitacora calidad =  new FmatfTCalidadBitacora();
				calidad.setFmatfTCatStatusCalidad(new FmatfTCatStatusCalidad(idEstatusCalidad));
				calidad.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				calidad.setCatUsuarios(new CatUsuarios(idUsuario));
				guardar(calidad);
			}else{
				fmatfTCalidadBitacora.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatfTCalidadBitacora.setFmatfTCatStatusCalidad(new FmatfTCatStatusCalidad(idEstatusCalidad));
				fmatfTCalidadBitacora.setCatUsuarios(new CatUsuarios(idUsuario));
				guardar(fmatfTCalidadBitacora);
				
//				FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class
//						, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
				
//				try {
//							
//								if(reestructuradosActualizar!=null){
//								//						if(new Long(7L).equals(forma.getComboEstatusCalidad())){
//								//						SMTPTempPLD smtpCalidad = new SMTPTempPLD();
//								//						
//								//						String contratos = ""; 
//								//						//String correos = "";
//								//						String direccion= "saguirre@finanmadrid.com.mx";
//								//						//String [] ccp = {"eledezma@cibanco.com","csantiago@cibanco.com","dhernandez@finanmadrid.com.mx","cobranza@cibanco.com"};
//								//						
//								//						String ccp[] = new String[4];
//								//						ccp[0] = "eledezma@cibanco.com";
//								//						ccp[1] = "csantiago@cibanco.com";
//								//						ccp[2] = "dhernandez@finanmadrid.com.mx";
//								//						ccp[3] = "cobranza@cibanco.com";
//								//					
//								//						
//								//						contratos += "La solicitud reestructurada: "+forma.getIdProsOper()+" ha sido aprobada por calidad de datos  \n";
//								//						String leyeda = " ";
//								//						smtpCalidad.sendEstatusAprobadoCalidad
//								//						(contratos
//								//								, direccion
//								//								, ccp
//								//								, null
//								//								, null
//								//								, false
//								//								, null
//								//								, null
//								//								, leyeda
//								//								, ""
//								//								,null
//								//								,new Long(0L));
//								//					}	
//								}
//									
//								} catch (Exception e) {
//									e.printStackTrace();
//								}
			}
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarEstatusCalidad");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setCalificarManejador(CalificarService calificarManejador) {
		this.calificarManejador = calificarManejador;
	}
	
}
