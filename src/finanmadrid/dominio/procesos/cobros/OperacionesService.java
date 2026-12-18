package finanmadrid.dominio.procesos.cobros;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.constantes.AccesorsParams.Comisiones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public interface OperacionesService {

	/**
	 * genera el monto de la comision especificada
	 * @param oper
	 * @param tp
	 * @return
	 */
	public abstract Double mkComisionTp(OperacionBean oper, Comisiones comision);

	public abstract void startMensual(Operaciones oper);

	public abstract Operaciones mkOper(Long idProsOper);

	public abstract Operaciones mkOper(Object vo);

	public abstract void mkOperConfia(ProspectoOperaciones prosOper, Object usr);

	public abstract Operaciones mkDBOper(Long idProsOper);

	public abstract void storeDB(OperacionBean oper, Object usr);

	/**
	 * almacena la operacion  
	 * @param oper bean de operacion
	 * @param prosOper solicitud
	 * @param st status final para la operacion exitosa
	 * @param usr usuario responsable
	 */
	public abstract void storeDB(OperacionBean oper,
			ProspectoOperaciones prosOper, Long st, Object usr);

	public abstract void mkContra(Operaciones oper);

	public abstract void mkRefer(Operaciones oper);

	public abstract void mkPoliza(Operaciones oper);

}