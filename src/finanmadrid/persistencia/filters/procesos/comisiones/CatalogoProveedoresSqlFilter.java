package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCatalogoProveedores;

public class CatalogoProveedoresSqlFilter extends SqlFilter {
	private String estatus;
	private String nombre;
	private String rfc;
	private String contacto;
	private String cuentaBancaria;
	private String mail;
	
	public CatalogoProveedoresSqlFilter(String estatus, String nombre, String rfc, String contacto, String mail, String cuentaBancaria) {
		this.estatus = estatus;
		this.nombre = nombre;
		this.rfc = rfc;
		this.contacto = contacto;
		this.mail = mail;
		this.cuentaBancaria = cuentaBancaria;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCatalogoProveedores.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select c.id_proveedor, c.nombre, c.contacto, c.prov_rfc, c.num_cuenta, c.email, c.activo ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	 from cat_proveedores c ");
//		stringSqlQuery.append("	 inner join fmatf_t_cuentas_bancarias fcb on c.id_cuentas_bancarias = fcb.id_cuentas_bancarias ");
		stringSqlQuery.append("	 where c.id_proveedor is not null ");
		
		
		if(nombre != null){

			if(nombre != ""){
				stringSqlQuery.append(" and c.nombre like '%"+nombre+"%' ");
			}
		}
		if(contacto != null){
			if(contacto != ""){
				stringSqlQuery.append(" and c.contacto like '%"+contacto+"%' ");
			}
		}
		if(rfc != null){
			if(rfc != ""){
				stringSqlQuery.append(" and c.prov_rfc like '%"+rfc+"%' ");
			}
		}
		if(cuentaBancaria != null){
			if(cuentaBancaria != ""){
				stringSqlQuery.append(" and c.num_cuenta like '%"+cuentaBancaria+"%' ");
			}
		}
		if(mail != null){
			if(mail != ""){
				stringSqlQuery.append(" and c.email like '%"+mail+"%' ");
			}
		}
		if(estatus != null){
			if(!"---- Selecionar ----".equals(estatus)){
				stringSqlQuery.append(" and c.activo = '"+estatus+"' ");
			}
		}
	}



	
}
