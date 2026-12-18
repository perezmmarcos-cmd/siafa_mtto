package finanmadrid.dominio.operacionesFinanmadrid;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operaciones.RelTarifaUsuarioHqlFilter;
import finanmadrid.persistencia.filters.tarifas.TarifasFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalleId;
import finanmadrid.persistencia.pojo.FmatfTContingencias;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuario;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuarioId;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

@SuppressWarnings("unchecked")
public class TarifaManejador extends SiafaManejador implements TarifaService {

	private FilterService filterService;
	private AmortizacionService amortizacionManejador;

	
	@Override
	//devuelve tarifas asignadas al usuario
	public List<RelTarifaUsuario> listTarVigentes(CatUsuarios user) throws FinanMadridException {
		RelTarifaUsuario rtu = new RelTarifaUsuario();
		rtu.setId(new RelTarifaUsuarioId());
		rtu.getId().setCatUsuarios(user);
		rtu.getId().setCatTarifas(new CatTarifas());

		RelTarifaUsuarioHqlFilter tarifaUsuarioHqlFilter = new RelTarifaUsuarioHqlFilter(rtu);
		List<RelTarifaUsuario> listTars = (List<RelTarifaUsuario>) filterService.findByHqlFilter(tarifaUsuarioHqlFilter);
		return listTars;
	}
	
	@Override
	public List<CatTarifas> listTarDisponibles(CatUsuarios user) throws FinanMadridException {
		TarifasFilter filter = new TarifasFilter(user);
		List<CatTarifas> listTars = (List<CatTarifas>) filterService.findBySqlFilter(filter);
		return listTars;
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarComisionInteresOrigenInterno(java.lang.Long, java.lang.Double, java.lang.Double, java.lang.Long, java.lang.Long, java.util.Date)
	 */
	public Double guardarComisionInteresOrigenInterno(
			Long idProsOper,
			Double insoluto, 
			Long plazoCarencia, 
			Long plazoTabla,
			Date fechaInicio,
			Double tasa,
			Double iva){
		
		
		Double comision  = 0.0;
		Double ivaComisionTotal  = 0.0;
		
		Double ivaComision = 0.0;
		Double comisionInteres = 0.0;
		
		try {
			
			List<FmatfTBitComisionInteres> fmatfTBitComisionInteresListaEliminar = (List<FmatfTBitComisionInteres>) findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(!fmatfTBitComisionInteresListaEliminar.isEmpty()){
				for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresListaEliminar) {
					eliminar(element);
				}
			}
			fechaInicio = Parser.obtenerFechaSumandoMes(fechaInicio,plazoCarencia);
			Date fechaFin1 = new Date();
			long day = FechaUtil.obtenerDia(fechaInicio);
			if (day < 24) {
				fechaFin1 = FechaUtil.ultimoDiaMes(fechaInicio);
			} else {
				fechaFin1 = FechaUtil.sumarMeses(fechaInicio, 1);
				fechaFin1 = FechaUtil.ultimoDiaMes(fechaFin1);
			}
			
			
			System.out.println("PARAMETROS CALCULO COMISION:");
			System.out.println("tasa: "+tasa +"IVA: "+iva+"insoluto: "+ insoluto+"fechaInicio: "+  fechaInicio+"fechaFin: "+ fechaFin1);
			
			comision =amortizacionManejador.calculaComisionCarencia ( plazoCarencia.intValue(), tasa, iva , insoluto, fechaInicio,  fechaFin1 );
			System.out.println("Comision total : " +comision );
	
			ivaComisionTotal = comision * (iva);
			
			comision = Parser.round2(comision);
			ivaComisionTotal = Parser.round2(ivaComisionTotal);
			
			comisionInteres = Parser.round2(comision/plazoTabla);
			System.out.println("Comision mensual : " +comisionInteres );
			ivaComision = Parser.round2(ivaComisionTotal/plazoTabla);
			System.out.println("iva comision : " +ivaComision );
			
			int comisionInt =(int)comisionInteres.doubleValue(); 
			comisionInteres = new Double(comisionInt);
			
			int ivaComisionInt =(int)ivaComision.doubleValue(); 
			ivaComision = new Double(ivaComisionInt);

			Double comisionUltimoRecibo =comisionInteres * (plazoTabla-SiafaConstantes.UNO_LONG);
			Double comisionFinalUltimoRecibo = comisionUltimoRecibo;
			comisionFinalUltimoRecibo = Parser.round2(comision) - comisionFinalUltimoRecibo;
			comisionFinalUltimoRecibo = Math.abs(Parser.round2(comisionFinalUltimoRecibo));
		
			Double ivaUltimoRecibo = ivaComision * (plazoTabla-SiafaConstantes.UNO_LONG);
			Double ivaFinalUltimoRecibo = ivaUltimoRecibo;
			ivaFinalUltimoRecibo = ivaComisionTotal - ivaFinalUltimoRecibo;
			ivaFinalUltimoRecibo = Math.abs(Parser.round2(ivaFinalUltimoRecibo));
			
			
			for (Long i = 1L; i <= plazoTabla; i++) {
				FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
				if(plazoTabla.equals(i)){
					fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
					fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
				}else{
					fmatfTBitComisionInteres.setComision(comisionInteres);
					fmatfTBitComisionInteres.setIva_comision(ivaComision);
				}
				
				fmatfTBitComisionInteres.setFechaAuditoria(new Date());
				if(SiafaConstantes.UNO_LONG.equals(i)){
					fmatfTBitComisionInteres.setFechaEntrada(fechaInicio);
				}else{
					fmatfTBitComisionInteres.setFechaEntrada(Parser.obtenerFechaEntrada(fechaInicio));
				}
				Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
				fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
				fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
				
				fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatfTBitComisionInteres.setRecibo(new Long(i));
				insertar(fmatfTBitComisionInteres);
			}
				
			return Parser.round2(comisionInteres+ivaComision);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Parser.round2(comisionInteres+ivaComision);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarComisionInteresReestructura(java.lang.Long, java.lang.Double, java.lang.Double, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double)
	 */
	public Double guardarComisionInteresReestructura(
			Long idProsOper,
			Double comisionInteresTotal,
			Double comisionIvaTotal,
			Long plazoTabla,
			Date fechaInicio,
			Double tasa,
			Double iva){
		
		Double comision  = 0.0;
		Double ivaComisionTotal  = 0.0;
		Double ivaComision = 0.0;
		Double comisionInteres = 0.0;
		
		try {
			
			List<FmatfTBitComisionInteres> fmatfTBitComisionInteresListaEliminar = (List<FmatfTBitComisionInteres>) findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(!fmatfTBitComisionInteresListaEliminar.isEmpty()){
				for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresListaEliminar) {
					eliminar(element);
				}
			}
			
			comision = Parser.round2(comisionInteresTotal);
			ivaComisionTotal = Parser.round2(comisionIvaTotal);
			
			comisionInteres = Parser.round2(comision/plazoTabla);
			ivaComision = Parser.round2(ivaComisionTotal/plazoTabla);
			
			int comisionInt =(int)comisionInteres.doubleValue(); 
			comisionInteres = new Double(comisionInt);
			
			int ivaComisionInt =(int)ivaComision.doubleValue(); 
			ivaComision = new Double(ivaComisionInt);

			Double comisionUltimoRecibo =comisionInteres * (plazoTabla-SiafaConstantes.UNO_LONG);
			Double comisionFinalUltimoRecibo = comisionUltimoRecibo;
			comisionFinalUltimoRecibo = Parser.round2(comision) - comisionFinalUltimoRecibo;
			comisionFinalUltimoRecibo = Math.abs(Parser.round2(comisionFinalUltimoRecibo));
		
			Double ivaUltimoRecibo = ivaComision * (plazoTabla-SiafaConstantes.UNO_LONG);
			Double ivaFinalUltimoRecibo = ivaUltimoRecibo;
			ivaFinalUltimoRecibo = ivaComisionTotal - ivaFinalUltimoRecibo;
			ivaFinalUltimoRecibo = Math.abs(Parser.round2(ivaFinalUltimoRecibo));
			
			
			for (Long i = 1L; i <= plazoTabla; i++) {
				FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
				if(plazoTabla.equals(i)){
					fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
					fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
				}else{
					fmatfTBitComisionInteres.setComision(comisionInteres);
					fmatfTBitComisionInteres.setIva_comision(ivaComision);
				}
				
				fmatfTBitComisionInteres.setFechaAuditoria(new Date());
				if(SiafaConstantes.UNO_LONG.equals(i)){
					fmatfTBitComisionInteres.setFechaEntrada(fechaInicio);
				}else{
					fmatfTBitComisionInteres.setFechaEntrada(Parser.obtenerFechaEntrada(fechaInicio));
				}
				Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
				fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
				fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
				
				fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatfTBitComisionInteres.setRecibo(new Long(i));
				insertar(fmatfTBitComisionInteres);
			}
				
			return Parser.round2(comisionInteres+ivaComision);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Parser.round2(comisionInteres+ivaComision);
	}
	
	
	public void guardarComisionInteresMigracion(
	        Long idProsOper,
	        Double comisionInteresTotal,
	        Double comisionIvaTotal,
	        Long plazoTabla,
	        Date fechaInicio,
	        Long numeroReciboArranque) {

	    Double comision = 0.0;
	    Double ivaComisionTotal = 0.0;
	    Double ivaComision = 0.0;
	    Double comisionInteres = 0.0;

	    try {

	        // Actualiza datos en COTIZACIONES
	        VwProsVehiculoCotizacion vwProsVehiculoCotizacion =
	                (VwProsVehiculoCotizacion) findUniqueByProperties(
	                        VwProsVehiculoCotizacion.class,
	                        "idProsOper = ? ",
	                        idProsOper);
	        
	        Operaciones operaciones =
	                (Operaciones) findUniqueByProperties(
	                        Operaciones.class,
	                        "prospectoOperaciones.idProsOper = ? ",
	                        idProsOper);

	        if (vwProsVehiculoCotizacion != null) {
	            Cotizaciones cotizaciones =
	                    (Cotizaciones) findUniqueByProperties(
	                            Cotizaciones.class,
	                            "idCotizacion = ? ",
	                            vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

	            if (cotizaciones != null) {
	                cotizaciones.setOriginalComisionInteres(comisionInteresTotal);
	                cotizaciones.setOriginalComisionIva(comisionIvaTotal);
	                cotizaciones.setComisionInteresTotal(comisionInteresTotal);
	                cotizaciones.setComisionIvaTotal(comisionIvaTotal);
	                guardar(cotizaciones);
	                
	                FmatfTContingenciaDetalle fmatfTContingenciaDetalle =
		                    (FmatfTContingenciaDetalle) findUniqueByProperties(
		                    		FmatfTContingenciaDetalle.class,  "operaciones.idOper = ? and id.idContingencia = 1", operaciones.getIdOper());
	                
	                if(fmatfTContingenciaDetalle == null) {
		                FmatfTContingenciaDetalle fmatfTContingenciaDetalleNuevo = new FmatfTContingenciaDetalle();
		                fmatfTContingenciaDetalleNuevo.setFechaAplicacion(new Date());
		                
		                String fechaA = "01/01/2020";
		                String fechaB = "31/01/2020";
		                
		                Date fechaAFormateada = Parser.mkDate(fechaA);
		                Date fechaBFormateada = Parser.mkDate(fechaB);
		                
		                fmatfTContingenciaDetalleNuevo.setFechaFin(fechaBFormateada);
		                fmatfTContingenciaDetalleNuevo.setFechaInicio(fechaAFormateada);
		                
		                FmatfTContingencias fmatfTContingencias = (FmatfTContingencias) findById(Short.valueOf((short) 1), FmatfTContingencias.class);
		                fmatfTContingenciaDetalleNuevo.setFmatfTContingencias(fmatfTContingencias);
		                fmatfTContingenciaDetalleNuevo.setId(new FmatfTContingenciaDetalleId( (short) 1, operaciones.getIdOper().intValue()));
		                //fmatfTContingenciaDetalle.setLlamada(1);
		                fmatfTContingenciaDetalleNuevo.setMeses(new Short((short) 0));
		                fmatfTContingenciaDetalleNuevo.setOperaciones(new Operaciones(operaciones.getIdOper()));
		                guardar(fmatfTContingenciaDetalleNuevo);
	                }
	         	 }
	        }
	        

	        // Borra bitácora previa de esa operación
	        List<FmatfTBitComisionInteres> fmatfTBitComisionInteresListaEliminar =
	                (List<FmatfTBitComisionInteres>) findByProperties(
	                        FmatfTBitComisionInteres.class,
	                        "prospectoOperaciones.idProsOper = ? ",
	                        idProsOper);

	        if (fmatfTBitComisionInteresListaEliminar != null &&
	                !fmatfTBitComisionInteresListaEliminar.isEmpty()) {
	            for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresListaEliminar) {
	                eliminar(element);
	            }
	        }

	        // --- Cálculo del prorrateo ajustado al número real de recibos a migrar ---
	        long plazo = plazoTabla.longValue();
	        long reciboInicio = numeroReciboArranque.longValue();
	        long numRecibosMigrar = plazo - reciboInicio + 1;   // p.ej. plazo 12, arranque 5 => 8 recibos

	        comision = Parser.round2(comisionInteresTotal);
	        ivaComisionTotal = Parser.round2(comisionIvaTotal);

	        // Prorrateo por recibo REAL (los que se van a generar)
	        comisionInteres = Parser.round2(comision / numRecibosMigrar);
	        ivaComision = Parser.round2(ivaComisionTotal / numRecibosMigrar);

	        // Truncar a entero (como estaba antes)
	        int comisionInt = (int) comisionInteres.doubleValue();
	        comisionInteres = new Double(comisionInt);

	        int ivaComisionInt = (int) ivaComision.doubleValue();
	        ivaComision = new Double(ivaComisionInt);

	        // Ajuste para el ÚLTIMO recibo generado en la migración
	        Double comisionUltimoRecibo = comisionInteres * (numRecibosMigrar - 1);
	        Double comisionFinalUltimoRecibo = Parser.round2(comision - comisionUltimoRecibo);
	        comisionFinalUltimoRecibo = Math.abs(Parser.round2(comisionFinalUltimoRecibo));

	        Double ivaUltimoRecibo = ivaComision * (numRecibosMigrar - 1);
	        Double ivaFinalUltimoRecibo = Parser.round2(ivaComisionTotal - ivaUltimoRecibo);
	        ivaFinalUltimoRecibo = Math.abs(Parser.round2(ivaFinalUltimoRecibo));

	        // --- Generación de la bitácora de comisiones ---
	        Long recibo = numeroReciboArranque;
	        for (long k = 1; k <= numRecibosMigrar; k++, recibo++) {

	            FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();

	            // Si es el ÚLTIMO recibo que se migra, se aplica el ajuste
	            if (k == numRecibosMigrar) {
	                fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
	                fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
	            } else {
	                fmatfTBitComisionInteres.setComision(comisionInteres);
	                fmatfTBitComisionInteres.setIva_comision(ivaComision);
	            }

	            fmatfTBitComisionInteres.setFechaAuditoria(new Date());

	            // Primer recibo MIGRADO usa la fechaInicio que te pasan
	            if (k == 1L) {
	                fmatfTBitComisionInteres.setFechaEntrada(fechaInicio);
	            } else {
	                fmatfTBitComisionInteres.setFechaEntrada(
	                        Parser.obtenerFechaEntrada(fechaInicio));
	            }

	            Date fechaFin = Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
	            fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
	            fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);

	            fmatfTBitComisionInteres.setProspectoOperaciones(
	                    new ProspectoOperaciones(idProsOper));
	            fmatfTBitComisionInteres.setOperaciones(
	                    new Operaciones(operaciones.getIdOper()));
	            fmatfTBitComisionInteres.setRecibo(recibo);

	            insertar(fmatfTBitComisionInteres);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	public Double consultarComisionInteresReestructura(
			Double comisionInteresTotal,
			Double comisionIvaTotal,
			Long plazoTabla){
		
		Double comision  = 0.0;
		Double ivaComisionTotal  = 0.0;
		Double ivaComision = 0.0;
		Double comisionInteres = 0.0;
		try {
			comision = Parser.round2(comisionInteresTotal);
			ivaComisionTotal = Parser.round2(comisionIvaTotal);
			
			comisionInteres = Parser.round2(comision/plazoTabla);
			ivaComision = Parser.round2(ivaComisionTotal/plazoTabla);
			
			int comisionInt =(int)comisionInteres.doubleValue(); 
			comisionInteres = new Double(comisionInt);
			
			int ivaComisionInt =(int)ivaComision.doubleValue(); 
			ivaComision = new Double(ivaComisionInt);
			
			return Parser.round2(comisionInteres+ivaComision);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Parser.round2(comisionInteres+ivaComision);
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarComisionInteresOrigenExterno(java.lang.Double, java.lang.Double, java.lang.Long, java.lang.Long, java.util.Date)
	 */
	public Double guardarComisionInteresOrigenExterno(
			List<PagoBean> pagos,
			Double insoluto, 
			Long plazoCarencia, 
			Long plazoTabla,
			Date fechaInicio,
			Double tasa,
			Double iva){
		
		Double comision  = 0.0;
		Double ivaComisionTotal  = 0.0;
		
		Double ivaComision = 0.0;
		Double comisionInteres = 0.0;

		try {
			
			fechaInicio = Parser.obtenerFechaSumandoMes(fechaInicio,plazoCarencia);
			Date fechaFin1 = new Date();
			long day = FechaUtil.obtenerDia(fechaInicio);
			if (day < 24) {
				fechaFin1 = FechaUtil.ultimoDiaMes(fechaInicio);
			} else {
				fechaFin1 = FechaUtil.sumarMeses(fechaInicio, 1);
				fechaFin1 = FechaUtil.ultimoDiaMes(fechaFin1);
			}
			System.out.println("PARAMETROS CALCULO COMISION:");
			System.out.println("tasa: "+tasa +"IVA: "+iva+"insoluto: "+ insoluto+"fechaInicio: "+  fechaInicio+"fechaFin: "+ fechaFin1);
			
			comision =amortizacionManejador.calculaComisionCarencia ( plazoCarencia.intValue(), tasa, iva , insoluto, fechaInicio,  fechaFin1 );
			System.out.println("Comision total : " +comision );
	
			ivaComisionTotal = comision * (iva);
			
			comision = Parser.round2(comision);
			ivaComisionTotal = Parser.round2(ivaComisionTotal);
			
			comisionInteres = Parser.round2(comision/plazoTabla);
			System.out.println("Comision mensual : " +comisionInteres );
			ivaComision = Parser.round2(ivaComisionTotal/plazoTabla);
			System.out.println("iva comision : " +ivaComision );
			
			int comisionInt =(int)comisionInteres.doubleValue(); 
			comisionInteres = new Double(comisionInt);
			
			int ivaComisionInt =(int)ivaComision.doubleValue(); 
			ivaComision = new Double(ivaComisionInt);

			Double comisionUltimoRecibo =comisionInteres * (plazoTabla-SiafaConstantes.UNO_LONG);
			Double comisionFinalUltimoRecibo = comisionUltimoRecibo;
			comisionFinalUltimoRecibo = Parser.round2(comision) - comisionFinalUltimoRecibo;
			comisionFinalUltimoRecibo = Math.abs(Parser.round2(comisionFinalUltimoRecibo));
			
			comisionInt =(int)comisionFinalUltimoRecibo.doubleValue(); 
			comisionFinalUltimoRecibo = new Double(comisionInt);
		
			Double ivaUltimoRecibo = ivaComision * (plazoTabla-SiafaConstantes.UNO_LONG);
			Double ivaFinalUltimoRecibo = ivaUltimoRecibo;
			ivaFinalUltimoRecibo = ivaComisionTotal - ivaFinalUltimoRecibo;
			ivaFinalUltimoRecibo = Math.abs(Parser.round2(ivaFinalUltimoRecibo));
			
			 ivaComisionInt =(int)ivaFinalUltimoRecibo.doubleValue(); 
			 ivaFinalUltimoRecibo = new Double(ivaComisionInt);

			if(pagos!=null){
				int i=1;
				for(PagoBean pago:pagos){
					if(i<pagos.size())
						pago.setMensual(pago.getMensual()+comisionInteres+ivaComision);
					else
						pago.setMensual(pago.getMensual()+comisionFinalUltimoRecibo+ivaFinalUltimoRecibo);
					i++;
				}
			}
			
			
			return Parser.round2(comisionInteres+ivaComision);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Parser.round2(comisionInteres+ivaComision);
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarComisionInteresReverso(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Long, java.lang.Integer)
	 */
	public void guardarComisionInteresReverso(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza
			,Date fechaPagoReverso,Double interesInicial,Long reciboComision){
		try {
			String diferenciaRecibos = "DIFERENCIA";
			if( numeroRecibo > reciboComision){
				numeroRecibo = reciboComision;
				diferenciaRecibos = "";
			}
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			
			if(fmatfTRelCarenciaTarifa!=null){
				Double comisionBase = 0.0;
				Double ivaBase = 0.0;

				Double comisionFinalUltimoRecibo = 0.0;
				Double ivaFinalUltimoRecibo =0.0;
				Long reciboFinalResiduo = 0L;

				Date fechaFinCarencia = null;	 
				Date fechaInicioCarencia = null;

				Long tamanioTablaNueva = 0L;
				Double comisionBaseNueva = 0.0;
				Double comisionIvaBaseNueva = 0.0;
				Double comision = 0.0;
				Double ivaComision = 0.0;
				Double comisionParcial = 0.0;
				Double ivaComisionParcial = 0.0;
				
				List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
				
					if(!amortizaciones.isEmpty()){
						for (Amortizaciones element : amortizaciones) {
							if(numeroRecibo < element.getNumeroRecibo()){
								if(element.getInteres() >  0.0 ){
									tamanioTablaNueva++;
								}
							}
						}
					}
		
					Double comisionPagadaAnterior =0.0;
					Double comisionIvaPagadaAnterior = 0.0;
					comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
					comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);

					//obtener comision que ya fue pagada
					List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  ",operaciones.getProspectoOperaciones().getIdProsOper());

					if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
					//DETERMINAR RANGO DE FECHAS EN LA CARENCIA
						
					fechaInicioCarencia = Parser.obtenerFechaSumandoMes(operaciones.getFechaFirma(),SiafaConstantes.CERO_LONG);
					fechaFinCarencia = Parser.obtenerFechaSumandoMes(fechaInicioCarencia,fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo()+SiafaConstantes.UNO_LONG);
					fechaFinCarencia = Parser.obtenerFechaEntrada(fechaFinCarencia);
					fechaFinCarencia = FechaUtil.sumarDias(fechaFinCarencia,-1);
			
					Date fechaPagoToday = fechaPagoReverso;
					
					String fechaPagoCadena= Parser.shDate(fechaPagoToday);
					String fechaInicioCarenciaCadena=Parser.shDate(fechaInicioCarencia);
					String fechaFinCarenciaCadena=Parser.shDate(fechaFinCarencia);
					
					fechaPagoToday = Parser.mkDate(fechaPagoCadena);
					fechaInicioCarencia = Parser.mkDate(fechaInicioCarenciaCadena);
					fechaFinCarencia = Parser.mkDate(fechaFinCarenciaCadena);
					
					//DECIDE HACER EL CALCULO EN TIEMPOS DE CARENCIA O FUERA DE LA CARENCIA
					if((fechaPagoToday.equals(fechaInicioCarencia) || fechaPagoToday.equals(fechaFinCarencia)) ||
							 (fechaPagoToday.after(fechaInicioCarencia) && fechaPagoToday.before(fechaFinCarencia))){
						
							CatParametros catParametrosCargaTres = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_TIEMPOS_CARENCIA);
							if("ACTIVO".equals(catParametrosCargaTres.getValor().trim())){
								throw new ValidationException("error.validacion", "Pago en Calculo Carencia" + " " + idOper);
							}else{
								
								//CALCULO DE PROPORCIONES
								comisionBase = cotizaciones.getComisionInteresTotal();
								ivaBase = cotizaciones.getComisionIvaTotal();
								
								comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
								comisionIvaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
								
								if(diferenciaRecibos.equals("")){
									comision = (comisionBaseNueva/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								}else{
									comision = (comisionBaseNueva/tamanioTablaNueva);
								}
								
								comision = Parser.round6(comision);
								
								
								if(diferenciaRecibos.equals("")){
									ivaComision = (comisionIvaBaseNueva/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								}else{
									ivaComision = (comisionIvaBaseNueva/tamanioTablaNueva);
								}		
								ivaComision = Parser.round6(ivaComision);
								
								int comisionInt =(int)comision.doubleValue(); 
								comision = new Double(comisionInt);
								comisionParcial = comision;
								
								int ivaInt =(int)ivaComision.doubleValue(); 
								ivaComision = new Double(ivaInt);
								ivaComisionParcial = ivaComision;

								Double comisionUltimoRecibo  = 0.0;
								if(diferenciaRecibos.equals("")){
									comisionUltimoRecibo =comision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								}else{
									comisionUltimoRecibo =comision * (tamanioTablaNueva);
								}
								
								comisionFinalUltimoRecibo =comisionBaseNueva - comisionUltimoRecibo;
								
								Double ivaUltimoRecibo = 0.0;
								if(diferenciaRecibos.equals("")){
									ivaUltimoRecibo =ivaComision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								}else{
									ivaUltimoRecibo =ivaComision * (tamanioTablaNueva);
								}
								ivaFinalUltimoRecibo =comisionIvaBaseNueva - ivaUltimoRecibo;
								
								
								Collections.reverse(amortizaciones);
								if(!amortizaciones.isEmpty()){
									reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
								}

								guardar(cotizaciones);
								
							}

							
							
						}else{
							//CALCULO DE PROPORCIONES
							comisionBase = cotizaciones.getComisionInteresTotal();
							ivaBase = cotizaciones.getComisionIvaTotal();
							
							comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
							comisionIvaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
							
							if(diferenciaRecibos.equals("")){
								comision = (comisionBaseNueva/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
							}else{
								comision = (comisionBaseNueva/tamanioTablaNueva);
							}
							
							comision = Parser.round6(comision);
							
							
							if(diferenciaRecibos.equals("")){
								ivaComision = (comisionIvaBaseNueva/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
							}else{
								ivaComision = (comisionIvaBaseNueva/tamanioTablaNueva);
							}		
							ivaComision = Parser.round6(ivaComision);
							
							int comisionInt =(int)comision.doubleValue(); 
							comision = new Double(comisionInt);
							comisionParcial = comision;
							
							int ivaInt =(int)ivaComision.doubleValue(); 
							ivaComision = new Double(ivaInt);
							ivaComisionParcial = ivaComision;

							Double comisionUltimoRecibo  = 0.0;
							if(diferenciaRecibos.equals("")){
								comisionUltimoRecibo =comision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
							}else{
								comisionUltimoRecibo =comision * (tamanioTablaNueva);
							}
							
							comisionFinalUltimoRecibo =comisionBaseNueva - comisionUltimoRecibo;
							
							Double ivaUltimoRecibo = 0.0;
							if(diferenciaRecibos.equals("")){
								ivaUltimoRecibo =ivaComision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
							}else{
								ivaUltimoRecibo =ivaComision * (tamanioTablaNueva);
							}
							ivaFinalUltimoRecibo =comisionIvaBaseNueva - ivaUltimoRecibo;
							
							
							Collections.reverse(amortizaciones);
							if(!amortizaciones.isEmpty()){
								reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
							}

							guardar(cotizaciones);
							
							
						}
					
					}else if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
							
							comisionBase = cotizaciones.getComisionInteresTotal();
							ivaBase = cotizaciones.getComisionIvaTotal();
							comisionFinalUltimoRecibo = comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
							ivaFinalUltimoRecibo = ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
		
						}
					}else if(SiafaConstantes.UNO_LONG.equals(tamanioTablaNueva)){
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
							
							comisionBase = cotizaciones.getComisionInteresTotal();
							ivaBase = cotizaciones.getComisionIvaTotal();
							comisionFinalUltimoRecibo = comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
							ivaFinalUltimoRecibo = ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
		
						}
					}
					
						Long reciboFinalCobrado = null;	
						List<FmatfTSaldoComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTSaldoComisionInteres>) 
						findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? order by recibo desc  "
								,operaciones.getIdOper());
						if(!fmatfTBitComisionInteresCovidLista.isEmpty()){
							for (FmatfTSaldoComisionInteres fmatfTSaldoComisionInteres : fmatfTBitComisionInteresCovidLista) {
								reciboFinalCobrado = fmatfTSaldoComisionInteres.getRecibo();
								if(reciboFinalCobrado!=null){
									numeroRecibo = reciboFinalCobrado +SiafaConstantes.UNO_LONG;
								}
								break;
							}
						}
					
						if(!fmatfTBitComisionInteresLista.isEmpty()){
							for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresLista) {
								if(element.getRecibo() >= numeroRecibo){
									eliminar(element);
								}
							}
						 }
						
						Collections.reverse(amortizaciones);
						
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}
						
						for (Amortizaciones element : amortizaciones) {
							if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(element.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								fmatfTBitComisionInteres.setRecibo(element.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								insertar(fmatfTBitComisionInteres);
							}
						}
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void guardarComisionInteresReestructuraReverso(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza
			,Date fechaPagoReverso,Double interesInicial,Long reciboComision){
		try {
			String diferenciaRecibos = "DIFERENCIA";
			if( numeroRecibo > reciboComision){
				numeroRecibo = reciboComision;
				diferenciaRecibos = "";
			}
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizacionesRe= 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(fmatFtRelReestructurados!=null){
				if(cotizacionesRe.getComisionInteresTotal()!=null){
				Double comisionBase = 0.0;
				Double ivaBase = 0.0;

				Double comisionFinalUltimoRecibo = 0.0;
				Double ivaFinalUltimoRecibo =0.0;
				Long reciboFinalResiduo = 0L;

				Long tamanioTablaNueva = 0L;
				Double comisionBaseNueva = 0.0;
				Double comisionIvaBaseNueva = 0.0;
				Double comision = 0.0;
				Double ivaComision = 0.0;
				Double comisionParcial = 0.0;
				Double ivaComisionParcial = 0.0;
				
				List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
				
					if(!amortizaciones.isEmpty()){
						for (Amortizaciones element : amortizaciones) {
							if(numeroRecibo < element.getNumeroRecibo()){
								if(element.getInteres() >  0.0 ){
									tamanioTablaNueva++;
								}
							}
						}
					}
		
					Double comisionPagadaAnterior =0.0;
					Double comisionIvaPagadaAnterior = 0.0;
					comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
					comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);

					//obtener comision que ya fue pagada
					List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  ",operaciones.getProspectoOperaciones().getIdProsOper());

					if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
					//DETERMINAR RANGO DE FECHAS EN LA CARENCIA
						
							//CALCULO DE PROPORCIONES
							comisionBase = cotizacionesRe.getComisionInteresTotal();
							ivaBase = cotizacionesRe.getComisionIvaTotal();
							
							comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
							comisionIvaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
							
							if(diferenciaRecibos.equals("")){
								comision = (comisionBaseNueva/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
							}else{
								comision = (comisionBaseNueva/tamanioTablaNueva);
							}
							
							comision = Parser.round6(comision);
							
							
							if(diferenciaRecibos.equals("")){
								ivaComision = (comisionIvaBaseNueva/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
							}else{
								ivaComision = (comisionIvaBaseNueva/tamanioTablaNueva);
							}		
							ivaComision = Parser.round6(ivaComision);
							
							int comisionInt =(int)comision.doubleValue(); 
							comision = new Double(comisionInt);
							comisionParcial = comision;
							
							int ivaInt =(int)ivaComision.doubleValue(); 
							ivaComision = new Double(ivaInt);
							ivaComisionParcial = ivaComision;

							Double comisionUltimoRecibo  = 0.0;
							if(diferenciaRecibos.equals("")){
								comisionUltimoRecibo =comision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
							}else{
								comisionUltimoRecibo =comision * (tamanioTablaNueva);
							}
							
							comisionFinalUltimoRecibo =comisionBaseNueva - comisionUltimoRecibo;
							
							Double ivaUltimoRecibo = 0.0;
							if(diferenciaRecibos.equals("")){
								ivaUltimoRecibo =ivaComision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
							}else{
								ivaUltimoRecibo =ivaComision * (tamanioTablaNueva);
							}
							ivaFinalUltimoRecibo =comisionIvaBaseNueva - ivaUltimoRecibo;
							
							
							Collections.reverse(amortizaciones);
							if(!amortizaciones.isEmpty()){
								reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
							}

							guardar(cotizacionesRe);
							
							
					
					}else if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
							
							comisionBase = cotizacionesRe.getComisionInteresTotal();
							ivaBase = cotizacionesRe.getComisionIvaTotal();
							comisionFinalUltimoRecibo = comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
							ivaFinalUltimoRecibo = ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
		
						}
					}else if(SiafaConstantes.UNO_LONG.equals(tamanioTablaNueva)){
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
							
							comisionBase = cotizacionesRe.getComisionInteresTotal();
							ivaBase = cotizacionesRe.getComisionIvaTotal();
							comisionFinalUltimoRecibo = comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
							ivaFinalUltimoRecibo = ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
		
						}
					}
					
						Long reciboFinalCobrado = null;	
						List<FmatfTSaldoComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTSaldoComisionInteres>) 
						findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? order by recibo desc  "
								,operaciones.getIdOper());
						if(!fmatfTBitComisionInteresCovidLista.isEmpty()){
							for (FmatfTSaldoComisionInteres fmatfTSaldoComisionInteres : fmatfTBitComisionInteresCovidLista) {
								reciboFinalCobrado = fmatfTSaldoComisionInteres.getRecibo();
								if(reciboFinalCobrado!=null){
									numeroRecibo = reciboFinalCobrado +SiafaConstantes.UNO_LONG;
								}
								break;
							}
						}
					
						if(!fmatfTBitComisionInteresLista.isEmpty()){
							for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresLista) {
								if(element.getRecibo() >= numeroRecibo){
									eliminar(element);
								}
							}
						 }
						
						Collections.reverse(amortizaciones);
						
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}
						
						for (Amortizaciones element : amortizaciones) {
							if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(element.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								fmatfTBitComisionInteres.setRecibo(element.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								insertar(fmatfTBitComisionInteres);
							}
						}
			}
		}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarComisionInteresReCalculo(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Long, java.lang.Integer)
	 */
	public void guardarComisionInteresReCalculo(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza, Date fechaPago,Double interesInicial, Long primerReciboApagar){
		try {
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizacionesRe= 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizacionesRe.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			
			if(fmatfTRelCarenciaTarifa!=null){
				
			Double comisionBase = 0.0;
			Double ivaBase = 0.0;

			Double comisionFinalUltimoRecibo = 0.0;
			Double ivaFinalUltimoRecibo =0.0;
			Long reciboFinalResiduo = 0L;

			Date fechaFinCarencia = null;	 
			Date fechaInicioCarencia = null;
			
			Double comisionBaseNuevaCalculo = 0.0;
			Double comisionIvaBaseNuevaCalculo = 0.0;
			Long tamanioTablaNueva = 0L;
			
			Double comisionParcial = 0.0;
			Double ivaComisionParcial = 0.0;
			
			Date fechaInicioRebo = null;
			List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
			
			if(!amortizaciones.isEmpty()){
				for (Amortizaciones element : amortizaciones) {
					if(numeroRecibo < element.getNumeroRecibo()){
						if(element.getInteres() >  0.0 ){
							tamanioTablaNueva++;
						}
					}
				}
			}
			
			Double comisionPagadaAnterior = 0.0;
			Double comisionIvaPagadaAnterior = 0.0;
			
			List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTBitComisionInteres>) 
			findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  "
					,operaciones.getProspectoOperaciones().getIdProsOper());
			
			comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
			comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);
			
			if(!amortizaciones.isEmpty()){
				for (Amortizaciones element : amortizaciones) {
					if(numeroRecibo.equals(element.getNumeroRecibo())){
						fechaInicioRebo = element.getFechaInicio();
						break;
					}
				}
			}
			if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
				
			if(fechaInicioRebo.after(operaciones.getFechaFirma()) || 
					fechaInicioRebo.equals(operaciones.getFechaFirma())){

				//DETERMINAR RANGO DE FECHAS EN LA CARENCIA

				fechaInicioCarencia = Parser.obtenerFechaSumandoMes(operaciones.getFechaFirma(),SiafaConstantes.CERO_LONG);
				fechaFinCarencia = Parser.obtenerFechaSumandoMes(fechaInicioCarencia,fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo()+SiafaConstantes.UNO_LONG);
				fechaFinCarencia = Parser.obtenerFechaEntrada(fechaFinCarencia);
				fechaFinCarencia = FechaUtil.sumarDias(fechaFinCarencia,-1);

				Date fechaPagoToday = fechaPago;
				
				String fechaPagoCadena= Parser.shDate(fechaPagoToday);
				String fechaInicioCarenciaCadena=Parser.shDate(fechaInicioCarencia);
				String fechaFinCarenciaCadena=Parser.shDate(fechaFinCarencia);
				
				fechaPagoToday = Parser.mkDate(fechaPagoCadena);
				fechaInicioCarencia = Parser.mkDate(fechaInicioCarenciaCadena);
				fechaFinCarencia = Parser.mkDate(fechaFinCarenciaCadena);
				
				//DECIDE HACER EL CALCULO EN TIEMPOS DE CARENCIA O FUERA DE LA CARENCIA
				if((fechaPagoToday.equals(fechaInicioCarencia) || fechaPagoToday.equals(fechaFinCarencia)) ||
						 (fechaPagoToday.after(fechaInicioCarencia) && fechaPagoToday.before(fechaFinCarencia))){
					
					CatParametros catParametrosCargaTres = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_TIEMPOS_CARENCIA);
					if("ACTIVO".equals(catParametrosCargaTres.getValor().trim())){
						throw new ValidationException("error.validacion", "Pago en Calculo Carencia" + " " + idOper);
					}else{
						
						comisionBase = cotizacionesRe.getComisionInteresTotal();
						ivaBase = cotizacionesRe.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
						comisionIvaBaseNuevaCalculo = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
						
						comisionParcial = (comisionBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =(comisionBaseNuevaCalculo) - comisionUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo =(comisionIvaBaseNuevaCalculo) - ivaUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
						}
						
					}

					
					}else{
						
						comisionBase = cotizacionesRe.getComisionInteresTotal();
						ivaBase = cotizacionesRe.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
						comisionIvaBaseNuevaCalculo = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =(comisionBaseNuevaCalculo) - comisionUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo =(comisionIvaBaseNuevaCalculo) - ivaUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
						}

					}
				
			}
		}else if(SiafaConstantes.UNO_LONG.equals(tamanioTablaNueva)){
			Collections.reverse(amortizaciones);
			if(!amortizaciones.isEmpty()){
				reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
				
				comisionBase = cotizacionesRe.getComisionInteresTotal();
				ivaBase = cotizacionesRe.getComisionIvaTotal();
				comisionFinalUltimoRecibo = Parser.round6(comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior));
				ivaFinalUltimoRecibo = Parser.round6(ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior));

			}			
		}else if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
			Collections.reverse(amortizaciones);
			if(!amortizaciones.isEmpty()){
				reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
				
				comisionBase = cotizacionesRe.getComisionInteresTotal();
				ivaBase = cotizacionesRe.getComisionIvaTotal();
				comisionFinalUltimoRecibo = Parser.round6(comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior));
				ivaFinalUltimoRecibo = Parser.round6(ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior));

			}
		}
				
				if(!fmatfTBitComisionInteresCovidLista.isEmpty()){
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidLista) {
						if(element.getRecibo() >= numeroRecibo){
							eliminar(element);
						}
					}
				 }

				Collections.reverse(amortizaciones);
				
				
				if(new Double(0.0).equals(ivaBase)){
					ivaComisionParcial = 0.0;
					ivaFinalUltimoRecibo = 0.0;
				}
				
				
				for (Amortizaciones element : amortizaciones) {
					if(element.getNumeroRecibo() >=  numeroRecibo){
						FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
						if(element.getInteres() <= 0.0){
							if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
								if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
									fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
									fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
								}else{
									fmatfTBitComisionInteres.setComision(comisionParcial);
									fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);
								}
								fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
							}else{
								if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
									fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
									fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
								}else{
									fmatfTBitComisionInteres.setComision(0.0);
									fmatfTBitComisionInteres.setIva_comision(0.0);
								}
								fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
							}
							
						}else{
							if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
								fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
								fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
								fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
							}else{
								fmatfTBitComisionInteres.setComision(comisionParcial);
								fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);
							}					
						}
						fmatfTBitComisionInteres.setFechaAuditoria(new Date());
						fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
						fmatfTBitComisionInteres.setRecibo(element.getNumeroRecibo());
						fmatfTBitComisionInteres.setFmatfTBitAmortizaModifica(new FmatfTBitAmortizaModifica(idBitacoraAmortiza));
						fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
						fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
						insertar(fmatfTBitComisionInteres);
					}
				}
				
		}
			
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarReestructuraCalculo(java.lang.Long, java.lang.Long, java.lang.Integer, java.util.Date, java.lang.Double, java.lang.Long)
	 */
	public void guardarReestructuraCalculo(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza, Date fechaPago,Double interesInicial, Long primerReciboApagar){
		try {
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizacionesRe= 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(fmatFtRelReestructurados!=null){
				if(cotizacionesRe.getComisionInteresTotal()!=null){
			Double comisionBase = 0.0;
			Double ivaBase = 0.0;

			Double comisionFinalUltimoRecibo = 0.0;
			Double ivaFinalUltimoRecibo =0.0;
			Long reciboFinalResiduo = 0L;

			Double comisionBaseNuevaCalculo = 0.0;
			Double comisionIvaBaseNuevaCalculo = 0.0;
			Long tamanioTablaNueva = 0L;
			
			Double comisionParcial = 0.0;
			Double ivaComisionParcial = 0.0;
			
			Date fechaInicioRebo = null;
			List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
			
			if(!amortizaciones.isEmpty()){
				for (Amortizaciones element : amortizaciones) {
					if(numeroRecibo < element.getNumeroRecibo()){
						if(element.getInteres() >  0.0 ){
							tamanioTablaNueva++;
						}
					}
				}
			}
			
			Double comisionPagadaAnterior = 0.0;
			Double comisionIvaPagadaAnterior = 0.0;
			
			List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTBitComisionInteres>) 
			findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  "
					,operaciones.getProspectoOperaciones().getIdProsOper());
			
			comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
			comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);
			
			if(!amortizaciones.isEmpty()){
				for (Amortizaciones element : amortizaciones) {
					if(numeroRecibo.equals(element.getNumeroRecibo())){
						fechaInicioRebo = element.getFechaInicio();
						break;
					}
				}
			}
			if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
				
					if(fechaInicioRebo.after(operaciones.getFechaFirma()) ||  fechaInicioRebo.equals(operaciones.getFechaFirma())){
						comisionBase = cotizacionesRe.getComisionInteresTotal();
						ivaBase = cotizacionesRe.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
						comisionIvaBaseNuevaCalculo = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =(comisionBaseNuevaCalculo) - comisionUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo =(comisionIvaBaseNuevaCalculo) - ivaUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
						}
					}
			}else if(SiafaConstantes.UNO_LONG.equals(tamanioTablaNueva)){
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
							
							comisionBase = cotizacionesRe.getComisionInteresTotal();
							ivaBase = cotizacionesRe.getComisionIvaTotal();
							comisionFinalUltimoRecibo = Parser.round6(comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior));
							ivaFinalUltimoRecibo = Parser.round6(ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior));
			
						}			
			}else if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
						Collections.reverse(amortizaciones);
						if(!amortizaciones.isEmpty()){
							reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
							
							comisionBase = cotizacionesRe.getComisionInteresTotal();
							ivaBase = cotizacionesRe.getComisionIvaTotal();
							comisionFinalUltimoRecibo = Parser.round6(comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior));
							ivaFinalUltimoRecibo = Parser.round6(ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior));
			
						}
			}
				
			
			if(!fmatfTBitComisionInteresCovidLista.isEmpty()){
				for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidLista) {
					if(element.getRecibo() >= numeroRecibo){
						eliminar(element);
					}
				}
			 }

			Collections.reverse(amortizaciones);
				
				
			if(new Double(0.0).equals(ivaBase)){
				ivaComisionParcial = 0.0;
				ivaFinalUltimoRecibo = 0.0;
			}
				
				
			for (Amortizaciones element : amortizaciones) {
				if(element.getNumeroRecibo() >=  numeroRecibo){
					FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
					if(element.getInteres() <= 0.0){
						if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
							if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
								fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
								fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
							}else{
								fmatfTBitComisionInteres.setComision(comisionParcial);
								fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);
							}
							fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
						}else{
							if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
								fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
								fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
							}else{
								fmatfTBitComisionInteres.setComision(0.0);
								fmatfTBitComisionInteres.setIva_comision(0.0);
							}
							fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
						}
						
					}else{
						if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
							fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
							fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
							fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
						}else{
							fmatfTBitComisionInteres.setComision(comisionParcial);
							fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);
						}					
					}
					fmatfTBitComisionInteres.setFechaAuditoria(new Date());
					fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
					fmatfTBitComisionInteres.setRecibo(element.getNumeroRecibo());
					fmatfTBitComisionInteres.setFmatfTBitAmortizaModifica(new FmatfTBitAmortizaModifica(idBitacoraAmortiza));
					fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
					fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
					insertar(fmatfTBitComisionInteres);
				}
			}
				
			
			
		}
		}
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarComisionInteresReCalculoPrevia(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double)
	 */
	public Double guardarComisionInteresReCalculoPrevia(Long idOper, Long numeroRecibo, Date fechaPago,Double interesInicial, Long primerReciboApagar){

		Double comision = 0.0;
		Double ivaComision = 0.0;

		try {
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			
			
			if(fmatfTRelCarenciaTarifa!=null){
				
				Date fechaFinCarencia = null;	 
				Date fechaInicioCarencia = null;
				
				Double comisionBaseNueva = 0.0;
				Double ivaBaseNueva = 0.0;
				
				Long tamanioTablaNueva = 0L;
				Date fechaInicioRebo = null;
				
				List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
				
				
				if(!amortizaciones.isEmpty()){
					for (Amortizaciones element : amortizaciones) {
						if(numeroRecibo < element.getNumeroRecibo()){
							if(element.getInteres() >  0.0){
								tamanioTablaNueva++;
							}
						}
					}
				}
				Double comisionPagadaAnterior = 0.0;
				Double comisionIvaPagadaAnterior = 0.0;
				comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
				comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);
				
				//FECHA DE ENTRADA CON RESPECTO A NUMERO DE RECIBO
				if(!amortizaciones.isEmpty()){
					for (Amortizaciones element : amortizaciones) {
						if(numeroRecibo.equals(element.getNumeroRecibo())){
							fechaInicioRebo = element.getFechaInicio();
							break;
						}
					}
				}
				
				if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
					if(fechaInicioRebo.after(operaciones.getFechaFirma()) || 
							fechaInicioRebo.equals(operaciones.getFechaFirma())){

						
						//DETERMINAR RANGO DE FECHAS EN LA CARENCIA
						fechaInicioCarencia = Parser.obtenerFechaSumandoMes(operaciones.getFechaFirma(),SiafaConstantes.CERO_LONG);
						fechaFinCarencia = Parser.obtenerFechaSumandoMes(fechaInicioCarencia,fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo()+SiafaConstantes.UNO_LONG);
						fechaFinCarencia = Parser.obtenerFechaEntrada(fechaFinCarencia);
						fechaFinCarencia = FechaUtil.sumarDias(fechaFinCarencia,-1);

						Date fechaPagoToday = fechaPago;
						
						String fechaPagoCadena= Parser.shDate(fechaPagoToday);
						String fechaInicioCarenciaCadena=Parser.shDate(fechaInicioCarencia);
						String fechaFinCarenciaCadena=Parser.shDate(fechaFinCarencia);
						
						fechaPagoToday = Parser.mkDate(fechaPagoCadena);
						fechaInicioCarencia = Parser.mkDate(fechaInicioCarenciaCadena);
						fechaFinCarencia = Parser.mkDate(fechaFinCarenciaCadena);
						
						//DECIDE HACER EL CALCULO EN TIEMPOS DE CARENCIA O FUERA DE LA CARENCIA
						if((fechaPagoToday.equals(fechaInicioCarencia) || fechaPagoToday.equals(fechaFinCarencia)) ||
								 (fechaPagoToday.after(fechaInicioCarencia) && fechaPagoToday.before(fechaFinCarencia))){
							   
							CatParametros catParametrosCargaTres = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_TIEMPOS_CARENCIA);
							if("ACTIVO".equals(catParametrosCargaTres.getValor().trim())){
								throw new ValidationException("error.validacion", "Pago en Calculo Carencia" + " " + idOper);
							}else{
								Double comisionBase = cotizaciones.getComisionInteresTotal();
								comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
								comision = (comisionBaseNueva/tamanioTablaNueva);
								comision = Parser.round6(comision);
								
								Double ivaBase = cotizaciones.getComisionIvaTotal();
								ivaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
								ivaComision = (ivaBaseNueva/tamanioTablaNueva);
								ivaComision = Parser.round6(ivaComision);
								
								int comisionInt =(int)comision.doubleValue(); 
								comision = new Double(comisionInt);
								
								int ivaInt =(int)ivaComision.doubleValue(); 
								ivaComision = new Double(ivaInt);
							
								
								if(new Double(0.0).equals(ivaBase)){
									ivaComision = 0.0;
								}
							}
							
							}else{
								Double comisionBase = cotizaciones.getComisionInteresTotal();
								comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
								comision = (comisionBaseNueva/tamanioTablaNueva);
								comision = Parser.round6(comision);
								
								Double ivaBase = cotizaciones.getComisionIvaTotal();
								ivaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
								ivaComision = (ivaBaseNueva/tamanioTablaNueva);
								ivaComision = Parser.round6(ivaComision);
								
								int comisionInt =(int)comision.doubleValue(); 
								comision = new Double(comisionInt);
								
								int ivaInt =(int)ivaComision.doubleValue(); 
								ivaComision = new Double(ivaInt);
							
								
								if(new Double(0.0).equals(ivaBase)){
									ivaComision = 0.0;
								}
							}
					}						
				}
				return Parser.round2(comision+ivaComision);
	
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Parser.round2(comision+ivaComision);
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarReestructuraPrevia(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Long)
	 */
	public Double guardarReestructuraPrevia(Long idOper, Long numeroRecibo, Date fechaPago,Double interesInicial, Long primerReciboApagar){

		Double comision = 0.0;
		Double ivaComision = 0.0;

		try {
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizacionesRe= 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(fmatFtRelReestructurados!=null){
				if(cotizacionesRe.getComisionInteresTotal()!=null){
				
			
				Double comisionBaseNueva = 0.0;
				Double ivaBaseNueva = 0.0;
				
				Long tamanioTablaNueva = 0L;
				Date fechaInicioRebo = null;
				
				List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
				
				if(!amortizaciones.isEmpty()){
					for (Amortizaciones element : amortizaciones) {
						if(numeroRecibo < element.getNumeroRecibo()){
							if(element.getInteres() >  0.0){
								tamanioTablaNueva++;
							}
						}
					}
				}
				Double comisionPagadaAnterior = 0.0;
				Double comisionIvaPagadaAnterior = 0.0;
				comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
				comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);
				
				//FECHA DE ENTRADA CON RESPECTO A NUMERO DE RECIBO
				if(!amortizaciones.isEmpty()){
					for (Amortizaciones element : amortizaciones) {
						if(numeroRecibo.equals(element.getNumeroRecibo())){
							fechaInicioRebo = element.getFechaInicio();
							break;
						}
					}
				}
				
				if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
					if(fechaInicioRebo.after(operaciones.getFechaFirma()) ||  fechaInicioRebo.equals(operaciones.getFechaFirma())){

						Double comisionBase = cotizacionesRe.getComisionInteresTotal();
						comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
						comision = (comisionBaseNueva/tamanioTablaNueva);
						comision = Parser.round6(comision);
						
						Double ivaBase = cotizacionesRe.getComisionIvaTotal();
						ivaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
						ivaComision = (ivaBaseNueva/tamanioTablaNueva);
						ivaComision = Parser.round6(ivaComision);
						
						int comisionInt =(int)comision.doubleValue(); 
						comision = new Double(comisionInt);
						
						int ivaInt =(int)ivaComision.doubleValue(); 
						ivaComision = new Double(ivaInt);
					
						
						if(new Double(0.0).equals(ivaBase)){
							ivaComision = 0.0;
						}
						
						
					}						
				}
				return Parser.round2(comision+ivaComision);
	
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Parser.round2(comision+ivaComision);
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#consultaTablaAmortizacion(java.lang.Long)
	 */
	public List<Amortizaciones> consultaTablaAmortizacion(Long idOper){
		try {
			 List<Amortizaciones> consultalist = (List<Amortizaciones>) findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? order by id.numeroRecibo asc ",idOper);
			 return consultalist;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#consultaBitacoraAmortiza(java.lang.Long, java.lang.Long)
	 */
	public FmatfTBitAmortizaModifica consultaBitacoraAmortiza(Long idOper, Long numeroRecibo){
		FmatfTBitAmortizaModifica bitacora = null;
		try {
			if(numeroRecibo!= null){
				//bitacora = (FmatfTBitAmortizaModifica) findUniqueByProperties
				//(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ?", idOper,numeroRecibo );
				List<FmatfTBitAmortizaModifica> lstBitacora = (List<FmatfTBitAmortizaModifica>) findByWhere("amortizaciones.id.operaciones.idOper = " +idOper+" and amortizaciones.id.numeroRecibo = " +numeroRecibo+" order by idBitacora desc", FmatfTBitAmortizaModifica.class);
				bitacora = lstBitacora.get(0);
			}
		return bitacora;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#consultaCovidOcarencia(java.lang.Long)
	 */
	public boolean consultaCovidOcarencia(Long idOper){
		boolean covidCrencia = false;
		try {
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ", idOper, idContingencia.shortValue());
			
			if(fmatfTContingenciaDetalle!=null){
				covidCrencia = true;
			}else{
				covidCrencia = false;
			}

		return covidCrencia;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return covidCrencia;
	}
	
	public boolean consultaReestrucuras(Long idOper){
		boolean reestructura = false;
		try {
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			if(fmatFtRelReestructurados!=null){
				reestructura = true;
			}
		return reestructura;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reestructura;
	}
	
	 public Double consultarComisionXRecibo(Long idOper,Long numeroRecibo){
		Double comision  = 0.0;
		try {
			Operaciones operaciones = 
					(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			List<FmatfTBitComisionInteres> listaComision = (List<FmatfTBitComisionInteres>) 
					findByProperties(FmatfTBitComisionInteres.class,
							"prospectoOperaciones.idProsOper = ? and recibo=?",operaciones.getProspectoOperaciones().getIdProsOper(),numeroRecibo);
			if(!listaComision.isEmpty())
				for (FmatfTBitComisionInteres element : listaComision) {
					comision  =(element.getComision()+element.getIva_comision());
					break;
				}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return comision;	
	}
	
	 
	 
	 
	 public void guardarCovidReverso(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza
				,Date fechaPagoReverso,Double interesInicial,Long reciboComision) throws ValidationException{
			try {
				
				String diferenciaRecibos = "DIFERENCIA";
				if( numeroRecibo > reciboComision){
					numeroRecibo = reciboComision;
					diferenciaRecibos = "";
				}

				Operaciones operaciones = 
					(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				
				Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

				
				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
					(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ? ", idOper, idContingencia.shortValue());
				
				if(fmatfTContingenciaDetalle!=null){
					Double comisionBase = 0.0;
					Double ivaBase = 0.0;

					Double comisionFinalUltimoRecibo = 0.0;
					Double ivaFinalUltimoRecibo =0.0;
					Long reciboFinalResiduo = 0L;

					Date fechaFinCarencia = null;	 
					Date fechaInicioCarencia = null;

					Long tamanioTablaNueva = 0L;
					Double comisionBaseNueva = 0.0;
					Double comisionIvaBaseNueva = 0.0;
					Double comision = 0.0;
					Double ivaComision = 0.0;
					Double comisionParcial = 0.0;
					Double ivaComisionParcial = 0.0;
					
					List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
					
						if(!amortizaciones.isEmpty()){
							for (Amortizaciones element : amortizaciones) {
								if(numeroRecibo < element.getNumeroRecibo()){
									if(element.getInteres() >  0.0 ){
										tamanioTablaNueva++;
									}
								}
							}
						}
						Double comisionPagadaAnterior =0.0;
						Double comisionIvaPagadaAnterior = 0.0;
						comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
						comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);

						//obtener comision que ya fue pagada
						List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  ",operaciones.getProspectoOperaciones().getIdProsOper());

						if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
							
						//DETERMINAR RANGO DE FECHAS EN LA CARENCIA
						
						fechaInicioCarencia = fmatfTContingenciaDetalle.getFechaInicio();
						fechaFinCarencia = fmatfTContingenciaDetalle.getFechaFin();
						Date fechaPagoToday = fechaPagoReverso;
						
						String fechaPagoCadena= Parser.shDate(fechaPagoToday);
						String fechaInicioCarenciaCadena=Parser.shDate(fechaInicioCarencia);
						String fechaFinCarenciaCadena=Parser.shDate(fechaFinCarencia);
						
						fechaPagoToday = Parser.mkDate(fechaPagoCadena);
						fechaInicioCarencia = Parser.mkDate(fechaInicioCarenciaCadena);
						fechaFinCarencia = Parser.mkDate(fechaFinCarenciaCadena);
						
						//DECIDE HACER EL CALCULO EN TIEMPOS DE CARENCIA O FUERA DE LA CARENCIA
						if((fechaPagoToday.equals(fechaInicioCarencia) || fechaPagoToday.equals(fechaFinCarencia)) ||
								 (fechaPagoToday.after(fechaInicioCarencia) && fechaPagoToday.before(fechaFinCarencia))){
							
								CatParametros catParametrosCargaTres = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_TIEMPOS_CARENCIA);
								if("ACTIVO".equals(catParametrosCargaTres.getValor().trim())){
									throw new ValidationException("error.validacion", "Pago en Calculo Carencia" + " " + idOper);
								}else{
									
									//CALCULO DE PROPORCIONES
									comisionBase = cotizaciones.getComisionInteresTotal();
									ivaBase = cotizaciones.getComisionIvaTotal();
									
									comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
									comisionIvaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
									
									if(diferenciaRecibos.equals("")){
										comision = (comisionBaseNueva/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
									}else{
										comision = (comisionBaseNueva/tamanioTablaNueva);
									}
									
									comision = Parser.round6(comision);
									
									
									if(diferenciaRecibos.equals("")){
										ivaComision = (comisionIvaBaseNueva/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
									}else{
										ivaComision = (comisionIvaBaseNueva/tamanioTablaNueva);
									}		
									ivaComision = Parser.round6(ivaComision);
									
									int comisionInt =(int)comision.doubleValue(); 
									comision = new Double(comisionInt);
									comisionParcial = comision;
									
									int ivaInt =(int)ivaComision.doubleValue(); 
									ivaComision = new Double(ivaInt);
									ivaComisionParcial = ivaComision;

									Double comisionUltimoRecibo  = 0.0;
									if(diferenciaRecibos.equals("")){
										comisionUltimoRecibo =comision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
									}else{
										comisionUltimoRecibo =comision * (tamanioTablaNueva);
									}
									
									comisionFinalUltimoRecibo =comisionBaseNueva - comisionUltimoRecibo;
									
									Double ivaUltimoRecibo = 0.0;
									if(diferenciaRecibos.equals("")){
										ivaUltimoRecibo =ivaComision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
									}else{
										ivaUltimoRecibo =ivaComision * (tamanioTablaNueva);
									}
									ivaFinalUltimoRecibo =comisionIvaBaseNueva - ivaUltimoRecibo;
									
									
									Collections.reverse(amortizaciones);
									if(!amortizaciones.isEmpty()){
										reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
									}

									guardar(cotizaciones);
									
								}

								
								
							}else{
								//CALCULO DE PROPORCIONES
								comisionBase = cotizaciones.getComisionInteresTotal();
								ivaBase = cotizaciones.getComisionIvaTotal();
								
								comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
								comisionIvaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
								
								if(diferenciaRecibos.equals("")){
									comision = (comisionBaseNueva/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								}else{
									comision = (comisionBaseNueva/tamanioTablaNueva);
								}
								
								comision = Parser.round6(comision);
								
								
								if(diferenciaRecibos.equals("")){
									ivaComision = (comisionIvaBaseNueva/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								}else{
									ivaComision = (comisionIvaBaseNueva/tamanioTablaNueva);
								}		
								ivaComision = Parser.round6(ivaComision);
								
								int comisionInt =(int)comision.doubleValue(); 
								comision = new Double(comisionInt);
								comisionParcial = comision;
								
								int ivaInt =(int)ivaComision.doubleValue(); 
								ivaComision = new Double(ivaInt);
								ivaComisionParcial = ivaComision;

								Double comisionUltimoRecibo  = 0.0;
								if(diferenciaRecibos.equals("")){
									comisionUltimoRecibo =comision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								}else{
									comisionUltimoRecibo =comision * (tamanioTablaNueva);
								}
								
								comisionFinalUltimoRecibo =comisionBaseNueva - comisionUltimoRecibo;
								
								Double ivaUltimoRecibo = 0.0;
								if(diferenciaRecibos.equals("")){
									ivaUltimoRecibo =ivaComision * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								}else{
									ivaUltimoRecibo =ivaComision * (tamanioTablaNueva);
								}
								ivaFinalUltimoRecibo =comisionIvaBaseNueva - ivaUltimoRecibo;
								
								
								Collections.reverse(amortizaciones);
								if(!amortizaciones.isEmpty()){
									reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
								}

								guardar(cotizaciones);
								
								
							}
						
						}else if(SiafaConstantes.UNO_LONG.equals(tamanioTablaNueva)){
							Collections.reverse(amortizaciones);
							if(!amortizaciones.isEmpty()){
								reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
								
								comisionBase = cotizaciones.getComisionInteresTotal();
								ivaBase = cotizaciones.getComisionIvaTotal();
								comisionFinalUltimoRecibo = comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
								ivaFinalUltimoRecibo = ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
			
							}
						}else if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
							Collections.reverse(amortizaciones);
							if(!amortizaciones.isEmpty()){
								reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
								
								comisionBase = cotizaciones.getComisionInteresTotal();
								ivaBase = cotizaciones.getComisionIvaTotal();
								comisionFinalUltimoRecibo = comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
								ivaFinalUltimoRecibo = ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
			
							}
						}
						
							Long reciboFinalCobrado = null;	
							
							List<FmatfTSaldoComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTSaldoComisionInteres>) 
							findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? order by recibo desc  "
									,operaciones.getIdOper());
							if(!fmatfTBitComisionInteresCovidLista.isEmpty()){
								for (FmatfTSaldoComisionInteres fmatfTSaldoComisionInteres : fmatfTBitComisionInteresCovidLista) {
									reciboFinalCobrado = fmatfTSaldoComisionInteres.getRecibo();
									if(reciboFinalCobrado!=null){
										numeroRecibo = reciboFinalCobrado +SiafaConstantes.UNO_LONG;
									}
									break;
								}
							}

						
							if(!fmatfTBitComisionInteresLista.isEmpty()){
								for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresLista) {
									if(element.getRecibo() >= numeroRecibo){
										eliminar(element);
									}
								}
							 }
							
							Collections.reverse(amortizaciones);
							
							if(new Double(0.0).equals(ivaBase)){
								ivaComisionParcial = 0.0;
								ivaFinalUltimoRecibo = 0.0;
							}
							
							for (Amortizaciones element : amortizaciones) {
								if(element.getNumeroRecibo() >=  numeroRecibo){
									FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
									if(element.getInteres() <= 0.0 ){
										if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
											if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
												fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
												fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
											}else{
												fmatfTBitComisionInteres.setComision(comisionParcial);
												fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);
	
											}
											fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
										}else{
											if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
												fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
												fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
											}else{
												fmatfTBitComisionInteres.setComision(0.0);
												fmatfTBitComisionInteres.setIva_comision(0.0);
											}
											fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
										}
										
									}else{
										if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
											fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);
	
										}					
									}
									fmatfTBitComisionInteres.setFechaAuditoria(new Date());
									fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
									fmatfTBitComisionInteres.setRecibo(element.getNumeroRecibo());
									fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
									fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
									insertar(fmatfTBitComisionInteres);
								}
							}
						
				}
			} catch (ValidationException e) {
				throw e;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarComisionInteresReCalculo(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Long, java.lang.Integer)
		 */
		public void guardarCovidReCalculo(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza, Date fechaPago,Double interesInicial, Long primerReciboApagar) throws ValidationException{
			try {
				Operaciones operaciones = 
					(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizacionesRe = 
					(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				
				Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
				
				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
					(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ?  ", idOper, idContingencia.shortValue());
				
				if(fmatfTContingenciaDetalle!=null){
					Double comisionBase = 0.0;
					Double ivaBase = 0.0;

					Double comisionFinalUltimoRecibo = 0.0;
					Double ivaFinalUltimoRecibo =0.0;
					Long reciboFinalResiduo = 0L;

					Date fechaFinCarencia = null;	 
					Date fechaInicioCarencia = null;
					
					Double comisionBaseNuevaCalculo = 0.0;
					Double comisionIvaBaseNuevaCalculo = 0.0;
					Long tamanioTablaNueva = 0L;
					
					Double comisionParcial = 0.0;
					Double ivaComisionParcial = 0.0;
					
					Date fechaInicioRebo = null;
					List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
					
					
					if(!amortizaciones.isEmpty()){
						for (Amortizaciones element : amortizaciones) {
							if(numeroRecibo < element.getNumeroRecibo()){
								if(element.getInteres() >  0.0 ){
									tamanioTablaNueva++;
								}
							}
						}
					}
					
					Double comisionPagadaAnterior = 0.0;
					Double comisionIvaPagadaAnterior = 0.0;
					
					List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTBitComisionInteres>) 
					findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  "
							,operaciones.getProspectoOperaciones().getIdProsOper());
					
					comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
					comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);
					
					if(!amortizaciones.isEmpty()){
						for (Amortizaciones element : amortizaciones) {
							if(numeroRecibo.equals(element.getNumeroRecibo())){
								fechaInicioRebo = element.getFechaInicio();
								break;
							}
						}
					}
					if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
					if(fechaInicioRebo.after(fmatfTContingenciaDetalle.getFechaInicio()) || 
							fechaInicioRebo.equals(fmatfTContingenciaDetalle.getFechaInicio())){

						
						//DETERMINAR RANGO DE FECHAS EN LA CARENCIA
						fechaInicioCarencia = fmatfTContingenciaDetalle.getFechaInicio();
						fechaFinCarencia = fmatfTContingenciaDetalle.getFechaFin();
						Date fechaPagoToday = fechaPago;
						
						String fechaPagoCadena= Parser.shDate(fechaPagoToday);
						String fechaInicioCarenciaCadena=Parser.shDate(fechaInicioCarencia);
						String fechaFinCarenciaCadena=Parser.shDate(fechaFinCarencia);
						
						fechaPagoToday = Parser.mkDate(fechaPagoCadena);
						fechaInicioCarencia = Parser.mkDate(fechaInicioCarenciaCadena);
						fechaFinCarencia = Parser.mkDate(fechaFinCarenciaCadena);
						
						//DECIDE HACER EL CALCULO EN TIEMPOS DE CARENCIA O FUERA DE LA CARENCIA
						if((fechaPagoToday.equals(fechaInicioCarencia) || fechaPagoToday.equals(fechaFinCarencia)) ||
								 (fechaPagoToday.after(fechaInicioCarencia) && fechaPagoToday.before(fechaFinCarencia))){
							
							CatParametros catParametrosCargaTres = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_TIEMPOS_CARENCIA);
							if("ACTIVO".equals(catParametrosCargaTres.getValor().trim())){
								throw new ValidationException("error.validacion", "Pago en Calculo Carencia" + " " + idOper);
							}else{
								
								comisionBase = cotizacionesRe.getComisionInteresTotal();
								ivaBase = cotizacionesRe.getComisionIvaTotal();
								
								comisionBaseNuevaCalculo = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
								comisionIvaBaseNuevaCalculo = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
								
								comisionParcial = (comisionBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								comisionParcial = Parser.round6(comisionParcial);
								ivaComisionParcial = (comisionIvaBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								ivaComisionParcial = Parser.round6(ivaComisionParcial);
								
								int comisionInt =(int)comisionParcial.doubleValue(); 
								comisionParcial = new Double(comisionInt);
								
								int ivaInt =(int)ivaComisionParcial.doubleValue(); 
								ivaComisionParcial = new Double(ivaInt);
								
								Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								comisionFinalUltimoRecibo =(comisionBaseNuevaCalculo) - comisionUltimoRecibo;
								comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
								
								Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								ivaFinalUltimoRecibo =(comisionIvaBaseNuevaCalculo) - ivaUltimoRecibo;
								ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
								
								Collections.reverse(amortizaciones);
								if(!amortizaciones.isEmpty()){
									reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
								}
								
							}

							
							}else{
								
								comisionBase = cotizacionesRe.getComisionInteresTotal();
								ivaBase = cotizacionesRe.getComisionIvaTotal();
								
								comisionBaseNuevaCalculo = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
								comisionIvaBaseNuevaCalculo = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
								
								comisionParcial = (comisionBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								comisionParcial = Parser.round6(comisionParcial);
								ivaComisionParcial = (comisionIvaBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								ivaComisionParcial = Parser.round6(ivaComisionParcial);
								
								int comisionInt =(int)comisionParcial.doubleValue(); 
								comisionParcial = new Double(comisionInt);
								
								int ivaInt =(int)ivaComisionParcial.doubleValue(); 
								ivaComisionParcial = new Double(ivaInt);
								
								Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								comisionFinalUltimoRecibo =(comisionBaseNuevaCalculo) - comisionUltimoRecibo;
								comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
								
								Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								ivaFinalUltimoRecibo =(comisionIvaBaseNuevaCalculo) - ivaUltimoRecibo;
								ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
								
								Collections.reverse(amortizaciones);
								if(!amortizaciones.isEmpty()){
									reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
								}

							}
						
					}
				}else if(SiafaConstantes.UNO_LONG.equals(tamanioTablaNueva)){
					Collections.reverse(amortizaciones);
					if(!amortizaciones.isEmpty()){
						reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
						
						comisionBase = cotizacionesRe.getComisionInteresTotal();
						ivaBase = cotizacionesRe.getComisionIvaTotal();
						comisionFinalUltimoRecibo = Parser.round6(comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior));
						ivaFinalUltimoRecibo = Parser.round6(ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior));
	
					}
				}else if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
					Collections.reverse(amortizaciones);
					if(!amortizaciones.isEmpty()){
						reciboFinalResiduo = amortizaciones.get(0).getId().getNumeroRecibo();
						
						comisionBase = cotizacionesRe.getComisionInteresTotal();
						ivaBase = cotizacionesRe.getComisionIvaTotal();
						comisionFinalUltimoRecibo = Parser.round6(comisionBase-(comisionPagadaAnterior==null?0.0:comisionPagadaAnterior));
						ivaFinalUltimoRecibo = Parser.round6(ivaBase-(comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior));
	
					}
				}
						
						if(!fmatfTBitComisionInteresCovidLista.isEmpty()){
							for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidLista) {
								if(element.getRecibo() >= numeroRecibo){
									eliminar(element);
								}
							}
						 }

						Collections.reverse(amortizaciones);
						
						
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}
						
						
						for (Amortizaciones element : amortizaciones) {
							if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(element.getInteres() <= 0.0){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(element.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);
									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								fmatfTBitComisionInteres.setRecibo(element.getNumeroRecibo());
								fmatfTBitComisionInteres.setFmatfTBitAmortizaModifica(new FmatfTBitAmortizaModifica(idBitacoraAmortiza));
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								insertar(fmatfTBitComisionInteres);
							}
						}
				}
			} catch (ValidationException e) {
				throw e;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		
		/*
		 * (non-Javadoc)
		 * @see finanmadrid.dominio.operacionesFinanmadrid.TarifaService#guardarComisionInteresReCalculoPrevia(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double)
		 */
		public Double guardarCovidReCalculoPrevia(Long idOper, Long numeroRecibo, Date fechaPago,Double interesInicial, Long primerReciboApagar) throws ValidationException{

			Double comision = 0.0;
			Double ivaComision = 0.0;

			try {
				Operaciones operaciones = 
					(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				
				Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

				
				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
					(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ? ", idOper, idContingencia.shortValue());
				
				if(fmatfTContingenciaDetalle!=null){
					
					Date fechaFinCarencia = null;	 
					Date fechaInicioCarencia = null;
					
					Double comisionBaseNueva = 0.0;
					Double ivaBaseNueva = 0.0;
					
					Long tamanioTablaNueva = 0L;
					Date fechaInicioRebo = null;
					
					List<Amortizaciones> amortizaciones = consultaTablaAmortizacion(idOper);
					
					
					if(!amortizaciones.isEmpty()){
						for (Amortizaciones element : amortizaciones) {
							if(numeroRecibo < element.getNumeroRecibo()){
								if(element.getInteres() >  0.0){
									tamanioTablaNueva++;
								}
							}
						}
					}
					Double comisionPagadaAnterior = 0.0;
					Double comisionIvaPagadaAnterior = 0.0;
					comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
					comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);
					
					//FECHA DE ENTRADA CON RESPECTO A NUMERO DE RECIBO
					if(!amortizaciones.isEmpty()){
						for (Amortizaciones element : amortizaciones) {
							if(numeroRecibo.equals(element.getNumeroRecibo())){
								fechaInicioRebo = element.getFechaInicio();
								break;
							}
						}
					}
					
					if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
						if(fechaInicioRebo.after(fmatfTContingenciaDetalle.getFechaInicio()) || 
								fechaInicioRebo.equals(fmatfTContingenciaDetalle.getFechaInicio())){
							
							//DETERMINAR RANGO DE FECHAS EN LA CARENCIA
							
							fechaInicioCarencia = fmatfTContingenciaDetalle.getFechaInicio();
							fechaFinCarencia = fmatfTContingenciaDetalle.getFechaFin();
							Date fechaPagoToday = fechaPago;
							
							String fechaPagoCadena= Parser.shDate(fechaPagoToday);
							String fechaInicioCarenciaCadena=Parser.shDate(fechaInicioCarencia);
							String fechaFinCarenciaCadena=Parser.shDate(fechaFinCarencia);
							
							fechaPagoToday = Parser.mkDate(fechaPagoCadena);
							fechaInicioCarencia = Parser.mkDate(fechaInicioCarenciaCadena);
							fechaFinCarencia = Parser.mkDate(fechaFinCarenciaCadena);
							
							//DECIDE HACER EL CALCULO EN TIEMPOS DE CARENCIA O FUERA DE LA CARENCIA
							if((fechaPagoToday.equals(fechaInicioCarencia) || fechaPagoToday.equals(fechaFinCarencia)) ||
									 (fechaPagoToday.after(fechaInicioCarencia) && fechaPagoToday.before(fechaFinCarencia))){
								   
								CatParametros catParametrosCargaTres = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_TIEMPOS_CARENCIA);
								if("ACTIVO".equals(catParametrosCargaTres.getValor().trim())){
									throw new ValidationException("error.validacion", "Pago en Calculo Carencia" + " " + idOper);
								}else{
									Double comisionBase = cotizaciones.getComisionInteresTotal();
									comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
									comision = (comisionBaseNueva/tamanioTablaNueva);
									comision = Parser.round6(comision);
									
									Double ivaBase = cotizaciones.getComisionIvaTotal();
									ivaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
									ivaComision = (ivaBaseNueva/tamanioTablaNueva);
									ivaComision = Parser.round6(ivaComision);
									
									int comisionInt =(int)comision.doubleValue(); 
									comision = new Double(comisionInt);
									
									int ivaInt =(int)ivaComision.doubleValue(); 
									ivaComision = new Double(ivaInt);
								
									
									if(new Double(0.0).equals(ivaBase)){
										ivaComision = 0.0;
									}
								}
								
								}else{
									Double comisionBase = cotizaciones.getComisionInteresTotal();
									comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
									comision = (comisionBaseNueva/tamanioTablaNueva);
									comision = Parser.round6(comision);
									
									Double ivaBase = cotizaciones.getComisionIvaTotal();
									ivaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
									ivaComision = (ivaBaseNueva/tamanioTablaNueva);
									ivaComision = Parser.round6(ivaComision);
									
									int comisionInt =(int)comision.doubleValue(); 
									comision = new Double(comisionInt);
									
									int ivaInt =(int)ivaComision.doubleValue(); 
									ivaComision = new Double(ivaInt);
								
									
									if(new Double(0.0).equals(ivaBase)){
										ivaComision = 0.0;
									}
									

								}
							
							
							
						}						
					}
					return Parser.round2(comision+ivaComision);
				}
			} catch (ValidationException e) {
				throw e;
			} catch (Exception e) {
				e.printStackTrace();
			}
			return Parser.round2(comision+ivaComision);
		}
		
	 
	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
