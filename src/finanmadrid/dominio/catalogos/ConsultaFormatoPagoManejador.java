package finanmadrid.dominio.catalogos;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.activation.DataHandler;
import javax.activation.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.catalogos.ConsultaFormatoPagoForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.consultas.ConsultaCorreoAsesorComercialSqlFilter;
import finanmadrid.persistencia.filters.consultas.ConsultaFormatoPagoActualSqlFilter;
import finanmadrid.persistencia.filters.consultas.ConsultaFormatoPagoListaRechazosSqlFilter;
import finanmadrid.persistencia.filters.consultas.ConsultaFormatoPagoSolicitudesSqlFilter;
import finanmadrid.persistencia.filters.consultas.ConsultaFormatoPagoSqlFilter;
import finanmadrid.persistencia.filters.consultas.ConsultaFormatoPagoTesoreriaSqlFilter;
import finanmadrid.persistencia.filters.operaciones.DatosClienteFormaSqlFilter;
import finanmadrid.persistencia.filters.solicitud.SolicitudesPorCriterioSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitOperacionesPend;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;
import finanmadrid.persistencia.pojo.FmatfTBitacoraNotificaCliente;
import finanmadrid.persistencia.pojo.FmatfTCatRechazos;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlConsultaAsesorComercial;
import finanmadrid.persistencia.pojo.SqlDatosClienteForma;
import finanmadrid.persistencia.pojo.SqlFormatoPago;
import finanmadrid.persistencia.pojo.SqlFormatoPagoTesoreria;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.mail.SMTPEnvioContrato;


public class ConsultaFormatoPagoManejador extends SiafaManejador implements ConsultaFormatoPagoService  {

	private static Log log = LogFactory.getLog(ConsultaFormatoPagoManejador.class);
	
	private FilterService filterService;
//	private SiafaDAO dao;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlFormatoPago> lstSolicitudes(Boolean moral) throws FinanMadridException {
		List<SqlFormatoPago> lista = new ArrayList<SqlFormatoPago>();
		
		try{
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);

			if(moral != null)
				lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoSqlFilter(moral,catParametros.getValor()));
			else
				lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoSqlFilter(catParametros.getValor()));
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return lista;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlFormatoPago> lstSolicitudes(Long idProsOper, Boolean moral) throws FinanMadridException {
		List<SqlFormatoPago> lista = new ArrayList<SqlFormatoPago>();
		
		try{
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
			lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoSqlFilter(idProsOper, null,moral,catParametros.getValor()));
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return lista;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlFormatoPago> lstSolicitudesOficina(Long oficina, Boolean moral) throws FinanMadridException {
		List<SqlFormatoPago> lista = new ArrayList<SqlFormatoPago>();
		
		try{
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
			lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoSqlFilter(null, oficina, moral,catParametros.getValor()));
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return lista;
	}
	

	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlFormatoPagoTesoreria> lstSolicitudesTesoreria() throws FinanMadridException {
		List<SqlFormatoPagoTesoreria> lista = new ArrayList<SqlFormatoPagoTesoreria>();
		
		try{
			lista = (List<SqlFormatoPagoTesoreria>) filterService.findBySqlFilter(new ConsultaFormatoPagoTesoreriaSqlFilter());
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return lista;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlFormatoPagoTesoreria> lstSolicitudesTesoreria(Long idProsOper) throws FinanMadridException {
		List<SqlFormatoPagoTesoreria> lista = new ArrayList<SqlFormatoPagoTesoreria>();
		
		try{
			lista = (List<SqlFormatoPagoTesoreria>) filterService.findBySqlFilter(new ConsultaFormatoPagoTesoreriaSqlFilter(idProsOper, null));
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return lista;
	}
	
//	@SuppressWarnings("unchecked")
//	@Override
//	public List<SqlFormatoPago> lstSolicitudesTesoreriaOficina(Long oficina) throws FinanMadridException {
//		List<SqlFormatoPago> lista = new ArrayList<SqlFormatoPago>();
//		
//		try{
//			lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoTesoreriaSqlFilter(null, oficina));
//		}catch(Exception e){
//			log.error(e);
//			throw new FinanMadridException("");
//		}
//		
//		return lista;
//	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getActualizarPerfilAnalista(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public boolean getActualizarPerfilAnalista(Long idUsuario) throws FinanMadridException {
		CatParametros perfil = (CatParametros) findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_FORMATOPAGO_ANALISTA);
		//final String perfilF = perfil.getValor();
		final String[] perfilesF = perfil.getValor().split(",");
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesF.length; i++) {
				// si es verdadero puede ver boton de controlar
				if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public void guardarRegistroBitacora(ConsultaFormatoPagoForm forma, Long idProsOper) throws FinanMadridException {
		
		long diffInMillies = 0;
		
		try{
			ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			if(prospectoOperaciones != null){
				if(forma.getOp().equals("Enviar")){
					prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_TE));
					prospectoOperaciones.setFechaTesoreria(new Date());
					guardar(prospectoOperaciones);
				}else{
					prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_AN));
					guardar(prospectoOperaciones);
				}

			}
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al actualizar registro en Prospecto Operaciones");
		}
		
		try {
			
			FmatfTBitacoraFormatopago fbpAct = new FmatfTBitacoraFormatopago();
			
			//List<FmatfTBitacoraFormatopago> fmatfTBitacoraFormatopago = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ? and fmatfTCatStatusFormatopago.idStatusFormatopago = ?", idProsOper, SiafaConstantes.ESTATUS_SOLICITUD_MC);
			
			ConsultaFormatoPagoActualSqlFilter sqlfilter = new ConsultaFormatoPagoActualSqlFilter(idProsOper, SiafaConstantes.ESTATUS_SOLICITUD_MC);
			List<FmatfTBitacoraFormatopago> fmatfTBitacoraFormatoPago = (List<FmatfTBitacoraFormatopago>) filterService.findBySqlFilter(sqlfilter);
			
			if(fmatfTBitacoraFormatoPago.size() != 0){
				for(FmatfTBitacoraFormatopago fbp : fmatfTBitacoraFormatoPago){
					fbpAct = fbp;
				}
				
				fbpAct.setFechaFinal(new Date());
				diffInMillies = fbpAct.getFechaFinal().getTime() - fbpAct.getFechaInicial().getTime();
				diffInMillies = TimeUnit.MINUTES.convert(diffInMillies, TimeUnit.MILLISECONDS);
				fbpAct.setDuracion(Long.toString(diffInMillies));
				
				if(forma.getUser() != null){
					if(forma.getUser().getIdUsuario()!=null){
						List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? and id.catPerfiles.cvePerfil = ?", forma.getUser().getIdUsuario(), new Long(132));
						if(!relUsuarioPerfiles.isEmpty()){
							fbpAct.setCatUsuarios(new CatUsuarios());
							fbpAct.getCatUsuarios().setIdUsuario(forma.getUser().getIdUsuario());
						}
					}
				}
				
				if(forma.getOp().equals("Enviar")){
					fbpAct.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_TE));
				} else {
					fbpAct.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_AN));
				}
				
				guardar(fbpAct);
			}

			
			//fbpAct.setDuracion(duracion);
		} catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar registro en bitacora formato pago");
		}
		

		try {
			
			FmatfTBitacoraFormatopago fmatfTBitacoraFormatopago = new FmatfTBitacoraFormatopago();
			
//			fmatfTBitacoraFormatopago.setIdBitacoraFormatopago(getMaxID(FmatfTBitacoraFormatopago.class, "idBitacoraFormatopago"));
//			ProspectoOperaciones po =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", mkLong);
			
			Operaciones op = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			
			CatParametros catParametrosRepetitivos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
			SolicitudesPorCriterioSqlFilter solicitudesSqlFilter = new SolicitudesPorCriterioSqlFilter(new SolicitudAsignadaBean(idProsOper),catParametrosRepetitivos.getValor());
			solicitudesSqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlSolicitudAsignada sqlSolicitudAsignada = (SqlSolicitudAsignada) filterService.getUniqueResultBySqlFilter(solicitudesSqlFilter);

//			DatosPerNiveles dpn = (DatosPerNiveles) findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", po.getDatosPerNiveles().getIdDatosPerNivel());			
//			VwClientesProspecto vcp = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", mkLong);
			
			FmatfTCatStatusFormatopago catStatusFormatopago = new FmatfTCatStatusFormatopago();
			
			if(forma.getOp().equals("Enviar")){
				catStatusFormatopago.setIdStatusFormatopago(SiafaConstantes.ESTATUS_TESORERIA);
			}else{
				catStatusFormatopago.setIdStatusFormatopago(SiafaConstantes.ESTATUS_RECHAZADO);
			}
//			CatNivel1 cn = new CatNivel1();
			
//			if(dpn != null) {
//				cn = (CatNivel1) findUniqueByProperties(CatNivel1.class, "id.idNivel1 = ?", dpn.getCatNivel1().getId().getIdNivel1());
//			}
			
			if(op != null && sqlSolicitudAsignada != null && sqlSolicitudAsignada.getOficina() != null && sqlSolicitudAsignada.getCliente() != null){
				fmatfTBitacoraFormatopago.setContrato(op.getNumeroContrato());
				fmatfTBitacoraFormatopago.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatfTBitacoraFormatopago.setCliente(sqlSolicitudAsignada.getCliente().getNombreCompletoN());
				fmatfTBitacoraFormatopago.setOficina(sqlSolicitudAsignada.getOficina().getNombreCompletoN());
					
				fmatfTBitacoraFormatopago.setFechaInicial(new Date());
				
				fmatfTBitacoraFormatopago.setFmatfTCatStatusFormatopago(catStatusFormatopago);

				if(forma.getOp().equals("Enviar")) {		
					fmatfTBitacoraFormatopago.setFmatfTCatRechazos(null);					
					fmatfTBitacoraFormatopago.setArea(SiafaConstantes.FORMATOPAGO_AREA3);
				} else {
					fmatfTBitacoraFormatopago.setFmatfTCatRechazos(new FmatfTCatRechazos(forma.getCboRechazo()));
					fmatfTBitacoraFormatopago.setObservacion(forma.getObservacion());
					fmatfTBitacoraFormatopago.setArea(SiafaConstantes.FORMATOPAGO_AREA1);
					
				}
				
				if(forma.getUser() != null){
					if(forma.getUser().getIdUsuario() != null){
						List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? and id.catPerfiles.cvePerfil = ?", forma.getUser().getIdUsuario(), new Long(132));
						if(!relUsuarioPerfiles.isEmpty()){	
							fmatfTBitacoraFormatopago.setCatUsuarios(new CatUsuarios());
							fmatfTBitacoraFormatopago.getCatUsuarios().setIdUsuario(forma.getUser().getIdUsuario()); 
						}
					}
				}
				
			guardar(fmatfTBitacoraFormatopago);
			}
			
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar registro en bitacora formato pago");
		}
		
		//Enviar correo a analista de crédito
		
		
	}

	@Override
	public void guardarBitacoraAsignado(Long idProsOper, long idUser) throws FinanMadridException {
		
		//findUniqueByProperties(Operaciones.class, "idProsOper", idProsOper);
		
		Operaciones operacion = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
		CatUsuarios usuario = (CatUsuarios )findById(idUser,CatUsuarios.class);
		
		FmatfTBitOperacionesPend fmatfTBitOperacionesPend =new FmatfTBitOperacionesPend();
		fmatfTBitOperacionesPend.setContrato(operacion.getNumeroContrato());
		fmatfTBitOperacionesPend.setUsuario( usuario.getUsuario());
		System.out.println("Contrato" + fmatfTBitOperacionesPend.toString());
		guardar(fmatfTBitOperacionesPend);
			}
	

//	public void setDao(SiafaDAO dao) {
//		this.dao = dao;
//	}

	@SuppressWarnings("unchecked")
	public List<SqlFormatoPago> lstTodasSolicitudes() throws FinanMadridException{
		List<SqlFormatoPago> lista = new ArrayList<SqlFormatoPago>();
		List<SqlFormatoPago> listaFinal = new ArrayList<SqlFormatoPago>();
		Calendar fecha = GregorianCalendar.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		fecha.add(Calendar.DATE, -1);
		String fechaMod = "";
		
		if(fecha.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY){
			fecha.add(Calendar.DATE, -1);
		}else if(fecha.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY){
			fecha.add(Calendar.DATE, -2);
		}
		
		fechaMod = sdf.format(fecha.getTime());
		
		try{
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);

			lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoSolicitudesSqlFilter(fechaMod, null,catParametros.getValor()));
			listaFinal.addAll(lista);
			lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoSolicitudesSqlFilter(catParametros.getValor()));
			listaFinal.addAll(lista);
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return listaFinal;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlFormatoPago> lstTodasSolicitudesOficina(Long oficina) throws FinanMadridException {
		List<SqlFormatoPago> lista = new ArrayList<SqlFormatoPago>();
		List<SqlFormatoPago> listaFinal = new ArrayList<SqlFormatoPago>();
		Calendar fecha = GregorianCalendar.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		fecha.add(Calendar.DATE, -1);
		String fechaMod = "";
		
		if(fecha.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY){
			fecha.add(Calendar.DATE, -1);
		}else if(fecha.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY){
			fecha.add(Calendar.DATE, -2);
		}
		
		fechaMod = sdf.format(fecha.getTime());
		
		try{
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);

			lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoSolicitudesSqlFilter(fechaMod, oficina,catParametros.getValor()));
			listaFinal.addAll(lista);
			lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(new ConsultaFormatoPagoSolicitudesSqlFilter(oficina,catParametros.getValor()));
			listaFinal.addAll(lista);
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return listaFinal;
	}

	
	@Override
	public FmatfTCatRechazos obtenerRechazo(Long idProsOper)throws FinanMadridException {
		ProspectoOperaciones po = (ProspectoOperaciones)findById(idProsOper, ProspectoOperaciones.class);
		//List<FmatfTBitacoraFormatopago> bitacoraFormatopago = new ArrayList<FmatfTBitacoraFormatopago>();
		FmatfTCatRechazos rechazos = new FmatfTCatRechazos();
		
		//bitacoraFormatopago = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
		
		//for(FmatfTBitacoraFormatopago fbp : bitacoraFormatopago){
			
//			if(fbp.getFmatfTCatRechazos().getIdRechazo().equals(SiafaConstantes.ESTATUS_RECHAZADO)){
//				rechazos = (FmatfTCatRechazos) findById(fbp.getFmatfTCatRechazos().getIdRechazo(), FmatfTCatRechazos.class);
//			}
		if(po.getFmatfTCatStatusFormatopago().getIdStatusFormatopago().equals(SiafaConstantes.ESTATUS_RECHAZADO)){
			rechazos = (FmatfTCatRechazos) findById(po.getFmatfTCatStatusFormatopago().getIdStatusFormatopago(), FmatfTCatRechazos.class);
		}
			
		//}
		
		return rechazos;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<FmatfTBitacoraFormatopago> obtenerHistorialRechazos(Long idProsOper) throws FinanMadridException {
		List<FmatfTBitacoraFormatopago> lstRechazos = new ArrayList<FmatfTBitacoraFormatopago>();
		lstRechazos = (List<FmatfTBitacoraFormatopago>) filterService.findBySqlFilter(new ConsultaFormatoPagoListaRechazosSqlFilter(idProsOper));
		return lstRechazos;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public String obtenerObservacion(Long idProsOper)throws FinanMadridException {
		ProspectoOperaciones po = (ProspectoOperaciones)findById(idProsOper, ProspectoOperaciones.class);
		List<FmatfTBitacoraFormatopago> bitacoraFormatopago = new ArrayList<FmatfTBitacoraFormatopago>();
		String observacion = "";
		
		//bitacoraFormatopago = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
		
		//for(FmatfTBitacoraFormatopago fbp : bitacoraFormatopago){
			
			//if(fbp.getFmatfTCatRechazos().getIdRechazo().equals(SiafaConstantes.ESTATUS_RECHAZADO)){
				//observacion = fbp.getObservacion();
			//}
		
		if(po.getFmatfTCatStatusFormatopago().getIdStatusFormatopago().equals(SiafaConstantes.ESTATUS_RECHAZADO)){
			bitacoraFormatopago = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ? and observacion is not null", idProsOper);
			for(FmatfTBitacoraFormatopago fbp : bitacoraFormatopago){
				observacion = fbp.getObservacion();
			}
			
			
			
		}
		
		//}
		
		return observacion;
	}

	/**
	 * Determinar si el tipo de usuario es perfil de mesa de control
	 * @param idUsuario
	 * @return
	 */
	public boolean validarObservacionMesaDcontrol(Long idUsuario){
		try {
			RelUsuarioPerfiles relUsuarioPerfiles =(RelUsuarioPerfiles)findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", idUsuario);
			CatPerfiles catPerfiles =(CatPerfiles) findUniqueByProperties(CatPerfiles.class, "cvePerfil = ? ", relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil());
			
			CatParametros perfilesMesa = (CatParametros)findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_MESA_DE_CONTROL);
			final String[] fragmento = perfilesMesa.getValor().toString().split(",");
			String salida ="";
			boolean contador = false; 
			salida = fragmento[0];
			
			for (int i = 0; i < fragmento.length; i++) {
				salida = fragmento[i];
				if(Long.valueOf(salida).equals(catPerfiles.getCvePerfil())){
					contador=true;
				}
			}
			
			return contador;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}	
	}
	/**
	 * Determinar si el tipo de usuario solo revisa operaciones de p morales
	 * @param idUsuario
	 * @return  
	 */
	public boolean validarUsuarioRevisaMorales(Long idUsuario){
		try {
			RelUsuarioPerfiles relUsuarioPerfiles =(RelUsuarioPerfiles)findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", idUsuario);
			CatPerfiles catPerfiles =(CatPerfiles) findUniqueByProperties(CatPerfiles.class, "cvePerfil = ? ", relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil());
			
			CatParametros perfilesMesa = (CatParametros)findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_SOLO_REVISA_MORALES);
			final String[] fragmento = perfilesMesa.getValor().toString().split(",");
			String salida ="";
			boolean contador = false; 
			salida = fragmento[0];
			
			for (int i = 0; i < fragmento.length; i++) {
				salida = fragmento[i];
				if(Long.valueOf(salida).equals(catPerfiles.getCvePerfil())){
					contador=true;
				}
			}
			
			return contador;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}	
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public boolean tieneRechazo(Long idProsOper) throws FinanMadridException {
		List<FmatfTBitacoraFormatopago> bitacora = new ArrayList<FmatfTBitacoraFormatopago>();
		bitacora = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ? and fmatfTCatRechazos.idRechazo is not null", idProsOper);
		if(bitacora.size() > 0){
			return true;
		}else{
			return false;
		}
	}
	public void enviarCorreoContrato( Long idOper, String usuario) throws FinanMadridException{
		SMTPEnvioContrato smtp = new SMTPEnvioContrato();
		String patron = "###,###,###.##";
		DecimalFormat decFormat= new DecimalFormat(patron);

		String []ccp = null;//{"mperez@finanmadrid.com.mx"};
		String lUsuario = ("".equals(usuario)?"  ":usuario);
		if(lUsuario==null) usuario="  ";
		DataSource ds = null;
		DataHandler dh = new DataHandler(ds);
		FmatfTBitacoraNotificaCliente bitacoraEnvio= new FmatfTBitacoraNotificaCliente();
		SqlDatosClienteForma datosMail= consultarDatosClienteForma(idOper);
		try {
			String names[];
			DataHandler datos[];
				datos=new DataHandler [1];
				datos[0]=dh;
				names=new String [1];
				names[0]="";
				
				Object parametros[]={
				datosMail.getNombre(),
				datosMail.getFechaFirma(),
				datosMail.getDomicilio(),
				datosMail.getNumeroContrato(),
				decFormat.format(datosMail.getMontoFinanciado().floatValue()),
//				formatoImporte.format(datosMail.getMontoFinanciado().doubleValue()),
//				datosMail.getMontoFinanciado().toString(),
				datosMail.getPlazo().toString(),
				datosMail.getFechaPago()
				};
			
			if(datosMail.getCorreo()!=null && !"".equals(datosMail.getCorreo())){
				smtp.send("AVISO DE ACTIVACION DE CREDITO", datosMail.getCorreo() , ccp, null, parametros,false, names, datos);
				System.out.println("Correo de notificacion al cliente enviado");
			
				bitacoraEnvio.setIdOper(datosMail.getIdOper());
				bitacoraEnvio.setUsuario(lUsuario);
				bitacoraEnvio.setFechaEnvio(new Date());
				bitacoraEnvio.setDescripcionEnvio("CORREO ENVIADO TESORERIA");
				bitacoraEnvio.setEstatus("ENVIADO");
				guardar(bitacoraEnvio);
			}else{
				bitacoraEnvio.setIdOper(datosMail.getIdOper());
				bitacoraEnvio.setUsuario(lUsuario);
				bitacoraEnvio.setFechaEnvio(new Date());
				bitacoraEnvio.setDescripcionEnvio("Correo de aviso de activacion no se pudo enviar");
				bitacoraEnvio.setEstatus("NOENVIADO");
				guardar(bitacoraEnvio);
				System.out.println("Correo de notificacion al cliente no enviado, no se cuenta con direccion de email");
			}
			
		} catch (Exception e) {
			bitacoraEnvio.setIdOper(datosMail.getIdOper());
			bitacoraEnvio.setUsuario(lUsuario);
			bitacoraEnvio.setFechaEnvio(new Date());
			bitacoraEnvio.setDescripcionEnvio("Correo de aviso de activacion no se pudo enviar");
			bitacoraEnvio.setEstatus("NOENVIADO");
			guardar(bitacoraEnvio);
			e.printStackTrace();
		}
	}
	public SqlDatosClienteForma consultarDatosClienteForma(Long idProsOper) throws FinanMadridException {
		log.debug("Consultando contratos con información basica del cliente...");
		try {
			SqlFilter filter = new DatosClienteFormaSqlFilter(idProsOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlDatosClienteForma operacionCliente = (SqlDatosClienteForma) filterService.getUniqueResultBySqlFilter(filter);
			return operacionCliente;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar contrato con información basica del cliente.");
		}
	}
	@Override
	public String obtenerCorreoAsesor(String numeroContrato) throws FinanMadridException {
		String correo = null;
		List<SqlConsultaAsesorComercial> lstAsesorComercial = new ArrayList<SqlConsultaAsesorComercial>();
		lstAsesorComercial = (List<SqlConsultaAsesorComercial>) filterService.findBySqlFilter(new ConsultaCorreoAsesorComercialSqlFilter(numeroContrato));
		
		if(lstAsesorComercial.size() > 0){
			for (SqlConsultaAsesorComercial sqlConsultaAsesorComercial : lstAsesorComercial) {
				correo = sqlConsultaAsesorComercial.getEmail();
			}
		}

		return correo;
	}	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


}
