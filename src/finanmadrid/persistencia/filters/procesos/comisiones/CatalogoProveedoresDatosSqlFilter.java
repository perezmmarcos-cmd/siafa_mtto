package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCatalogoProveedoresDatos;

public class CatalogoProveedoresDatosSqlFilter extends SqlFilter{
	private String idProveedor;
	
	public CatalogoProveedoresDatosSqlFilter(String idProveedor)
	{
		this.idProveedor=idProveedor;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCatalogoProveedoresDatos.class);
		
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

		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	cp.id_proveedor ");
		stringSqlQuery.append("	,caf.id_accesorio_financiado ");
		stringSqlQuery.append("	,cp.nombre ");
		stringSqlQuery.append("	,cp.contacto ");
		stringSqlQuery.append("	,cp.prov_rfc ");
		stringSqlQuery.append("	,cp.email ");
		stringSqlQuery.append("	,cp.num_cuenta ");
		stringSqlQuery.append("	,cb.id_banco ");
		stringSqlQuery.append("	,ctc.cve_tipo_calle ");
		stringSqlQuery.append("	,do.calle ");
		stringSqlQuery.append("	,do.numero_ext ");
		stringSqlQuery.append("	,do.numero_int ");
		stringSqlQuery.append("	,do.cp ");
		stringSqlQuery.append("	,do.colonia ");
		stringSqlQuery.append("	,te.cve_tipo_telefono ");
		stringSqlQuery.append("	,te.telefono ");
		stringSqlQuery.append("	,te.lada ");
		stringSqlQuery.append("	,te.extension ");
		stringSqlQuery.append("	,cac.descripcion nombre_ciudad ");
		stringSqlQuery.append("	,cae.descripcion nombre_estado ");
		stringSqlQuery.append("	,cp.activo ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	from cat_proveedores cp ");
		//stringSqlQuery.append("	inner join fmatf_t_cuentas_bancarias fcb on cp.id_cuentas_bancarias = fcb.id_cuentas_bancarias ");
		stringSqlQuery.append("	left join Rel_Proveedor_Domicilios rd on cp.id_proveedor = rd.id_proveedor ");
		stringSqlQuery.append("	left join domicilios do on rd.id_domicilio = do.id_domicilio ");
		stringSqlQuery.append("	left join cat_tipos_calle ctc on do.cve_tipo_calle = ctc.cve_tipo_calle  ");      
		stringSqlQuery.append("	left join Rel_Proveedor_Telefonos rt on cp.id_proveedor = rt.id_proveedor ");
		stringSqlQuery.append("	left join telefonos te on rt.id_telefono = te.id_telefono "); 
		stringSqlQuery.append("	left join Rel_Acc_Finan_Prov raf on cp.id_proveedor = raf.id_proveedor ");
		stringSqlQuery.append("	left join cat_accesorios_financiados caf on raf.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append("	left join cat_bancos cb on cp.id_banco = cb.id_banco ");
		stringSqlQuery.append("	left join cat_ciudades cac on do.cve_ciudad = cac.cve_ciudad ");
		stringSqlQuery.append("	left join cat_estados cae on do.cve_estado = cae.cve_estado ");
		stringSqlQuery.append("	where cp.id_proveedor = "+getIdProveedor());
		
	}

	public String getIdProveedor() {
		return idProveedor;
	}

	public void setIdProveedor(String idProveedor) {
		this.idProveedor = idProveedor;
	}

	
	
}
