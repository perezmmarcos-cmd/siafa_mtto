package finanmadrid.persistencia.filters.estructuraVentas;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class PersonaVentasHF extends HqlFilter {

	
	public enum ObjetoFiltro {
		SOLICITUD, USUARIO,NIVEL;
	}
	
	private Long[] id;
	private ObjetoFiltro objetoFiltro;
	
	
	public PersonaVentasHF(ObjetoFiltro objetoFiltro, Long... id ) {
		super();
		this.id = id;
		this.objetoFiltro = objetoFiltro;
	}


	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
	    stringHqlQuery.append("select  new finanmadrid.beans.solicitud.PersonaVentasBean( ");
	    stringHqlQuery.append("dpn.idDatosPerNivel ");
	    stringHqlQuery.append(",dpn.rfc ");
        stringHqlQuery.append(",dpn.nombre ");
        stringHqlQuery.append(",dpn.paterno ");
		stringHqlQuery.append(",dpn.materno ");
		
		stringHqlQuery.append(",cn1.id.idNivel1 ");
		stringHqlQuery.append(",cn2.id.idNivel2 ");
		stringHqlQuery.append(",cn3.id.idNivel3 ");
		stringHqlQuery.append(",cn4.id.idNivel4 ");
		stringHqlQuery.append(",cn5.id.idNivel5 ");
		stringHqlQuery.append(") ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		switch(objetoFiltro){
		case SOLICITUD:
			stringHqlQuery.append("from ProspectoOperaciones po ");
			stringHqlQuery.append("inner join po.datosPerNiveles dpn ");
			break;
		case USUARIO:
		case NIVEL:
			stringHqlQuery.append("from DatosPerNiveles dpn ");
			stringHqlQuery.append("inner join dpn.relUsuarioNivels run ");
			stringHqlQuery.append("inner join run.catUsuarios cu ");
			break;
		}
		
		
		stringHqlQuery.append("left join dpn.catNivel1 cn1 ");
		stringHqlQuery.append("left join dpn.catNivel2 cn2 ");
		stringHqlQuery.append("left join dpn.catNivel3 cn3 ");
		stringHqlQuery.append("left join dpn.catNivel4 cn4 ");
		stringHqlQuery.append("left join dpn.catNivel5 cn5 ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		switch(objetoFiltro) {
			case SOLICITUD:
				stringHqlQuery.append("where po.idProsOper = :idProsOper ");
				break;
			case USUARIO:
				stringHqlQuery.append("where cu.idUsuario = :idUsuario ");
				break;
			case NIVEL:
				
				if (id == null || id.length <= 0 || id[0] == null) {
					stringHqlQuery.append("where cn1.id.idNivel1 is null ");
				} else {
					stringHqlQuery.append("where cn1.id.idNivel1 = :idNivel1 ");
					if (id.length <= 1 ||  id[1] == null) {
						stringHqlQuery.append("and cn2.id.idNivel2 is null ");
					} else {
						stringHqlQuery.append("and cn2.id.idNivel2 = :idNivel2 ");
						if (id.length <= 2 ||  id[2] == null) {
							stringHqlQuery.append("and cn3.id.idNivel3 is null ");
						} else {
							stringHqlQuery.append("and cn3.id.idNivel3 = :idNivel3 ");
							if (id.length <= 3 ||  id[3] == null) {
								stringHqlQuery.append("and cn4.id.idNivel4 is null ");
							} else {
								stringHqlQuery.append("and cn4.id.idNivel4 = :idNivel4 ");
								if (id.length <= 4 ||  id[4] == null) {
									stringHqlQuery.append("and cn5.id.idNivel5 is null ");
								} else {
									stringHqlQuery.append("and cn5.id.idNivel5 = :idNivel5 ");
								}
							}
						}
					}
				}
		}

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		switch(objetoFiltro){
		case USUARIO:
			query.setParameter("idUsuario", id[0]);
			break;
		case SOLICITUD:
			query.setParameter("idProsOper", id[0]);
			break;
		case NIVEL:
			if (!(id == null || id.length <= 0 || id[0] == null)) {
				query.setParameter("idNivel1", id[0]);
				if (!(id.length <= 1 ||  id[1] == null)) {
					query.setParameter("idNivel2", id[1]);
					if (!(id.length <= 2 ||  id[2] == null)) {
						query.setParameter("idNivel3", id[2]);
						if (!(id.length <= 3 ||  id[3] == null)) {
							query.setParameter("idNivel4", id[3]);
							if (!(id.length <= 4 ||  id[4] == null)) {
								query.setParameter("idNivel5", id[4]);
							}
						}
					}
				}
			}
			
			break;
			
		}

	}
}
