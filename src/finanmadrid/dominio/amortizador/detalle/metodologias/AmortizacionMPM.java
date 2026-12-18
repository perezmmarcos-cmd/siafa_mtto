package finanmadrid.dominio.amortizador.detalle.metodologias;

public class AmortizacionMPM {

	

//	/*
//	 * (non-Javadoc)
//	 * @see finanmadrid.dominio.amortizador.AmortizacionDetalleService#guardarDetalleTablaAmortizacion(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Long)
//	 */
//	@Override
//	public List<FmatfTAmortizacionesDetalle> guardarDetalleTablaAmortizacion(Long idOper, Long reciboInicial, Date fechaInicio, Double tasaAnual, Double tasaIva, Double importeFinanciado, Long plazo) throws FinanMadridException {
//		log.debug("Generando tabla de amortización...");
//		try {
//			
//			eliminar(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and id.numeroRecibo >= ? ", idOper, reciboInicial);
//			
//			List<FmatfTAmortizacionesDetalle> detalleList = generarTablaMetodoProporcionalHistorico(idOper, reciboInicial, fechaInicio, tasaAnual, tasaIva, importeFinanciado, plazo);
//			
//			for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
//				guardar(fmatfTAmortizacionesDetalle);
//			}
//			
//			return detalleList;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","Al guardar detalle de tabla de amortización");
//		}		
//	}
//	
//	/**
//	 * 
//	 * Nota: Se deja como publico para facilitar pruebas unitarias
//	 * 
//	 * @param idOper
//	 * @param numeroRecibo
//	 * @param fechaInicio
//	 * @param tasaAnual
//	 * @param tasaIva
//	 * @param insoluto
//	 * @param plazo
//	 * @return
//	 * @throws FinanMadridException
//	 */
//	public List<FmatfTAmortizacionesDetalle> generarTablaMetodoProporcionalHistorico(Long idOper, Long numeroRecibo, Date fechaInicio, Double tasaAnual, Double tasaIva, Double insoluto, Long plazo) throws FinanMadridException {
//		log.debug("Generando tabla de amortización...");
//		try {
//			
//			Double 	ltasaAnual  = 0.0;
//			if(tasaAnual>0)
//				ltasaAnual =tasaAnual/100;
//			Date fechaFin = mensualidadManejador.obtenerFechaFin(fechaInicio);
//			BigDecimal tasaAnualInteres = new BigDecimal(ltasaAnual).setScale(PRESICION, RoundingMode.HALF_EVEN);
//			BigDecimal bigInsoluto = new BigDecimal(insoluto).setScale(PRESICION, RoundingMode.HALF_EVEN);
//			BigDecimal interes = interesesManejador.calcularInteres(tasaAnualInteres, bigInsoluto, DIAS_TASA);
//			BigDecimal bigTasaIva = new BigDecimal(tasaIva);
//			BigDecimal iva = interes.multiply(bigTasaIva, new MathContext(PRESICION, RoundingMode.HALF_UP));
//			BigDecimal sumaComisionAperRec = new BigDecimal(0);
//			BigDecimal insolutoComisionAperRec = new BigDecimal(0);
//			BigDecimal bigComisionAper= null;
//			BigDecimal bigSumPrincipal= new BigDecimal(0);
//			BigDecimal bigSumSegAuto= new BigDecimal(0);
//			BigDecimal bigSumSegVida= new BigDecimal(0);
//			BigDecimal bigSumComApe= new BigDecimal(0);
//			BigDecimal bigSumIvaComApe= new BigDecimal(0);
//			
//			ComisionAperturaProvisionTotSqlFilter comisionAperturaSqlFilter = new ComisionAperturaProvisionTotSqlFilter(idOper);
//			List<SqlComisionAperturaProvisionTot> listaComApe= (List<SqlComisionAperturaProvisionTot>) filterService.findBySqlFilter(comisionAperturaSqlFilter);
//			
//			Long idProsOper = (Long) findUniqueByProperty(UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper", idOper, Operaciones.class);
//			SqlAccesorios accesorios = accesoriosFinanManejador.consultarAccesoriosFinanciados(idProsOper);
//			bigComisionAper= new BigDecimal(accesorios.getComisionApertura()).setScale(PRESICION, RoundingMode.HALF_EVEN);
//			
//			List<FmatfTAmortizacionesDetalle> recibosDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
//
//			//ya no se genera tabla de amortizacion, se obtiene de amortizaciones
//			List<Amortizaciones> recibosList = (List<Amortizaciones>) findByProperty("id.operaciones.idOper ", idOper, Amortizaciones.class); 
//			
//			List<Double> listaProporciones = obtenerProporciones(accesorios);
//			SqlAccesorios accesoriosRec = new SqlAccesorios();
//			Double proporcionComision = 0.0;
//			Double proporcionIvaComision = 0.0;
//			for (Amortizaciones recibo : recibosList) {
//						
//				FmatfTAmortizacionesDetalle detallePrincipal  	= accesorioAmortizacionManejador.construirReciboDetalle(idOper, recibo.getNumeroRecibo(), AccesoriosAmortizacion.PRINCIPAL);
//				FmatfTAmortizacionesDetalle detalleSegAuto  	= accesorioAmortizacionManejador.construirReciboDetalle(idOper, recibo.getNumeroRecibo(), AccesoriosAmortizacion.SEGURO_AUTO);
//				FmatfTAmortizacionesDetalle detalleSegVida  	= accesorioAmortizacionManejador.construirReciboDetalle(idOper, recibo.getNumeroRecibo(), AccesoriosAmortizacion.SEGURO_VIDA);
//				FmatfTAmortizacionesDetalle detalleComApe   	= accesorioAmortizacionManejador.construirReciboDetalle(idOper, recibo.getNumeroRecibo(), AccesoriosAmortizacion.COMISION_APERTURA);
//				FmatfTAmortizacionesDetalle detalleIvaComApe   	= accesorioAmortizacionManejador.construirReciboDetalle(idOper, recibo.getNumeroRecibo(), AccesoriosAmortizacion.IVA_COMISION_APERTURA);
//								
//				SqlComisionAperturaProvisionTot dato =  buscaComisionApert(recibo,listaComApe);
//				
//				/*COMISION POR APERTURA E IVA COMISION POR APERTURA*/
//				if(dato!= null){
//					if (recibo.getNumeroRecibo().intValue() == 1) 
//						interes = interesesManejador.ajusteInteres(fechaInicio, fechaFin, tasaAnualInteres, new BigDecimal( accesorios.getComisionApertura()));
//					else
//						interes = interesesManejador.calcularInteres(tasaAnualInteres, bigComisionAper.subtract(sumaComisionAperRec), DIAS_TASA);
//					/*validacion para los casos de entrega a capital*/
//					if(recibo.getInteres().equals(0.0) || recibo.getIva().equals(0.0)){
//						cargaCapitalInteresGral(detalleComApe,recibo, 0.0 );
//						cargaCapitalInteresGral(detalleIvaComApe,recibo, 0.0);
//					}else{
//						detalleComApe.setCapital(dato.getPendiente());//9
//						detalleIvaComApe.setCapital(dato.getIvaPendiente());//10
//						detalleComApe.setInteres(interes.doubleValue());//11
//						detalleIvaComApe.setInteres(detalleComApe.getInteres() *tasaIva);//12
//					}
//					sumaComisionAperRec=sumaComisionAperRec.add(new BigDecimal( detalleComApe.getCapital()));
//				}else{
//					//valida caso para creditos que no tienen comision por apertura
//					if(listaComApe.size() ==0){//No hay comision, la proporcion es cero
//						cargaCapitalInteresGral(detalleComApe,recibo, 0.0 );
//						cargaCapitalInteresGral(detalleIvaComApe,recibo, 0.0 );
//					}else{
//						SqlComisionAperturaProvisionTot utimaProv=BuscaUltimProvision(listaComApe);
//						//si fecha de inicio del recibo es mayor a la ultima fecha de provision usa proporciones
//						if(recibo.getFechaInicio().after(utimaProv.getFechaInicial())){
//							//ya termino te utilizar la provision de la lista.
//							if(accesoriosRec.getSeguroAuto()==null){
//								//Calcula las proporciones a partir de los totales antes de registrar  
//								listaProporciones = regeneraProporciones( accesoriosRec,accesorios,  bigSumPrincipal,  bigSumSegAuto,  bigSumSegVida,
//																		 bigSumComApe, bigSumIvaComApe );
//								//el valor de la comision es la comision que queda entre el numero de recibos pendientes
//								proporcionComision =accesoriosRec.getComisionApertura()/(recibosList.size() -(recibo.getNumeroRecibo()-1)) ;
//								//el valor del iva de la comision es el iva de la comision que queda entre el numero de recibos pendientes
//								proporcionIvaComision = accesoriosRec.getIvaComisionApertura()/(recibosList.size() -(recibo.getNumeroRecibo()-1)) ;
//							}
//
//							detalleComApe.setCapital(proporcionComision);
//							detalleIvaComApe.setCapital(proporcionIvaComision);
//							//se calcula el interes con la comision por apertura  restante menos el insoluto de la comision acumulada
//							interes = interesesManejador.calcularInteres(tasaAnualInteres, new BigDecimal( accesoriosRec.getComisionApertura()).subtract( insolutoComisionAperRec) , DIAS_TASA);
//							
//							detalleComApe.setInteres(interes.doubleValue());	
//							detalleIvaComApe.setInteres(detalleComApe.getInteres()*tasaIva);
//							//se acumulan en el insoluto la comision calculada(fija)
//							insolutoComisionAperRec  = insolutoComisionAperRec.add(new BigDecimal(proporcionComision ).setScale(PRESICION, RoundingMode.HALF_EVEN));
//							
//						}else{//la comision y el interes de la comision se setan a cero, ya que no hay registro en ese mes.
//							cargaCapitalInteresGral(detalleComApe,recibo, 0.0 );
//							cargaCapitalInteresGral(detalleIvaComApe,recibo, 0.0);
//						}	
//					}
//					
//				}
//				
//				//para todos los accesorios carga extraordinarios e insolutos y para auto y vida carga solo capital 
//				cargaDatosDetalle(detallePrincipal,  recibo, AccesoriosAmortizacion.PRINCIPAL,listaProporciones.get(0));
//				cargaDatosDetalle(detalleSegAuto,  recibo, AccesoriosAmortizacion.SEGURO_AUTO,listaProporciones.get(1));
//				cargaDatosDetalle(detalleSegVida,  recibo, AccesoriosAmortizacion.SEGURO_VIDA,listaProporciones.get(2));
//				cargaDatosDetalle(detalleComApe,  recibo, AccesoriosAmortizacion.COMISION_APERTURA,listaProporciones.get(3));
//				cargaDatosDetalle(detalleIvaComApe,  recibo, AccesoriosAmortizacion.IVA_COMISION_APERTURA,listaProporciones.get(4));
//
//				detallePrincipal.setCapital(recibo.getAmortizacion() - detalleSegAuto.getCapital() -  detalleSegVida.getCapital()//17
//																	-detalleComApe.getCapital() - detalleIvaComApe.getCapital() );
//				detallePrincipal.setInteres(recibo.getInteres()	- detalleSegAuto.getInteres()- detalleSegVida.getInteres()//19
//																-detalleComApe.getInteres()-detalleIvaComApe.getInteres());
//				
//				detalleSegAuto.setIva(recibo.getIva()           *listaProporciones.get(1));//4
//				detalleSegVida.setIva(recibo.getIva()           *listaProporciones.get(2));//8
//				detalleComApe.setIva(detalleComApe.getInteres() *tasaIva);//15
//				detalleIvaComApe.setIva(detalleIvaComApe.getInteres()*tasaIva);//16
//				
//				detallePrincipal.setIva(recibo.getIva()         -detalleSegAuto.getIva()-detalleSegVida.getIva()//20
//						-detalleComApe.getIva()-detalleIvaComApe.getIva());
//				
//				if(accesoriosRec.getSeguroAuto()==null){
//					bigSumPrincipal= bigSumPrincipal.add(new BigDecimal( detallePrincipal.getCapital()).setScale(PRESICION, RoundingMode.HALF_EVEN));
//					bigSumSegAuto= 	bigSumSegAuto.add( new BigDecimal(detalleSegAuto.getCapital()).setScale(PRESICION, RoundingMode.HALF_EVEN));
//					bigSumSegVida= 	bigSumSegVida.add(new BigDecimal(detalleSegVida.getCapital())).setScale(PRESICION, RoundingMode.HALF_EVEN);
//					bigSumComApe= 	bigSumComApe.add( new BigDecimal(detalleComApe.getCapital()).setScale(PRESICION, RoundingMode.HALF_EVEN));
//					bigSumIvaComApe=bigSumIvaComApe.add( new BigDecimal(detalleIvaComApe.getCapital()).setScale(PRESICION, RoundingMode.HALF_EVEN));	
//				}
//				recibosDetalleList.add(detalleSegAuto);
//				recibosDetalleList.add(detalleSegVida);
//				recibosDetalleList.add(detalleComApe);
//				recibosDetalleList.add(detalleIvaComApe);
//				recibosDetalleList.add(detallePrincipal);
//			}
//			return recibosDetalleList;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "al generar tabla de amortización.");
//		}
//	}
//	private List< Double> obtenerProporciones(SqlAccesorios accesorios) throws FinanMadridException {
//		log.debug("Obteniendo proporcion correspondiente al accesorio financiado...");
//		List< Double> proporciones = new ArrayList<Double>();
//		try {
//			
//			BigDecimal auto = new BigDecimal(accesorios.getAuto());
//			BigDecimal seguroAuto = new BigDecimal(accesorios.getSeguroAuto());
//			BigDecimal seguroVida = new BigDecimal(accesorios.getSeguroVida());
//			BigDecimal seguroEspecial = new BigDecimal(accesorios.getSeguroEspecial());
//			BigDecimal comisionApertura = new BigDecimal(accesorios.getComisionApertura());
//			BigDecimal ivaComisionApertura = new BigDecimal(accesorios.getIvaComisionApertura());
//			BigDecimal garantiaExtendida = new BigDecimal(accesorios.getGarantiaExtendida());
//			BigDecimal localizador = new BigDecimal(accesorios.getLocalizador());
//			BigDecimal accesorio = new BigDecimal(accesorios.getAccesorios());
//			
//			BigDecimal importeFinanciado = auto.add(seguroVida).add(seguroEspecial).add(seguroAuto).add(comisionApertura).add(ivaComisionApertura).add(garantiaExtendida).add(localizador).add(accesorio);
//
//			BigDecimal propSeguroAuto = seguroAuto.add(seguroEspecial).divide(importeFinanciado, PRESICION, RoundingMode.HALF_UP);
//			BigDecimal propSeguroVida = seguroVida.divide(importeFinanciado, PRESICION, RoundingMode.HALF_UP);
//			BigDecimal propComision = comisionApertura.divide(importeFinanciado, PRESICION, RoundingMode.HALF_UP);
//			BigDecimal propIvaComision = ivaComisionApertura.divide(importeFinanciado, PRESICION, RoundingMode.HALF_UP);
//			BigDecimal propPrincipal = BigDecimal.ONE.subtract(propSeguroAuto).subtract(propSeguroVida).subtract(propComision).subtract(propIvaComision);
//
//			
//			proporciones.add(propPrincipal.doubleValue());
//			proporciones.add(propSeguroAuto.doubleValue());
//			proporciones.add(propSeguroVida.doubleValue());
//			proporciones.add(propComision.doubleValue());
//			proporciones.add(propIvaComision.doubleValue());
//			return proporciones;
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","Al generar detalle de amortizacion");
//		}
//	}
//	private SqlComisionAperturaProvisionTot buscaComisionApert(Amortizaciones recibo,List<SqlComisionAperturaProvisionTot> listaComApe){
//		SqlComisionAperturaProvisionTot dato = null;
//		for(SqlComisionAperturaProvisionTot elemento:listaComApe){
//			int comp1 = FechaUtil.diferenciaDias(elemento.getFechaFinal(), recibo.getFechaInicio());
//			int comp2 = FechaUtil.diferenciaDias(recibo.getFechaInicio(), elemento.getFechaInicial() );
//			if(comp1 >= 0 && comp2 >=  0)
//				return elemento;
////			System.out.println("datos:" + comp1+":"+comp2 );
//		}
//		return dato;
//	}
//	private void cargaCapitalInteresGral(FmatfTAmortizacionesDetalle detalle,Amortizaciones recibo, Double proporcion ){
//		detalle.setCapital(recibo.getAmortizacion()* proporcion);
//		detalle.setInteres(recibo.getInteres()*proporcion);	
//	}
//	
//	private void cargaDatosDetalle(FmatfTAmortizacionesDetalle detalle, Amortizaciones recibo, AccesoriosAmortizacion concepto,Double proporcion ){
//		/*Para todos, extra e insoluto*/
//		//Pagos extra
//		detalle.setExtraordinario(recibo.getExtra()*proporcion);//18
//		//insoluto
//		detalle.setInsoluto(recibo.getInsoluto()*proporcion);
//		
//		detalle.setFechaFin(recibo.getFechaFin());
//		detalle.setFechaInicio(recibo.getFechaInicio());
//		detalle.setFmatfTCatEstadoRecibo(new FmatfTCatEstadoRecibo(EstadoRecibo.PENDIENTE.getId()));
//		
//		//solo aplica para auto y vida
//		if(concepto == AccesoriosAmortizacion.SEGURO_AUTO ||concepto == AccesoriosAmortizacion.SEGURO_VIDA){
//			cargaCapitalInteresGral(detalle, recibo, proporcion );
//		}
//	}
//	private SqlComisionAperturaProvisionTot BuscaUltimProvision(List<SqlComisionAperturaProvisionTot> listaComApe){
//		SqlComisionAperturaProvisionTot dato = null;
//		for(SqlComisionAperturaProvisionTot elemento:listaComApe){
//			if(dato==null){
//				dato = elemento;
//				continue;
//			}
//			int comp1 = FechaUtil.diferenciaDias(elemento.getFechaFinal(), dato.getFechaFinal());
//			if(comp1 >= 0 ){
//				dato = elemento;
//				continue;
//			}
////			System.out.println("datos:" + comp1 );
//		}
//		return dato;
//	}
//	private List<Double>  regeneraProporciones(SqlAccesorios accesoriosRec, SqlAccesorios accesorios, BigDecimal bigSumPrincipal, BigDecimal bigSumSegAuto, BigDecimal bigSumSegVida,
//			BigDecimal bigSumComApe,BigDecimal bigSumIvaComApe )throws FinanMadridException {
//
//		//total menos lo que llevo pagado
//		accesoriosRec.setAuto(accesorios.getAuto()+accesorios.getLocalizador()+accesorios.getGarantiaExtendida()+
//								accesorios.getAccesorios()- bigSumPrincipal.doubleValue() );
//		
//		accesoriosRec.setSeguroVida(accesorios.getSeguroVida() - bigSumSegVida.doubleValue());
//		accesoriosRec.setSeguroAuto(accesorios.getSeguroAuto()+accesorios.getSeguroEspecial() - bigSumSegAuto.doubleValue());
//		accesoriosRec.setComisionApertura(accesorios.getComisionApertura() - bigSumComApe.doubleValue());
//		accesoriosRec.setIvaComisionApertura(accesorios.getIvaComisionApertura() - bigSumIvaComApe.doubleValue());
//		
//		accesoriosRec.setLocalizador(0.0);
//		accesoriosRec.setGarantiaExtendida(0.0);
//		accesoriosRec.setAccesorios(0.0);
//		accesoriosRec.setSeguroEspecial(0.0);
//		
//		return obtenerProporciones(accesoriosRec);
//	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionDetalleService#guardarDetalleTablaAmortizacion(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Long)
	 */
//	@Override
//	public List<DetalleMontos> consultaContratos()throws FinanMadridException {
//		List<DetalleMontos> lista = new ArrayList<DetalleMontos>();
//		try {
//			DetalleMontosSqlFilter filter = new DetalleMontosSqlFilter();
//			lista= (List<DetalleMontos>) filterService.findBySqlFilter(filter);
//		} catch (Exception e) {
//			e.printStackTrace();
//			log.error("Error al consultar contratos");
//		}	
//		return lista;
//	}
}
