package finanmadrid.dominio.reportes.cobranza;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.cobranza.GestoresIndicadoresBean;
import finanmadrid.beans.cobranza.GestoresIndicadoresPromedioBean;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.catalogos.GestoresSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteIndicadoresCobrosSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteIndicadoresContactoSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteIndicadoresPromesasContratosSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteIndicadoresPromesasSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteIndicadoresSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteProductividadSqlFilter;
import finanmadrid.persistencia.pojo.catalogos.SqlGestores;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadores;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadoresCobros;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadoresPromesas;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadoresPromesasContratos;
import finanmadrid.persistencia.pojo.reportes.SqlReporteProductividad;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author MCHAVEZ
 * @since 27/11/2015
 *
 */

public class RptProductividadManejador extends SiafaManejador implements RptProductividadService {

	private FilterService filterService;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteProductividad> listaProductividad(String fechaInicio, String fechaFin, Long idUsuario) throws FinanMadridException {
		List<SqlReporteProductividad> sqlReporteProductividad = new ArrayList<SqlReporteProductividad>();
		ReporteProductividadSqlFilter sqlFilter = new ReporteProductividadSqlFilter(fechaInicio, fechaFin, idUsuario);
		
		sqlReporteProductividad = (List<SqlReporteProductividad>)filterService.findBySqlFilter(sqlFilter);
		
		return sqlReporteProductividad;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteProductividad> listaProductividad(String fechaInicio, String fechaFin) throws FinanMadridException {
		List<SqlReporteProductividad> sqlReporteProductividad = new ArrayList<SqlReporteProductividad>();
		ReporteProductividadSqlFilter sqlFilter = new ReporteProductividadSqlFilter(fechaInicio, fechaFin);
		
		sqlReporteProductividad = (List<SqlReporteProductividad>)filterService.findBySqlFilter(sqlFilter);
		
		return sqlReporteProductividad;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlGestores> listaGestores() throws FinanMadridException {
		List<SqlGestores> sqlGestores = new ArrayList<SqlGestores>();
		GestoresSqlFilter sqlFilter = new GestoresSqlFilter();
		
		sqlGestores = (List<SqlGestores>) filterService.findBySqlFilter(sqlFilter);
		
		return sqlGestores;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteIndicadores> listaIndicadores(String fechaInicio,	String fechaFin) throws FinanMadridException {
		List<SqlReporteIndicadores> sqlReporteIndicadores = new ArrayList<SqlReporteIndicadores>();
		ReporteIndicadoresSqlFilter sqlFilter = new ReporteIndicadoresSqlFilter(fechaInicio, fechaFin);
		
		sqlReporteIndicadores = (List<SqlReporteIndicadores>) filterService.findBySqlFilter(sqlFilter);
		
		return sqlReporteIndicadores;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteIndicadores> listaIndicadoresContacto(String fechaInicio, String fechaFin) throws FinanMadridException {
		List<SqlReporteIndicadores> sqlReporteIndicadores = new ArrayList<SqlReporteIndicadores>();
		ReporteIndicadoresContactoSqlFilter sqlFilter = new ReporteIndicadoresContactoSqlFilter(fechaInicio, fechaFin);
		
		sqlReporteIndicadores = (List<SqlReporteIndicadores>) filterService.findBySqlFilter(sqlFilter);
		
		return sqlReporteIndicadores;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteIndicadoresPromesas> listaIndicadoresPromesas(String fechaInicio, String fechaFin, boolean flag) throws FinanMadridException {
		List<SqlReporteIndicadoresPromesas> sqlReporteIndicadoresPromesas = new ArrayList<SqlReporteIndicadoresPromesas>();
		List<SqlReporteIndicadoresPromesasContratos> sqlReporteIndicadoresPromesasContratos = new ArrayList<SqlReporteIndicadoresPromesasContratos>();
		List<SqlReporteIndicadoresCobros> sqlReporteIndicadoresCobros = new ArrayList<SqlReporteIndicadoresCobros>();
		//FmatfTHistoricoCartera histCartera = (FmatfTHistoricoCartera) findUniqueByProperties(FmatfTHistoricoCartera.class, "fechaSalida between TO_DATE(?, 'dd/MM/yyyy hh24:mi:ss') and TO_DATE(?, 'dd/MM/yyyy hh24:mi:ss')", fechaInicio, fechaFin);
		
		if(flag == false){
			ReporteIndicadoresPromesasSqlFilter sqlFilterTotales = new ReporteIndicadoresPromesasSqlFilter(fechaInicio, fechaFin);
			sqlReporteIndicadoresPromesas = (List<SqlReporteIndicadoresPromesas>) filterService.findBySqlFilter(sqlFilterTotales);
			
			ReporteIndicadoresPromesasContratosSqlFilter sqlFilterContratos = new ReporteIndicadoresPromesasContratosSqlFilter(fechaInicio, fechaFin);
			sqlReporteIndicadoresPromesasContratos = (List<SqlReporteIndicadoresPromesasContratos>) filterService.findBySqlFilter(sqlFilterContratos);
			//TODO Cobros con rango de fecha más dos días
			ReporteIndicadoresCobrosSqlFilter sqlCobrosSqlFilter = new ReporteIndicadoresCobrosSqlFilter();
			sqlReporteIndicadoresCobros = (List<SqlReporteIndicadoresCobros>) filterService.findBySqlFilter(sqlCobrosSqlFilter);
			
			for (SqlReporteIndicadoresCobros sqlIndicadoresCobros : sqlReporteIndicadoresCobros) {
				for (SqlReporteIndicadoresPromesasContratos sqlIndicadoresPromesasContratos : sqlReporteIndicadoresPromesasContratos) {
					
					if(sqlIndicadoresPromesasContratos.getNumContrato().equals(sqlIndicadoresCobros.getNumContrato())){
						
						//for (SqlReporteIndicadoresPromesas sqlIndicadoresPromesas : sqlReporteIndicadoresPromesas) {
							
							//if(sqlIndicadoresPromesas.getCobrador().equals(sqlIndicadoresPromesasContratos.getCobrador())){
								//System.out.println("COBRADOR: "+sqlIndicadoresPromesas.getCobrador() + " PROMESAS: "+sqlIndicadoresPromesas.getPromesasTomadas());
						if((sqlIndicadoresCobros.getCobrado()*100)/sqlIndicadoresPromesasContratos.getPromesasTomadasMonto() >= 90){
							sqlIndicadoresPromesasContratos.setPromesasCumplidasMonto(sqlIndicadoresCobros.getCobrado());
							sqlIndicadoresPromesasContratos.setPromesasCumplidas(1L);
							sqlIndicadoresPromesasContratos.setPromesasPerdidas(0L);
//							System.out.println("Contrato: "+sqlIndicadoresCobros.getNumContrato() + " Monto Promesa: "+sqlIndicadoresPromesasContratos.getPromesasTomadasMonto()+ " Monto Pagado: "+sqlIndicadoresCobros.getCobrado());
//							System.out.println("\r");							
						}else{
							sqlIndicadoresPromesasContratos.setPromesasCumplidasMonto(sqlIndicadoresCobros.getCobrado());
							sqlIndicadoresPromesasContratos.setPromesasCumplidas(0L);
							sqlIndicadoresPromesasContratos.setPromesasPerdidas(1L);
						}

							//}
							
						//}
						
					}
					
				}
			}
			
		}

		//List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesas = new ArrayList<SqlReporteIndicadoresPromesas>();

		for (SqlReporteIndicadoresPromesas sqlPromesas : sqlReporteIndicadoresPromesas){		
			Long cumplidas = 0L;
			Long perdidas = 0L;
			Double montoCumplidas = 0.0;
			//Double porcentajeCuentas = 0.0;
			//Double porcentajeMontos = 0.0;
			for (SqlReporteIndicadoresPromesasContratos sqlContratos : sqlReporteIndicadoresPromesasContratos) {

				if(sqlContratos.getCobrador().equals(sqlPromesas.getCobrador())){
					if(sqlContratos.getPromesasCumplidas() != null || sqlContratos.getPromesasPerdidas() != null || sqlContratos.getPromesasCumplidasMonto() != null){
						cumplidas += sqlContratos.getPromesasCumplidas();
						perdidas += sqlContratos.getPromesasPerdidas();
						montoCumplidas += sqlContratos.getPromesasCumplidasMonto();
						//porcentajeCuentas += (sqlContratos.getPromesasTomadas()*100)/sqlContratos.getPromesasCumplidas();
						//porcentajeMontos += (sqlContratos.getPromesasTomadasMonto()*100)/sqlContratos.getPromesasCumplidasMonto();
						sqlPromesas.setPromesasCumplidas(cumplidas);
						sqlPromesas.setPromesasPerdidas(perdidas);
						sqlPromesas.setPromesasCumplidasMonto(montoCumplidas);
						//sqlPromesas.setPorcentajePromesasCumplidasCtas(porcentajeCuentas.toString());
						//sqlPromesas.setPorcentajePromesasCumplidasMonto(porcentajeMontos.toString());
					}else{
						sqlContratos.setPromesasCumplidas(cumplidas);
						sqlContratos.setPromesasPerdidas(perdidas);
						sqlContratos.setPromesasCumplidasMonto(montoCumplidas);
						//sqlContratos.setPorcentajePromesasCumplidasCtas(porcentajeCuentas.toString());
						//sqlContratos.setPorcentajePromesasCumplidasMonto(porcentajeMontos.toString());
						cumplidas = sqlContratos.getPromesasCumplidas();
						perdidas = sqlContratos.getPromesasPerdidas();
						montoCumplidas = sqlContratos.getPromesasCumplidasMonto();
						//porcentajeCuentas += (sqlContratos.getPromesasTomadas()*100)/sqlContratos.getPromesasCumplidas();
						//porcentajeMontos += (sqlContratos.getPromesasTomadasMonto()*100)/sqlContratos.getPromesasCumplidasMonto();
						sqlPromesas.setPromesasCumplidas(cumplidas);
						sqlPromesas.setPromesasPerdidas(perdidas);
						sqlPromesas.setPromesasCumplidasMonto(montoCumplidas);
						//sqlPromesas.setPorcentajePromesasCumplidasCtas(porcentajeCuentas.toString());
						//sqlPromesas.setPorcentajePromesasCumplidasMonto(porcentajeMontos.toString());
					}

				}
				
			}
			
		}
		
		for (SqlReporteIndicadoresPromesas sqlPromesasPorcentajes : sqlReporteIndicadoresPromesas){
			Long porcentajeCuentas = 0L;
			Double porcentajeMontos = 0.0;
			DecimalFormat df = new DecimalFormat("#.00");
			
			porcentajeCuentas = (sqlPromesasPorcentajes.getPromesasCumplidas()*100)/sqlPromesasPorcentajes.getPromesasTomadas();
			porcentajeMontos = Double.parseDouble(df.format((sqlPromesasPorcentajes.getPromesasCumplidasMonto()*100)/sqlPromesasPorcentajes.getPromesasTomadasMonto()));
			sqlPromesasPorcentajes.setPorcentajePromesasCumplidasCtas(porcentajeCuentas.toString());
			sqlPromesasPorcentajes.setPorcentajePromesasCumplidasMonto(porcentajeMontos.toString());
		}
		
		return sqlReporteIndicadoresPromesas;
	}
	
	@Override
	public List<GestoresIndicadoresBean> listaIndicadoresBean(List<SqlGestores> lstGestores, List<SqlReporteIndicadores> lstIndicadores, List<SqlReporteIndicadores> listIndicadoresContacto, List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesas) throws FinanMadridException {
		
		List<GestoresIndicadoresBean> lstGestoresIndicadores = new ArrayList<GestoresIndicadoresBean>();
		
		for (SqlGestores sqlGestores : lstGestores) {
			GestoresIndicadoresBean gestorIndicador = new GestoresIndicadoresBean();
			Long totalLlamadas = 0L;
			Long totalLlamadasTel = 0L;
			gestorIndicador.setNombre(sqlGestores.getNombre());
			for (SqlReporteIndicadores sqlIndicadores : lstIndicadores) {
				if(sqlIndicadores.getPaterno() != null && sqlIndicadores.getMaterno() != null){
					if(sqlGestores.getNombre().equals(sqlIndicadores.getNombre()+" "+sqlIndicadores.getPaterno()+" "+sqlIndicadores.getMaterno())){
						if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_ACLARACION)){
							gestorIndicador.setAclaracion(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_CUELGAN)){
							gestorIndicador.setCuelgan(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_ILOCALIZABLE)){
							gestorIndicador.setIlocalizable(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJEBUZON)){
							gestorIndicador.setMensajeBuzon(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJEFAMILIAR)){
							gestorIndicador.setMensajeFamiliar(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJETERCERO)){
							gestorIndicador.setMensajeTercero(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_NEGATIVAPAGO)){
							gestorIndicador.setNegativaDePago(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_NOCONTESTA)){
							gestorIndicador.setNoContesta(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_PROMESAPAGO)){
							gestorIndicador.setPromesaDePago(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_SEGUIMIENTOMENSAJE)){
							gestorIndicador.setSeguimientoMensaje(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_SEGUIMIENTOPROMESA)){
							gestorIndicador.setSeguimientoPromesa(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_YAPAGO)){
							gestorIndicador.setYaPago(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}
						gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
					}					
				}else{
					if(sqlGestores.getNombre().trim().equals(sqlIndicadores.getNombre())){
						if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_ACLARACION)){
							gestorIndicador.setAclaracion(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_CUELGAN)){
							gestorIndicador.setCuelgan(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_ILOCALIZABLE)){
							gestorIndicador.setIlocalizable(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJEBUZON)){
							gestorIndicador.setMensajeBuzon(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJEFAMILIAR)){
							gestorIndicador.setMensajeFamiliar(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJETERCERO)){
							gestorIndicador.setMensajeTercero(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_NEGATIVAPAGO)){
							gestorIndicador.setNegativaDePago(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_NOCONTESTA)){
							gestorIndicador.setNoContesta(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_PROMESAPAGO)){
							gestorIndicador.setPromesaDePago(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_SEGUIMIENTOMENSAJE)){
							gestorIndicador.setSeguimientoMensaje(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_SEGUIMIENTOPROMESA)){
							gestorIndicador.setSeguimientoPromesa(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_YAPAGO)){
							gestorIndicador.setYaPago(sqlIndicadores.getSubTotal());
							totalLlamadas += sqlIndicadores.getSubTotal();
						}
						gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
					}
				}

			}
			
			for (SqlReporteIndicadores sqlIndicadoresContacto : listIndicadoresContacto) {
				if(sqlIndicadoresContacto.getPaterno() != null && sqlIndicadoresContacto.getMaterno() != null){
					if(sqlGestores.getNombre().equals(sqlIndicadoresContacto.getNombre()+" "+sqlIndicadoresContacto.getPaterno()+" "+sqlIndicadoresContacto.getMaterno())){
						if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_CASA)){
							gestorIndicador.setCasa(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_CELULAR)){
							gestorIndicador.setCelular(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_TRABAJO)){
							gestorIndicador.setTrabajo(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_REFERENCIA)){
							gestorIndicador.setReferencia(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_OTRO)){
							gestorIndicador.setOtro(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_LLAMADA_ENTRADA)){
							gestorIndicador.setLlamadaEntrada(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}
						
						//gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
					}					
				}else{
					if(sqlGestores.getNombre().trim().equals(sqlIndicadoresContacto.getNombre())){
						if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_CASA)){
							gestorIndicador.setCasa(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_CELULAR)){
							gestorIndicador.setCelular(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_TRABAJO)){
							gestorIndicador.setTrabajo(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_REFERENCIA)){
							gestorIndicador.setReferencia(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_OTRO)){
							gestorIndicador.setOtro(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_LLAMADA_ENTRADA)){
							gestorIndicador.setLlamadaEntrada(sqlIndicadoresContacto.getSubTotal());
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}
						
						//gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
					}
				}

			}
			
			gestorIndicador.setTotalLlamadas(totalLlamadas);
			gestorIndicador.setTotalLlamadasTel(totalLlamadasTel);
			
			for (SqlReporteIndicadoresPromesas sqlReporteIndicadoresPromesas : lstIndicadoresPromesas) {
				if(gestorIndicador.getUsuario() != null){
					if(gestorIndicador.getUsuario().equals(sqlReporteIndicadoresPromesas.getCobrador())){
						//gestorIndicador.setPromesaDePago(sqlReporteIndicadoresPromesas.getPromesasTomadas());
						gestorIndicador.setPromisesTaken(sqlReporteIndicadoresPromesas.getPromesasTomadas());
						gestorIndicador.setPromisesTakenMonto(sqlReporteIndicadoresPromesas.getPromesasTomadasMonto());
						gestorIndicador.setPromisesReceived(sqlReporteIndicadoresPromesas.getPromesasCumplidas());
						gestorIndicador.setMontoReceived(sqlReporteIndicadoresPromesas.getPromesasCumplidasMonto());
						gestorIndicador.setPctPromCumpCuentas(sqlReporteIndicadoresPromesas.getPorcentajePromesasCumplidasCtas());
						gestorIndicador.setPctPromCumpMonto(sqlReporteIndicadoresPromesas.getPorcentajePromesasCumplidasMonto());
						gestorIndicador.setCuentasBroken(sqlReporteIndicadoresPromesas.getPromesasPerdidas());
						//TODO Agregar los datos faltantes de Promesas
					}
				}

			}
			
			lstGestoresIndicadores.add(gestorIndicador);
		}
		
		return lstGestoresIndicadores;
	}

	@Override
	public List<GestoresIndicadoresPromedioBean> listaIndicadoresBeanPromedio(List<SqlGestores> lstGestores, List<SqlReporteIndicadores> lstIndicadores,
			List<SqlReporteIndicadores> listIndicadoresContacto, List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesas, int diasHabiles) throws FinanMadridException {

		List<GestoresIndicadoresPromedioBean> lstGestoresIndicadores = new ArrayList<GestoresIndicadoresPromedioBean>();
		
		for (SqlGestores sqlGestores : lstGestores) {
			GestoresIndicadoresPromedioBean gestorIndicador = new GestoresIndicadoresPromedioBean();
			Long totalLlamadas = 0L;
			Long totalLlamadasTel = 0L;
			gestorIndicador.setNombre(sqlGestores.getNombre());
			for (SqlReporteIndicadores sqlIndicadores : lstIndicadores) {
				if(sqlIndicadores.getPaterno() != null && sqlIndicadores.getMaterno() != null){
					if(sqlGestores.getNombre().equals(sqlIndicadores.getNombre()+" "+sqlIndicadores.getPaterno()+" "+sqlIndicadores.getMaterno())){
						if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_ACLARACION)){
							gestorIndicador.setAclaracion(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_CUELGAN)){
							gestorIndicador.setCuelgan(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_ILOCALIZABLE)){
							gestorIndicador.setIlocalizable(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJEBUZON)){
							gestorIndicador.setMensajeBuzon(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJEFAMILIAR)){
							gestorIndicador.setMensajeFamiliar(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJETERCERO)){
							gestorIndicador.setMensajeTercero(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_NEGATIVAPAGO)){
							gestorIndicador.setNegativaDePago(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_NOCONTESTA)){
							gestorIndicador.setNoContesta(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_PROMESAPAGO)){
							gestorIndicador.setPromesaDePago(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_SEGUIMIENTOMENSAJE)){
							gestorIndicador.setSeguimientoMensaje(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_SEGUIMIENTOPROMESA)){
							gestorIndicador.setSeguimientoPromesa(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_YAPAGO)){
							gestorIndicador.setYaPago(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}
						gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
					}					
				}else{
					if(sqlGestores.getNombre().trim().equals(sqlIndicadores.getNombre())){
						if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_ACLARACION)){
							gestorIndicador.setAclaracion(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_CUELGAN)){
							gestorIndicador.setCuelgan(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_ILOCALIZABLE)){
							gestorIndicador.setIlocalizable(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJEBUZON)){
							gestorIndicador.setMensajeBuzon(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJEFAMILIAR)){
							gestorIndicador.setMensajeFamiliar(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_MENSAJETERCERO)){
							gestorIndicador.setMensajeTercero(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_NEGATIVAPAGO)){
							gestorIndicador.setNegativaDePago(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_NOCONTESTA)){
							gestorIndicador.setNoContesta(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_PROMESAPAGO)){
							gestorIndicador.setPromesaDePago(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_SEGUIMIENTOMENSAJE)){
							gestorIndicador.setSeguimientoMensaje(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_SEGUIMIENTOPROMESA)){
							gestorIndicador.setSeguimientoPromesa(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}else if(sqlIndicadores.getDescripcion().equals(SiafaConstantes.INDICADOR_YAPAGO)){
							gestorIndicador.setYaPago(sqlIndicadores.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadas += sqlIndicadores.getSubTotal();
						}
						gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
					}
				}

			}
			
			for (SqlReporteIndicadores sqlIndicadoresContacto : listIndicadoresContacto) {
				if(sqlIndicadoresContacto.getPaterno() != null && sqlIndicadoresContacto.getMaterno() != null){
					if(sqlGestores.getNombre().equals(sqlIndicadoresContacto.getNombre()+" "+sqlIndicadoresContacto.getPaterno()+" "+sqlIndicadoresContacto.getMaterno())){
						if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_CASA)){
							gestorIndicador.setCasa(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_CELULAR)){
							gestorIndicador.setCelular(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_TRABAJO)){
							gestorIndicador.setTrabajo(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_REFERENCIA)){
							gestorIndicador.setReferencia(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_OTRO)){
							gestorIndicador.setOtro(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_LLAMADA_ENTRADA)){
							gestorIndicador.setLlamadaEntrada(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}
						
						//gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
					}					
				}else{
					if(sqlGestores.getNombre().trim().equals(sqlIndicadoresContacto.getNombre())){
						if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_CASA)){
							gestorIndicador.setCasa(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_CELULAR)){
							gestorIndicador.setCelular(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_TRABAJO)){
							gestorIndicador.setTrabajo(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_REFERENCIA)){
							gestorIndicador.setReferencia(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_TEL_OTRO)){
							gestorIndicador.setOtro(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}else if(sqlIndicadoresContacto.getDescripcion().equals(SiafaConstantes.INDICADOR_LLAMADA_ENTRADA)){
							gestorIndicador.setLlamadaEntrada(sqlIndicadoresContacto.getSubTotal().doubleValue()/diasHabiles);
							totalLlamadasTel += sqlIndicadoresContacto.getSubTotal();
						}
						
						//gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
					}
				}

			}
			
			gestorIndicador.setTotalLlamadas(totalLlamadas.doubleValue()/diasHabiles);
			gestorIndicador.setTotalLlamadasTel(totalLlamadasTel.doubleValue()/diasHabiles);
			
			for (SqlReporteIndicadoresPromesas sqlReporteIndicadoresPromesas : lstIndicadoresPromesas) {
				if(gestorIndicador.getUsuario() != null){
					if(gestorIndicador.getUsuario().equals(sqlReporteIndicadoresPromesas.getCobrador())){
						//gestorIndicador.setPromesaDePago(sqlReporteIndicadoresPromesas.getPromesasTomadas().doubleValue()/diasHabiles);
						gestorIndicador.setPromisesTaken(sqlReporteIndicadoresPromesas.getPromesasTomadas().doubleValue()/diasHabiles);
						gestorIndicador.setPromisesTakenMonto(sqlReporteIndicadoresPromesas.getPromesasTomadasMonto()/diasHabiles);
						gestorIndicador.setPromisesReceived(sqlReporteIndicadoresPromesas.getPromesasCumplidas().doubleValue()/diasHabiles);
						gestorIndicador.setMontoReceived(sqlReporteIndicadoresPromesas.getPromesasCumplidasMonto()/diasHabiles);
						gestorIndicador.setPctPromCumpCuentas(Double.parseDouble(sqlReporteIndicadoresPromesas.getPorcentajePromesasCumplidasCtas()));
						gestorIndicador.setPctPromCumpMonto(Double.parseDouble(sqlReporteIndicadoresPromesas.getPorcentajePromesasCumplidasMonto()));
						gestorIndicador.setCuentasBroken(sqlReporteIndicadoresPromesas.getPromesasPerdidas().doubleValue()/diasHabiles);
						//TODO Agregar los datos faltantes de Promesas
					}
				}

			}
			
			lstGestoresIndicadores.add(gestorIndicador);
		}
		
		return lstGestoresIndicadores;
		
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
