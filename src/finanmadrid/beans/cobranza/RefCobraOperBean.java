package finanmadrid.beans.cobranza;

import java.util.List;

import finanmadrid.beans.cobranza.referencia.RefCobranzaBean;
import finanmadrid.persistencia.pojo.Operaciones;

public class RefCobraOperBean 
{
	private Operaciones oper;
	private RefCobranzaBean refer;
	private List<RefCobranzaBean> refsCobra;
	private List<RefCobranzaBean> refsCaptura;
	
	public Operaciones getOper() {
		return oper;
	}

	public void setOper(Operaciones oper) {
		this.oper = oper;
	}

	public RefCobranzaBean getRefer() {
		return refer;
	}

	public void setRefer(RefCobranzaBean refer) {
		this.refer = refer;
	}

	public List<RefCobranzaBean> getRefsCobra() {
		return refsCobra;
	}

	public void setRefsCobra(List<RefCobranzaBean> refsCobra) {
		this.refsCobra = refsCobra;
	}

	public List<RefCobranzaBean> getRefsCaptura() {
		return refsCaptura;
	}

	public void setRefsCaptura(List<RefCobranzaBean> refsCaptura) {
		this.refsCaptura = refsCaptura;
	}
}
