package org.fmm.archivos.texto;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.validation.ValidationException;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.carga.Validador;
import org.fmm.utilerias.Reflex;

import finanmadrid.dominio.archivos.ArchivoConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosTexto;
import finanmadrid.dominio.archivos.ArchivosService;

/**
 * 
 * @author MCHAVEZ
 * @version 16/05/2017 - version inicial
 * 
 */
public class LectorTexto <T extends Object> {

	private static Log log = LogFactory.getLog(LectorTexto.class);
	
	private final List<ArchivoTxt> txtList;
	private final ArchivosService archivosManejador;
	private final String SEPARADOR = "|";
	
	public LectorTexto(List<ArchivoTxt> txtList, ArchivosService archivosManejador){
		super();
		this.txtList = txtList;
		this.archivosManejador = archivosManejador;
	}
	
	public  List<T> leerTexto(ArchivosTexto archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario) throws ArchivoException {		
		return leerTexto(archivo,nombreArchivo, file, tipoClase, idUsuario, null,null);
	}

	public  List<T> leerTexto(ArchivosTexto archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario,Validador<T> validador) throws ArchivoException {		
		return leerTexto(archivo,nombreArchivo, file, tipoClase, idUsuario, null,null);
	}
	
	public  List<T> leerTexto(ArchivosTexto archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, BitacoraCargaArchivo bitacora) throws ArchivoException {		
		return leerTexto(archivo,nombreArchivo, file, tipoClase, idUsuario, bitacora,null);
	}
	
	@SuppressWarnings("unchecked")
	public  List<T> leerTexto(ArchivosTexto archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, BitacoraCargaArchivo bitacora, Validador<T> validador) throws ArchivoException {
		log.debug("Leyendo archivo de texto...");
		
		try {

			ArchivoTxt conf = obtenerConfiguracion(archivo);
			
			boolean bit = false;
			if (bitacora == null) {
				bit = true;
				bitacora = new BitacoraCargaArchivo();
			}
			
			List<ArchivoCargado> archivosList = (List<ArchivoCargado>) archivosManejador.findByProperty("nombreArchivo", nombreArchivo, ArchivoCargado.class);
			if (!archivosList.isEmpty()) {
				throw new ArchivoException("El archivo "+nombreArchivo+" ya ha sido cargado en sistema.");
			}
			
			ArchivoCargado cargaArchivo = archivosManejador.guardarCargaArchivo(nombreArchivo, 0L, 0L, conf.getIdArchivo(), idUsuario);
			
			List<T> contenidoList = new ArrayList<T>();
			
			BufferedReader reader = new BufferedReader(new InputStreamReader(file));
			StringBuilder out = new StringBuilder();
	        String line;
	        String[] listaHeader = conf.getContenido().split(ArchivoConstantes.SEPARADOR_LAYOUT);
	        int contFilas = 1;
	        while ((line = reader.readLine()) != null) {
	        	try{
					if (contFilas != conf.getNumFilasEncabezado()) {
						
						String[] lista = line.split(ArchivoConstantes.SEPARADOR_LAYOUT);
						T pojo = leerFila(contFilas, lista, listaHeader, contenidoList, tipoClase, validador);
						contenidoList.add(pojo);
						bitacora.sumarExito();

					}
	        	}catch (ValidationException e) {
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} catch (Exception e) {
					e.printStackTrace();
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} finally {
					contFilas++;
				}
	            //out.append(line);
	            
				if (bit) {
					archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
				}	            
	        }
	        System.out.println(out.toString());   //Prints the string content read from input stream
	        reader.close();

			return contenidoList;
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al leer archivo excel.");
		}
	}		
	
	private T leerFila(int contFilas, String[] lista, String[] listaHeader, List<T> contenidoList, Class<T> tipoClase, Validador<T> validador) throws ValidationException, ArchivoException {
		try {
			T pojo = null;
			
			//Lectura de registros
				pojo = tipoClase.newInstance();

				//System.out.println("Lista Header: "+listaHeader.length);
				//System.out.println("Lista Pojo: "+lista.length);
				
				if(listaHeader.length == lista.length){
					for(int cn = 0; cn < listaHeader.length; cn++) {
						if (listaHeader.length > cn) {
							String atributo = listaHeader[cn];
							if (StringUtils.isNotBlank(atributo)) {
								Class<?> type = Reflex.getTypeField(pojo, atributo);
								String valor = lista[cn];
								
						 		 if(String.class.equals(type)) {
									 
									 Reflex.setRMth(pojo, atributo, valor );
									 
								 } else if (StringUtils.isNumeric(valor) || StringUtils.contains(valor, ".") || StringUtils.contains(valor, "-")) {
									 
									 if(!valor.isEmpty()){
										 if(!valor.equals("--")){
											 asignarValorNumericoAPojo(pojo, atributo, Double.valueOf(valor));
										 }
									 }
									 
								 }								
								//Reflex.setRMth(pojo, atributo, valor);
							}
						}
					 }
				}else{
					throw new ArchivoException("El número de registros de contenido no corresponde al número de registros del encabezado");
				}

				
//				for (String string : listaHeader) {
//					System.out.println("Valor: "+string);
//					
//					
//				}
				
//				if (validador == null) {
//					validador = new Validador<T>();
//				}
//				validador.aplicarValidacionesTipoDato(pojo);
//				validador.aplicarValidacionesNegocio(pojo);
				
			return pojo;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al leer registro "+contFilas);
		}
	}
	
	private ArchivoTxt obtenerConfiguracion(ArchivosTexto archivo) {
		ArchivoTxt conf = null;
		for (ArchivoTxt item : txtList) {
			if (archivo.getArchivo().getNombreArchivo().equals(item.getNombreArchivo()) && archivo.getTitulo().equals(item.getTitulo())) {
				conf = item;
				break;
			}
			
		}
		return conf;
	}	
	
	private void asignarValorNumericoAPojo(T pojo, String atributo, Double cellValue)  throws ArchivoException {
		try {
			BigDecimal valor = new BigDecimal(cellValue);					
			Class<?> type = Reflex.getTypeField(pojo, atributo);
			
			if (type == null) {
				throw new ArchivoException(atributo+ SEPARADOR +"Error de configuracion el atributo no fue encontrato en "+pojo.getClass().getSimpleName());
			}
			
			if(Long.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.longValue() );	
			} else if(Integer.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.intValue() );
			} else if(Short.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.shortValue() );					
			} else if(Float.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.floatValue() );					
			} else if(Double.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.doubleValue() );					
			} else if(String.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.toString() );	
			} else {
				throw new ArchivoException(atributo+ SEPARADOR +"Tipos de datos incompatibles entre pojo y excel: "+type.getName() +" vs "+"CELL_TYPE_STRING");
			}
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException(atributo+ SEPARADOR +"Error al asignar valor de celda");
		}
		
	}	
	
}
