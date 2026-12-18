package finanmadrid.beans.consulta;

import finanmadrid.beans.activacion.OperacionBean;

public interface Detallable 
{
	public ConsultaDetalleBean getDetail();
	public void setDetail(ConsultaDetalleBean detail);
	public OperacionBean getOpera();
	public void setOpera(OperacionBean opera);
}
