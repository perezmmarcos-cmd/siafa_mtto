package finanmadrid.dominio.usuarios;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.activation.DataHandler;
import javax.activation.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import com.sun.istack.ByteArrayDataSource;

import finanmadrid.beans.procesos.localizadores.MasivoLocalizadoresInstaladosBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.procesos.localizadores.MasivoLocalizadoresInstalaValidador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.reportes.RptInstLocalizadoresSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptInstLocalizadoresSqlFilter.Origen;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatFtCatLocalizadorInstala;
import finanmadrid.persistencia.pojo.FmatfTDetLocalizador;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.reportes.RptInstLocalizadores;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.security.CadenaB64;
import hildebrando.framework.util.mail.SMTPLocalizador;

public class LocalizaManejador extends SiafaManejador implements LocalizaService{
	private static Log log = LogFactory.getLog(LocalizaManejador.class);

	private FilterService filterService;

	private LectorExcel<MasivoLocalizadoresInstaladosBean> lectorExcelLocalizadores;	
	private ArchivosService archivosManejador;

	
	@SuppressWarnings("unchecked")
	@Override
	public List<RptInstLocalizadores> consultaContratos(String fecha) throws FinanMadridException {
			log.debug("Consultando contratos localizadores");
			RptInstLocalizadoresSqlFilter filter1 = null;
			try {
				filter1 = new RptInstLocalizadoresSqlFilter (Origen.PROCESO,null ,null,fecha,null,null,null,null,null,null);
				return (List <RptInstLocalizadores>) filterService.findBySqlFilter(filter1);
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en consultaAvalesTitulares.");
			}
	}
	@SuppressWarnings("unchecked")
	public List<RptInstLocalizadores> consultaContratos(Long idNivel1, String  contrato, 
																		String rfc, 
																		String nombre,
																		String paterno,
																		String materno,
																		String fInicial,
																		String fFinal) throws FinanMadridException {
			log.debug("Consultando contratos localizadores");
			RptInstLocalizadoresSqlFilter filter1 = null;
			try {
				filter1 = new RptInstLocalizadoresSqlFilter (Origen.CONSULTA_GENERAL,idNivel1,contrato,null,
															rfc, nombre, paterno, materno,fInicial,fFinal);
				return (List <RptInstLocalizadores>) filterService.findBySqlFilter(filter1);
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en consultaAvalesTitulares.");
			}
	}

	public int guardaDetalleInstalacion(FmatfTDetLocalizador reg ) throws FinanMadridException {
		log.debug("Alta detalle localizadores");
		try {
//			reg = (FmatfTDetLocalizador)findById(reg.getIdProsOper(), FmatfTDetLocalizador.class);
			this.guardar(reg);
			return 0;
		} catch (Exception e) {
			
			throw new FinanMadridException(e, "error.general",
					"Error en .");
			
		}
	}
	public List<ClaveDescripcion> llenaOficinas(){
	List<ClaveDescripcion> lista =new ArrayList<ClaveDescripcion>();
	List<CatNivel1> listaOf =new ArrayList<CatNivel1>();
	try {
		lista.add(new ClaveDescripcion(new Long(0),"  --- Seleccionar ---  "));
		listaOf =(List<CatNivel1>) findAll(CatNivel1.class);
		for (CatNivel1 catNivel1 : listaOf) {
			CatNivel1 elemento = new CatNivel1();
			lista.add(new ClaveDescripcion(new Long(catNivel1.getCveNivel1()),catNivel1.getDescripcion()));
		}
	} catch (FinanMadridException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return lista;
	}
	
	public Domicilios consultaDomicilioParticular(Long idProsOper) throws FinanMadridException{
		log.debug("Consultando domicilio particular del titular");
		try {
			Prospecto prospectoDom = (Prospecto)findUniqueByProperties(Prospecto.class, 
					"id.prospectoOperaciones.idProsOper = ? " +
					"and id.catRoles.idRol = 1 " +//titular
					"and id.catAccesorios.tipoAccesorio = 1 " +//domicilio
					"and statusActivo like ?", idProsOper, SiafaConstantes.ACTIVO);
			
			Domicilios domicilio = (Domicilios) findById(prospectoDom.getId().getIdAccesorio(), Domicilios.class);
			if(domicilio.getColonia().matches("[0-9]*")){
				Long cpId = new Long (domicilio.getColonia());
				Cp cp = (Cp) findById(cpId, Cp.class);
				if(cp!=null)
					domicilio.setColonia( cp.getAsenta());
			}
			return domicilio;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar domicilio de titular");
		}
	}
	@SuppressWarnings("finally")
	public Domicilios consultaDomicilioEmpleo(Long idProsOper) throws FinanMadridException{
		log.debug("Consultando domicilio de instalacion");
		Domicilios domicilio = null;
		try {			
			//busca los datos del empleo del titular
			Prospecto prospectoEmpleo = (Prospecto)findUniqueByProperties(Prospecto.class, 
					"id.prospectoOperaciones.idProsOper = ? " +
					"and id.catRoles.idRol =1 " +//titular
					"and id.catAccesorios.tipoAccesorio = 3 " + //empleo
					"and statusActivo like ?", idProsOper,SiafaConstantes.ACTIVO);
			if (prospectoEmpleo!=null){
				//busca los datos del domicilio del empleo del titular
				Prospecto prospectoDom = (Prospecto)findUniqueByProperties(Prospecto.class, 
										"id.prospectoOperaciones.idProsOper = ? " +
										"and id.catRoles.idRol = 6 " +
										"and id.catAccesorios.tipoAccesorio = 1 " +
										"and statusActivo like ? " +
										"and id.idPersona = ?", idProsOper, SiafaConstantes.ACTIVO,prospectoEmpleo.getId().getIdAccesorio());
				
				 domicilio = (Domicilios) findById(prospectoDom.getId().getIdAccesorio(), Domicilios.class);
				 if(domicilio!=null){
					 if(domicilio.getColonia().matches("[0-9]*")){
							Long cpId = new Long (domicilio.getColonia());
							Cp cp = (Cp) findById(cpId, Cp.class);
							if(cp!=null)
								domicilio.setColonia( cp.getAsenta());
						}	 
				 }								
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar domicilio de titular");
		}finally {
			return domicilio;
		}
	}
	public Domicilios consultaDomicilioPorId(Long idDom, boolean numerica) throws FinanMadridException{
		log.debug("Consultando domicilio de instalacion");
		try {
			
			Domicilios domicilio = (Domicilios) findById(idDom, Domicilios.class);
			if(domicilio.getColonia().matches("[0-9]*")){
				Long cpId = new Long (domicilio.getColonia());
				Cp cp = (Cp) findById(cpId, Cp.class);
				if(cp!=null && !numerica)
					domicilio.setColonia( cp.getAsenta());
			}
			return domicilio;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar domicilio de titular");
		}
	}
	public Cp consultaCp(Long cveColonia){
		return  (Cp) findById(cveColonia, Cp.class);
	}
	public void enviarCorreo(HSSFWorkbook input, String nombreArchivo) throws FinanMadridException {
		SMTPLocalizador smtp = new SMTPLocalizador();
		
		String direccion= recuperaCorreo(SiafaConstantes.EMAIL_PRINCIPAL_LOCALIZADOR);	
		String ccpStr=recuperaCorreo(SiafaConstantes.EMAIL_CC_LOCALIZADOR);	
		String []ccp = null;
		DataSource ds = null;
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try {
			
			input.write(baos);
			byte[] bytes = baos.toByteArray();
			ds = new ByteArrayDataSource(bytes, "application/excel");
		} catch (IOException ioe) {
			ioe.printStackTrace();
		}
		DataHandler dh = new DataHandler(ds);
		
//		direccion = "ccc@avllogic.com";
				try {
					InputStream inputXml=null;
					String names[];
					DataHandler datos[];
//					String [] ccp = 
					if(!"".equals(ccpStr)){
						ccp = ccpStr.split(",");
					}
						
						datos=new DataHandler [1];
						datos[0]=dh;
						names=new String [1];
						names[0]=nombreArchivo;
						
					
			smtp.send("REQUERIMIENTO DE INSTALACIONES", direccion , ccp, null, null,true, names, datos);
			System.out.println("Correo de instalacion de localizadores enviado");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@SuppressWarnings("unchecked")
	private String recuperaCorreo(String identificador)  {
		String direccion = "";
		
		List <CatParametros> lista = new ArrayList<CatParametros>();
		
		//RECUPERA EMAIL PARA
		lista =(List <CatParametros> )findByProperty("idParametro", new Long(identificador), CatParametros.class);
		if(lista.size() >0){
			direccion =lista.get(0).getValor(); 
		}
		return direccion;
	}

	
	public void guardarEstatusProveedorLozalizadorConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<MasivoLocalizadoresInstaladosBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcelLocalizadores.leerExcelCobranza(ArchivosExcelHoja.MASIVO_LOCALIZADOES_INSTALADOS,nombreArchivo, contenido, MasivoLocalizadoresInstaladosBean.class, idUsuario, bitacora, new MasivoLocalizadoresInstalaValidador<MasivoLocalizadoresInstaladosBean>(getSiafaDAO(), filterService));
			}else{
				list = lectorExcelLocalizadores.leerExcelCobranza(ArchivosExcelHoja.MASIVO_LOCALIZADOES_INSTALADOS,nombreArchivo, contenido, MasivoLocalizadoresInstaladosBean.class, idUsuario, bitacora, new MasivoLocalizadoresInstalaValidador<MasivoLocalizadoresInstaladosBean>(getSiafaDAO(), filterService));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}

			for (MasivoLocalizadoresInstaladosBean element : list) {
				try {
					if(validadorOguardar){
						//if(bitacora.getContErrores() == 0){
							
							Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(element.getContrato()));

							if(operaciones != null) {
								
								FmatfTDetLocalizador fmatfTDetLocalizador = (FmatfTDetLocalizador) findUniqueByProperties(FmatfTDetLocalizador.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
								if(fmatfTDetLocalizador != null) {
									fmatfTDetLocalizador.setFmatFtCatLocalizadorInstala(new FmatFtCatLocalizadorInstala(element.getEstatus()));
									fmatfTDetLocalizador.setUsuario(element.getUsuario().trim());
									
									CadenaB64 cadena = new CadenaB64();
									String cadenaPassword = cadena.cifra(element.getPassword().trim());
									fmatfTDetLocalizador.setAcceso(cadenaPassword);
									guardar(fmatfTDetLocalizador);
								}
						  }
					//}
				}
			} catch (Exception e) {
				bitacora.restarExito();
				String mensaje = SiafaHandlerException.obtenerMensaje(e);
				Exception ex = new Exception("GENERAL - Contrato "+/*element.getContrato()*/""+" | "+ mensaje);
				bitacora.agregarMensajeError(ex, "Fila 0");
			}
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setLectorExcelLocalizadores(LectorExcel<MasivoLocalizadoresInstaladosBean> lectorExcelLocalizadores) {
		this.lectorExcelLocalizadores = lectorExcelLocalizadores;
	}
	
	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}
	
	
}
