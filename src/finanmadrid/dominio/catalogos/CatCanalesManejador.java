package finanmadrid.dominio.catalogos;



public class CatCanalesManejador// extends Manejador 
{
	
//	private CatUsuarioBean bean = new CatUsuarioBean();
//	
//	private transient final CatalogosManejador catMan = new CatalogosManejador();
//	
//	private transient final CatUsuariosExtDAO catUsuariosExtDAO = new CatUsuariosExtDAO();
//	private transient final RelTarifaUsuarioExtDAO relTarifaUsuarioExtDAO = new RelTarifaUsuarioExtDAO();	
//	private transient final RelUsuarioNivelExtDAO relUsuNivelDAO = new RelUsuarioNivelExtDAO();

	//  Variables para mantenimiento de canales
//	private RelTarifaCanalExtDAO relTarifaCanalExtDAO = new RelTarifaCanalExtDAO();
//	private  List<Long> LstTarifasUsuarioIni=null;
//	private  List<Long> LstTarifasUsuarioFin=null;
//	private  List<Long> LstTarifasCanalIni=null;
//	private  List<Long> LstTarifasCanalFin=null;
	
//	public void mtoTarifaCanalUsuario(Object obj)
//	{
//		
//		CatCanalesForm forma = (CatCanalesForm) obj;
//		 // Extrae lista de usuario por canal 
//		 List<String> listaCanal = relUsuNivelDAO.getCanal(new Long(forma.getCboCanal()));
//
//		 // Obtiene lista inicial de Tarifas por canal
//		    List<NombreValor> lstTarCanIni= getLstTarCanal(forma);
//		    this.LstTarifasCanalIni = new ArrayList(); 
//		    for (NombreValor item:  lstTarCanIni) {
//				 this.LstTarifasCanalIni.add(new Long(item.getValor()));
//		    }
//
//		 //Asigna en el Bean la lista lstRelTarifasNew<RelTarifaUsuario>  tarifas del canal
//	    	llenaTarifas(forma);
//		    this.LstTarifasCanalFin= getLstTarCanalFin(forma);
//		    
//
//			 for(String elem: listaCanal)
//		    	{
//		    	forma.setIdUsuario(elem); //Usuario al que se actualizará la tarifa
//		    	// Asigna en el Bean la categoría de usuario y la lista lstRelTarifas<RelTarifaUsuario>
//		    	// con todas las tarifas del usuario
//		    	cargaBean(forma);		    	
//		    	// Elimina las tarifas del usuario y crea la lista LstTarifasUsuarioIni
//		    	eliminaTarifas(forma);
//		    	//Asigna en el Bean la lista lstRelTarifasNew<RelTarifaUsuario>  tarifas del canal
//		    	llenaTarifas(forma);
//		    	// Guarda tarifa por usuario
//		    	guardaTarifas(forma);
//		    	}
//		    
//		     eliminaTarifasCanal(new Long(forma.getCboCanal()));
//		     agregaNvasTarifasCanal(forma);
//		    
//	}
	
	// Método que devuelve las tarifas por Canal
//	public void cargaCanalesTarifas(Object obj)
//	{
//	 CatCanalesForm forma = (CatCanalesForm) obj;
//	    forma.setLstTarifa(catMan.lstTarifaDisp(new RelTarifaUsuario(new 
//				RelTarifaUsuarioId(null,catUsuariosExtDAO.findById(Parser.mkLong(forma.getIdUsuario()))))));
//		forma.setLstTarifa2(getLstTarCanal(forma));
//	}

	// Método que devuelve la categoría de usuario y la relación de tarifas por usuario
//	public void cargaBean(Object obj) {		
//		CatCanalesForm forma = (CatCanalesForm) obj;
//		bean.setCatUsuarios(catUsuariosExtDAO.findById(Parser.mkLong(forma.getIdUsuario())));
//		bean.setLstRelTarifas(relTarifaUsuarioExtDAO.findAll(new RelTarifaUsuario(
//				new RelTarifaUsuarioId(null, bean.getCatUsuarios()))));
//		
//	}
	
	// Método que devuelve la lista de Canales
//	public List<NombreValor> getLstCanales(){
//		List listaDatos = new ArrayList();
//		List listaDato = new ArrayList();
//		CatCanalesDAO catCanalesDAO = new CatCanalesDAO();
//		listaDato = catCanalesDAO.findAll();
//		listaDatos.add(new NombreValor("Seleccione...",""));
//		for (Iterator iter = listaDato.iterator(); iter.hasNext();) {
//			CatCanales element = (CatCanales) iter.next();
//			listaDatos.add(new NombreValor(
//				element.getDescripcion() , Long.toString(element.getCveCanal())));			
//		}
//		Parser.orderLNV(listaDatos);
//		return listaDatos;
//	}

	// Método que elimina las tarifas por usuario
//	private void eliminaTarifas(Object obj)
//	{
//		if (bean.getLstRelTarifas()==null || bean.getLstRelTarifas().size() == 0)
//			return;
//		Session session = HibernateSessionFactory.getSession();
//		Transaction tx = session.beginTransaction();
//		List<Long> lstTarUsuIni = new ArrayList<Long>();
//		try {
//  
//			// Elimina tarifas del usuario 
//			for (RelTarifaUsuario relTar : bean.getLstRelTarifas()) {
//				relTarifaUsuarioExtDAO.delete(relTar);
//				lstTarUsuIni.add(relTar.getId().getCatTarifas().getCveTarifa());
//			}
//			tx.commit();
//			// Asigna arreglo de valores anteriores
//			this.LstTarifasUsuarioIni=lstTarUsuIni; 
//		}catch(Exception e){
//			catalogaError(e);
//			tx.rollback();
//		} finally {
//			session.close();
//		}	
//	 }
	
	// Método que guarda las tarifas por usuario
//	private void guardaTarifas(Object obj) {
//
//		CatCanalesForm forma = (CatCanalesForm) obj;
//		Session session = HibernateSessionFactory.getSession();
//		List<Long> lstTarUsuFin = new ArrayList<Long>();
//		
//		
//		// Si existen tarifas nuevas Guarda
//		if (bean.getLstRelTarifasNew() != null && bean.getLstRelTarifasNew().size() != 0) {
//			
//			try {
//				for (RelTarifaUsuario relTarNew : bean.getLstRelTarifasNew()) {
//					Transaction tx = session.beginTransaction();			
//					try {
//						relTarifaUsuarioExtDAO.attachDirty(relTarNew);
//						lstTarUsuFin.add(relTarNew.getId().getCatTarifas().getCveTarifa());
//						tx.commit();
//						this.LstTarifasUsuarioFin = lstTarUsuFin;
//					} catch (Exception e) {
//						catalogaError(e);
//						tx.rollback();
//					} 
//				}
//			} catch (HibernateException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}finally {
//				session.flush();
//				session.close();
//			}
//
//		}
//
//		// Identifica tarifas finales a guardar en el usuario
//		if (this.LstTarifasUsuarioFin != null && this.LstTarifasUsuarioIni != null) {
//			// Deja la lista de tarifas iniciales del usuario (iniciales -
//			// agregadas)
//			this.LstTarifasUsuarioIni.removeAll(this.LstTarifasUsuarioFin);
//		}
//		if (this.LstTarifasUsuarioFin != null && this.LstTarifasCanalIni != null) {
//			// Elimina las que ya le guardo al usuario del canal para que quede
//			// la que se eliminó
//			this.LstTarifasCanalIni.removeAll(this.LstTarifasUsuarioFin);
//		}
//		if (this.LstTarifasUsuarioIni != null && this.LstTarifasCanalIni != null) {
//			// Sólo deja las tarifas que inicialmente tenia el usuario menos las
//			// eliminadas
//			this.LstTarifasUsuarioIni.removeAll(this.LstTarifasCanalIni);
//		}
//		// Si el usuario tiene tarifas manuales
//	}
	
	//Llena la lista actualizada de tarifas
//	private void llenaTarifas(Object obj) {
//
//		CatCanalesForm forma = (CatCanalesForm) obj;
//		
//		if (!Parser.isCad(forma.getHidLstTarifas()))
//			return;
//		String[] tarifas = forma.getHidLstTarifas().split("\\|");
//		RelTarifaUsuario relTarifa;
//		List lstDatos = new ArrayList();
//		for (String string : tarifas) {
//			relTarifa = new RelTarifaUsuario();
//			relTarifa.setId(new RelTarifaUsuarioId());
//			relTarifa.getId().setCatUsuarios(bean.getCatUsuarios());
//			relTarifa.getId().setCatTarifas(new CatTarifas());
//			relTarifa.getId().getCatTarifas().setCveTarifa(Parser.mkLong(string));
//			lstDatos.add(relTarifa);
//		}
//		bean.setLstRelTarifasNew(lstDatos);
//	}

	
	//Llena la lista actualizada de tarifas
//	private List<Long> getLstTarCanalFin(Object obj) {
//  	
//		List<Long> LstTCF=null;
//		CatCanalesForm forma = (CatCanalesForm) obj;
//		
//		if (!Parser.isCad(forma.getHidLstTarifas()))
//			return LstTCF;
//		String[] tarifas = forma.getHidLstTarifas().split("\\|");
//
//		LstTCF= new ArrayList();
//		for (String cadena : tarifas) {
//			LstTCF.add(new Long(cadena));
//		}
//		return LstTCF;
//	}
	
	
	// Obtiene la lista de tarifas vigentes 
//	public List<NombreValor> getLstTarVig(List<NombreValor> lstCanalTarifas)
//	{
//	 
//		List<NombreValor> lstTarVig = new ArrayList<NombreValor>();
//		lstTarVig=catMan.lstTarifaVigentes();
//		for (Iterator iter = lstTarVig.iterator(); iter.hasNext();) 
//		{
//			NombreValor elemento = (NombreValor) iter.next();
//			// Quita las tarifas que ya tiene asignadas el canal
//			for(NombreValor existen: lstCanalTarifas)
//			{
//			 if(  elemento.getValor().equals(existen.getValor()))
//			    {
//				  iter.remove();
//			    }
//			}
//		}
//		return lstTarVig;
//	}
	
	// Método que obtiene las tarifas asignadas a un canal
//	public List<NombreValor> getLstTarCanal(Object obj){
//		RelTarifaCanalExtDAO lstTarifaCanal = new RelTarifaCanalExtDAO();
//		List<RelTarifaCanal> lstCanal;
//		CatCanalesForm forma = (CatCanalesForm) obj;
//		
//		if(forma.getCboCanal()!= null)
//		{
//		 lstCanal=lstTarifaCanal.findTarifaCanalById(new Long(forma.getCboCanal()));
//		}
//		else
//		{	
//		 lstCanal=lstTarifaCanal.findTarifaCanalById(1L);
//		}
//		
//		List<NombreValor> lstTarCanal = new ArrayList<NombreValor>();
//	
//		for(RelTarifaCanal elemento: lstCanal)
//		{
//			elemento.getId().getCatTarifas().getCveTarifa();
//			elemento.getId().getCatTarifas().getNombre();
//			lstTarCanal.add(new NombreValor(elemento.getId().getCatTarifas().getNombre(),
//					elemento.getId().getCatTarifas().getCveTarifa().toString()));
//		}
//		return lstTarCanal;
//	}
	

	/**
	 * Método que elimina las tarifas no asignadas a un canal
	 */
//	private void eliminaTarifasCanal(Long cveCanal) {
//		Session session = HibernateSessionFactory.getSession();
//		Transaction tx = session.beginTransaction();
//
//		try {
//    		for (Long elemento: this.LstTarifasCanalIni) 
//    		{
//    			RelTarifaCanal relTarifa = new RelTarifaCanal();
//    			relTarifa.setId(new RelTarifaCanalId());
//    			relTarifa.getId().setCatTarifas(new CatTarifas());
//    			relTarifa.getId().setCatCanales(new CatCanales());
//				relTarifa.getId().getCatTarifas().setCveTarifa(elemento);
//				relTarifa.getId().getCatCanales().setCveCanal(cveCanal);
//				relTarifaCanalExtDAO.delete(relTarifa);
//		 	}	
//			tx.commit();
//		}catch(Exception e){
//			catalogaError(e);
//			tx.rollback();
//		} finally {
//			session.flush();
//			session.close();
//		}	
//	}


	// Método que agrega nuevas tarifas a un canal
//	private void agregaNvasTarifasCanal(Object obj) {
//		CatCanalesForm forma = (CatCanalesForm) obj;
//
//		if (bean.getLstRelTarifasNew() == null || bean.getLstRelTarifasNew().size() == 0)
//			return;
//		Session session = HibernateSessionFactory.getSession();
//		try {
//			for (RelTarifaUsuario relTarNew : bean.getLstRelTarifasNew()) {
//				Transaction tx = session.beginTransaction();
//				try {
//					RelTarifaCanal relTarifa = new RelTarifaCanal();
//					relTarifa.setId(new RelTarifaCanalId());
//					relTarifa.getId().setCatTarifas(new CatTarifas());
//					relTarifa.getId().setCatCanales(new CatCanales());
//					relTarifa.getId().getCatTarifas().setCveTarifa(
//							new Long(relTarNew.getId().getCatTarifas()
//									.getCveTarifa()));
//					relTarifa.getId().getCatCanales().setCveCanal(
//							new Long(forma.getCboCanal()));
//					relTarifaCanalExtDAO.attachDirty(relTarifa);
//					tx.commit();
//				} catch (Exception e) {
//					catalogaError(e);
//					tx.rollback();
//				} 
//			}
//		} catch (Exception e) {
//			// TODO: handle exception
//			e.printStackTrace();
//		}finally {
//			session.flush();
//			session.close();
//		}
//		
//	}

	// Método que devuelve una lista vacía para inicializar combos
//	public List<NombreValor> getLstTarifasVacia()
//	  {
//	   List<NombreValor> listaVacia = new ArrayList<NombreValor>();
//	   NombreValor nv = new NombreValor();
//	   listaVacia.add(nv);
//	   return listaVacia;
//	  }

}