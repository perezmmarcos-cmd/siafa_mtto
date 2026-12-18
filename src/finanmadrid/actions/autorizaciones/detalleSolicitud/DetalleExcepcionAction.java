package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ExcepcionesForm;
import finanmadrid.persistencia.ext.pojo.SaldosImpagadosExt.CamposSaldosImpagados;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatftCatMotivoExcepcion;
import finanmadrid.persistencia.pojo.FmatftRegistroExcepciones;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import hildebrando.framework.util.CalcularRFC;
import hildebrando.framework.util.OperacionesUtil;

/**
 * 
 * @author amarroqu
 */
public class DetalleExcepcionAction extends DetalleSolicitudAction { 
//extends AutorizacionBaseAction {
	private static final Log log = LogFactory.getLog(DetalleExcepcionAction.class);
	
	public static final String FORWARD_CALIFICACION = "detalleExcepciones";
	
	private DatosUnidadService datosUnidadManejador;
	private CalificarService calificarManejador;
	
	private ObservacionesService observacionesManejador;

	
	@SuppressWarnings("unchecked")
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		log.info("Usuario:"+autorizacionBaseForm.getUser().getUsuario()+" - Ingreso a Pantalla de Carga Masiva de Cobranza  ...");		

		RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_CALIFICAR","CONSULTAR");
		tiempo.start();
		ExcepcionesForm excepcionesForm = (ExcepcionesForm) autorizacionBaseForm;
//		loadDetalle(excepcionesForm, session, request, response);
		long idProsOper = excepcionesForm.getIdProsOper();
		
		int hayExcepcion = 0;

		
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
		
		if (CalcularRFC.isRfcFisico(prospectoOperaciones.getRfc()))
			excepcionesForm.setTipoPersona(TipoPersona.FISICA);
		else 
			excepcionesForm.setTipoPersona(TipoPersona.MORAL);
		
		//guarda excepcion
		
//		switch (AutorizacionOperaciones.getIdByDescription(excepcionesForm.getOp())) {
		switch (AutorizacionOperaciones.getIdByDescription(excepcionesForm.getHayExcepcion())) {
		
			case GUARDAR:
				RegistroTiempos tiemp = new RegistroTiempos("AUTORIZACIONES_CALIFICAR","GUARDAR");
				tiemp.start();
				if(!"califica".equals( excepcionesForm.getOrigen())){//si no viene de calificacion de operacion 
					guardarExcepcion(excepcionesForm.getCatPerfilExcepcion().getIdPerfExcepcion(),
							excepcionesForm.getMotivosSeleccionados(),
							prospectoOperaciones,
							excepcionesForm.getTipoPersona(), 
							excepcionesForm.getUser(), hayExcepcion,excepcionesForm.getCatalogoClasificacion());
					excepcionesForm.setMensajeExito("El estatus ha sido modificado correctamente!");
				}else{
					if(new Long(4L).equals(excepcionesForm.getCatStatusOperacion().getCveStatus())){
						guardarExcepcion(excepcionesForm.getCatPerfilExcepcion().getIdPerfExcepcion(),
								excepcionesForm.getMotivosSeleccionados(),
								prospectoOperaciones,
								excepcionesForm.getTipoPersona(), 
								excepcionesForm.getUser(), hayExcepcion,excepcionesForm.getCatalogoClasificacion());
						excepcionesForm.setMensajeExito("El estatus ha sido modificado correctamente!");
					}else{
							throw new ValidationException("error.validacion","No se puede guardar excepciones, estatus permitido es Aprobado");
					}	
				}
				System.out.println("Guarda excepciones para solicitud:" +idProsOper) ;
//				guardarCalificacion(excepcionesForm.getProspectoOperaciones(), excepcionesForm.getIdPersona(),excepcionesForm.getTipoPersona(),excepcionesForm.getCatStatusOperacion(),excepcionesForm.getCausaEstatus(), excepcionesForm.getObservacion(), excepcionesForm.getDatosUnidad().getTotalFinanciado(),excepcionesForm.getCatUsuario(),excepcionesForm.getRefenciasPersonales(),excepcionesForm.getReferenciasLaborales(),excepcionesForm.getReferenciaasLabAval(),excepcionesForm.getReferenciasEstudio(),excepcionesForm.getResultadoBuroMoral(),excepcionesForm.getResultadoTelefonicoMoral());
				
				tiemp.detener();
				tiemp.imprimir();
				break;
			case ELIMINAR:
				RegistroTiempos tiempob = new RegistroTiempos("AUTORIZACIONES_CALIFICAR","GUARDAR");
				tiempob.start();
				calificarManejador.eliminarExcepcionesExistentes(prospectoOperaciones.getIdProsOper());
				excepcionesForm.setMensajeExito("El estatus ha sido modificado correctamente!");
				tiempob.detener();
				tiempob.imprimir();
				break;
			default:
				HashMap<String, Long> mapa = calificarManejador.obtenerExcepciones(idProsOper);
				
				Iterator it = mapa.keySet().iterator();
				String motivos= "";
				int count=0;
				while(it.hasNext()){
				  String key =(String) it.next();
				  if(key.contains("motivo")){
					  if(count==0)
						  motivos = mapa.get(key).toString();
					  else
						  motivos = motivos + ","+mapa.get(key).toString();
					  count++;
				  }
				  	
				  
				  if(key.contains("perfil")){
					  excepcionesForm.getCatPerfilExcepcion().setIdPerfExcepcion( mapa.get(key).intValue());
				  }
				  System.out.println("Clave: " + key + " -> Valor: " + mapa.get(key));
				  
				}
				excepcionesForm.setMotivosSeleccionados(motivos.toString());
				if(excepcionesForm.getMotivosSeleccionados()!=""){
					excepcionesForm.setHayExcepcion("1");
				}else{
					excepcionesForm.setHayExcepcion("2");
				}
				
				List<FmatftRegistroExcepciones> fmatftRegistroExcepcioneslist = (List<FmatftRegistroExcepciones>) 
				siafaManejador.findByProperties(FmatftRegistroExcepciones.class, "id.idProsOper = ? ",idProsOper);
				if(!fmatftRegistroExcepcioneslist.isEmpty()){
					for (FmatftRegistroExcepciones element : fmatftRegistroExcepcioneslist) {
						if(element.getIdClasificacion() != null){
							excepcionesForm.setCatalogoClasificacion(element.getIdClasificacion());
						}
					}
				}	
				
				RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", autorizacionBaseForm.getUser().getIdUsuario());
				CatPerfiles catPerfiles = (CatPerfiles) siafaManejador.findUniqueByProperties(CatPerfiles.class, "cvePerfil = ? ", relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil());

				if (new Long(0L).equals(catPerfiles.getCvePerfil()) || new Long(103L).equals(catPerfiles.getCvePerfil()) ||
						new Long(104L).equals(catPerfiles.getCvePerfil()) || new Long(138L).equals(catPerfiles.getCvePerfil())){
					excepcionesForm.setVisorCatalogoClasificacion("VISIBLE");
				}	
				
				
		}

		tiempo.detener();
		tiempo.imprimir();
	}

//	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		ExcepcionesForm excepcionesForm = (ExcepcionesForm) autorizacionBaseForm;
//		loadDetalle(excepcionesForm, session, request, response);
		long idProsOper = excepcionesForm.getIdProsOper(); 
		excepcionesForm.setAction("excepciones");


		List<FmatftCatMotivoExcepcion> excepcionListGen = calificarManejador.obtenerCatalogoMotivos(excepcionesForm.getTipoPersona().getId().intValue());
		
		excepcionesForm.setExcepcionList(new ArrayList());
		excepcionesForm.setExcepcionListSel(new ArrayList());
		asignarListasMotivos(excepcionListGen,excepcionesForm.getExcepcionList(),excepcionesForm.getExcepcionListSel(), excepcionesForm.getMotivosSeleccionados());
		
		excepcionesForm.setPerfilExcepcionList(calificarManejador.obtenerCatalogoPerfiles());

		excepcionesForm.setAction("excepciones");
		excepcionesForm.setForward("detalleExcepciones");;
	}
	
	private void asignarListasMotivos(List<FmatftCatMotivoExcepcion> listaReferencia,List<FmatftCatMotivoExcepcion> listaInicial,List<FmatftCatMotivoExcepcion> listaFinal, String motivosSel){

		
		if(motivosSel != null && motivosSel!= ""){
			String motivos[] =  motivosSel.split(",");
			if(motivos.length>0){
				for (FmatftCatMotivoExcepcion elem :listaReferencia){
					for (int i=0; motivos.length>i ;i++){
						int motivo = new Integer(motivos[i]).intValue();
						if(elem.getIdExcepcion().intValue() == motivo){
							FmatftCatMotivoExcepcion nuevo = new FmatftCatMotivoExcepcion(new Integer(elem.getIdExcepcion()), new String(elem.getDescripcion()));
							listaFinal.add(nuevo);
						}
					}	
				}
				HashMap<Integer, FmatftCatMotivoExcepcion> hm = new HashMap<Integer, FmatftCatMotivoExcepcion>();
				
				for (FmatftCatMotivoExcepcion elem :listaReferencia)
					hm.put(elem.getIdExcepcion(),elem);
				
				for (int i=0; motivos.length>i ;i++){
					Integer motivo = new Integer(motivos[i]).intValue();
					hm.remove(motivo);
				}
				Collection<FmatftCatMotivoExcepcion> collecMotivos = hm.values();
				Iterator<FmatftCatMotivoExcepcion> it = collecMotivos.iterator();
				while(it.hasNext()){
					FmatftCatMotivoExcepcion nuevo = it.next();
					listaInicial.add(new FmatftCatMotivoExcepcion(new Integer(nuevo.getIdExcepcion()), new String(nuevo.getDescripcion())));
				}
			}
		}else{
			for (FmatftCatMotivoExcepcion elem :listaReferencia){
				FmatftCatMotivoExcepcion nuevo =new FmatftCatMotivoExcepcion(new Integer(elem.getIdExcepcion()), new String(elem.getDescripcion()));
				nuevo.setIdExcepcion(elem.getIdExcepcion());
				nuevo.setDescripcion(elem.getDescripcion());
				listaInicial.add(nuevo);
			}
		}
	}


	private void guardarCalificacion(ProspectoOperaciones prospectoOperacion, Long idPersona ,TipoPersona tipoPersona, CatStatusOperacion nuevoCatStatusOperacion, int[] causaEstatus, String observacion, double totalFinanciado, CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral) throws FinanMadridException, ValidationException{
		log.info("Usuario: " +usuario.getUsuario() + " - Calificando solicitud "+prospectoOperacion.getIdProsOper()+"...");
		calificarManejador.validarUsuarioCalificador(prospectoOperacion.getIdProsOper(), tipoPersona, nuevoCatStatusOperacion.getCveStatus(), usuario);
		calificarManejador.guardarCalificacion(prospectoOperacion.getIdProsOper(), idPersona, tipoPersona, nuevoCatStatusOperacion.getCveStatus(), causaEstatus, observacion, usuario,(referenciasPersonales==null)?"":referenciasPersonales, (referenciasLaborales==null)?"":referenciasLaborales, (referenciasAval==null)?"":referenciasAval, (referenciasEstudio==null)?"":referenciasEstudio, (resultadoBuroMoral==null)?"":resultadoBuroMoral, (resultadoTelefonicoMoral==null)?"":resultadoTelefonicoMoral,"INACTIVO");
		
	}
	@SuppressWarnings("unchecked")
	private void guardarExcepcion(Integer perfilSeleccionado,
							String motivosSeleccionados,
							ProspectoOperaciones prospectoOperacion,
							TipoPersona tipoPersona, 
							CatUsuarios usuario, int hayExcepcion, Long clasificacion ) throws FinanMadridException, ValidationException{
		
		log.info("Usuario: " +usuario.getUsuario() + " - Guardando solicitud "+prospectoOperacion.getIdProsOper()+"...");
		String []arrMotivos;
//		if(hayExcepcion==1){
			if(motivosSeleccionados.length() >0 ){
				if(perfilSeleccionado == null || perfilSeleccionado.intValue() ==0)
					throw new ValidationException("error.validacion","No se seleccionaron perfil de quien autoriza");
				
				int numMaxMotivos = calificarManejador.validarMaxMotivos(new Integer (perfilSeleccionado.intValue()));
//				System.out.println("perfil:"+perfilSeleccionado);
				arrMotivos = motivosSeleccionados.split(",");
				
				Boolean desactivarMotivos = true;
				
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
				if("ACTIVO".equals(catParametros.getValor())) {
					
					CatParametros perfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",AutorizacionesConstantes.PERFILES_AGREGAR_EXCEPCIONES);
					final String[] perfilesF = perfil.getValor().split(",");
					List<RelUsuarioPerfiles> relUsuarioExcepciones = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",usuario.getIdUsuario());
					for (RelUsuarioPerfiles element : relUsuarioExcepciones) {
						for (int i = 0; i < perfilesF.length; i++) {
							if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())) {
								desactivarMotivos =  false;
							}
						}
					}

					if(TipoPersona.MORAL.getId().equals(tipoPersona.getId())) {
						desactivarMotivos = true;
					}
				
				}
								
				if(desactivarMotivos) {
					if(arrMotivos.length > numMaxMotivos ) {
						throw new ValidationException("error.validacion","No se permiten mas de "+ numMaxMotivos + " motivos por perfil seleccionado");
					}					
				}
				
//				System.out.println("numMax:" + numMaxMotivos);
				
				calificarManejador.eliminarExcepcionesExistentes(prospectoOperacion.getIdProsOper()); 
				
				for (int i=0; i< arrMotivos.length ;i++){
					if(!arrMotivos[i].isEmpty()){
//						System.out.println("Guarda motivos id:"+ arrMotivos[i]);
//						System.out.println("Guarda motivos perfil id:"+perfilSeleccionado);
//						System.out.println("Guarda motivos perfil usuario:"+usuario.getIdUsuario().toString());
//						System.out.println("Guarda motivos perfil prosoperid:"+prospectoOperacion.getIdProsOper().toString());
							calificarManejador.guardarExcepcion(prospectoOperacion.getIdProsOper(),usuario.getIdUsuario(),
									perfilSeleccionado.longValue(),new Long(arrMotivos[i]),clasificacion );
					}
				}
			}else
				throw new ValidationException("error.validacion","No se seleccionaron motivos de excepcion ");
//		}else{
//			calificarManejador.eliminarExcepcionesExistentes(prospectoOperacion.getIdProsOper());
//		}
		
			
	}
	private void consultarEstadisticasPrescriptor(final DatosPerNiveles prescriptor, final ExcepcionesForm excepcionesForm) throws FinanMadridException {
		// Cantidad total de todas las solicitiudes menos las que tengan estatus parcial x
		excepcionesForm.setTotalIngresadas((Integer)calificarManejador.contarSolicitudes(prescriptor, false,EstatusOperacion.PARCIAL.getClave()));
		//Total financiado de todas las solicitiudes menos las que tengan estatus parcial
		excepcionesForm.setImporteIngresadas((Double)calificarManejador.consultarMontoFinanciado( UniqueOperation.sum(VwMontoFinanciado.MONTO), prescriptor,false,EstatusOperacion.PARCIAL.getClave()));
//		excepcionesForm.setImporteIngresadas((Double)solicitudesEstadisticasManejador.consultarMontoFinanciado(UniqueOperation.sum(VwMontoFinanciado.MONTO), prescriptor,false,EstatusOperacion.PARCIAL.getClave()));
		
		// Cantidad total de solicitiudes con estatus "RECHAZADOS"
		excepcionesForm.setTotalRechazadas((Integer)calificarManejador.contarSolicitudes(prescriptor, true,EstatusOperacion.RECHAZADO.getClave()));
//		Total financiado de solicitiudes con estatus "RECHAZADOS"
		excepcionesForm.setImporteRechazadas((Double)calificarManejador.consultarMontoFinanciado(UniqueOperation.sum(VwMontoFinanciado.MONTO), prescriptor,true,EstatusOperacion.RECHAZADO.getClave()));
		
		List<Long> estatusOperacionList = new ArrayList<Long>();
		estatusOperacionList.add(EstatusOperacion.FALLIDO.getClave());
		estatusOperacionList.add(EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave());
		estatusOperacionList.add(EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave());
		estatusOperacionList.add(EstatusOperacion.JURIDICO.getClave());
		estatusOperacionList.add(EstatusOperacion.SINIESTRO.getClave());
		estatusOperacionList.add(EstatusOperacion.VEHICULO_RETIRADO.getClave());
		estatusOperacionList.add(EstatusOperacion.VENCIDO.getClave());
		estatusOperacionList.add(EstatusOperacion.VIGENTE.getClave());
		
		// Cantidad total de operaciones ACTIVAS
		excepcionesForm.setTotalActivas(calificarManejador.contarOperaciones(prescriptor,true, estatusOperacionList.toArray(new Long[0])));		
		// Saldo Insoluto de las operaciones ACTIVAS
		excepcionesForm.setImporteActivas((Double)calificarManejador.consultarSaldoInsoluto(prescriptor,true, estatusOperacionList.toArray(new Long[0])));
		
		// Cantidad total de operaciones en JURIDICO
		excepcionesForm.setTotalJuridico(calificarManejador.contarOperaciones(prescriptor,true, EstatusOperacion.JURIDICO.getClave(),EstatusOperacion.FALLIDO.getClave()));		
		// Saldo Insoluto de las operaciones en JURIDICO
		excepcionesForm.setImporteJuridico((Double)calificarManejador.consultarSaldoInsoluto(prescriptor,true, EstatusOperacion.JURIDICO.getClave(),EstatusOperacion.FALLIDO.getClave()));
		
		// Cantidad de recibos IMPAGADOS a la fecha
		excepcionesForm.setTotalImpagadas(calificarManejador.consultarImpagados(UniqueOperation.count(), prescriptor,true, estatusOperacionList.toArray(new Long[0])).intValue());		
		// Saldo de los recibos IMPAGADOS a la fecha
		excepcionesForm.setImporteImpagadas(((Number)
				calificarManejador.consultarImpagados(
						UniqueOperation.sum(CamposSaldosImpagados.SALDOS_IMPAGADOS.getAtributo()), 
						prescriptor, 
						true, 
						estatusOperacionList.toArray(new Long[0]))).doubleValue());
		
		double indiceJuridico = 0.0;
		double indiceImpagadas = 0.0;
		if (excepcionesForm.getImporteActivas() != null && excepcionesForm.getImporteActivas() > 0) {
				indiceJuridico = OperacionesUtil.calcularPorcentaje(excepcionesForm.getImporteJuridico(), excepcionesForm.getImporteActivas());
				indiceImpagadas = OperacionesUtil.calcularPorcentaje(excepcionesForm.getImporteImpagadas(), excepcionesForm.getImporteActivas()); 
		}
		excepcionesForm.setIndiceJuricico(indiceJuridico);
		excepcionesForm.setIndiceImpagadas(indiceImpagadas);
	}
	
	
	
	private ObservacionOperaciones observacion(String observacion, final CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral) throws FinanMadridException{
		log.debug("Construyendo una observación según la naturaleza de la calificación...");
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setUsuario(usuario.getUsuario());
			//CatStatusOperacion catStatusOperacion = (CatStatusOperacion) catalogosService.findUniqueFromCatalog(CatStatusOperacion.class, cveCatStatusOperacion);
			StringBuffer stringBuffer = new StringBuffer();

			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(" / COMENTARIOS: " + observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales(referenciasPersonales);
			observacionOperaciones.setReferenciasLaborales(referenciasLaborales);
			observacionOperaciones.setReferenciasAval(referenciasAval);
			observacionOperaciones.setResultadoEstudioSocio(referenciasEstudio);
			observacionOperaciones.setResultadoBuroMoral(resultadoBuroMoral);
			observacionOperaciones.setResultadoTelefonicoMoral(resultadoTelefonicoMoral);
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observación de la calificación.");
		}
	}
	
	
	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}

	public void setCalificarManejador(CalificarService calificarManejador) {
		this.calificarManejador = calificarManejador;
	}

//	public void setOperacionesEstadisticasManejador(OperacionesEstadisticasService operacionesEstadisticasManejador) {
//		this.operacionesEstadisticasManejador = operacionesEstadisticasManejador;
//	}
//
//	public void setSolicitudesEstadisticasManejador(SolicitudesEstadisticasService solicitudesEstadisticasManejador) {
//		this.solicitudesEstadisticasManejador = solicitudesEstadisticasManejador;
//	}

	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}
	
	
}
