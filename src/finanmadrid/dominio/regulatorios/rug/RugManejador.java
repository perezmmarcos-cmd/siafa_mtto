/**
 * 
 */
package finanmadrid.dominio.regulatorios.rug;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.jibx.runtime.BindingDirectory;
import org.jibx.runtime.IBindingFactory;
import org.jibx.runtime.IMarshallingContext;
import org.jibx.runtime.JiBXException;

import com.hildebrando.jibx.carga.Cancelacion;
import com.hildebrando.jibx.carga.CargaMasiva;
import com.hildebrando.jibx.carga.Creacion;
import com.hildebrando.jibx.carga.Garantia;
import com.hildebrando.jibx.carga.Identificador;
import com.hildebrando.jibx.carga.IdentificadorGarantia;
import com.hildebrando.jibx.carga.Inscripcion;
import com.hildebrando.jibx.carga.Obligacion;
import com.hildebrando.jibx.carga.Otorgante;
import com.hildebrando.jibx.carga.Partes;
import com.hildebrando.jibx.carga.TipoBienMueble;
import com.hildebrando.jibx.carga.Vigencia;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.regulatorios.rug.RugSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.rug.RugSqlFilterCancelaAntic;
import finanmadrid.persistencia.filters.regulatorios.rug.RugSqlFilterCancelados;
import finanmadrid.persistencia.filters.regulatorios.rug.RugSqlReporteFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTGarantiaRugm;
import finanmadrid.persistencia.pojo.FmatfTGarantiaRugmId;
import finanmadrid.persistencia.pojo.SqlDatosCancelaAnticipada;
import finanmadrid.persistencia.pojo.SqlDatosCancelaPropietario;
import finanmadrid.persistencia.pojo.SqlDatosInscripcion;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlDatosRepRUG;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author MPM
 * @since 12/02/2014
 */
@SuppressWarnings("unchecked")
public class RugManejador extends SiafaManejador implements RugService {
	private static Log log = LogFactory.getLog(RugManejador.class);
	
	private FilterService filterService;
	
	@Override
	public String createRUGInscripcion(String outFilePath, String fileName, String fechaActivacion, boolean ejecutaFisica, boolean ejecutaMoral) 
	throws FinanMadridException, JiBXException, FileNotFoundException  {
		StringBuilder sb  = new StringBuilder();
		//try {
		
			// unmarshal customer information from file
			IBindingFactory bfact = BindingDirectory.getFactory(CargaMasiva.class);						
			
			List<Inscripcion> inscripciones = new ArrayList<Inscripcion>();
			
			if (ejecutaFisica){
				//ejecuta consulta con filter
				getInscripciones(true, fechaActivacion,inscripciones );
				
				if(ejecutaMoral){
					//ejecuta consulta con filter
					getInscripciones(false, fechaActivacion,inscripciones );
				}
			}else if(ejecutaMoral){
				//ejecuta consulta con filter
				getInscripciones(false, fechaActivacion,inscripciones );
			}
			
			log.info("Registros procesados: : " + inscripciones.size());
			sb.append("\t" + inscripciones.size() + "\n");			
			CargaMasiva masiva = new CargaMasiva();
			masiva.setInscripcionList(inscripciones);

			IMarshallingContext mctx = bfact.createMarshallingContext();
			mctx.setIndent(2);

			FileOutputStream out = new FileOutputStream(outFilePath + fileName +".xml");
			log.info("Archivo generado:\t" + outFilePath + fileName);
			mctx.setOutput(out, null);
			mctx.marshalDocument(masiva);				

		return sb.toString();
	}
	
	private void getInscripciones(Boolean fisica,String fechaActivacion,List<Inscripcion> inscripciones) throws FinanMadridException{
		// Las constantes estan definidas en SiafaConstantes
		/*
		String ID_NACIONALIDAD = "1";
		String ID_TIPO_GARANTIA = "1";
		String ID_MONEDA = "22";
		String DESC_BIENES_MUEBLES = "VEHICULO DE MOTOR";
		String TERMINOS = "CREDITO AUTOMOTRIZ";
		String TIPO_BIEN_INMUEBLE = "8";
		boolean B_DATOS_MODIFICABLES = false;
		
		*/

		String TIPO_PERSONA = "";
		if (fisica)
			TIPO_PERSONA = "PF";
		else
			TIPO_PERSONA ="PM";

		int counter = 0;
		try{
			Inscripcion inscripcion = null;
			Partes partes = null;
			List<Otorgante> otorgantes = null;
			List<TipoBienMueble> muebles = null;
			Otorgante otorgante = null;
			Garantia garantia = null;
			Creacion creacion = null;
			Obligacion obligacion = null;
			Vigencia vigencia = null;
			Identificador identificador = null;
			TipoBienMueble tipoBienMueble = null;

			DateFormat formater = new SimpleDateFormat("dd/MM/yyyy");
			java.util.Date uDate = null;
			String ac = null;
			
			List<SqlDatosInscripcion> lstdatos = new ArrayList<SqlDatosInscripcion>();
			
			if(fisica)
				lstdatos = consultaDatosInscripcion(true,fechaActivacion);
			else
				lstdatos = consultaDatosInscripcion(false,fechaActivacion);
			
			
			for(SqlDatosInscripcion registro:lstdatos ){
				inscripcion = new Inscripcion();
				partes = new Partes();
				otorgantes = new ArrayList<Otorgante>();
				muebles = new ArrayList<TipoBienMueble>();
				otorgante = new Otorgante();
				garantia = new Garantia();
				creacion = new Creacion();
				obligacion = new Obligacion();
				vigencia = new Vigencia();
				identificador = new Identificador();
				tipoBienMueble = new TipoBienMueble();
				
				otorgante.setIdNacionalidad(SiafaConstantes.ID_NACIONALIDAD);
				otorgante.setTipoPersona(TIPO_PERSONA);
				
				
				if(fisica){
					otorgante.setNombre(registro.getNombre());
					otorgante.setApellidoPaterno(registro.getApellidoPaterno());
					otorgante.setApellidoMaterno(registro.getApellidoMaterno());
					otorgante.setCurp(registro.getCurp());
				}else{
					otorgante.setDenominacionRazonSocial(registro.getDenominacionRazonSocial());
					otorgante.setFolioElectronico(registro.getFolioElectronico());
					otorgante.setRfc(registro.getRfc());
				}
				
				creacion.setDeclaroBajoProtesta(true);				
				creacion.setIdTipoGarantia(SiafaConstantes.ID_TIPO_GARANTIA);

				uDate = formater.parse(registro.getFechaCelebracion());
				creacion.setFechaCelebracion(new java.sql.Date(uDate.getTime()));

				creacion.setMontoMaximo(registro.getMontoMaximo());
				creacion.setIdMoneda(SiafaConstantes.ID_MONEDA);
				
				String descripcion= "Marca: " + registro.getMarca() + ", Modelo:"+  registro.getModelo() + ", Año:"+ registro.getAnio() + ", Serie: " + registro.getSerie();
				creacion.setDescripcionBienesMuebles(descripcion);
				
				ac = registro.getActoContrato();				
				
				creacion.setTerminosCondiciones(String.valueOf(Long.parseLong(ac)));
				creacion.setDatosInstrumentoPublico(String.valueOf(Long.parseLong(ac)));
				creacion.setBDatosModificables(SiafaConstantes.B_DATOS_MODIFICABLES);

				identificador.setClaveRastreo(String.valueOf(Long.parseLong(ac)));
				obligacion.setActoContrato(String.valueOf(Long.parseLong(ac)));
				
				
				
				obligacion.setFechaCelebracion(new java.sql.Date(uDate.getTime()));
				uDate = formater.parse(registro.getFechaTerminacion());
				obligacion.setFechaTerminacion(new java.sql.Date(uDate.getTime()));
				
				obligacion.setTerminos(SiafaConstantes.TERMINOS);
				vigencia.setMeses(registro.getPlazo());

				tipoBienMueble.setId(SiafaConstantes.TIPO_BIEN_INMUEBLE);
				tipoBienMueble.setDescripcion(SiafaConstantes.DESC_BIENES_MUEBLES);

				muebles.add(tipoBienMueble);
				creacion.setTipoBienMuebleList(muebles);

				otorgantes.add(otorgante);
				partes.setOtorganteList(otorgantes);

				garantia.setCreacion(creacion);
				garantia.setObligacion(obligacion);

				inscripcion.setPartes(partes);
				inscripcion.setGarantia(garantia);
				inscripcion.setVigencia(vigencia);
				inscripcion.setIdentificador(identificador);

				inscripciones.add(inscripcion);
				counter++;
				uDate = null;
				ac= null;
			}
			
		} catch (Exception e) {
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
		log.info("END ******  " + counter);
	} 
	@Override
	public String createRUGCancelaciones(String outFilePath, String fileName, int propietario,String tipoCancela, String fechaInicio, String fechaFin ) 
	throws FinanMadridException, JiBXException, FileNotFoundException  {
		StringBuilder sb  = new StringBuilder();
		//try {
		
			// unmarshal customer information from file
			IBindingFactory bfact = BindingDirectory.getFactory(CargaMasiva.class);						
			
			List<Inscripcion> inscripciones = new ArrayList<Inscripcion>();
			List<Cancelacion> cancelacionesList = new ArrayList<Cancelacion>();
			if(tipoCancela.equals("1")){
				//se invoca para fisicas 
				getCancelaPorPropietario(true, inscripciones, cancelacionesList,propietario);
				//se invoca para morales
				getCancelaPorPropietario(false, inscripciones, cancelacionesList,propietario);
				
				//Genera archivo para inscripciones		
				CargaMasiva masiva = new CargaMasiva();
				masiva.setInscripcionList(inscripciones);

				IMarshallingContext mctxInscrip = bfact.createMarshallingContext();
				mctxInscrip .setIndent(2);

				FileOutputStream out = new FileOutputStream(outFilePath + fileName +"inscrip.xml");
				log.info("Archivo generado:\t" + outFilePath + fileName);
				mctxInscrip.setOutput(out, null);
				mctxInscrip.marshalDocument(masiva);
			}
			if(tipoCancela.equals("2")){
				getCancelacionesAnticip(cancelacionesList,fechaInicio,fechaFin, false, propietario);
				getCancelacionesAnticip(cancelacionesList,fechaInicio,fechaFin, true, propietario);
			}

			
			log.info("Registros procesados: : " + cancelacionesList.size());
			sb.append("\t" + cancelacionesList.size() + "\n");
						
			//Genera archivo para cancelaciones
			CargaMasiva masivaCancela = new CargaMasiva();
			masivaCancela.setCancelacionList(cancelacionesList);

			IMarshallingContext mctxCancela = bfact.createMarshallingContext();
			mctxCancela.setIndent(2);

			FileOutputStream outCancela = new FileOutputStream(outFilePath + fileName +"cancel.xml");
			log.info("Archivo generado:\t" + outFilePath + fileName);
			mctxCancela.setOutput(outCancela, null);
			mctxCancela.marshalDocument(masivaCancela);
			

		return sb.toString();
	}
	private void getCancelaPorPropietario(boolean fisica, List<Inscripcion> inscripciones, List<Cancelacion> cancelacionesList, int propietario) throws FinanMadridException{

		int counter = 0;
		try{
			Cancelacion cancela = null;
			
			Inscripcion inscripcion = null;
			Partes partes = null;
			List<Otorgante> otorgantes = null;
			List<TipoBienMueble> muebles = null;
			Otorgante otorgante = null;
			Garantia garantia = null;
			Creacion creacion = null;
			Obligacion obligacion = null;
			Vigencia vigencia = null;
			Identificador identificador = null;
			TipoBienMueble tipoBienMueble = null;

			DateFormat formater = new SimpleDateFormat("dd/MM/yyyy");
			java.util.Date uDate = null;
			java.util.Date uDateTemp = null;
			String ac = null;
			
			String TIPO_PERSONA = "";
			if (fisica)
				TIPO_PERSONA = "PF";
			else
				TIPO_PERSONA ="PM";
			
			List <SqlDatosCancelaPropietario> lsdatosCancela = new ArrayList<SqlDatosCancelaPropietario>();
			lsdatosCancela = consultaDatosCancelaciones(fisica, propietario);
			
			
			for(SqlDatosCancelaPropietario registro:lsdatosCancela ){
				
				cancela = new Cancelacion();
				
				inscripcion = new Inscripcion();
				partes = new Partes();
				otorgantes = new ArrayList<Otorgante>();
				muebles = new ArrayList<TipoBienMueble>();
				otorgante = new Otorgante();
				garantia = new Garantia();
				creacion = new Creacion();
				obligacion = new Obligacion();
				vigencia = new Vigencia();
				identificador = new Identificador();
				tipoBienMueble = new TipoBienMueble();
				
				otorgante.setIdNacionalidad(SiafaConstantes.ID_NACIONALIDAD);
				otorgante.setTipoPersona(TIPO_PERSONA);
				
				if(fisica){
					otorgante.setNombre(registro.getNombre());
					otorgante.setApellidoPaterno(registro.getApellidoPaterno());
					otorgante.setApellidoMaterno(registro.getApellidoMaterno());
					otorgante.setCurp(registro.getCurp());
				}else{
					otorgante.setDenominacionRazonSocial(registro.getDenominacionRazonSocial());
					otorgante.setFolioElectronico(registro.getFolioElectronico());
					
				}
				
				creacion.setIdTipoGarantia(SiafaConstantes.ID_TIPO_GARANTIA);

				uDate = formater.parse(registro.getFechaCelebracion());
				creacion.setFechaCelebracion(new java.sql.Date(uDate.getTime()));

				creacion.setMontoMaximo(registro.getMontoMaximo());
				creacion.setIdMoneda(SiafaConstantes.ID_MONEDA);

				creacion.setDescripcionBienesMuebles(SiafaConstantes.DESC_BIENES_MUEBLES);
				
				ac = registro.getActoContrato();				
				
				creacion.setTerminosCondiciones(String.valueOf(Long.parseLong(ac)));
				creacion.setDatosInstrumentoPublico(String.valueOf(Long.parseLong(ac)));
				creacion.setBDatosModificables(SiafaConstantes.B_DATOS_MODIFICABLES);

				identificador.setClaveRastreo(String.valueOf(Long.parseLong(ac)));
				obligacion.setActoContrato(String.valueOf(Long.parseLong(ac)));
				
				
				
				obligacion.setFechaCelebracion(new java.sql.Date(uDate.getTime()));
				uDate = formater.parse(registro.getFechaTerminacion());
				obligacion.setFechaTerminacion(new java.sql.Date(uDate.getTime()));
				
				uDateTemp = uDate;
				uDateTemp = new Date();
				Long dias = (uDate.getTime() -  uDateTemp.getTime())/(24 * 60 * 60 * 1000);
				
				//si esta vencido y la fecha de terminacion se cumple en menos de tres meses se cambia el plazo al plazo original mas 12 meses
				if(registro.getCveStatus() == 8 && dias <= 90){
					/*System.out.println("Para el contrato:" + obligacion.getActoContrato() + " con estatus: " + 
							registro.getCveStatus() + "tiene una diferencia en dias de: " + dias.toString() );*/
					vigencia.setMeses( new Integer(Integer.parseInt( registro.getPlazo()) + 12).toString() );
				}else{
					vigencia.setMeses(registro.getPlazo());	
				}
				
				
				
				obligacion.setTerminos(SiafaConstantes.TERMINOS);
				

				tipoBienMueble.setId(SiafaConstantes.TIPO_BIEN_INMUEBLE);
				tipoBienMueble.setDescripcion(SiafaConstantes.DESC_BIENES_MUEBLES);

				muebles.add(tipoBienMueble);
				creacion.setTipoBienMuebleList(muebles);

				otorgantes.add(otorgante);
				partes.setOtorganteList(otorgantes);

				garantia.setCreacion(creacion);
				garantia.setObligacion(obligacion);

				inscripcion.setPartes(partes);
				inscripcion.setGarantia(garantia);
				inscripcion.setVigencia(vigencia);
				inscripcion.setIdentificador(identificador);
				inscripciones.add(inscripcion);
				
				cancela.setIdentificadorGarantia(new IdentificadorGarantia());
				//se asigna sufijo por que el RUG lo identifica como clave de rastreo existente y no permite la cancelacion
				cancela.getIdentificadorGarantia().setClaveRastreo(registro.getActoContrato()+ "-2");
				cancela.getIdentificadorGarantia().setIdGarantia(registro.getIdGarantia());
				
				cancelacionesList.add(cancela);
				
				counter++;
				uDate = null;
				ac= null;
			}
			
		} catch (Exception e) {
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
		log.info("END ******  " + counter);
	} 
	private void getCancelacionesAnticip(List<Cancelacion> cancelacionesList, String fechaInicio, String fechaFin,boolean isAnulado, int propietario) throws FinanMadridException{

		int counter = 0;
		try{
			Cancelacion cancela = null;
						
			List <SqlDatosCancelaAnticipada> lsdatosCancela = new ArrayList<SqlDatosCancelaAnticipada>();
			lsdatosCancela = consultaDatosCancelaciones(isAnulado, fechaInicio,fechaFin,propietario);
			
			
			for(SqlDatosCancelaAnticipada registro:lsdatosCancela ){
				
				cancela = new Cancelacion();
				
				cancela.setIdentificadorGarantia(new IdentificadorGarantia());
				//se asigna sufijo por que el RUG lo identifica como clave de rastreo existente y no permite la cancelacion
				cancela.getIdentificadorGarantia().setClaveRastreo(registro.getClaveRastreo()+ "-2");
				cancela.getIdentificadorGarantia().setIdGarantia(registro.getIdGarantia());
				
				cancelacionesList.add(cancela);
				
				counter++;
			}
			
		} catch (Exception e) {
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
		log.info("END ******  " + counter);
	} 
	@Override
	public List<SqlDatosInscripcion> consultaDatosInscripcion(boolean tipoPesona, String fechaActivacion) throws FinanMadridException {
		log.debug("Consulta los datos para crear las inscripciones");
		try {
			RugSqlFilter rugSqlFilter = new RugSqlFilter(tipoPesona,fechaActivacion) ;  
			
			List<SqlDatosInscripcion> lstdatos = (List<SqlDatosInscripcion>) filterService.findBySqlFilter(rugSqlFilter);
			return lstdatos;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
	}
	@Override
	public List<SqlDatosCancelaPropietario> consultaDatosCancelaciones(boolean tipoPesona, Integer propietario) throws FinanMadridException {
		log.debug("Consulta los datos para crear las cancelaciones");
		try {
			RugSqlFilterCancelados rugSqlFilter = new RugSqlFilterCancelados(tipoPesona,propietario);  
			
			List<SqlDatosCancelaPropietario> lstdatos = (List<SqlDatosCancelaPropietario>) filterService.findBySqlFilter(rugSqlFilter);
			return lstdatos;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
	}
	@Override
	public List<SqlDatosCancelaAnticipada> consultaDatosCancelaciones(boolean isAnulado, String fechaIni, String fechaFin, int propietario) throws FinanMadridException {
		log.debug("Consulta los datos para crear las cancelaciones");
		try {
			RugSqlFilterCancelaAntic cancelacionFilter = new RugSqlFilterCancelaAntic (isAnulado,fechaIni, fechaFin, propietario);  
			
			List<SqlDatosCancelaAnticipada> lstdatos = (List<SqlDatosCancelaAnticipada>) filterService.findBySqlFilter(cancelacionFilter);
			return lstdatos;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
	}
	@Override
	public List<SqlDatosRepRUG> consultaDatosReporte(boolean fisica, boolean moral,String fechaIniAct, String fechaFinAct, Integer estatusRug) throws FinanMadridException {
		log.debug("Consulta los datos para crear las inscripciones");
		try {
			List<SqlDatosRepRUG> lista = new ArrayList<SqlDatosRepRUG>();
			List<SqlDatosRepRUG> listaFisicas = new ArrayList<SqlDatosRepRUG>();
			List<SqlDatosRepRUG> listaMorales = new ArrayList<SqlDatosRepRUG>();
			List<SqlDatosRepRUG> listaNOInscritosFis = new ArrayList<SqlDatosRepRUG>();
			List<SqlDatosRepRUG> listaNOInscritosMor = new ArrayList<SqlDatosRepRUG>();
			RugSqlReporteFilter filter;

			if(fisica){
				filter = new RugSqlReporteFilter(estatusRug,fechaIniAct,fechaFinAct,true);
				listaFisicas =(List<SqlDatosRepRUG>) filterService.findBySqlFilter(filter);
				if(estatusRug == 4){
					filter = new RugSqlReporteFilter(3,fechaIniAct,fechaFinAct,true);
					listaNOInscritosFis=(List<SqlDatosRepRUG>) filterService.findBySqlFilter(filter); 
				}
				
			}
			if (moral){
				filter = new RugSqlReporteFilter(estatusRug,fechaIniAct,fechaFinAct,false);
				listaMorales =(List<SqlDatosRepRUG>) filterService.findBySqlFilter(filter);
				if(estatusRug == 4){
					filter = new RugSqlReporteFilter(3,fechaIniAct,fechaFinAct,false);
					listaNOInscritosMor =(List<SqlDatosRepRUG>) filterService.findBySqlFilter(filter);	
				}
			}
			if(fisica && moral){
				/*
				for(SqlDatosRepRUG registroFis :listaFisicas){  
					lista.add(registroFis);
//					if(registroFis.getContrato().equals("0001504023485"))//
//						System.out.println("Encontro contrato:" +registroFis.getContrato() );
				}
				for(SqlDatosRepRUG registroMorales: listaMorales){
					lista.add(registroMorales);
//					if(registroMorales.getContrato().equals("0001504023485"))//0001504023485
//						System.out.println("Encontro contrato:" +registroMorales.getContrato() );
				}*/
				lista.addAll(listaFisicas);
				lista.addAll(listaMorales);
				//Collections.sort(lista);
			}else{
				if(listaFisicas.size()>0)
					lista= listaFisicas;
				if(listaMorales.size()>0)
					lista = listaMorales;
			}
			if(listaNOInscritosFis.size() > 0)
				lista.addAll(listaNOInscritosFis);
			if(listaNOInscritosMor.size() > 0)
				lista.addAll(listaNOInscritosMor);
			
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	@Override
	
	public void guardarGarantias(List<FmatfTGarantiaRugm> lista, String fechaPeriodo,List<String> errores) throws FinanMadridException {
//		fechaPeriodo ="201812";
		CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", fechaPeriodo , CatPeriodosContables.class);
		int numRegsErroneos=0,
			numRegsCorrectos=0;
		Calendar cal = Calendar.getInstance();
		
		errores.add("fecha de carga: " + 
					Integer.toString(cal.get(Calendar.DATE)) + "/" + 
					Integer.toString(cal.get(Calendar.MONTH))+ "/" + 
					Integer.toString(cal.get(Calendar.YEAR)) + "  " +
					Integer.toString(cal.get(Calendar.HOUR_OF_DAY)) + ":"+
					Integer.toString(cal.get(Calendar.MINUTE)) + ":"+
					Integer.toString(cal.get(Calendar.SECOND)) 
		);
		errores.add("");
		errores.add("");
		errores.add("");
		
		for (FmatfTGarantiaRugm fmatfTGarantiaRugm : lista) {
			try{
				fmatfTGarantiaRugm.setPeriodo(Integer.parseInt(cpc.getIdPeriodo().toString()));
				if (fmatfTGarantiaRugm.getCurp().equalsIgnoreCase("N/A")){//Caso para PM
					fmatfTGarantiaRugm.setCurp(null);
				}
				if(fmatfTGarantiaRugm.getClaveRastreo().contains("-")){
					errores.add("Error, el archivo a cargar es de cancelaciones. Termina proceso de carga");
					numRegsErroneos++;
					break;
				}
				//Segun las nuevas reglas no se puede repetir la combinacion de :
				// ClaveRastreo(),CadenaUnicaDatos(),Id().getIdGarantia(), FolioElectronico()
				//and clave_rastreo=? and cadena_unica_datos=? and folio_electronico=? 
				List<FmatfTGarantiaRugm> consultaFolio = (List<FmatfTGarantiaRugm>)findByProperties(FmatfTGarantiaRugm.class, 
						"STATUS_GARANTIA=? and  id_garantia=? ", new Integer(1), fmatfTGarantiaRugm.getId().getIdGarantia());
				
				if (consultaFolio.size()>0){
					for(FmatfTGarantiaRugm registro : consultaFolio){		 
						
						if(registro.getClaveRastreo().equals(fmatfTGarantiaRugm.getClaveRastreo())&&
							registro.getCadenaUnicaDatos().longValue() ==fmatfTGarantiaRugm.getCadenaUnicaDatos().longValue() &&
							registro.getFolioElectronico().equals( fmatfTGarantiaRugm.getFolioElectronico())		
								){
							errores.add("Ya existe el registro con los siguientes datos, id garantia:" + 
									fmatfTGarantiaRugm.getId().getIdGarantia() +
									" Identificador unico: "+
									fmatfTGarantiaRugm.getClaveRastreo() + 
									" Numero de asiento: "+
									fmatfTGarantiaRugm.getCadenaUnicaDatos()+
									
									" folio: " + 
									fmatfTGarantiaRugm.getFolioElectronico() );
							
						}else{
							errores.add("Ya existe el registro con los misma garantia, id garantia:" + 
									fmatfTGarantiaRugm.getId().getIdGarantia() +
									" Identificador unico: "+
									fmatfTGarantiaRugm.getClaveRastreo() + 
									" Numero de asiento: "+
									fmatfTGarantiaRugm.getCadenaUnicaDatos()+
									
									" folio: " + 
									fmatfTGarantiaRugm.getFolioElectronico() );
						}
						numRegsErroneos++;
						break;
					}		
					//valida si guarda
				}else{ //Si es nuevo registro lo guarda en BD 
					guardar(fmatfTGarantiaRugm);
					numRegsCorrectos++;
				}
			}
			catch(Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				System.out.println(e.getMessage());
				throw new FinanMadridException("msg.error.arg", "Error al guardar garantias," + e.getMessage());
			}
		}
		
		errores.set(1, "Numero de registros leidos:" + lista.size());
		errores.set(2, "Numero de registros rechazados:" + numRegsErroneos);
		errores.set(3, "Numero de registros correctos:" + numRegsCorrectos);
		
	}
	
	public void guardarGarantiasCanceladas(List<FmatfTGarantiaRugm> lista, String fechaPeriodo,List<String> errores) throws FinanMadridException {
//		fechaPeriodo="201510";
//		CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", fechaPeriodo , CatPeriodosContables.class);
		Long idPerido =(Long) getMax(CatPeriodosContables.class,"idPeriodo","abierto = 'N'");
		int numRegsErroneos=0,
			numRegsCorrectos=0;
		Calendar cal = Calendar.getInstance();
		
		errores.add("fecha de carga: " + 
					Integer.toString(cal.get(Calendar.DATE)) + "/" + 
					Integer.toString(cal.get(Calendar.MONTH))+ "/" + 
					Integer.toString(cal.get(Calendar.YEAR)) + "  " +
					Integer.toString(cal.get(Calendar.HOUR_OF_DAY)) + ":"+
					Integer.toString(cal.get(Calendar.MINUTE)) + ":"+
					Integer.toString(cal.get(Calendar.SECOND)) 
		);
		errores.add("");
		errores.add("");
		errores.add("");
		
		for (FmatfTGarantiaRugm fmatfTGarantiaRugm : lista) {
			try{
				fmatfTGarantiaRugm.setPeriodo(Integer.parseInt(idPerido.toString()));
				
				if (fmatfTGarantiaRugm.getCurp().equalsIgnoreCase("N/A")){//Caso para PM
					fmatfTGarantiaRugm.setCurp(null);
				}
					
				FmatfTGarantiaRugmId id = new FmatfTGarantiaRugmId();
				id = fmatfTGarantiaRugm.getId();
				FmatfTGarantiaRugm consultaFolio = (FmatfTGarantiaRugm)findById(id,FmatfTGarantiaRugm.class );
				if (consultaFolio != null ){
					errores.add("Err. Ya existe el registro con los siguientes datos, id garantia:" + 
					fmatfTGarantiaRugm.getId().getIdGarantia() + 
					" contrato: " + 
					fmatfTGarantiaRugm.getClaveRastreo());
					numRegsErroneos++;
					//valida si guarda
				}else{ //Si es nuevo registro lo guarda en BD
					System.out.println(fmatfTGarantiaRugm.toString());
					guardar(fmatfTGarantiaRugm);
					numRegsCorrectos++;
				}
			}catch(Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				System.out.println(e.getMessage());
				throw new FinanMadridException("msg.error.arg", "Error al guardar garantias," + e.getMessage());
			}
		}
		
		errores.set(1, "Numero de registros leidos:" + lista.size());
		errores.set(2, "Numero de registros rechazados:" + numRegsErroneos);
		errores.set(3, "Numero de registros correctos:" + numRegsCorrectos);
		
	}
}
