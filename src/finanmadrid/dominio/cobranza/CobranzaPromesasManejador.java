package finanmadrid.dominio.cobranza;

import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.cobranza.ReportePromesasPagoCobranzaSqlFilter;
import finanmadrid.persistencia.pojo.CatSeguimientoCobranza;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTPromesasCobranza;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlReportePromesasPagoCobranza;
import finanmadrid.persistencia.servicios.FilterService;

public class CobranzaPromesasManejador extends SiafaManejador implements CobranzaPromesasService {
	protected FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaPromesasService#guardarPromesaXcobrador(java.lang.Long, java.lang.String, java.lang.Double, java.lang.Long, java.lang.String)
	 */
	public void guardarPromesaXcobrador(Long idOper, String fechaPromesa,Double montoPromesa, Long idUsuario, String comentario,Long idSeguimiento)throws FinanMadridException {
		try {
			CatSeguimientoCobranza catSeguimientoCobranza = (CatSeguimientoCobranza) findUniqueByProperties(CatSeguimientoCobranza.class, "idSeguimiento = ? ", idSeguimiento.shortValue());
			
			FmatfTPromesasCobranza fmatfTPromesasCobranza = new FmatfTPromesasCobranza();
			fmatfTPromesasCobranza.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTPromesasCobranza.setOperaciones(new Operaciones(idOper));
			fmatfTPromesasCobranza.setFechaCaptura(new Date());
			fmatfTPromesasCobranza.setFechaPromesa(Parser.obtenerFormatoDiagonales(fechaPromesa));
			fmatfTPromesasCobranza.setMontoPromesa(montoPromesa);
			fmatfTPromesasCobranza.setComentario(comentario);
			fmatfTPromesasCobranza.setSeguimiento(catSeguimientoCobranza.getDescripcion());
			guardar(fmatfTPromesasCobranza);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarPromesaXcobrador.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaPromesasService#consultarPromesasCobranza(java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	public List<SqlReportePromesasPagoCobranza> consultarPromesasCobranza(String contrato, String fechaIngresoPromesa,String fechaTerminoPromesa,Long idCartera, Long idEmpresa, Long idCobrador, String nombre, String paterno, String materno,String fechaPromesaRealInicial,String fechaPromesaRealFinal )throws FinanMadridException{
		try {
			ReportePromesasPagoCobranzaSqlFilter filter = new ReportePromesasPagoCobranzaSqlFilter(contrato, fechaIngresoPromesa, fechaTerminoPromesa, idCartera, idEmpresa, idCobrador, nombre, paterno, materno,fechaPromesaRealInicial,fechaPromesaRealFinal);
			filter.setSort("prom.fecha_captura", SortDirection.DESCENDENTE);
			List<SqlReportePromesasPagoCobranza> listaPromesas = (List<SqlReportePromesasPagoCobranza>)filterService.findBySqlFilter(filter);
			return listaPromesas;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarPromesasCobranza.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaPromesasService#consultarDisponibilidadPromesa(java.lang.Long, java.util.Date, java.lang.Long)
	 */
	public String consultarDisponibilidadPromesa(Long idOper, Date fechaPromesaDeseada, Long idUsuario)throws FinanMadridException{
		try {
			Date fechaServidorHoy= new Date();
			String mesPromesaDeseada = "";
			String mesPromesaServidor = "";
		    
		    mesPromesaDeseada  = Parser.obtenerMesParametro(fechaPromesaDeseada);
		    mesPromesaServidor = Parser.obtenerMesParametro(fechaServidorHoy);
		    
		    RelUsuarioPerfiles relUsuarioPerfiles=(RelUsuarioPerfiles)findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ?", idUsuario);
		    //cobrador con diferente diferente (mes) de ingreso de promesa con promesa futura se omite el guardar
		    if(!new Long(108L).equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())){
			    if(!mesPromesaDeseada.equals(mesPromesaServidor)){
			    	return "PROMESA_NO_DISPONIBLE";
			    }
		    }		    
		    
		    if(new Long(108L).equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())){
								return "PROMESA_DISPONIBLE";
							   
		    }else{
		    	Date fechaPromesaActual = null;
				Long  idPromesa = (Long) findUniqueByProperties(FmatfTPromesasCobranza.class,UniqueOperation.max("idPromesasCobranza"), "operaciones.idOper = ? ", idOper);
		    	FmatfTPromesasCobranza promesa = (FmatfTPromesasCobranza) findUniqueByProperties(FmatfTPromesasCobranza.class, "idPromesasCobranza = ? ",idPromesa);
				if(promesa != null){
						fechaPromesaActual = promesa.getFechaPromesa();	
				}
//				int diferencia = Parser.obtenerDiferenciaDias(fechaPromesaDeseada,fechaPromesaActual);
//				diferencia =  Math.abs(diferencia);
				
//				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.HOLD_DATE_COBRANZA);
//				Long parametroValorHoldDate =  new Long(catParametros.getValor());
				
//				if(diferencia > parametroValorHoldDate ){
//					return "PROMESA_NO_DISPONIBLE";
//		    	}
				if(Parser.trunc(fechaServidorHoy).after(Parser.trunc(fechaPromesaActual))){
					return "PROMESA_DISPONIBLE";
				}else{
					return "PROMESA_NO_DISPONIBLE";
				}
				
		    }
		    
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarActivacionPromesa.");
		}
		
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaPromesasService#obtenerNumeroContrato(java.lang.Long)
	 */
	public String obtenerNumeroContrato(Long idOper)throws FinanMadridException{
		try {
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			return operaciones.getNumeroContrato();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en numeroContrato.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaPromesasService#obtenerPromesa(java.lang.Long)
	 */
	public String obtenerPromesa(Long idOper)throws FinanMadridException{
		try {
			
			Long  idPromesa = (Long) findUniqueByProperties(FmatfTPromesasCobranza.class,UniqueOperation.max("idPromesasCobranza"), "operaciones.idOper = ? ", idOper);
			if(idPromesa != null){
				return "EXISTE_PROMESA";
			}

			return "NO_EXISTE_PROMESA";
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerPromesa.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
