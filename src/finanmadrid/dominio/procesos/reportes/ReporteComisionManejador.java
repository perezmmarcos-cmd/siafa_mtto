package finanmadrid.dominio.procesos.reportes;

public class ReporteComisionManejador //extends Manejador
{	
	/*
	public void limpiar(Object obj){
		limpia(obj, true);
	}
	
	public void btnGenerar(Object obj){
		ReportesComisionForm forma = (ReportesComisionForm)obj;
		if (Parser.isCad(forma.getCboTipoPersona()))
		{
			//if (forma.getCboTipoPersona().equals("2")) { int a=1; }else{ int a=2; }
		}
	}
	
	private void limpia(Object obj, boolean todo){
		ReportesComisionForm forma = (ReportesComisionForm)obj;		
		forma.setCboTipoPersona("");
		if (todo){
		  forma.setMsg("");
		  forma.setLstPagos(null);
		  forma.setMuestraPagos("N");
		  forma.setEjecutaArchivos("");
		}
	}
	
	public List consultaComiApertura(){
		SpComisionCPApertura instance = new SpComisionCPApertura();
		SpComisionCPAperturaDAO DAO = new SpComisionCPAperturaDAO();
		List xls = DAO.exSP(instance);
		return xls;
	}

	public List consultaComiCedida(){
		SpComisionCCedida instance = new SpComisionCCedida();
		SpComisionCCedidaDAO DAO = new SpComisionCCedidaDAO();
		List xls = DAO.exSP(instance);
		return xls;
	}
	public void enviarPagos(Object obj){
		ReportesComisionForm forma = (ReportesComisionForm)obj;
		generaLayOut(forma);
	}
	
	private void generaLayOut(Object obj){
		ReportesComisionForm forma = (ReportesComisionForm)obj;
		forma.setEjecutaArchivos("S");
	}
	
	public void cargaCombos(Object obj){
		ReportesComisionForm forma = (ReportesComisionForm)obj;
		forma.setLstTipoPersona(lstTipo());
		
	}
	
	public List lstTipo(){
		List listaDatos = new ArrayList();
		listaDatos.add(new NombreValor("Seleccione...",""));
		listaDatos.add(new NombreValor("FISICAS","1"));
		listaDatos.add(new NombreValor("MORALES","2"));
		return listaDatos;
	}
	*/
}
