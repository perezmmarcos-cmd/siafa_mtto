package finanmadrid.persistencia.filters.estructuraVentas;

import org.hibernate.Hibernate;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.hibernate.type.Type;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusUsuario;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

/**
 * Regresa una perasona o lista de personas pertenecientes a la estructura de ventas de Finanmadrid de acuerdo a su nivel. 
 * 
 * @author amarroqu
 */
public final class CatalogoPorNivelCF extends CriteriaFilter {

	
	private Long[] idNivelArray;
	private NivelesVentas nivelesVentas;
	
	public CatalogoPorNivelCF(final NivelesVentas nivelesVentas, final Long... idNivelArray) {
		super(DatosPerNiveles.class,"dpn");
		this.nivelesVentas = nivelesVentas;
		this.idNivelArray = idNivelArray;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		String clave = "";
		switch(nivelesVentas){
			case OFICINA: clave = "this_.id_nivel_1"; break;
			case ASESOR: clave = "this_.id_nivel_2"; break;
			case PRESCRIPTOR: clave = "this_.id_nivel_3"; break;
			case AGENTE: clave = "this_.id_nivel_4"; break;
			case TRAMITADOR: clave = "this_.id_nivel_5"; break;
		}
		
		dc.setProjection(Projections.sqlProjection(clave + " as clave, this_.nombre || ' ' || this_.paterno || ' ' || this_.materno as descripcion", new String[]{"clave","descripcion"}, new Type[]{Hibernate.LONG,Hibernate.STRING}));
		dc.setResultTransformer(Transformers.aliasToBean(ClaveDescripcion.class));
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("dpn.relUsuarioNivels", "run");
		dc.createAlias("run.catUsuarios", "cu");
		dc.createAlias("cu.catStatusUsuario", "csu");
		switch(nivelesVentas) {
			case OFICINA: dc.createAlias("dpn.catNivel1", "cn"); break;
			case ASESOR: dc.createAlias("dpn.catNivel2", "cn"); break;
			case PRESCRIPTOR: dc.createAlias("dpn.catNivel3", "cn"); break;
			case AGENTE: dc.createAlias("dpn.catNivel4", "cn"); break;
			case TRAMITADOR: dc.createAlias("dpn.catNivel5", "cn"); break;
		}
		dc.add(Restrictions.eq("csu.cveStatusUsuario", EstatusUsuario.ACTIVO.getClave()));
		dc.add(Restrictions.eq("cn.visible", SiafaConstantes.ACTIVO));
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		switch(nivelesVentas){
		case OFICINA:
			if (idNivelArray.length > 0 && idNivelArray[0] != null) {
				dc.add(Restrictions.eq("dpn.catNivel1.id.idNivel1", idNivelArray[0]));
				dc.add(Restrictions.isNull("dpn.catNivel2.id.idNivel2"));
			} else {
				dc.add(Restrictions.not(Restrictions.isNull("dpn.catNivel1.id.idNivel1")));
				dc.add(Restrictions.isNull("dpn.catNivel2.id.idNivel2"));
			}
			break;
		case ASESOR:
			if (idNivelArray.length >= 1 ) {
				if (idNivelArray.length > 1 && idNivelArray[1] != null){
					dc.add(Restrictions.eq("dpn.catNivel2.id.idNivel2", idNivelArray[1]));
					dc.add(Restrictions.isNull("dpn.catNivel3.id.idNivel3"));
				} else if (idNivelArray[0] != null) {
					dc.add(Restrictions.eq("dpn.catNivel1.id.idNivel1", idNivelArray[0]));
					dc.add(Restrictions.not(Restrictions.isNull("dpn.catNivel2.id.idNivel2")));
					dc.add(Restrictions.isNull("dpn.catNivel3.id.idNivel3"));

				}
			} 
			break;
		case PRESCRIPTOR:
			if (idNivelArray.length >= 2 ) {
				if (idNivelArray.length > 2 && idNivelArray[2] != null){
					dc.add(Restrictions.eq("dpn.catNivel3.id.idNivel3", idNivelArray[2]));
					dc.add(Restrictions.isNull("dpn.catNivel4.id.idNivel4"));
				} else  if (idNivelArray[1] != null) {
					dc.add(Restrictions.eq("dpn.catNivel2.id.idNivel2", idNivelArray[1]));
					dc.add(Restrictions.not(Restrictions.isNull("dpn.catNivel3.id.idNivel3")));
					dc.add(Restrictions.isNull("dpn.catNivel4.id.idNivel4"));

				}
			}	
			break;
		case AGENTE:
			if (idNivelArray.length >= 3 ) {
				if (idNivelArray.length > 3 && idNivelArray[3] != null){
					dc.add(Restrictions.eq("dpn.catNivel4.id.idNivel4", idNivelArray[3]));
					dc.add(Restrictions.isNull("dpn.catNivel5.id.idNivel5"));
				} else  if (idNivelArray[2] != null) {
					dc.add(Restrictions.eq("dpn.catNivel3.id.idNivel3", idNivelArray[2]));
					dc.add(Restrictions.not(Restrictions.isNull("dpn.catNivel4.id.idNivel4")));
					dc.add(Restrictions.isNull("dpn.catNivel5.id.idNivel5"));
				}
			}	
			break;
		case TRAMITADOR:
			if (idNivelArray.length >= 4 ) {
				if (idNivelArray.length > 4 && idNivelArray[4] != null) {
					dc.add(Restrictions.eq("dpn.catNivel5.id.idNivel5", idNivelArray[4]));	
				} else if (idNivelArray[3] != null) {
					dc.add(Restrictions.eq("dpn.catNivel4.id.idNivel4", idNivelArray[3]));
					dc.add(Restrictions.not(Restrictions.isNull("dpn.catNivel5.id.idNivel5")));
				}
			}
			break;
		}
	}

}
