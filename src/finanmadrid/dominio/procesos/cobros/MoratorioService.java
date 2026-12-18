package finanmadrid.dominio.procesos.cobros;

import finanmadrid.beans.procesos.cobros.LstImpable;
import finanmadrid.beans.procesos.cobros.MoratorioBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.dominio.consultas.DetalleService;
import finanmadrid.exceptions.FinanMadridException;

public interface MoratorioService 
{
	public void guardar(ValueObject obj) throws FinanMadridException;
	public abstract String findIdOper(Long idProsOper);
	public abstract void mkBean(ValueObject vo);
	public abstract void cargaDatos(Object obj);
	public abstract void calcular(ValueObject vo);
	public abstract DetalleService getDetalleManejador();
	
   /**
    * 
    * @param vo
    * @param bean
    * @throws FinanMadridException
    */
	public void consultaImpagados(LstImpable vo, MoratorioBean bean) throws FinanMadridException;
	
	/**
	 * 
	 * @param vo
	 * @param bean
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void consultaImpagadosSimulador(LstImpable vo, MoratorioBean bean, Long idOper)  throws FinanMadridException;
}