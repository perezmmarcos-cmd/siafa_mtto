package finanmadrid.persistencia.filters.operaciones;

import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.ModoSaldo;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.pojo.SaldosImpagados;

public class SaldosImpagadosFilter extends SqlFilterProperties
{
	public enum ModeProcess{DELETE, INSERT, SELECT};
	private ModeProcess process;
	/**
	 * scope sql
	 */
	private ModoSaldo mode;
	/**
	 * gracia en dias 
	 * default exigibilidad
	 */
	private int thx = 1; 
	/**
	 * fecha consulta
	 */
	private Date dt; 
	/**
	 * cadena status consulta
	 */
	private String psts;

	public SaldosImpagadosFilter() 
	{
		super(SaldosImpagados.class, SourceSqlParameters.saldosImpagadosRDAO, "saldoImpa");
	}
	
	private String getModoStatus()
	{
		switch(mode)
		{
			case ALL_STS: return "";
		}
		return " and po.cve_status in (" + psts + ") ";
	}

	private String getModoOpera()
	{
		switch(mode)
		{
			case ONE:
			case ALL_STS:
				return " where si.id_oper =:oper ";
		}
		return "";
	}
	
	private String mkSaldosImpagados()
	{
		return getSqlProperty().getMessage(
			getMessage(),
			getModoStatus(), 
			thx, 
			getModoOpera(), 
			(dt == null ? "sysdate" : "to_date('" + Parser.shDate(dt)+ "','dd/mm/rrrr')"));
	}
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) 
	{
		switch(process)
		{
			case SELECT:
				stringSqlQuery.append(" select id_Oper, saldo saldos_Impagados, recibos recibos_Impagados, ria num_Recibo_Ria from (" + mkSaldosImpagados() + ")");
				break;
			case DELETE:
				stringSqlQuery.append(" delete saldos_impagados ");
				break;
			case INSERT:
				stringSqlQuery.append(" insert into saldos_impagados " + mkSaldosImpagados());
				break;
		}
	}

	public int getThx() {
		return thx;
	}

	public void setThx(int thx) {
		this.thx = thx;
	}

	public Date getDt() {
		return dt;
	}

	public void setDt(Date dt) {
		this.dt = dt;
	}

	public String getPsts() {
		return psts;
	}

	public void setPsts(String psts) {
		this.psts = psts;
	}

	public void setIdOper(Long idOper) 
	{
		addRequiredParameter("oper", idOper);
	}	

	public ModoSaldo getMode() {
		return mode;
	}

	public void setMode(ModoSaldo mode) {
		this.mode = mode;
	}

	public ModeProcess getProcess() {
		return process;
	}

	public void setProcess(ModeProcess process) {
		this.process = process;
	}	
	
}
