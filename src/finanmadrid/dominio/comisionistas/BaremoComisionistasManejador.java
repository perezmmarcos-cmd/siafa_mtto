package finanmadrid.dominio.comisionistas;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatftBaremoCoordinadores;
import finanmadrid.persistencia.pojo.FmatftBaremoDirectores;
import finanmadrid.persistencia.pojo.FmatftBaremoGarantiaEst;
import finanmadrid.persistencia.pojo.FmatftBaremoImporteFinan;
import finanmadrid.persistencia.pojo.FmatftBaremoLocalizadores;
import finanmadrid.persistencia.pojo.FmatftBaremoOperaciones;
import finanmadrid.persistencia.pojo.FmatftBaremoPorcentaje;
import finanmadrid.persistencia.servicios.FilterService;

public class BaremoComisionistasManejador extends SiafaManejador implements BaremoComisionistasService {
	private static Log log = LogFactory.getLog(BaremoComisionistasManejador.class);
	@SuppressWarnings("unused")
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoComplementoSueldo(java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoComplementoSueldo(Double montoFinanciado){
		List<FmatftBaremoImporteFinan> fmatftBaremoImporteFinanLista = (List<FmatftBaremoImporteFinan>) 
		findByProperties(FmatftBaremoImporteFinan.class, "activo = 'S'  and idImporteFinan <> ?  order by idImporteFinan asc ",0L);
		Double complemento = 0.0;
		for (FmatftBaremoImporteFinan element : fmatftBaremoImporteFinanLista) {
			if(montoFinanciado > element.getDesde() && montoFinanciado < element.getHasta()){
				complemento = element.getComplemento();
			}
		}
		return complemento;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoLocalizadores(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoLocalizadores(Long numeroLocalizadores){
		List<FmatftBaremoLocalizadores> fmatftBaremoImporteFinanLista = (List<FmatftBaremoLocalizadores>) 
		findByProperties(FmatftBaremoLocalizadores.class, "activo = 'S'  and idLocalizadores <> ?  order by idLocalizadores asc ",0L);
		Double complemento = 0.0;
		for (FmatftBaremoLocalizadores element : fmatftBaremoImporteFinanLista) {
			if(numeroLocalizadores >= element.getDesde() && numeroLocalizadores <= element.getHasta()){
				complemento = element.getPorcentaje()*numeroLocalizadores;
			}
		}
		return complemento;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarComisionMontoFinanciado(java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarComisionMontoFinanciado(Double montoFinanciado){
		List<FmatftBaremoImporteFinan> fmatftBaremoImporteFinanLista = (List<FmatftBaremoImporteFinan>) 
		findByProperties(FmatftBaremoImporteFinan.class, "activo = 'S'  and idImporteFinan <> ?  order by idImporteFinan asc ",0L);
		Double complemento = 0.0;
		for (FmatftBaremoImporteFinan element : fmatftBaremoImporteFinanLista) {
			if(montoFinanciado >= element.getDesde() && montoFinanciado <= element.getHasta()){
				complemento = (element.getPorcentaje()*montoFinanciado)/(100);
			}
		}
		return complemento;
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoEsteticaAsesor(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoEsteticaAsesor(Long numeroGarantiaEstetica){
		Double monto = 0.0;
		List<FmatftBaremoGarantiaEst> fmatftBaremoGarantiaEstLista = (List<FmatftBaremoGarantiaEst>) 
		findByProperties(FmatftBaremoGarantiaEst.class, "activo = 'S'  and idGarantiaEst <> ?  order by idGarantiaEst asc ",0L);
		for (FmatftBaremoGarantiaEst element : fmatftBaremoGarantiaEstLista) {
			monto = element.getAsesores()*numeroGarantiaEstetica;
		}
		return monto;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarGasolina(java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarGasolina(Double montoFinanciado){
		List<FmatftBaremoImporteFinan> fmatftBaremoImporteFinanLista = (List<FmatftBaremoImporteFinan>) 
		findByProperties(FmatftBaremoImporteFinan.class, "activo = 'S'  and idImporteFinan <> ?  order by idImporteFinan asc ",0L);
		Double complemento = 0.0;
		for (FmatftBaremoImporteFinan element : fmatftBaremoImporteFinanLista) {
			if(montoFinanciado >= element.getDesde() && montoFinanciado <= element.getHasta()){
				complemento = element.getGasolina();
			}
		}
		return complemento;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoBonoXOperaciones(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoBonoXOperaciones(Long numeroOperaciones){
		List<FmatftBaremoOperaciones> fmatftBaremoOperacionesLista = (List<FmatftBaremoOperaciones>) 
		findByProperties(FmatftBaremoOperaciones.class, "activo = 'S'  and idOperaciones <> ?  order by idOperaciones asc ",0L);
		Double complemento = 0.0;
		for (FmatftBaremoOperaciones element : fmatftBaremoOperacionesLista) {
			if(numeroOperaciones >= element.getDesde() && numeroOperaciones <= element.getHasta()){
				complemento = element.getPorcentaje();
			}
		}
		return complemento;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoTotalIncentivo(java.lang.Double, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	public Double consultarCalculoTotalIncentivo(Double montoFinanciado, Long numeroLocalizadores, Long numeroGarantiaEstetica, Long numeroOperaciones){
		Double totalIncentivo = consultarCalculoComplementoSueldo(montoFinanciado)+
									consultarCalculoLocalizadores(numeroLocalizadores)+
									consultarComisionMontoFinanciado(montoFinanciado)+
									consultarCalculoEsteticaAsesor(numeroGarantiaEstetica)+
									consultarGasolina(montoFinanciado)+
									consultarCalculoBonoXOperaciones(numeroOperaciones);
									
		return Parser.round0(totalIncentivo);
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#guardarBaremoImporteFinanciado(java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void guardarBaremoImporteFinanciado(
			Long nuevoPeriodo,
			Long nuevoIdImporteFinan,
			
			Double desde1,
			Double desde2,
			Double desde3,
			Double desde4,
			Double desde5,
			Double desde6,
			Double desde7,
			Double desde8,
			Double desde9,
			
			Double hasta1,
			Double hasta2,
			Double hasta3,
			Double hasta4,
			Double hasta5,
			Double hasta6,
			Double hasta7,
			Double hasta8,
			Double hasta9,
			
			Double porcentaje1,
			Double porcentaje2,
			Double porcentaje3,
			Double porcentaje4,
			Double porcentaje5,
			Double porcentaje6,
			Double porcentaje7,
			Double porcentaje8,
			Double porcentaje9,
			
			Double sueldoFijoA1,
			Double sueldoFijoA2,
			Double sueldoFijoA3,
			Double sueldoFijoA4,
			Double sueldoFijoA5,
			Double sueldoFijoA6,
			Double sueldoFijoA7,
			Double sueldoFijoA8,
			Double sueldoFijoA9,
			
			Double sueldoFijoB1,
			Double sueldoFijoB2,
			Double sueldoFijoB3,
			Double sueldoFijoB4,
			Double sueldoFijoB5,
			Double sueldoFijoB6,
			Double sueldoFijoB7,
			Double sueldoFijoB8,
			Double sueldoFijoB9,
			
			Double complemento1,
			Double complemento2,
			Double complemento3,
			Double complemento4,
			Double complemento5,
			Double complemento6,
			Double complemento7,
			Double complemento8,
			Double complemento9,
			
			Double gasolina1,
			Double gasolina2,
			Double gasolina3,
			Double gasolina4,
			Double gasolina5,
			Double gasolina6,
			Double gasolina7,
			Double gasolina8,
			Double gasolina9
	
	) throws FinanMadridException {
			log.debug("Guardando guardarBaremoImporteFinanciado...");
			try {
				
				
				Long periodoAnioMes = Long.parseLong(Parser.mkAnioMes(new Date()));
				
				
				List<FmatftBaremoImporteFinan> fmatftBaremoImporteFinanList = (List<FmatftBaremoImporteFinan>) findByProperties(FmatftBaremoImporteFinan.class, "periodo < ? ", nuevoPeriodo);
				for (FmatftBaremoImporteFinan fmatftBaremoImporteFinan : fmatftBaremoImporteFinanList) {
					fmatftBaremoImporteFinan.setActivo("N");
					guardar(fmatftBaremoImporteFinan);
				}
				
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan1 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan1.setDesde(desde1);
				fmatftBaremoImporteFinan1.setHasta(hasta1);
				fmatftBaremoImporteFinan1.setPorcentaje(porcentaje1);
				fmatftBaremoImporteFinan1.setSueldoFijoA(sueldoFijoA1);
				fmatftBaremoImporteFinan1.setSueldoFijoB(sueldoFijoB1);
				fmatftBaremoImporteFinan1.setComplemento(complemento1);
				fmatftBaremoImporteFinan1.setGasolina(gasolina1);
				fmatftBaremoImporteFinan1.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan1.setActivo("S");
				guardar(fmatftBaremoImporteFinan1);
				
				nuevoIdImporteFinan++;
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan2 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan2.setDesde(desde2);
				fmatftBaremoImporteFinan2.setHasta(hasta2);
				fmatftBaremoImporteFinan2.setPorcentaje(porcentaje2);
				fmatftBaremoImporteFinan2.setSueldoFijoA(sueldoFijoA2);
				fmatftBaremoImporteFinan2.setSueldoFijoB(sueldoFijoB2);
				fmatftBaremoImporteFinan2.setComplemento(complemento2);
				fmatftBaremoImporteFinan2.setGasolina(gasolina2);
				fmatftBaremoImporteFinan2.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan2.setActivo("S");
				guardar(fmatftBaremoImporteFinan2);
				
				nuevoIdImporteFinan++;
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan3 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan3.setDesde(desde3);
				fmatftBaremoImporteFinan3.setHasta(hasta3);
				fmatftBaremoImporteFinan3.setPorcentaje(porcentaje3);
				fmatftBaremoImporteFinan3.setSueldoFijoA(sueldoFijoA3);
				fmatftBaremoImporteFinan3.setSueldoFijoB(sueldoFijoB3);
				fmatftBaremoImporteFinan3.setComplemento(complemento3);
				fmatftBaremoImporteFinan3.setGasolina(gasolina3);
				fmatftBaremoImporteFinan3.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan3.setActivo("S");
				guardar(fmatftBaremoImporteFinan3);
				
				nuevoIdImporteFinan++;
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan4 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan4.setDesde(desde4);
				fmatftBaremoImporteFinan4.setHasta(hasta4);
				fmatftBaremoImporteFinan4.setPorcentaje(porcentaje4);
				fmatftBaremoImporteFinan4.setSueldoFijoA(sueldoFijoA4);
				fmatftBaremoImporteFinan4.setSueldoFijoB(sueldoFijoB4);
				fmatftBaremoImporteFinan4.setComplemento(complemento4);
				fmatftBaremoImporteFinan4.setGasolina(gasolina4);
				fmatftBaremoImporteFinan4.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan4.setActivo("S");
				guardar(fmatftBaremoImporteFinan4);
				
				nuevoIdImporteFinan++;
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan5 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan5.setDesde(desde5);
				fmatftBaremoImporteFinan5.setHasta(hasta5);
				fmatftBaremoImporteFinan5.setPorcentaje(porcentaje5);
				fmatftBaremoImporteFinan5.setSueldoFijoA(sueldoFijoA5);
				fmatftBaremoImporteFinan5.setSueldoFijoB(sueldoFijoB5);
				fmatftBaremoImporteFinan5.setComplemento(complemento5);
				fmatftBaremoImporteFinan5.setGasolina(gasolina5);
				fmatftBaremoImporteFinan5.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan5.setActivo("S");
				guardar(fmatftBaremoImporteFinan5);
				
				nuevoIdImporteFinan++;
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan6 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan6.setDesde(desde6);
				fmatftBaremoImporteFinan6.setHasta(hasta6);
				fmatftBaremoImporteFinan6.setPorcentaje(porcentaje6);
				fmatftBaremoImporteFinan6.setSueldoFijoA(sueldoFijoA6);
				fmatftBaremoImporteFinan6.setSueldoFijoB(sueldoFijoB6);
				fmatftBaremoImporteFinan6.setComplemento(complemento6);
				fmatftBaremoImporteFinan6.setGasolina(gasolina6);
				fmatftBaremoImporteFinan6.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan6.setActivo("S");
				guardar(fmatftBaremoImporteFinan6);
				
				nuevoIdImporteFinan++;
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan7 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan7.setDesde(desde7);
				fmatftBaremoImporteFinan7.setHasta(hasta7);
				fmatftBaremoImporteFinan7.setPorcentaje(porcentaje7);
				fmatftBaremoImporteFinan7.setSueldoFijoA(sueldoFijoA7);
				fmatftBaremoImporteFinan7.setSueldoFijoB(sueldoFijoB7);
				fmatftBaremoImporteFinan7.setComplemento(complemento7);
				fmatftBaremoImporteFinan7.setGasolina(gasolina7);
				fmatftBaremoImporteFinan7.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan7.setActivo("S");
				guardar(fmatftBaremoImporteFinan7);
				
				nuevoIdImporteFinan++;
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan8 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan8.setDesde(desde8);
				fmatftBaremoImporteFinan8.setHasta(hasta8);
				fmatftBaremoImporteFinan8.setPorcentaje(porcentaje8);
				fmatftBaremoImporteFinan8.setSueldoFijoA(sueldoFijoA8);
				fmatftBaremoImporteFinan8.setSueldoFijoB(sueldoFijoB8);
				fmatftBaremoImporteFinan8.setComplemento(complemento8);
				fmatftBaremoImporteFinan8.setGasolina(gasolina8);
				fmatftBaremoImporteFinan8.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan8.setActivo("S");
				guardar(fmatftBaremoImporteFinan8);
				
				nuevoIdImporteFinan++;
				FmatftBaremoImporteFinan fmatftBaremoImporteFinan9 = new FmatftBaremoImporteFinan();
				fmatftBaremoImporteFinan9.setDesde(desde9);
				fmatftBaremoImporteFinan9.setHasta(hasta9);
				fmatftBaremoImporteFinan9.setPorcentaje(porcentaje9);
				fmatftBaremoImporteFinan9.setSueldoFijoA(sueldoFijoA9);
				fmatftBaremoImporteFinan9.setSueldoFijoB(sueldoFijoB9);
				fmatftBaremoImporteFinan9.setComplemento(complemento9);
				fmatftBaremoImporteFinan9.setGasolina(gasolina9);
				fmatftBaremoImporteFinan9.setPeriodo(periodoAnioMes);
				fmatftBaremoImporteFinan9.setActivo("S");
				guardar(fmatftBaremoImporteFinan9);
				
		} catch (Exception e) {
			log.error("Error al guardar guardarBaremoImporteFinanciado",e);
			throw new FinanMadridException("error.general", "Al guardar guardarBaremoImporteFinanciado");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#guardarBaremoOperaciones(java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void guardarBaremoOperaciones(
			Double desde1,
			Double desde2,
			Double desde3,
			Double desde4,
			Double desde5,
			Double desde6,
			Double desde7,
			Double desde8,
			Double desde9,
			Double desde10,
			
			Double hasta1,
			Double hasta2,
			Double hasta3,
			Double hasta4,
			Double hasta5,
			Double hasta6,
			Double hasta7,
			Double hasta8,
			Double hasta9,
			Double hasta10,
			
			Double porcentaje1,
			Double porcentaje2,
			Double porcentaje3,
			Double porcentaje4,
			Double porcentaje5,
			Double porcentaje6,
			Double porcentaje7,
			Double porcentaje8,
			Double porcentaje9,
			Double porcentaje10
			
	) throws FinanMadridException {
		log.debug("Guardando guardarBaremoOperaciones...");
		try {
		
			Long periodoAnioMes = Long.parseLong(Parser.mkAnioMes(new Date()));
			
			Long nuevoPeriodo = getMaxID(FmatftBaremoOperaciones.class, "periodo");

			List<FmatftBaremoOperaciones> fmatftBaremoOperacionesList = (List<FmatftBaremoOperaciones>) findByProperties(FmatftBaremoOperaciones.class, "periodo < ? ", nuevoPeriodo);
			for (FmatftBaremoOperaciones fmatftBaremoOperaciones : fmatftBaremoOperacionesList) {
				fmatftBaremoOperaciones.setActivo("N");
				guardar(fmatftBaremoOperaciones);
			}
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones1 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones1.setDesde(desde1);
			fmatftBaremoOperaciones1.setHasta(hasta1);
			fmatftBaremoOperaciones1.setPorcentaje(porcentaje1);
			fmatftBaremoOperaciones1.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones1.setActivo("S");
			guardar(fmatftBaremoOperaciones1);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones2 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones2.setDesde(desde2);
			fmatftBaremoOperaciones2.setHasta(hasta2);
			fmatftBaremoOperaciones2.setPorcentaje(porcentaje2);
			fmatftBaremoOperaciones2.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones2.setActivo("S");
			guardar(fmatftBaremoOperaciones2);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones3 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones3.setDesde(desde3);
			fmatftBaremoOperaciones3.setHasta(hasta3);
			fmatftBaremoOperaciones3.setPorcentaje(porcentaje3);
			fmatftBaremoOperaciones3.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones3.setActivo("S");
			guardar(fmatftBaremoOperaciones3);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones4 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones4.setDesde(desde4);
			fmatftBaremoOperaciones4.setHasta(hasta4);
			fmatftBaremoOperaciones4.setPorcentaje(porcentaje4);
			fmatftBaremoOperaciones4.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones4.setActivo("S");
			guardar(fmatftBaremoOperaciones4);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones5 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones5.setDesde(desde5);
			fmatftBaremoOperaciones5.setHasta(hasta5);
			fmatftBaremoOperaciones5.setPorcentaje(porcentaje5);
			fmatftBaremoOperaciones5.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones5.setActivo("S");
			guardar(fmatftBaremoOperaciones5);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones6 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones6.setDesde(desde6);
			fmatftBaremoOperaciones6.setHasta(hasta6);
			fmatftBaremoOperaciones6.setPorcentaje(porcentaje6);
			fmatftBaremoOperaciones6.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones6.setActivo("S");
			guardar(fmatftBaremoOperaciones6);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones7 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones7.setDesde(desde7);
			fmatftBaremoOperaciones7.setHasta(hasta7);
			fmatftBaremoOperaciones7.setPorcentaje(porcentaje7);
			fmatftBaremoOperaciones7.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones7.setActivo("S");
			guardar(fmatftBaremoOperaciones7);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones8 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones8.setDesde(desde8);
			fmatftBaremoOperaciones8.setHasta(hasta8);
			fmatftBaremoOperaciones8.setPorcentaje(porcentaje8);
			fmatftBaremoOperaciones8.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones8.setActivo("S");
			guardar(fmatftBaremoOperaciones8);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones9 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones9.setDesde(desde9);
			fmatftBaremoOperaciones9.setHasta(hasta9);
			fmatftBaremoOperaciones9.setPorcentaje(porcentaje9);
			fmatftBaremoOperaciones9.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones9.setActivo("S");
			guardar(fmatftBaremoOperaciones9);
			
			FmatftBaremoOperaciones fmatftBaremoOperaciones10 = new FmatftBaremoOperaciones();
			fmatftBaremoOperaciones10.setDesde(desde10);
			fmatftBaremoOperaciones10.setHasta(hasta10);
			fmatftBaremoOperaciones10.setPorcentaje(porcentaje10);
			fmatftBaremoOperaciones10.setPeriodo(periodoAnioMes);
			fmatftBaremoOperaciones10.setActivo("S");
			guardar(fmatftBaremoOperaciones10);
			
		} catch (Exception e) {
			log.error("Error al guardar guardarBaremoOperaciones",e);
			throw new FinanMadridException("error.general", "Al guardar guardarBaremoOperaciones");
		}
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#guardarBaremoLocalizadores(java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void guardarBaremoLocalizadores(
			Double desde1,
			Double desde2,
			Double desde3,
			Double desde4,
			Double desde5,
			
			Double hasta1,
			Double hasta2,
			Double hasta3,
			Double hasta4,
			Double hasta5,
			
			Double porcentaje1,
			Double porcentaje2,
			Double porcentaje3,
			Double porcentaje4,
			Double porcentaje5
			
	) throws FinanMadridException {
		log.debug("Guardando guardarBaremoLocalizadores...");
		try {
		
			Long periodoAnioMes = Long.parseLong(Parser.mkAnioMes(new Date()));

			Long nuevoPeriodo = getMaxID(FmatftBaremoLocalizadores.class, "periodo");

			List<FmatftBaremoLocalizadores> fmatftBaremoLocalizadoresList = (List<FmatftBaremoLocalizadores>) findByProperties(FmatftBaremoLocalizadores.class, "periodo < ? ", nuevoPeriodo);
			for (FmatftBaremoLocalizadores fmatftBaremoLocalizadores : fmatftBaremoLocalizadoresList) {
				fmatftBaremoLocalizadores.setActivo("N");
				guardar(fmatftBaremoLocalizadores);
			}
			
			FmatftBaremoLocalizadores fmatftBaremoLocalizadores1 = new FmatftBaremoLocalizadores();
			fmatftBaremoLocalizadores1.setDesde(desde1);
			fmatftBaremoLocalizadores1.setHasta(hasta1);
			fmatftBaremoLocalizadores1.setPorcentaje(porcentaje1);
			fmatftBaremoLocalizadores1.setPeriodo(periodoAnioMes);
			fmatftBaremoLocalizadores1.setActivo("S");
			guardar(fmatftBaremoLocalizadores1);
			
			FmatftBaremoLocalizadores fmatftBaremoLocalizadores2 = new FmatftBaremoLocalizadores();
			fmatftBaremoLocalizadores2.setDesde(desde2);
			fmatftBaremoLocalizadores2.setHasta(hasta2);
			fmatftBaremoLocalizadores2.setPorcentaje(porcentaje2);
			fmatftBaremoLocalizadores2.setPeriodo(periodoAnioMes);
			fmatftBaremoLocalizadores2.setActivo("S");
			guardar(fmatftBaremoLocalizadores2);
			
			FmatftBaremoLocalizadores fmatftBaremoLocalizadores3 = new FmatftBaremoLocalizadores();
			fmatftBaremoLocalizadores3.setDesde(desde3);
			fmatftBaremoLocalizadores3.setHasta(hasta3);
			fmatftBaremoLocalizadores3.setPorcentaje(porcentaje3);
			fmatftBaremoLocalizadores3.setPeriodo(periodoAnioMes);
			fmatftBaremoLocalizadores3.setActivo("S");
			guardar(fmatftBaremoLocalizadores3);
			
			FmatftBaremoLocalizadores fmatftBaremoLocalizadores4 = new FmatftBaremoLocalizadores();
			fmatftBaremoLocalizadores4.setDesde(desde4);
			fmatftBaremoLocalizadores4.setHasta(hasta4);
			fmatftBaremoLocalizadores4.setPorcentaje(porcentaje4);
			fmatftBaremoLocalizadores4.setPeriodo(periodoAnioMes);
			fmatftBaremoLocalizadores4.setActivo("S");
			guardar(fmatftBaremoLocalizadores4);
			
			FmatftBaremoLocalizadores fmatftBaremoLocalizadores5 = new FmatftBaremoLocalizadores();
			fmatftBaremoLocalizadores5.setDesde(desde5);
			fmatftBaremoLocalizadores5.setHasta(hasta5);
			fmatftBaremoLocalizadores5.setPorcentaje(porcentaje5);
			fmatftBaremoLocalizadores5.setPeriodo(periodoAnioMes);
			fmatftBaremoLocalizadores5.setActivo("S");
			guardar(fmatftBaremoLocalizadores5);
			
		} catch (Exception e) {
			log.error("Error al guardarBaremoLocalizadores",e);
			throw new FinanMadridException("error.general", "Al guardar guardarBaremoLocalizadores");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#guardarBaremoPorcentaje(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public void guardarBaremoPorcentaje(
			String oficina1,
			String oficina2,
			String oficina3,
			String oficina4,
			String oficina5,
			String oficina6,
			String oficina7,
			
			Double porcentaje1,
			Double porcentaje2,
			Double porcentaje3,
			Double porcentaje4,
			Double porcentaje5,
			Double porcentaje6,
			Double porcentaje7
			
	) throws FinanMadridException {
		log.debug("Guardando guardarBaremoPorcentaje...");
		try {
		
			Long periodoAnioMes = Long.parseLong(Parser.mkAnioMes(new Date()));

			Long nuevoPeriodo = getMaxID(FmatftBaremoPorcentaje.class, "periodo");

			List<FmatftBaremoPorcentaje> fmatftBaremoPorcentajeList = (List<FmatftBaremoPorcentaje>) findByProperties(FmatftBaremoPorcentaje.class, "periodo < ? ", nuevoPeriodo);
			for (FmatftBaremoPorcentaje fmatftBaremoPorcentaje : fmatftBaremoPorcentajeList) {
				fmatftBaremoPorcentaje.setActivo("N");
				guardar(fmatftBaremoPorcentaje);
			}
			
			FmatftBaremoPorcentaje fmatftBaremoPorcentaje = new FmatftBaremoPorcentaje();
			fmatftBaremoPorcentaje.setActivo("S");
			fmatftBaremoPorcentaje.setPeriodo(periodoAnioMes);
			fmatftBaremoPorcentaje.setPorcentaje(porcentaje1);
			fmatftBaremoPorcentaje.setOficina(oficina1);
			guardar(fmatftBaremoPorcentaje);
			
			FmatftBaremoPorcentaje fmatftBaremoPorcentaje2 = new FmatftBaremoPorcentaje();
			fmatftBaremoPorcentaje2.setActivo("S");
			fmatftBaremoPorcentaje2.setPeriodo(periodoAnioMes);
			fmatftBaremoPorcentaje2.setPorcentaje(porcentaje2);
			fmatftBaremoPorcentaje2.setOficina(oficina2);
			guardar(fmatftBaremoPorcentaje2);

			FmatftBaremoPorcentaje fmatftBaremoPorcentaje3 = new FmatftBaremoPorcentaje();
			fmatftBaremoPorcentaje3.setActivo("S");
			fmatftBaremoPorcentaje3.setPeriodo(periodoAnioMes);
			fmatftBaremoPorcentaje3.setPorcentaje(porcentaje3);
			fmatftBaremoPorcentaje3.setOficina(oficina3);
			guardar(fmatftBaremoPorcentaje3);
			
			FmatftBaremoPorcentaje fmatftBaremoPorcentaje4 = new FmatftBaremoPorcentaje();
			fmatftBaremoPorcentaje4.setActivo("S");
			fmatftBaremoPorcentaje4.setPeriodo(periodoAnioMes);
			fmatftBaremoPorcentaje4.setPorcentaje(porcentaje4);
			fmatftBaremoPorcentaje4.setOficina(oficina4);
			guardar(fmatftBaremoPorcentaje4);
			
			FmatftBaremoPorcentaje fmatftBaremoPorcentaje5 = new FmatftBaremoPorcentaje();
			fmatftBaremoPorcentaje5.setActivo("S");
			fmatftBaremoPorcentaje5.setPeriodo(periodoAnioMes);
			fmatftBaremoPorcentaje5.setPorcentaje(porcentaje5);
			fmatftBaremoPorcentaje5.setOficina(oficina5);
			guardar(fmatftBaremoPorcentaje5);
			
			FmatftBaremoPorcentaje fmatftBaremoPorcentaje6 = new FmatftBaremoPorcentaje();
			fmatftBaremoPorcentaje6.setActivo("S");
			fmatftBaremoPorcentaje6.setPeriodo(periodoAnioMes);
			fmatftBaremoPorcentaje6.setPorcentaje(porcentaje6);
			fmatftBaremoPorcentaje6.setOficina(oficina6);
			guardar(fmatftBaremoPorcentaje6);
			
			FmatftBaremoPorcentaje fmatftBaremoPorcentaje7 = new FmatftBaremoPorcentaje();
			fmatftBaremoPorcentaje7.setActivo("S");
			fmatftBaremoPorcentaje7.setPeriodo(periodoAnioMes);
			fmatftBaremoPorcentaje7.setPorcentaje(porcentaje7);
			fmatftBaremoPorcentaje7.setOficina(oficina7);
			guardar(fmatftBaremoPorcentaje7);
			
			
		} catch (Exception e) {
			log.error("Error al guardarBaremoPorcentaje",e);
			throw new FinanMadridException("error.general", "Al guardar guardarBaremoPorcentaje");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#guardarBaremoCoordina(java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public void guardarBaremoCoordina(
			Double PorcentajePenetracion1,
			Double PorcentajePenetracion2,
			Double PorcentajePenetracion3,
			Double PorcentajePenetracion4,
			Double PorcentajePenetracion5,
			
			Double PorcentajePenetracionB1,
			Double PorcentajePenetracionB2,
			Double PorcentajePenetracionB3,
			Double PorcentajePenetracionB4,
			Double PorcentajePenetracionB5,
			
			Double incentivoTrimestral1,
			Double incentivoTrimestral2,
			Double incentivoTrimestral3,
			Double incentivoTrimestral4,
			Double incentivoTrimestral5,
			
			Double gasolina1,
			Double gasolina2,
			Double gasolina3,
			Double gasolina4,
			Double gasolina5
					
	) throws FinanMadridException {
		log.debug("Guardando guardarBaremoCoordina...");
		try {
			Long periodoAnioMes = Long.parseLong(Parser.mkAnioMes(new Date()));
			Long nuevoPeriodo = getMaxID(FmatftBaremoCoordinadores.class, "periodo");

			List<FmatftBaremoCoordinadores> fmatftBaremoCoordinadoresList = (List<FmatftBaremoCoordinadores>) findByProperties(FmatftBaremoCoordinadores.class, "periodo < ? ", nuevoPeriodo);
			for (FmatftBaremoCoordinadores fmatftBaremoCoordinadores : fmatftBaremoCoordinadoresList) {
				fmatftBaremoCoordinadores.setActivo("N");
				guardar(fmatftBaremoCoordinadores);
			}
			
			FmatftBaremoCoordinadores fmatftBaremoCoordinadores = new FmatftBaremoCoordinadores();
			fmatftBaremoCoordinadores.setActivo("S");
			fmatftBaremoCoordinadores.setPeriodo(periodoAnioMes);
			fmatftBaremoCoordinadores.setPorcentajePenetracion(PorcentajePenetracion1);
			fmatftBaremoCoordinadores.setPorcentajePenetracion2(PorcentajePenetracionB1);
			fmatftBaremoCoordinadores.setIncentivoTrimestral(incentivoTrimestral1);
			fmatftBaremoCoordinadores.setGasolinaMes(gasolina1);
			guardar(fmatftBaremoCoordinadores);
			
			FmatftBaremoCoordinadores fmatftBaremoCoordinadores2 = new FmatftBaremoCoordinadores();
			fmatftBaremoCoordinadores2.setActivo("S");
			fmatftBaremoCoordinadores2.setPeriodo(periodoAnioMes);
			fmatftBaremoCoordinadores2.setPorcentajePenetracion(PorcentajePenetracion2);
			fmatftBaremoCoordinadores2.setPorcentajePenetracion2(PorcentajePenetracionB2);
			fmatftBaremoCoordinadores2.setIncentivoTrimestral(incentivoTrimestral2);
			fmatftBaremoCoordinadores2.setGasolinaMes(gasolina2);
			guardar(fmatftBaremoCoordinadores2);

			FmatftBaremoCoordinadores fmatftBaremoCoordinadores3 = new FmatftBaremoCoordinadores();
			fmatftBaremoCoordinadores3.setActivo("S");
			fmatftBaremoCoordinadores3.setPeriodo(periodoAnioMes);
			fmatftBaremoCoordinadores3.setPorcentajePenetracion(PorcentajePenetracion3);
			fmatftBaremoCoordinadores3.setPorcentajePenetracion2(PorcentajePenetracionB3);
			fmatftBaremoCoordinadores3.setIncentivoTrimestral(incentivoTrimestral3);
			fmatftBaremoCoordinadores3.setGasolinaMes(gasolina3);
			guardar(fmatftBaremoCoordinadores3);
			
			FmatftBaremoCoordinadores fmatftBaremoCoordinadores4 = new FmatftBaremoCoordinadores();
			fmatftBaremoCoordinadores4.setActivo("S");
			fmatftBaremoCoordinadores4.setPeriodo(periodoAnioMes);
			fmatftBaremoCoordinadores4.setPorcentajePenetracion(PorcentajePenetracion4);
			fmatftBaremoCoordinadores4.setPorcentajePenetracion2(PorcentajePenetracionB4);
			fmatftBaremoCoordinadores4.setIncentivoTrimestral(incentivoTrimestral4);
			fmatftBaremoCoordinadores4.setGasolinaMes(gasolina4);
			guardar(fmatftBaremoCoordinadores4);
			
			FmatftBaremoCoordinadores fmatftBaremoCoordinadores5 = new FmatftBaremoCoordinadores();
			fmatftBaremoCoordinadores5.setActivo("S");
			fmatftBaremoCoordinadores5.setPeriodo(periodoAnioMes);
			fmatftBaremoCoordinadores5.setPorcentajePenetracion(PorcentajePenetracion5);
			fmatftBaremoCoordinadores5.setPorcentajePenetracion2(PorcentajePenetracionB5);
			fmatftBaremoCoordinadores5.setIncentivoTrimestral(incentivoTrimestral5);
			fmatftBaremoCoordinadores5.setGasolinaMes(gasolina5);
			guardar(fmatftBaremoCoordinadores5);
		
			
		} catch (Exception e) {
			log.error("Error al guardarBaremoPorcentaje",e);
			throw new FinanMadridException("error.general", "Al guardar guardarBaremoPorcentaje");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#guardarBaremoDirect(java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public void guardarBaremoDirect(
			Double PorcentajePenetracion1,
			Double PorcentajePenetracion2,
			Double PorcentajePenetracion3,
			Double PorcentajePenetracion4,
			
			Double PorcentajePenetracionB1,
			Double PorcentajePenetracionB2,
			Double PorcentajePenetracionB3,
			Double PorcentajePenetracionB4,
			
			Double incentivoTrimestral1,
			Double incentivoTrimestral2,
			Double incentivoTrimestral3,
			Double incentivoTrimestral4,
			
			Double gasolina1,
			Double gasolina2,
			Double gasolina3,
			Double gasolina4
					
	) throws FinanMadridException {
		log.debug("Guardando guardarBaremoDirect...");
		try {

			Long nuevoPeriodo = getMaxID(FmatftBaremoDirectores.class, "periodo");
			Long periodoAnioMes = Long.parseLong(Parser.mkAnioMes(new Date()));

			List<FmatftBaremoDirectores> fmatftBaremoDirectoresList = (List<FmatftBaremoDirectores>) findByProperties(FmatftBaremoDirectores.class, "periodo < ? ", nuevoPeriodo);
			for (FmatftBaremoDirectores fmatftBaremoDirectores : fmatftBaremoDirectoresList) {
				fmatftBaremoDirectores.setActivo("N");
				guardar(fmatftBaremoDirectores);
			}
			
			FmatftBaremoDirectores fmatftBaremoDirectores = new FmatftBaremoDirectores();
			fmatftBaremoDirectores.setActivo("S");
			fmatftBaremoDirectores.setPeriodo(periodoAnioMes);
			fmatftBaremoDirectores.setPorcentajePenetracion(PorcentajePenetracion1);
			fmatftBaremoDirectores.setPorcentajePenetracion2(PorcentajePenetracionB1);
			fmatftBaremoDirectores.setIncentivoTrimestral(incentivoTrimestral1);
			fmatftBaremoDirectores.setGasolinaMes(gasolina1);
			guardar(fmatftBaremoDirectores);
			
			FmatftBaremoDirectores fmatftBaremoDirectores2 = new FmatftBaremoDirectores();
			fmatftBaremoDirectores2.setActivo("S");
			fmatftBaremoDirectores2.setPeriodo(periodoAnioMes);
			fmatftBaremoDirectores2.setPorcentajePenetracion(PorcentajePenetracion2);
			fmatftBaremoDirectores2.setPorcentajePenetracion2(PorcentajePenetracionB2);
			fmatftBaremoDirectores2.setIncentivoTrimestral(incentivoTrimestral2);
			fmatftBaremoDirectores2.setGasolinaMes(gasolina2);
			guardar(fmatftBaremoDirectores2);

			FmatftBaremoDirectores fmatftBaremoDirectores3 = new FmatftBaremoDirectores();
			fmatftBaremoDirectores3.setActivo("S");
			fmatftBaremoDirectores3.setPeriodo(periodoAnioMes);
			fmatftBaremoDirectores3.setPorcentajePenetracion(PorcentajePenetracion3);
			fmatftBaremoDirectores3.setPorcentajePenetracion2(PorcentajePenetracionB3);
			fmatftBaremoDirectores3.setIncentivoTrimestral(incentivoTrimestral3);
			fmatftBaremoDirectores3.setGasolinaMes(gasolina3);
			guardar(fmatftBaremoDirectores3);
			
			FmatftBaremoDirectores fmatftBaremoDirectores4 = new FmatftBaremoDirectores();
			fmatftBaremoDirectores4.setActivo("S");
			fmatftBaremoDirectores4.setPeriodo(periodoAnioMes);
			fmatftBaremoDirectores4.setPorcentajePenetracion(PorcentajePenetracion4);
			fmatftBaremoDirectores4.setPorcentajePenetracion2(PorcentajePenetracionB4);
			fmatftBaremoDirectores4.setIncentivoTrimestral(incentivoTrimestral4);
			fmatftBaremoDirectores4.setGasolinaMes(gasolina4);
			guardar(fmatftBaremoDirectores4);
			
		} catch (Exception e) {
			log.error("Error al guardarBaremoDirect",e);
			throw new FinanMadridException("error.general", "Al guardar guardarBaremoDirect");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#guardarBaremoBaremoGarantiaEstetica(java.lang.Long, java.lang.Double, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void guardarBaremoBaremoGarantiaEstetica(Long nuevoPeriodo, Double asesores, Double coordinadores)throws FinanMadridException {
		log.debug("Guardando guardarBaremoBaremoGarantiaEstetica...");
		
		Long periodoAnioMes = Long.parseLong(Parser.mkAnioMes(new Date()));

		try {
			List<FmatftBaremoGarantiaEst> fmatftBaremoGarantiaEstList = (List<FmatftBaremoGarantiaEst>) findByProperties(FmatftBaremoGarantiaEst.class, "periodo < ? ", nuevoPeriodo);
			for (FmatftBaremoGarantiaEst fmatftBaremoGarantiaEst : fmatftBaremoGarantiaEstList) {
				fmatftBaremoGarantiaEst.setActivo("N");
				guardar(fmatftBaremoGarantiaEst);
			}
	
			FmatftBaremoGarantiaEst fmatftBaremoGarantiaEst1 = new FmatftBaremoGarantiaEst();
			fmatftBaremoGarantiaEst1.setAsesores(asesores);
			fmatftBaremoGarantiaEst1.setCoordinadores(coordinadores);
			fmatftBaremoGarantiaEst1.setPeriodo(periodoAnioMes);
			fmatftBaremoGarantiaEst1.setActivo("S");
			guardar(fmatftBaremoGarantiaEst1);
		
		} catch (Exception e) {
			log.error("Error al guardarBaremoBaremoGarantiaEstetica",e);
			throw new FinanMadridException("error.general", "Al guardarBaremoBaremoGarantiaEstetica");
		}
	}
	
	@Override
	public void guardarBaremoBaremoBeneficia() throws FinanMadridException {
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarBaremoImporteFinanciado()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<FmatftBaremoImporteFinan> consultarBaremoImporteFinanciado() throws FinanMadridException {
		List<FmatftBaremoImporteFinan> fmatftBaremoImporteFinanList = (List<FmatftBaremoImporteFinan>) findByProperties(FmatftBaremoImporteFinan.class, "idImporteFinan  <> ? and activo = 'S' ", 0L);
		return fmatftBaremoImporteFinanList;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarBaremoOperaciones()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<FmatftBaremoOperaciones> consultarBaremoOperaciones() throws FinanMadridException {
		List<FmatftBaremoOperaciones> fmatftBaremoOperacionesList = (List<FmatftBaremoOperaciones>) findByProperties(FmatftBaremoOperaciones.class, "idOperaciones  <> ? and activo = 'S' ", 0L);
		return fmatftBaremoOperacionesList;
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarBaremoLocalizadores()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<FmatftBaremoLocalizadores> consultarBaremoLocalizadores() throws FinanMadridException {
		List<FmatftBaremoLocalizadores> fmatftBaremoLoList = (List<FmatftBaremoLocalizadores>) findByProperties(FmatftBaremoLocalizadores.class, "idLocalizadores  <> ? and activo = 'S' ", 0L);
		return fmatftBaremoLoList;		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarBaremoGarantiaEstetica()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<FmatftBaremoGarantiaEst> consultarBaremoGarantiaEstetica() throws FinanMadridException {
		List<FmatftBaremoGarantiaEst> fmatftBaremoGarantiaList = (List<FmatftBaremoGarantiaEst>) findByProperties(FmatftBaremoGarantiaEst.class, "idGarantiaEst  <> ? and activo = 'S' ", 0L);
		return fmatftBaremoGarantiaList;		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarBaremoCoordina()
	 */
	@SuppressWarnings("unchecked")
	public List<FmatftBaremoCoordinadores> consultarBaremoCoordina() throws FinanMadridException {
		List<FmatftBaremoCoordinadores> fmatftBaremoCoordinadoresList = (List<FmatftBaremoCoordinadores>) findByProperties(FmatftBaremoCoordinadores.class, "idBaremoCoordinadores  <> ? and activo = 'S' ", 0L);
		return fmatftBaremoCoordinadoresList;		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarBaremoDirect()
	 */
	@SuppressWarnings("unchecked")
	public List<FmatftBaremoDirectores> consultarBaremoDirect() throws FinanMadridException {
		List<FmatftBaremoDirectores> fmatftBaremoDirectoresList = (List<FmatftBaremoDirectores>) findByProperties(FmatftBaremoDirectores.class, "idBaremoDirectores  <> ? and activo = 'S' ", 0L);
		return fmatftBaremoDirectoresList;		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarBaremoPorcentaje()
	 */
	@SuppressWarnings("unchecked")
	public List<FmatftBaremoPorcentaje> consultarBaremoPorcentaje() throws FinanMadridException {
		List<FmatftBaremoPorcentaje> fmatftBaremoPorcentajeList = (List<FmatftBaremoPorcentaje>) findByProperties(FmatftBaremoPorcentaje.class, "idOficinasPorcentaje  <> ? and activo = 'S' ", 0L);
		return fmatftBaremoPorcentajeList;		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarPresupuesto(java.lang.String, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarPresupuesto(String oficina,Double presupuestoDato) throws FinanMadridException {
		List<FmatftBaremoPorcentaje> fmatftBaremoImporteFinanLista = (List<FmatftBaremoPorcentaje>) 
		findByProperties(FmatftBaremoPorcentaje.class, "activo = 'S'  and oficina = ?  ",oficina);
		Double complemento = 0.0;
		for (FmatftBaremoPorcentaje element : fmatftBaremoImporteFinanLista) {
				complemento = element.getPorcentaje()*presupuestoDato;
		}
		if("OFICINA MULTIOF".equals(oficina)){
			complemento = 0.0;
		}
		
		return complemento;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarPenetracion(java.lang.Double, java.lang.Double)
	 */
	public Double consultarPenetracion(String oficina, Double presupuestoConsulta, Double real) throws FinanMadridException {
			if("OFICINA MULTIOF".equals(oficina)){
				return 0.0;
			}else{
				Double penetracion = (real/presupuestoConsulta)*(100);
				return Parser.round2(penetracion);
			}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoEsteticaCoordinador(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoEsteticaCoordinador(Long numeroGarantiaEstetica){
		Double monto = 0.0;
		List<FmatftBaremoGarantiaEst> fmatftBaremoGarantiaEstLista = (List<FmatftBaremoGarantiaEst>) 
		findByProperties(FmatftBaremoGarantiaEst.class, "activo = 'S'  and idGarantiaEst <> ?  order by idGarantiaEst asc ",0L);
		for (FmatftBaremoGarantiaEst element : fmatftBaremoGarantiaEstLista) {
			monto = element.getCoordinadores()*numeroGarantiaEstetica;
		}
		return monto;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoGasolina(java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoGasolina(Double penetracion){
		List<FmatftBaremoCoordinadores> fmatftBaremoImporteFinanLista = (List<FmatftBaremoCoordinadores>) 
		findByProperties(FmatftBaremoCoordinadores.class, "activo = 'S'  and idBaremoCoordinadores <> ?  order by idBaremoCoordinadores asc ",0L);
		Double complemento = 0.0;
		penetracion = Parser.round2(penetracion);
		
		for (FmatftBaremoCoordinadores element : fmatftBaremoImporteFinanLista) {

			if((penetracion) >= element.getPorcentajePenetracion() && (penetracion) < element.getPorcentajePenetracion2()){
				complemento = element.getGasolinaMes();
			}
		}	
		return complemento;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoGasolinaDirector(java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoGasolinaDirector(Double penetracion){
		List<FmatftBaremoDirectores> fmatftFmatftBaremoDirectoresLista = (List<FmatftBaremoDirectores>) 
		findByProperties(FmatftBaremoDirectores.class, "activo = 'S'  and idBaremoDirectores <> ?  order by idBaremoDirectores asc ",0L);
		Double complemento = 0.0;
		penetracion = Parser.round2(penetracion);

		for (FmatftBaremoDirectores element : fmatftFmatftBaremoDirectoresLista) {

			if((penetracion) >= element.getPorcentajePenetracion() && (penetracion) < element.getPorcentajePenetracion2()){
				complemento = element.getGasolinaMes();
			}				
		}
		return complemento;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoTrimestreCoordinador(java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoTrimestreCoordinador(Double penetracion){
		List<FmatftBaremoCoordinadores> fmatftBaremoImporteFinanLista = (List<FmatftBaremoCoordinadores>) 
		findByProperties(FmatftBaremoCoordinadores.class, "activo = 'S'  and idBaremoCoordinadores <> ?  order by idBaremoCoordinadores asc ",0L);
		Double complemento = 0.0;
		penetracion = Parser.round2(penetracion);
		
		for (FmatftBaremoCoordinadores element : fmatftBaremoImporteFinanLista) {

			if((penetracion) >= element.getPorcentajePenetracion() && (penetracion) < element.getPorcentajePenetracion2()){
				complemento = element.getIncentivoTrimestral();
			}
		}	
		return complemento;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.BaremoComisionistasService#consultarCalculoTrimestreDirector(java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public Double consultarCalculoTrimestreDirector(Double penetracion){
		List<FmatftBaremoDirectores> fmatftFmatftBaremoDirectoresLista = (List<FmatftBaremoDirectores>) 
		findByProperties(FmatftBaremoDirectores.class, "activo = 'S'  and idBaremoDirectores <> ?  order by idBaremoDirectores asc ",0L);
		Double complemento = 0.0;
		penetracion = Parser.round2(penetracion);

		for (FmatftBaremoDirectores element : fmatftFmatftBaremoDirectoresLista) {

			if((penetracion) >= element.getPorcentajePenetracion() && (penetracion) < element.getPorcentajePenetracion2()){
				complemento = element.getIncentivoTrimestral();
			}				
		}
		return complemento;
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	@Override
	public void consultarBaremoBeneficia() throws FinanMadridException {
		// TODO Auto-generated method stub
		
	}

	
	
}
