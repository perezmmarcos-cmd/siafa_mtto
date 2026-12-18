package finanmadrid.dominio.comisionistas;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatftBaremoCoordinadores;
import finanmadrid.persistencia.pojo.FmatftBaremoDirectores;
import finanmadrid.persistencia.pojo.FmatftBaremoGarantiaEst;
import finanmadrid.persistencia.pojo.FmatftBaremoImporteFinan;
import finanmadrid.persistencia.pojo.FmatftBaremoLocalizadores;
import finanmadrid.persistencia.pojo.FmatftBaremoOperaciones;
import finanmadrid.persistencia.pojo.FmatftBaremoPorcentaje;

public interface BaremoComisionistasService {
	
	/**
	 * 
	 * @param penetracion
	 * @return
	 */
	public Double consultarCalculoTrimestreCoordinador(Double penetracion)throws FinanMadridException;
	
	/**
	 * 
	 * @param penetracion
	 * @return
	 */
	public Double consultarCalculoTrimestreDirector(Double penetracion)throws FinanMadridException;
	
	/**
	 * 
	 * @param montoFinanciado
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalculoComplementoSueldo(Double montoFinanciado)throws FinanMadridException;
	/**
	 * 
	 * @param numeroLocalizadores
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalculoLocalizadores(Long numeroLocalizadores)throws FinanMadridException;
	/**
	 * 
	 * @param montoFinanciado
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarComisionMontoFinanciado(Double montoFinanciado)throws FinanMadridException;
	/**
	 * 
	 * @param numeroGarantiaEstetica
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalculoEsteticaAsesor(Long numeroGarantiaEstetica)throws FinanMadridException;
	/**
	 * 
	 * @param numeroGarantiaEstetica
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalculoEsteticaCoordinador(Long numeroGarantiaEstetica)throws FinanMadridException;
	/**
	 * 
	 * @param montoFinanciado
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarGasolina(Double montoFinanciado)throws FinanMadridException;
	/**
	 * 
	 * @param numeroOperaciones
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalculoBonoXOperaciones(Long numeroOperaciones)throws FinanMadridException;
	/**
	 * 
	 * @param montoFinanciado
	 * @param numeroLocalizadores
	 * @param numeroGarantiaEstetica
	 * @param numeroOperaciones
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalculoTotalIncentivo(Double montoFinanciado, Long numeroLocalizadores, Long numeroGarantiaEstetica, Long numeroOperaciones)throws FinanMadridException;
	
	
	/**
	 * 
	 * @param nuevoPeriodo
	 * @param nuevoIdImporteFinan
	 * @param desde1
	 * @param desde2
	 * @param desde3
	 * @param desde4
	 * @param desde5
	 * @param desde6
	 * @param desde7
	 * @param desde8
	 * @param desde9
	 * @param hasta1
	 * @param hasta2
	 * @param hasta3
	 * @param hasta4
	 * @param hasta5
	 * @param hasta6
	 * @param hasta7
	 * @param hasta8
	 * @param hasta9
	 * @param porcentaje1
	 * @param porcentaje2
	 * @param porcentaje3
	 * @param porcentaje4
	 * @param porcentaje5
	 * @param porcentaje6
	 * @param porcentaje7
	 * @param porcentaje8
	 * @param porcentaje9
	 * @param sueldoFijoA1
	 * @param sueldoFijoA2
	 * @param sueldoFijoA3
	 * @param sueldoFijoA4
	 * @param sueldoFijoA5
	 * @param sueldoFijoA6
	 * @param sueldoFijoA7
	 * @param sueldoFijoA8
	 * @param sueldoFijoA9
	 * @param sueldoFijoB1
	 * @param sueldoFijoB2
	 * @param sueldoFijoB3
	 * @param sueldoFijoB4
	 * @param sueldoFijoB5
	 * @param sueldoFijoB6
	 * @param sueldoFijoB7
	 * @param sueldoFijoB8
	 * @param sueldoFijoB9
	 * @param complemento1
	 * @param complemento2
	 * @param complemento3
	 * @param complemento4
	 * @param complemento5
	 * @param complemento6
	 * @param complemento7
	 * @param complemento8
	 * @param complemento9
	 * @param gasolina1
	 * @param gasolina2
	 * @param gasolina3
	 * @param gasolina4
	 * @param gasolina5
	 * @param gasolina6
	 * @param gasolina7
	 * @param gasolina8
	 * @param gasolina9
	 * @throws FinanMadridException
	 */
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
	)throws FinanMadridException;
	/**
	 * 
	 * @param desde1
	 * @param desde2
	 * @param desde3
	 * @param desde4
	 * @param desde5
	 * @param desde6
	 * @param desde7
	 * @param desde8
	 * @param desde9
	 * @param desde10
	 * @param hasta1
	 * @param hasta2
	 * @param hasta3
	 * @param hasta4
	 * @param hasta5
	 * @param hasta6
	 * @param hasta7
	 * @param hasta8
	 * @param hasta9
	 * @param hasta10
	 * @param porcentaje1
	 * @param porcentaje2
	 * @param porcentaje3
	 * @param porcentaje4
	 * @param porcentaje5
	 * @param porcentaje6
	 * @param porcentaje7
	 * @param porcentaje8
	 * @param porcentaje9
	 * @param porcentaje10
	 * @throws FinanMadridException
	 */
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
	)throws FinanMadridException;
	/**
	 * 
	 * @param desde1
	 * @param desde2
	 * @param desde3
	 * @param desde4
	 * @param desde5
	 * @param hasta1
	 * @param hasta2
	 * @param hasta3
	 * @param hasta4
	 * @param hasta5
	 * @param porcentaje1
	 * @param porcentaje2
	 * @param porcentaje3
	 * @param porcentaje4
	 * @param porcentaje5
	 * @throws FinanMadridException
	 */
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
			
	
	)throws FinanMadridException;
	/**
	 * 
	 * @param nuevoPeriodo
	 * @param asesores
	 * @param coordinadores
	 * @throws FinanMadridException
	 */
	public void guardarBaremoBaremoGarantiaEstetica(Long nuevoPeriodo, Double asesores, Double coordinadores)throws FinanMadridException;
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void guardarBaremoBaremoBeneficia()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftBaremoImporteFinan> consultarBaremoImporteFinanciado() throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftBaremoOperaciones> consultarBaremoOperaciones() throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftBaremoLocalizadores> consultarBaremoLocalizadores() throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftBaremoGarantiaEst> consultarBaremoGarantiaEstetica() throws FinanMadridException;
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void consultarBaremoBeneficia() throws FinanMadridException;
	/**
	 * 
	 * @param oficina
	 * @param presupuestoDato
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarPresupuesto(String oficina,Double presupuestoDato) throws FinanMadridException;
	/**
	 * 
	 * @param presupuestoConsulta
	 * @param real
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarPenetracion(String oficina, Double presupuestoConsulta, Double real) throws FinanMadridException;
	/**
	 * 
	 * @param penetracion
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalculoGasolina(Double penetracion) throws FinanMadridException;
	/**
	 * 
	 * @param penetracion
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalculoGasolinaDirector(Double penetracion) throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftBaremoCoordinadores> consultarBaremoCoordina() throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftBaremoDirectores> consultarBaremoDirect() throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftBaremoPorcentaje> consultarBaremoPorcentaje() throws FinanMadridException;
	/**
	 * 
	 * @param oficina1
	 * @param oficina2
	 * @param oficina3
	 * @param oficina4
	 * @param oficina5
	 * @param oficina6
	 * @param oficina7
	 * @param porcentaje1
	 * @param porcentaje2
	 * @param porcentaje3
	 * @param porcentaje4
	 * @param porcentaje5
	 * @param porcentaje6
	 * @param porcentaje7
	 * @throws FinanMadridException
	 */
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
			
	) throws FinanMadridException;
	
	/**
	 * 
	 * @param PorcentajePenetracion1
	 * @param PorcentajePenetracion2
	 * @param PorcentajePenetracion3
	 * @param PorcentajePenetracion4
	 * @param PorcentajePenetracion5
	 * @param PorcentajePenetracionB1
	 * @param PorcentajePenetracionB2
	 * @param PorcentajePenetracionB3
	 * @param PorcentajePenetracionB4
	 * @param PorcentajePenetracionB5
	 * @param incentivoTrimestral1
	 * @param incentivoTrimestral2
	 * @param incentivoTrimestral3
	 * @param incentivoTrimestral4
	 * @param incentivoTrimestral5
	 * @param gasolina1
	 * @param gasolina2
	 * @param gasolina3
	 * @param gasolina4
	 * @param gasolina5
	 * @throws FinanMadridException
	 */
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
					
	) throws FinanMadridException;
	
	/**
	 * 
	 * @param PorcentajePenetracion1
	 * @param PorcentajePenetracion2
	 * @param PorcentajePenetracion3
	 * @param PorcentajePenetracion4
	 * @param PorcentajePenetracionB1
	 * @param PorcentajePenetracionB2
	 * @param PorcentajePenetracionB3
	 * @param PorcentajePenetracionB4
	 * @param incentivoTrimestral1
	 * @param incentivoTrimestral2
	 * @param incentivoTrimestral3
	 * @param incentivoTrimestral4
	 * @param gasolina1
	 * @param gasolina2
	 * @param gasolina3
	 * @param gasolina4
	 * @throws FinanMadridException
	 */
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
					
	) throws FinanMadridException;
}
