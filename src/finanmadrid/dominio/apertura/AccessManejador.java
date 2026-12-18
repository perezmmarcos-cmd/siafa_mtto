package finanmadrid.dominio.apertura;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.CatAccesorioManejador;
import finanmadrid.persistencia.DAO.CatAccesoriosDAO;
import finanmadrid.persistencia.ext.dao.CatRolesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class AccessManejador extends CatAccesorioManejador 
{
	private transient final ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
	private transient final CatRolesExtDAO catRolesExtDAO = new CatRolesExtDAO();
	private transient final CatAccesoriosDAO catAccesoriosExtDAO = new CatAccesoriosDAO();
	private transient final ProspectoOperacionesExtDAO prospectoOperacionesExtDAO = new ProspectoOperacionesExtDAO();
	
	/**
	 * busca la lista de prospectos activos por los parametros de busqueda en key u objeto 
	 * @param tp (Long/CatAccesorios)
	 * @param prosOper (Long/ProspectoOperaciones)
	 * @param rol (Long/CatRoles)
	 * @return
	 */
	public List<Prospecto> mkAccessTPO(Object tp, Object prosOper, Object rol)	//make accesories by {Type, Prospect, Rol}
	{
		Prospecto pros = new Prospecto();
		pros.setId(new ProspectoId());
		if(rol instanceof Long)
			pros.getId().setCatRoles(catRolesExtDAO.findById((Long)rol));
		else if(rol instanceof CatRoles)
			pros.getId().setCatRoles((CatRoles)rol);
		if(tp instanceof Long)
			pros.getId().setCatAccesorios(catAccesoriosExtDAO.findById((Long)tp));
		else if(tp instanceof CatAccesorios)
			pros.getId().setCatAccesorios((CatAccesorios)tp);
		if(prosOper instanceof Long)
			pros.getId().setProspectoOperaciones(prospectoOperacionesExtDAO.findById((Long)prosOper));
		else if(prosOper instanceof ProspectoOperaciones)
			pros.getId().setProspectoOperaciones((ProspectoOperaciones)prosOper);
		pros.setStatusActivo("S");
		return prospectoExtDAO.findBy(pros);
	}
	
	/**
	 * regresa la lista de coincidencias por el patron de busqueda prospecto
	 * @param patter
	 * @return
	 */
	public List<AccesorioBean> findAccs(Prospecto patter)
	{
		List<AccesorioBean> accs = new ArrayList<AccesorioBean>();
		List<Prospecto>maps = prospectoExtDAO.findBy(patter);
		for(Prospecto map : maps)
		{
			AccesorioBean acc = new AccesorioBean();
			acc.setMap(map);
			findAccessVO(acc);
			accs.add(acc);
		}
		return accs;
	}
	
	
	public List<AccesorioBean> findAccs(String pros[])
	{
		List<AccesorioBean> accs = new ArrayList<AccesorioBean>();
		List<Prospecto>maps = prospectoExtDAO.findBy(prospectoExtDAO.mkProsNull(pros));
		for(Prospecto map : maps)
		{
			AccesorioBean acc = new AccesorioBean();
			acc.setMap(map);
			findAccessVO(acc);
			accs.add(acc);
		}
		return accs;
	}
		
	/**
	 * carga el objeto del accesorio segun el tipo y la llave del accesorio (prospecto map)
	 * @param acc
	 */
	private void findAccessVO(AccesorioBean acc)
	{	
		switch(AperturaConstantes.TipoAccesorio.getTpAcces(acc.getMap().getId().getCatAccesorios().getTipoAccesorio()))
		{
			case VEHICULO:
				acc.setVo(getVehiculo(acc.getMap().getId().getIdAccesorio()));
				break;
			case COTIZACION:
				acc.setVo(getCotizacion(acc.getMap().getId().getIdAccesorio()));
				break;
			case DOMICILIO:
				acc.setVo(getDomicilio(acc.getMap().getId().getIdAccesorio()));
				break;
			case FACTURA:
				acc.setVo(getFactura(acc.getMap().getId().getIdAccesorio()));
				break;
			case PROSPECTO_FISICO:
				acc.setVo(getProspectoFisico(acc.getMap().getId().getIdAccesorio()));
				break;
			case PROSPECTOS_MORALES:
				acc.setVo(getProspectoMoral(acc.getMap().getId().getIdAccesorio()));
				break;
			case TELEFONO:
				acc.setVo(getTelefono(acc.getMap().getId().getIdAccesorio()));
				break;
		}
	}
	
	/**
	 * crea el objeto accesorio con el objeto accesible definido en catAccesorios y su llave map prospecto 
	 * @param map
	 * @param vo
	 * @return
	 */
	public AccesorioBean mkAccesorioTP(Prospecto map, Object vo)
	{
		AccesorioBean acc = new AccesorioBean();
		acc.setMap(map);
		acc.setVo(vo);
		return acc;
	}
}
