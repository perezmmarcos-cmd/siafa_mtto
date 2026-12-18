package finanmadrid.dominio.consultas;


public class ConsultaManejador //extends Manejador 
{
	/*
	public void cargaCombos(Object obj){
		ConsultaForm forma = (ConsultaForm) obj;
		forma.setLsPlan(lstPlanes());
		forma.setLsStatus(lstStatus());
	}
	
	private void consultarCriterios(Object obj){
		ConsultaForm forma = (ConsultaForm) obj;
		VwCriteriosConsultaId id = new VwCriteriosConsultaId();
		id.setNombreCliente(forma.getTxtNombreCli());
		//VwCriteriosConsultaExtDAO vwCriteriosConsultaExtDAO = new VwCriteriosConsultaExtDAO();
		//forma.setLsConsulta(vwCriteriosConsultaExtDAO.findLike(id));
	}
	
	public List lstPlanes(){
		List listaDatos = new ArrayList();
		List listaDato = new ArrayList();
		CatVariantesExtDAO ctacDAO = new CatVariantesExtDAO();
		listaDato = ctacDAO.findAll();
		listaDatos.add(new NombreValor("Seleccione",""));		
		for (Iterator iter = listaDato.iterator(); iter.hasNext();) {
			CatVariantes element = (CatVariantes) iter.next();
			listaDatos.add(new NombreValor(element.getDescripcion() , element.getIdVariante().toString()));			
		}		
		return listaDatos;
	}
	
	public List lstStatus(){
		List listaDatos = new ArrayList();
		List listaDato = new ArrayList();
		CatStatusOperacionExtDAO ctacDAO = new CatStatusOperacionExtDAO();
		listaDato = ctacDAO.findAll();
		listaDatos.add(new NombreValor("Seleccione",""));		
		for (Iterator iter = listaDato.iterator(); iter.hasNext();) {
			CatStatusOperacion element = (CatStatusOperacion) iter.next();
			listaDatos.add(new NombreValor(element.getDescripcion() , element.getCveStatus().toString()));			
		}		
		return listaDatos;
	}
	
	public void consultar(Object obj){
		ConsultaForm forma = (ConsultaForm) obj;
		consultarCriterios(forma);
	}
	
	
	public void cargarDatos(Object obj){
		CriterioBean bean = new CriterioBean();	
		bean.setForm((ConsultaForm) obj);						// objeto con las variables de la pantalla
		OperacionesExtDAO operDAO = new OperacionesExtDAO();
		Iterator io = operDAO.findByNumeroContrato(bean.getForm().getTxtContrato().trim()).iterator();
		while(io.hasNext())
		{
			bean.setOpera((Operaciones)io.next());
		}
		VwClientesProspectoExtDAO vwCliProsDAO = new VwClientesProspectoExtDAO(); 	// objeto de consulta
		VwClientesProspecto findCliente = new VwClientesProspecto();				// objeto de la vista (con las variables de la vista)
		findCliente.setIdProsOper(bean.getOpera().getProspectoOperaciones().getIdProsOper());								// le asigno valor al idprospecto_operacion
		List lstClientes = vwCliProsDAO.findBy(findCliente);						// hago una lista q trae clientes
		if (lstClientes != null)
			bean.setCliente((VwClientesProspecto)lstClientes.get(0));		
	
		bean.setOpera(operDAO.findByIdProsOper(bean.getOpera().getProspectoOperaciones().getIdProsOper()));
		
//		DatosPerNivelesExtDAO presDAO = new DatosPerNivelesExtDAO();
//		bean.setPrescriptor(presDAO.findByid)
		
		VwProsVehiculoCotizacionExtDAO vpvcDAO = new VwProsVehiculoCotizacionExtDAO();
		bean.setCotizacion(vpvcDAO.findById(bean.getOpera().getProspectoOperaciones().getIdProsOper()).getCotizaciones());
		
		bean.getForm().setLsPlan(lstPlanes());		
		bean.getForm().setLsStatus(lstStatus());
		
	}*/
}
