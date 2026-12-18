package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlOperacionesCliente;

public class CobranzaJoinForm extends BaseForm
{
	private static final long serialVersionUID = 1L;
	
	private List<SqlOperacionesCliente> lstOperasClient;
	private String rfc;
	private String client;
	
	public void reset()
	{
		lstOperasClient = null;
	}
	
	public List<SqlOperacionesCliente> getLstOperasClient() 
	{
		if(lstOperasClient == null)
			lstOperasClient = new ArrayList<SqlOperacionesCliente>();
		return lstOperasClient;
	}
	
	public void setOpClient(int inx, SqlOperacionesCliente sco)
	{
		//getLstOperasClient();
		lstOperasClient.set(inx, sco);
	}
	public SqlOperacionesCliente getOpClient(int inx)
	{
		getLstOperasClient();
		while(lstOperasClient.size() <= inx)
		{
			lstOperasClient.add(new SqlOperacionesCliente());
		}
		return lstOperasClient.get(inx);
	}
	
	public void setLstOperasClient(List<SqlOperacionesCliente> lstOperasClient) 
	{
		this.lstOperasClient = lstOperasClient;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getClient() {
		return client;
	}

	public void setClient(String client) {
		this.client = client;
	}	
}
