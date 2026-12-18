package finanmadrid.beans.procesos.cobros;

import java.util.List;

public interface LstImpable
{
	public void setImpagados(List<CalculaMoratoriosBean> impas);
	public List<CalculaMoratoriosBean> getImpagados();
	public Long getIdOpera();
}
