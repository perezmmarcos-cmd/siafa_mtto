package finanmadrid.dominio.apertura.cotizador;


public class TarifasManejador //extends CatTarifasManejador 
{
//	private transient final VwProsVehiculoCotizacionExtDAO pvcDAO = new VwProsVehiculoCotizacionExtDAO();
//	private transient final RelTarifaUsuarioExtDAO rtuDAO = new RelTarifaUsuarioExtDAO();
//	private transient final CondicionesTarifaExtDAO condTarifaExtDAO = new CondicionesTarifaExtDAO();

//	public List<CondicionesTarifa> getTarifasByIdTar(Long idTar)
//	{
//		if(idTar == null)
//			return new ArrayList<CondicionesTarifa>();
//		return condTarifaExtDAO.findByProperty("catTarifas.cveTarifa",idTar);
//	}

	
	/**
	 * seleccionar mejor usuario 
	 * criterio: 
	 * 		1 usuario de capura de operacion, 
	 * 		2 usuario de sistema
	 * @param user
	 * @param idProsOper
	 * @return
	 */
//	private CatUsuarios bestUser(CatUsuarios user, Long idProsOper)
//	{
//		if(idProsOper == null)
//			return user;
//		CatUsuarios buser = pvcDAO.findUserPO(idProsOper);
//		if(buser != null || idProsOper != null)
//			return buser;
//		return user;
//	}
	
	
	/**
	 * listar tarifas
	 * @param idProsOper
	 * @param user
	 * @param year
	 * @param tpPerson
	 * @return
	 */
//	public List<CatTarifas> listTar(Long idProsOper, CatUsuarios user, Long year, Long tpPerson)
//	{
//		user = bestUser(user, idProsOper);
//		if(user == null || !Parser.isCad(user.getUsuario()))
//		{
//			return justPorta();
//		}
//		CatTipoPersonaTarifaDAO ctptDAO = new CatTipoPersonaTarifaDAO();
//		List<CatTarifas> listRet = new ArrayList<CatTarifas>();
//		RelTarifaUsuario rtu = new RelTarifaUsuario();
//		rtu.setId(new RelTarifaUsuarioId());
//		rtu.getId().setCatUsuarios(user);
//		rtu.getId().setCatTarifas(new CatTarifas());
//		if(tpPerson != null)
//			rtu.getId().getCatTarifas().setCatTipoPersonaTarifa(ctptDAO.findById(tpPerson));
//		if(year != null)
//			rtu.getId().getCatTarifas().setAntiguedad(year);
//		//add type person and model
//		List<RelTarifaUsuario> listTars = rtuDAO.findBy(rtu);
//		for (RelTarifaUsuario tar : listTars) 
//		{
//			listRet.add(tar.getId().getCatTarifas());
//		}
//		
//		Long cveTarifaActual = null;
//		CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
//		
//		BigDecimal tarifaActual = new BigDecimal(0);
//		tarifaActual = catTarifasExtDAO.obtenerTarifaActualCotizada(idProsOper);
//		if(tarifaActual!=null){
//			cveTarifaActual = tarifaActual.longValue();	
//		}
//		if(cveTarifaActual!= null){
//			
//			RelTarifaUsuario relTarifaUsuario = new RelTarifaUsuario();
//			relTarifaUsuario.setId(new RelTarifaUsuarioId());
//			relTarifaUsuario.getId().setCatTarifas(new CatTarifas());
//			relTarifaUsuario.getId().setCatUsuarios(new CatUsuarios());
//			
//			relTarifaUsuario.getId().getCatTarifas().setCveTarifa(cveTarifaActual);
//			listRet.add(catTarifasExtDAO.findByCveTarifa(relTarifaUsuario.getId().getCatTarifas()));
//		}
//		return listRet;
//	}
	
	/**
	 * listar tarifas de portal, no necesita usuario en el sistema
	 * @return
	 */
//	private List<CatTarifas> justPorta()
//	{
//		CatTarifasExtDAO tdao = new CatTarifasExtDAO();
//		return tdao.findLk("PORTAL");
//	}
}
