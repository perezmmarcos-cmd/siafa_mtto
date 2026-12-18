package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CatProveedores;

/**
 *  Regresa una lista de todas las solicitudes asignadas a uno analista o N analistas, filtradas por  SolicitudAsignadaBean.
 *  
 * @author amarroqu
 */
public class ProveedorSqlFilter extends SqlFilter {

	private Long idProsOper;
	private AccesoriosFinanciados accesorioFinanciado;

	/**
	 * 
	 * @param solicitudesBean
	 */
	public ProveedorSqlFilter(final Long idProsOper, final AccesoriosFinanciados accesorioFinanciado ) {
		this.idProsOper = idProsOper;
		this.accesorioFinanciado = accesorioFinanciado;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cp.id_proveedor, cp.nombre, cp.contacto, cp.prov_rfc, cp.email, cp.cve_tipocuenta, cp.num_cuenta, cp.id_banco, cp.activo ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospecto p ");
		stringSqlQuery.append("left outer join rel_pago_proveedor rpp on p.id_accesorio = rpp.id_cotizacion ");
		stringSqlQuery.append("left outer join cat_proveedores cp  on rpp.id_proveedor = cp.id_proveedor ");
		stringSqlQuery.append("where p.tipo_accesorio= "+TipoAccesorio.COTIZACION.getId()+" ");
		stringSqlQuery.append("and p.status_activo like '"+SiafaConstantes.ACTIVO+"' "); 
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("and p.id_pros_oper = :idProsOper ");
		stringSqlQuery.append("and rpp.id_opcion_accesorio = :idOpcionAccesorio ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper",idProsOper);
		query.setParameter("idOpcionAccesorio",accesorioFinanciado.getIdAcc());
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(CatProveedores.class);
	}

}
