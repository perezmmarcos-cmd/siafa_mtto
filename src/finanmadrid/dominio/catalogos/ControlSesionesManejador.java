package finanmadrid.dominio.catalogos;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.LoginConstantes.EstatusSesiones;
import finanmadrid.constantes.LoginConstantes.TipoSesionesAbiertas;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.seguridad.LimpiarSesionesSqlFilter;
import finanmadrid.persistencia.filters.seguridad.LimpiarSesionesSqlFilter.ActualizarSesiones;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatTipoSesion;
import finanmadrid.persistencia.servicios.FilterService;

public class ControlSesionesManejador extends SiafaManejador implements ControlSesionesService {
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlSesionesService#obtenerTotalSesiones(java.lang.Long)
	 */
//	@Override
//	public Long obtenerTotalSesiones(final Long idUsuario) throws FinanMadridException {
//		try {
//			
//			FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ",idUsuario);
//			return fmatfTBitacoraLogeo.getFmatfTCatTipoSesion().getIdTipoSesion();
//			
//		} catch (Exception e) {
//			throw new FinanMadridException(e, "error.general", "Error en obtenerTotalSesiones.");
//		}
//	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlSesionesService#obtenerTotalPreguntas(java.lang.Long)
	 */
	@Override
	public int obtenerTotalPreguntas(final Long idUsuario)throws FinanMadridException {
		try {
			int cont = 0;
			
			Long conteoBig = (Long) findUniqueByProperties(FmatfTBitacPreguntasSesion.class, UniqueOperation.count(),"catUsuarios.idUsuario = ? ",idUsuario);
			
			if (conteoBig != null) {
				cont = conteoBig.intValue();
			}
			
			return cont;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerTotalPreguntas.");
		}
	}
	
		
	
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#controladorSesiones(java.lang.Long)
		 */
		public boolean controladorSesiones(Long idUsuario, Long idNumeroSesiones)throws FinanMadridException {
			
			try {
				
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);

				Long minutosFijos = ParametrosSistema.obtenerValorLong(IndiceParametros.REGS_NO_MINUTOS_VALIDAR);
				Long minutosSesion = 0L;
		
				if(fmatfTBitacoraLogeo.getFechaUltimaSesion() != null){
					minutosSesion = consultarTiempo(fmatfTBitacoraLogeo.getFechaUltimaSesion());
				}
				
				
				if( minutosSesion <= minutosFijos || fmatfTBitacoraLogeo.getFechaUltimaSesion() == null || "".equals(fmatfTBitacoraLogeo.getFechaUltimaSesion()) ){
							if(EstatusSesiones.SESION_DISPONIBLE.getId().equals(consultarSesiones(idUsuario)) ) {
								guardarSesionesValidas(idUsuario, idNumeroSesiones);
								return true;
							}else{
								return false;	
							}
				}
				//entra por tiempo [listener]
				else if(minutosSesion > minutosFijos && EstatusSesiones.SESION_DISPONIBLE.getId().equals(fmatfTBitacoraLogeo.getFmatfTCatTipoSesion().getIdTipoSesion())  ){
					guardarSesionesValidas(idUsuario, idNumeroSesiones);
						return true;
				}
				//bloquea sesion por mas de 15 minutos tomando en cuenta que haya una sesion activa
				else if(minutosSesion > minutosFijos && EstatusSesiones.SESION_BLOQUEADA.getId().equals(fmatfTBitacoraLogeo.getFmatfTCatTipoSesion().getIdTipoSesion()) 
							&& fmatfTBitacoraLogeo.getControlPantallasPassword() == null){
						return false;
				}
					
					
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Al validar estado de la sesion");
			}
			return false;
		}
		
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#liberarSesiones(java.lang.Long)
		 */
		public void liberarSesiones(Long idUsuario) throws FinanMadridException {
			try {
				if(EstatusSesiones.SESION_BLOQUEADA.getId().equals(consultarSesiones(idUsuario))){
					guardarLimpiandoSesiones(idUsuario);
				}
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en liberarSesiones.");
			}
		} 
		
//		public void liberarSesiones(FmatfTBitacoraLogeo bitacoraLogeo) throws FinanMadridException {
//			try {
//				
//				if(bitacoraLogeo.getFechaUltimaSesion() != null) {
//					
//					Long minutosFijos = ParametrosSistema.obtenerValorLong(IndiceParametros.REGS_NO_MINUTOS_VALIDAR);
//					Long minutosSesion = consultarTiempo(bitacoraLogeo.getFechaUltimaSesion());
//					
//					 if(minutosSesion > minutosFijos){
//						 bitacoraLogeo.setControlSesiones(SiafaConstantes.CERO_LONG);
//						 bitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion(EstatusSesiones.SESION_DISPONIBLE.getId()));
//					}
//				}
//				
//			} catch (Exception e) {
//				throw new FinanMadridException(e, "error.general", "Error en liberarSesiones.");
//			}
//		} 
		
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#consultarSesiones(java.lang.Long)
		 */
		public Long consultarSesiones(Long idUsuario)throws FinanMadridException{
			try {
				
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);
				
				Long sesionId = fmatfTBitacoraLogeo.getFmatfTCatTipoSesion().getIdTipoSesion();
				
				if(fmatfTBitacoraLogeo.getFechaUltimaSesion() != null) {
					
					Long minutosFijos = ParametrosSistema.obtenerValorLong(IndiceParametros.REGS_NO_MINUTOS_VALIDAR);
					Long minutosSesion = consultarTiempo(fmatfTBitacoraLogeo.getFechaUltimaSesion());
					
					 if(minutosSesion > minutosFijos){
						 sesionId = EstatusSesiones.SESION_BLOQUEADA.getId();
					}
					
				}
					
				return sesionId;
					
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en consultarSesiones.");
			}
		} 
		
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#limpiarTotalSesiones()
		 */
		public void limpiarTotalSesiones()throws FinanMadridException{
			try {
				LimpiarSesionesSqlFilter filter = new LimpiarSesionesSqlFilter();
				filter.setProcesamiento(ActualizarSesiones.UPDATE);
				filterService.executeBySqlFilter(filter);
			
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en limpiarTotalSesiones.");
			}
		} 
		
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#consultarPantallaPassword(java.lang.Long)
		 */
		public Long consultarPantallaPassword(Long idUsuario)throws FinanMadridException{
			try {
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);
				return fmatfTBitacoraLogeo.getControlPantallasPassword();
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en consultarPantallaPassword.");
			}
		} 

		
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#guardarSesionesValidas(java.lang.Long)
		 */
		@Override
		public void guardarSesionesValidas(Long idUsuario, Long idNumeroSesiones)throws FinanMadridException{
			try {
					if(TipoSesionesAbiertas.UNA_SESION.getId().equals(idNumeroSesiones)){
						FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);
						fmatfTBitacoraLogeo.setControlSesiones(SiafaConstantes.UNO_LONG);
						fmatfTBitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion( EstatusSesiones.SESION_BLOQUEADA.getId()));
						fmatfTBitacoraLogeo.setFechaUltimaSesion(new Date());
						guardar(fmatfTBitacoraLogeo);

					}else if(TipoSesionesAbiertas.DOS_SESION.getId().equals(idNumeroSesiones)){
						FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);
						fmatfTBitacoraLogeo.setControlSesiones(fmatfTBitacoraLogeo.getControlSesiones()+SiafaConstantes.UNO_LONG);
						if( SiafaConstantes.UNO_LONG < fmatfTBitacoraLogeo.getControlSesiones() ){
							fmatfTBitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion( EstatusSesiones.SESION_BLOQUEADA.getId()));
						}else{
							fmatfTBitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion( EstatusSesiones.SESION_DISPONIBLE.getId()));
						}
						fmatfTBitacoraLogeo.setFechaUltimaSesion(new Date());
						guardar(fmatfTBitacoraLogeo);

					}
				
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en guardarSesionesValidas.");
			}
		}
		
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#guardarLimpiandoSesiones(java.lang.Long)
		 */
		public void guardarLimpiandoSesiones(Long idUsuario)throws FinanMadridException{
			try {
					FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);
					fmatfTBitacoraLogeo.setControlSesiones(SiafaConstantes.CERO_LONG);
					fmatfTBitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion(EstatusSesiones.SESION_DISPONIBLE.getId()));
					
					guardar(fmatfTBitacoraLogeo);
					
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en guardarLimpiandoSesiones.");
			}
		} 
		
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#guardarPantallaPassword(java.lang.Long, java.lang.Long)
		 */
		public void guardarPantallaPassword(Long idUsuario, Long idPantalla)throws FinanMadridException{
			try {
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);
				fmatfTBitacoraLogeo.setControlPantallasPassword(idPantalla);
				guardar(fmatfTBitacoraLogeo);
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en guardarPantallaPassword.");
			}
		} 
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.catalogos.ControlSesionesService#guardarPantallaPasswordLimpiar(java.lang.Long)
		 */
		public void guardarPantallaPasswordLimpiar(Long idUsuario)throws FinanMadridException{
			try {
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);
				fmatfTBitacoraLogeo.setControlPantallasPassword(null);
				guardar(fmatfTBitacoraLogeo);
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en guardarPantallaPassword.");
			}
		} 
		
		/**
		 * consultar diferencia de fechas
		 * @param fecha
		 * @return
		 * @throws FinanMadridException
		 */
		public Long consultarTiempo(Date fecha)throws FinanMadridException{
			try {
				Date fechaBD = null;
		        Date fechaServidor = null;
		        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd HH:mm");
	
		        fechaBD = formato.parse(Parser.obtenerHhMmmGuion(fecha));
		        fechaServidor = formato.parse(Parser.obtenerHhMmmGuion(new Date()));
	
		        Calendar calendarInicio = Calendar.getInstance();
		        Calendar calendarFinal = Calendar.getInstance();
		 
		        calendarInicio.setTime(fechaBD);
		        calendarFinal.setTime(fechaServidor);
		        
		        long milisegundos1 = calendarInicio.getTimeInMillis();
		        long milisegundos2 = calendarFinal.getTimeInMillis();
		        long diferenciaMilisegundos = milisegundos2 - milisegundos1;
		        
		        long diffMinutos =  Math.abs (diferenciaMilisegundos / (60 * 1000));
		        
		        return diffMinutos;
					
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en consultarTiempo.");
			}
		}
		
		/**
		 * 
		 * @param idUsuario
		 * @throws FinanMadridException
		 */
//		public void guardarSesionesNoControladas(Long idUsuario)throws FinanMadridException{
//			try {
//				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ", idUsuario);
//				fmatfTBitacoraLogeo.setFechaUltimaSesion(new Date());
//				guardar(fmatfTBitacoraLogeo);
//			} catch (Exception e) {
//				throw new FinanMadridException(e, "error.general", "Error en guardarSesionesValidasXtiempo.");
//			}
//		}
		
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	
}
