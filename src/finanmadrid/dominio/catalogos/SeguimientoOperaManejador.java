package finanmadrid.dominio.catalogos;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.procesos.CargaSeguimientoBean;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.wfSeguimiento.CargaSeguimientoValidador;
import finanmadrid.persistencia.filters.consultas.GeneraSeguimientoOperaSqlFilter;
import finanmadrid.persistencia.filters.consultas.SeguimientoOperaSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTAsignaOperUsuario;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTBitacoraSeguimOper;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTCatObs;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTCatStatusSeguimiento;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTDetRevDoctos;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTDetRevDoctosId;
import finanmadrid.persistencia.pojo.wfSeguimiento.SQLBitacoraSeguimiento;
import finanmadrid.persistencia.servicios.FilterService;


public class SeguimientoOperaManejador extends SiafaManejador implements SeguimientoOperaService  {

	private static Log log = LogFactory.getLog(SeguimientoOperaManejador.class);
	
	private LectorExcel<CargaSeguimientoBean> lectorExcel;	
	private FilterService filterService;
	private ArchivosService archivosManejador;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SQLBitacoraSeguimiento> lstSolicitudes(String cadStatus) throws FinanMadridException {
		List<SQLBitacoraSeguimiento> lista = new ArrayList<SQLBitacoraSeguimiento>();
		
		try{
			lista = (List<SQLBitacoraSeguimiento>) filterService.findBySqlFilter(new SeguimientoOperaSqlFilter(cadStatus));
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return lista;
	}
	
//	@Override
	public FmatfTBitacoraSeguimOper guardarRegistroBitacora(Long idBitacora,String area,String observaciones, String contrato, String cliente, String oficina, Short idStatusSeguimiento, Short idCategoObs, Long idProsOper) throws FinanMadridException {
		
		try {
			FmatfTBitacoraSeguimOper bitacora= new  FmatfTBitacoraSeguimOper ();
			bitacora = buscaRegistroBitacora(idBitacora);
			
			//si el estatus actual y el nuevo estatus es de en revision solo se actualiza
			if(bitacora != null && 
					SiafaConstantes.SEGUIM_EN_REVISION.equals(bitacora.getFmatfTCatStatusSeguimiento().getIdStatusSeguimiento()) &&
					SiafaConstantes.SEGUIM_EN_REVISION.equals(idStatusSeguimiento)){
				
				bitacora.setFechaEstatus(new Date());
				guardar(bitacora);
				return bitacora;
			}else{
				FmatfTBitacoraSeguimOper fmatfTBitacoraSeguimOper = new FmatfTBitacoraSeguimOper();
				fmatfTBitacoraSeguimOper.setIdBitacoraSeguimiento(getMaxID(FmatfTBitacoraSeguimOper.class, "idBitacoraSeguimiento"));
				
				fmatfTBitacoraSeguimOper.setNumeroContrato(contrato);
				fmatfTBitacoraSeguimOper.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatfTBitacoraSeguimOper.setCliente(cliente);
				fmatfTBitacoraSeguimOper.setOficina(oficina);
				
				fmatfTBitacoraSeguimOper.setFechaEstatus(new Date());
				
				fmatfTBitacoraSeguimOper.setFmatfTCatStatusSeguimiento(new FmatfTCatStatusSeguimiento(idStatusSeguimiento ));
				fmatfTBitacoraSeguimOper.setArea(area);
				
				FmatfTCatObs categoriaObs = new FmatfTCatObs ();
				List<FmatfTCatObs> lstCategoriaObs = new ArrayList<FmatfTCatObs>();
				if(idCategoObs==null){
					categoriaObs.setIdCategoriaObs(null);
					categoriaObs.setDescripcion("Otros");
					lstCategoriaObs = (List<FmatfTCatObs>) findByExample(categoriaObs);
					if(lstCategoriaObs.size()!=0)
						categoriaObs =lstCategoriaObs.get(0);
					if(observaciones == null ||"".equals(observaciones))
					observaciones = "Asignacion inicial";
				}else{
					categoriaObs.setIdCategoriaObs(idCategoObs);
				}
				
				fmatfTBitacoraSeguimOper.setCategoriaObs(categoriaObs);
				fmatfTBitacoraSeguimOper.setObservacion(observaciones);
				guardar(fmatfTBitacoraSeguimOper);
				return fmatfTBitacoraSeguimOper;
			}

		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar registro en bitacora formato pago");
		}
	}
	@Override
	public FmatfTBitacoraSeguimOper buscaRegistroBitacora(Long id) 
			throws FinanMadridException {
		FmatfTBitacoraSeguimOper ultimo = new FmatfTBitacoraSeguimOper();
		
		ultimo = (FmatfTBitacoraSeguimOper)findById(id, FmatfTBitacoraSeguimOper.class); 
		
		// TODO Auto-generated method stub
		return ultimo;
	}
//	@Override
	public void guardarBitacoraAsignado( Long idProsOper,Long idUser, Long idBitSeg) throws FinanMadridException{
		
		Operaciones operacion = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
		
		FmatfTAsignaOperUsuario asignaOperUsuario = new FmatfTAsignaOperUsuario();
		
		asignaOperUsuario.setIdUsuario(idUser);
		asignaOperUsuario.setNumeroContrato(operacion.getNumeroContrato());
		asignaOperUsuario.setIdBitacoraSeguimiento(idBitSeg);
		

		guardar(asignaOperUsuario);
			}
	

	@SuppressWarnings("unchecked")
	@Override
	public List<FmatfTBitacoraSeguimOper> obtenerHistorialObservaciones(Long idProsOper) throws FinanMadridException {
		List<FmatfTBitacoraSeguimOper> lstObs = new ArrayList<FmatfTBitacoraSeguimOper>();
		lstObs = (List<FmatfTBitacoraSeguimOper>) findByProperties(FmatfTBitacoraSeguimOper.class, 
				"prospectoOperaciones.idProsOper = ? and fmatfTCatStatusSeguimiento.idStatusSeguimiento = ?",idProsOper, SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES ); 
		//filterService.findBySqlFilter(new ConsultaFormatoPagoListaRechazosSqlFilter(idProsOper));
		return lstObs;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getActualizarPerfilAnalista(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public boolean validaVistaCompleta(Long idUsuario) throws FinanMadridException {
		CatParametros perfil = (CatParametros) findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_MESA_DE_CONTROL_SEG);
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
	/**
	 * Determinar si el tipo de usuario es perfil de mesa de control
	 * @param idUsuario
	 * @return
	 */
	public boolean validarObservacionMesaDcontrol(Long idUsuario){
		try {
			RelUsuarioPerfiles relUsuarioPerfiles =(RelUsuarioPerfiles)findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", idUsuario);
			CatPerfiles catPerfiles =(CatPerfiles) findUniqueByProperties(CatPerfiles.class, "cvePerfil = ? ", relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil());
			
			CatParametros perfilesMesa = (CatParametros)findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_MESA_DE_CONTROL_SEG);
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
	public boolean validarDocumentoLeido(Long idUsuario, String idDoc,Long idProsOper){
		try {
			FmatfTDetRevDoctos detalle= new FmatfTDetRevDoctos();
			FmatfTDetRevDoctosId id = new FmatfTDetRevDoctosId ();
			
			id.setIdUsuario(idUsuario);
			id.setIdDocumento(new Long(idDoc));
			id.setIdProsOper(idProsOper);
			detalle.setId(id);
			detalle= (FmatfTDetRevDoctos)findById(id, FmatfTDetRevDoctos.class);
			int regs=0;
			if(detalle!=null)
				return true;
			else 
				return false;
			
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}	
	}
	public void guardarDocumentoLeido(Long idUsuario, String idDoc,Long idProsOper, String nombreDoc){
		try {
			FmatfTDetRevDoctos detalle= new FmatfTDetRevDoctos();
			FmatfTDetRevDoctosId id = new FmatfTDetRevDoctosId ();
			
			id.setIdUsuario(idUsuario);
			id.setIdDocumento(new Long(idDoc));
			id.setIdProsOper(idProsOper);
			
			
			detalle.setId(id);
			detalle.setFechaRevision(new Date());
			detalle.setNombreDocumento(nombreDoc);
			guardar(detalle);
			
		} catch (Exception e) {

		}	
	}
	public void cargaContratosRevision(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando Bitacora de Archivos para Renovaciones...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<CargaSeguimientoBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.SEGUIMIENTO_OPERACIONES,nombreArchivo, contenido, CargaSeguimientoBean.class, idUsuario, bitacora, new CargaSeguimientoValidador<CargaSeguimientoBean>(getSiafaDAO(), filterService) );
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			String contratos = "";
			for (CargaSeguimientoBean element : list) {
				log.info(i +" de "+total+": "+element.getContrato() );
				try {
					//renovacionesSegurosManejador.ejecutarRenovacionSeguro(cargaArchivo, element);
					if (contratos.isEmpty())
						contratos = "'"+element.getContrato()+"'" ;
					else
						contratos = contratos + ", '" +element.getContrato() + "'";  
					//genera la cadena para ejecutar la consulta que define los datos a cargar
					
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Contrato "+element.getContrato()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			List<FmatfTBitacoraSeguimOper> lista = listaCargaRegistros(contratos);
			
			i=0;
			Long idBitacoraSeguimiento = getSiafaDAO().getMaxId(FmatfTBitacoraSeguimOper.class,"idBitacoraSeguimiento" );
			if (idBitacoraSeguimiento== null)
				idBitacoraSeguimiento= 0L;
			
			for (FmatfTBitacoraSeguimOper item: lista){
				i++;
				item.setIdBitacoraSeguimiento(idBitacoraSeguimiento);
				guardar(item);
				idBitacoraSeguimiento++;
				log.info("inserta reg: "+i +" de "+lista.size()+": "+item.getNumeroContrato() );
			}
			
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar ejecutarCargaRenovacionesSeguros.");
		}
	}	
	public List<FmatfTBitacoraSeguimOper> listaCargaRegistros(String contratos) throws FinanMadridException{
		
		List<FmatfTBitacoraSeguimOper> lista = new ArrayList<FmatfTBitacoraSeguimOper>();
		
		try{
			lista = (List<FmatfTBitacoraSeguimOper>) filterService.findBySqlFilter(new GeneraSeguimientoOperaSqlFilter(contratos));
		}catch(Exception e){
			log.error(e);
			throw new FinanMadridException("");
		}
		
		return lista;
		
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public FmatfTAsignaOperUsuario buscaUsuarioObservacion (Long idBitacoraSeg){
		FmatfTAsignaOperUsuario  asignacion = new FmatfTAsignaOperUsuario ();
		asignacion =(FmatfTAsignaOperUsuario) findById(idBitacoraSeg, FmatfTAsignaOperUsuario.class);
		
		return asignacion;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}
	public void setLectorExcel(LectorExcel<CargaSeguimientoBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}
	
}
