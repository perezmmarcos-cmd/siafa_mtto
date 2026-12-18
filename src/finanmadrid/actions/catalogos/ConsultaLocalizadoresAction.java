package finanmadrid.actions.catalogos;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.archivos.carga.CargaArchivoErrores;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.procesos.cobros.LocalizadoresErroresBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ReportesConstantes;
import finanmadrid.constantes.ReportesConstantes.TipoEstatusLocalizador;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.usuarios.LocalizaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.ConsultaLocalizadoresForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatFtCatLocalizadorInstala;
import finanmadrid.persistencia.pojo.FmatfTDetLocalizador;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.servicios.CatalogosService;
import hildebrando.framework.logging.Logger;

public class ConsultaLocalizadoresAction extends SiafaBaseAction {
	private Log log = LogFactory.getInstance(ConsultaLocalizadoresAction.class);
	
	private LocalizaService localizaManejador;
	private DomiciliosService domiciliosManejador;
	private CatalogosService catalogosService;	
	private ArchivosService archivosManejador;
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ConsultaLocalizadoresForm forma = (ConsultaLocalizadoresForm) baseForm;
		
		CatParametros perfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",ReportesConstantes.PERFILES_LAYOUT_LOCALIZADORES);
		final String[] perfilesF = perfil.getValor().split(",");
		@SuppressWarnings("unchecked")
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesF.length; i++) {
				if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())) {
					forma.setPerfilesCarganLayout(true);
				}
			}
		}
		
		if(forma.getIdProsOper() != null) {
			FmatfTDetLocalizador fmatfTDetLocalizador = (FmatfTDetLocalizador) siafaManejador.findUniqueByProperties(FmatfTDetLocalizador.class,"idProsOper = ? ",forma.getIdProsOper());
			if(fmatfTDetLocalizador != null) {
				if(fmatfTDetLocalizador.getFmatFtCatLocalizadorInstala() != null) {
					if(fmatfTDetLocalizador.getFmatFtCatLocalizadorInstala().getStatusInstalacion() != null) {
						forma.setEstatusInstalacion(fmatfTDetLocalizador.getFmatFtCatLocalizadorInstala().getDescripcion());
					}
				}
			}
		}
		
	}


	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ConsultaLocalizadoresForm forma = (ConsultaLocalizadoresForm) baseForm;
		
		forma.setForward("EXITO");
		DateFormat fechaActual = new SimpleDateFormat("yyyy-MM-dd");
		String sfechaActual = fechaActual.format(new Date());
		forma.setFecha_generacion(sfechaActual);
		
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, getClass().getName() + " user: " + forma.getUsr() + " op: " + forma.getOp());
			
			if (forma.getOp().equals("init")){
				validaOficina(forma);
				if(forma.getCboOficina().equals("0")){
					forma.setShowOficina(true);	
				}else{
					forma.setShowOficina(false);
				}
				
			}
			if (forma.getOp().equals("Consultar")){
				validaOficina(forma);
				
				Long idNivel1 = -1L;
				if(forma.getCboOficina()!=null){
					if (!forma.getCboOficina().equals("0")&&
							!forma.getCboOficina().equals("")){
						idNivel1 = new Long (forma.getCboOficina());	
					}	
				}else{
					idNivel1 = buscaOficina( forma.getUser().getIdUsuario());
				}
				
				forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
				forma.setLstClientesLocalizador(localizaManejador.consultaContratos(idNivel1,
																					(forma.getContrato()==null?"":forma.getContrato().trim()), 
																					forma.getRfc().toUpperCase(), 
																					forma.getNombre().toUpperCase(),
																					forma.getPaterno().toUpperCase(),
																					forma.getMaterno().toUpperCase(),
																					forma.getFechaInicioCons(),
																					forma.getFechaFinCons()));
				
				forma.setMensajeExitoCarga("Termino el proceso");
				
							
			}
			if (forma.getOp().equals("Editar")){
				
				obtieneDomicilios(forma);
				cargaCombos(forma);
				forma.setDetFechaInstala(forma.getDetFechaInstala() + " "+ forma.getDetHoraInstala());
				
				forma.setForward("DETALLE");
			}
			if (forma.getOp().equals("Guardar")){
				
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ReportesConstantes.LIMITE_TIEMPO_LOCALIZADORES);
				Calendar ahora = Calendar.getInstance();
		        int hora = ahora.get(Calendar.HOUR_OF_DAY);
		        int minuto = ahora.get(Calendar.MINUTE);

		        if (hora > Parser.mkLong(catParametros.getValor()) || (hora == Parser.mkLong(catParametros.getValor()) && minuto > 0)) {
		        	forma.setMsg("Ya son después de las "+Parser.mkLong(catParametros.getValor())+" PM. No se puede colocar cita.");
		        	obtieneDomicilios(forma);
					cargaCombos(forma);
					forma.setForward("DETALLE");
		            return;
		        }
				
				validaOficina(forma);
				
				Long idProsOper = forma.getIdProsOper();
				String sFechaInstalacion = forma.getDetFechaInstala();
				String nombreContacto = forma.getDetContacto();
				
				Integer tipoDomicilio = new Integer(forma.getRbTipoDomicilio());
				Long estatusInstalacion = TipoEstatusLocalizador.SIN_INSTALAR.getClave();
				
				FmatfTDetLocalizador datosInstalacion = new FmatfTDetLocalizador();
				
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd H:m");
				Date dFechaIstalacion = sdf.parse(sFechaInstalacion );
				
				SqlDomicilios domicilio = new SqlDomicilios();
				Domicilios domicilioAlterno = null;
				
				datosInstalacion.setFechaInstalacion(dFechaIstalacion);
				
				
				datosInstalacion.setIdProsOper(idProsOper);
				datosInstalacion.setFechaCaptura(new Date());
				
				datosInstalacion.setFmatFtCatLocalizadorInstala(new FmatFtCatLocalizadorInstala(estatusInstalacion));
				datosInstalacion.setNombreContacto(nombreContacto);
				
				datosInstalacion.setTipoDomicilio(tipoDomicilio);
				datosInstalacion.setIdDomicilioOtros(null);
				
				if(tipoDomicilio==1){//particular
					datosInstalacion.setIdDomicilio(new Long(forma.getIdDomParticular()));	
				}else if(tipoDomicilio==2){//Laboral
					datosInstalacion.setIdDomicilio(new Long(forma.getIdDomEmpleo()));
				}else if(tipoDomicilio==3){//Agencia
					datosInstalacion.setIdDomicilio(new Long(forma.getIdDomAgencia()));
				}else if(tipoDomicilio==4){//Domicilio Alterno
					//si el idomicilioOtros de la forma es cero se crea nuevo reg 
					
					domicilio.setAniosResidencia(0L);
					domicilio.setTipoDomicilio(3L);
					domicilio.setNumerarDomicilioXomni(null);
					domicilio.setUltimaModificacionDomicilio(new Date());
					
					domicilio.setCalle(forma.getTxtCalle());
					domicilio.setNumeroExt(forma.getTxtNoExt());
					domicilio.setNumeroInt(forma.getTxtNoInt());
					domicilio.setCp(forma.getTxtCP());
					
					domicilio.setCveEstado(new Long (forma.getCboEstado()));
					domicilio.setCveCiudad(new Long(forma.getCboCiudad()));
					domicilio.setCveTipoCalle(new Long(forma.getCboCalle())); 
					domicilio.setCveColonia(new Long(forma.getCboColonia()));
						
					if (forma.getIdDomAlterno().equals("0")){//crea nuevo id
						domicilio.setIdDomicilio(null);	
					}else{//usa el que ya tenia almacenado, solo actualiza
						domicilio.setIdDomicilio(new Long(forma.getIdDomAlterno()));
					}
							
					try {
						domicilioAlterno = domiciliosManejador.guardarDomicilio(domicilio);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}	
					if(domicilioAlterno!=null){
						datosInstalacion.setIdDomicilio(domicilioAlterno.getIdDomicilio());
						datosInstalacion.setIdDomicilioOtros(domicilioAlterno.getIdDomicilio());
						forma.setIdDomAlterno(domicilioAlterno.getIdDomicilio().toString());
						forma.setIdDomicilio(domicilioAlterno.getIdDomicilio().toString());	
					}
				}else{//Sin domicilio, error
					datosInstalacion.setIdDomicilio(0L);
				}
				
				if(!forma.getIdDomAlterno().equals("0")){
					datosInstalacion.setIdDomicilioOtros(new Long(forma.getIdDomAlterno()));
				}
				if(tipoDomicilio==4 && domicilioAlterno==null){
					forma.setMsg("Error al guardar domicilio");
				}else if(tipoDomicilio!= 4 || domicilioAlterno!=null){
					localizaManejador.guardaDetalleInstalacion(datosInstalacion);
					forma.setMsg("Se guardaron cambios exitosamente");
				}
								
				forma.setDetFechaInstala(forma.getDetFechaInstala() );;
				//si fue ok
				obtieneDomicilios(forma);
				cargaCombos(forma);
				forma.setForward("DETALLE");
				
			}
			if (forma.getOp().equals("cargarDatosProveedor")){
					log.info("Usuario:"+forma.getUser().getUsuario()+" - Guardar Carga de Monto Reserva de Cibanco ...");	
					
					validaOficina(forma);
					
					if(forma.getArchivoLocalizadores()!=null){
						localizaManejador.guardarEstatusProveedorLozalizadorConfiguracionGeneral(forma.getArchivoLocalizadores().getFileName(), 
								forma.getArchivoLocalizadores().getInputStream(), forma.getUser().getIdUsuario(),true);
						forma.setMensajeExitoCarga("Termino el proceso");
						request.setAttribute("localizadoresList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_LOCALIZADOES_INSTALADOS));
					}
					cargaCombos(forma);
					forma.setForward("EXITO");
					
			}else if("exportar".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Exportar CSV Errores Carga de Localizador ...");
				
				validaOficina(forma);
				try {
				@SuppressWarnings("unchecked")
				List<CargaArchivoErrores> cargaArchivoErrores = (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getIdCargaArchivo());
					List<LocalizadoresErroresBean> salidaList = (List<LocalizadoresErroresBean>)new ArrayList<LocalizadoresErroresBean>(); 
					for (CargaArchivoErrores cargaArchivoErrores2 : cargaArchivoErrores) {
						final String[] fragmento = cargaArchivoErrores2.getCampo().toString().split("@");
						
						for (int i = 1; i < fragmento.length; i++) {
							LocalizadoresErroresBean bean= new LocalizadoresErroresBean();
							
							final String[] fragmento2 = fragmento[i].split("---");
							if(cargaArchivoErrores2.getFila()!=null){
								bean.setNumero(cargaArchivoErrores2.getFila().toString());
							}
							
							if(fragmento2[0].equals("NO_EXISTEN_DATOS")){
								bean.setNoExistenDatos(fragmento2[1]);
							}else if(fragmento2[0].equals("CONTRATO_NO_EXISTE")){
								bean.setContratoNoExiste(fragmento2[1]);
							}else if(fragmento2[0].equals("ESTATUS_ES_INVALIDO")){
								bean.setEstatusEsInvalido(fragmento2[1]);
							}else if(fragmento2[0].equals("NO_EXISTE_FECHA_INSTALACION")){
								bean.setNoExisteFechaInstalacion(fragmento2[1]);
							}
							
							if(!fragmento2[0].equals("PROVISIONAL")){
								salidaList.add(bean);
							}
						}
					}
					response.setHeader("Content-Disposition", "attachment; filename=" + "errores_localizador.csv");
					response.setContentType("text/plain");//application/CSV
					PrintWriter out = response.getWriter();
					out.println("RENGLON,ERROR,Descripcion del Error");				
					for (LocalizadoresErroresBean conta : salidaList) {
							out.println(mkRegisterLocalizadorErrores(conta));
					}
					out.close();
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				cargaCombos(forma);
				forma.setForward("EXITO");
		}
			request.setAttribute("localizadoresList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_LOCALIZADOES_INSTALADOS));
		}
	}
	
	@SuppressWarnings("static-access")
	private void cargaCombos(ConsultaLocalizadoresForm forma) throws FinanMadridException{
		List<ClaveDescripcion> listaTemp= new ArrayList<ClaveDescripcion>();
		for (int i=0; i<60;i++){
			listaTemp.add(new ClaveDescripcion(new Long(i), new String().valueOf(i)));
		}
		forma.setLstMinutos(listaTemp);
		listaTemp= new ArrayList<ClaveDescripcion>();
		for (int i=0; i<=23;i++){
			listaTemp.add(new ClaveDescripcion(new Long(i), new String().valueOf(i)));
		}
		forma.setLstHoras(listaTemp);
		
		forma.setListaCalles(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCalle.class,"cveTipoCalle","descripcion",Order.asc("descripcion")));
		System.out.println(forma.getIdDomAlterno());
		try {
			if (Str.tieneValor(forma.getDomicilio().getCp())) {
				forma.setListEdo(domiciliosManejador.consultarCatalogoEstados(forma.getDomicilio().getCp()));
				forma.setListCd(domiciliosManejador.consultarCatalogoCiudades(forma.getDomicilio().getCp()));
				forma.setListCol(domiciliosManejador.consultarCatalogoColonias(forma.getDomicilio().getCp()));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," Al consultar catalogos");
		}
		
	}
	
	private Long  buscaOficina (Long idUser){
		Long Oficina=-1L;
		CatUsuarios cu = new CatUsuarios ();
		RelUsuarioNivel run = new  RelUsuarioNivel ();
		
		try {
			cu =(CatUsuarios) siafaManejador.findUniqueByProperties(CatUsuarios.class, "idUsuario = ? ",idUser);
			run= (RelUsuarioNivel) siafaManejador.findUniqueByProperties(RelUsuarioNivel.class, "catUsuarios =?",cu);
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if(run.getDatosPerNiveles().getCatNivel1()!=null)
			Oficina = run.getDatosPerNiveles().getCatNivel1().getId().getIdNivel1();
		
		return Oficina;
	}
	
	private void validaOficina(ConsultaLocalizadoresForm forma){
		Long idNivel1 =null;
		idNivel1= buscaOficina( forma.getUser().getIdUsuario());
		forma.setLstOficinas(localizaManejador.llenaOficinas());
		
		if (idNivel1==null||idNivel1==-1){//SI NO TIENE OFICINA
			if(forma.getCboOficina() ==null){
				forma.setCboOficina("0");			
			}
			
		}
		else{//SI TIENE LA ASIGNA
			forma.setCboOficina(idNivel1.toString());
		}
	}
	
	private void obtieneDomicilios(ConsultaLocalizadoresForm forma){
		//titular
		try {
			Domicilios domParticular = new Domicilios();
			domParticular = localizaManejador.consultaDomicilioParticular(forma.getIdProsOper());
			if (domParticular !=null){
				forma.setDomParticular(domParticular);
				forma.setIdDomParticular(domParticular.getIdDomicilio().toString());
			}
			
			Domicilios domEmpleo = new Domicilios();
			domEmpleo = localizaManejador.consultaDomicilioEmpleo(forma.getIdProsOper());
			if(domEmpleo != null){
				forma.setDomEmpleo(domEmpleo);
				forma.setIdDomEmpleo(domEmpleo.getIdDomicilio().toString());
			}else{
				forma.setDomEmpleo(domParticular);
				forma.setIdDomEmpleo(domParticular.getIdDomicilio().toString());
			}
			Domicilios domAgencia = new Domicilios();
			domAgencia = localizaManejador.consultaDomicilioPorId(new Long(forma.getIdDomAgencia()),false);
			if(domAgencia  != null){
				forma.setDomAgencia(domAgencia );
				forma.setIdDomAgencia(domAgencia .getIdDomicilio().toString());
			}
			if(!forma.getIdDomAlterno().equals("0")){
				Domicilios domOtros = new Domicilios();
				domOtros = localizaManejador.consultaDomicilioPorId(new Long(forma.getIdDomAlterno()),true);
				if(domOtros  != null){
					forma.setDomAlterno(domOtros);
					forma.setIdDomAlterno(domOtros.getIdDomicilio().toString());
					
					forma.setTxtCP(domOtros.getCp());
					forma.setTxtCalle(domOtros.getCalle());
					forma.setTxtNoExt(domOtros.getNumeroExt());
					forma.setTxtNoInt(domOtros.getNumeroInt());
					
					forma.setCboCalle(domOtros.getCatTiposCalle().getCveTipoCalle().toString());
					forma.setCboCiudad(domOtros.getCatCiudades().getCveCiudad().toString());
					forma.setCboEstado(domOtros.getCatEstados().getCveEstado().toString());
					forma.setCboColonia(domOtros.getColonia());
					forma.setTxtCP(domOtros.getCp());
					forma.getDomicilio().setCp(forma.getTxtCP());

					
				}	
			}else{
				
			}
			 
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String mkRegisterLocalizadorErrores(LocalizadoresErroresBean registro) throws FinanMadridException {
		System.out.println("Generar Reporte de Errores mkRegisterLocalizadorErrores...");
		try {
			StringBuilder contableTxt = new StringBuilder();
			
			if(registro.getNumero() != null){
				if(registro.getNumero()!=null){
					contableTxt.append(registro.getNumero().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
			}
			
			if(registro.getNoExistenDatos() != null){
				contableTxt.append("NO_EXISTEN_DATOS");
				contableTxt.append(",");
				
				if(registro.getNoExistenDatos()!=null){
					contableTxt.append(registro.getNoExistenDatos().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getContratoNoExiste() != null){
				contableTxt.append("CONTRATO_NO_EXISTE");
				contableTxt.append(",");
				
				if(registro.getContratoNoExiste()!=null){
					contableTxt.append(registro.getContratoNoExiste().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getEstatusEsInvalido() != null){
				contableTxt.append("ESTATUS_ES_INVALIDO");
				contableTxt.append(",");
				
				if(registro.getEstatusEsInvalido()!=null){
					contableTxt.append(registro.getEstatusEsInvalido().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getNoExisteFechaInstalacion() != null){
				contableTxt.append("NO_EXISTE_FECHA_INSTALACION");
				contableTxt.append(",");
				
				if(registro.getNoExisteFechaInstalacion()!=null){
					contableTxt.append(registro.getNoExisteFechaInstalacion().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }
		    
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar csv de mkRegisterLocalizadorErrores");
		}
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}


	public void setLocalizaManejador(LocalizaService localizaManejador) {
		this.localizaManejador = localizaManejador;
	}


	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}


	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}


	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	
}
