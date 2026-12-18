package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.filters.HqlFilter;
/**
 * Regresa todas las autenticaciones en el sistema. (Vw_Autenticaciones)
 * 
 * @author amarroqu
 *
 */
public class AutenticacionesHqlFilter extends HqlFilter {

	private String nombre;
	private String paterno;
	private String materno;
	private String nombrePres;
	private String paternoPres;
	private String maternoPres;
	private Date fechaIni;
	private Date fhFin;
	
	
	public AutenticacionesHqlFilter(String nombre, String paterno, String materno, String nombrePres, String paternoPres, String maternoPres, Date fechaIni, Date fhFin) {
		super();
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.nombrePres = nombrePres;
		this.paternoPres = paternoPres;
		this.maternoPres = maternoPres;
		this.fechaIni = fechaIni;
		this.fhFin = fhFin;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from VwAutenticaciones as model ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		String conector = "where ";
		if (Str.tieneValor(nombre)) {
			stringHqlQuery.append(conector +"upper(model.nombre) like :nombre ");
			conector = "and ";
		}
		if (Str.tieneValor(paterno)) {
			stringHqlQuery.append(conector +"upper(model.paterno) like :paterno ");
			conector = "and ";
		}
		if (Str.tieneValor(materno)) {
			stringHqlQuery.append(conector +"upper(model.materno) like :materno " );
			conector = "and ";
		}
		if (Str.tieneValor(nombrePres)) {
			stringHqlQuery.append(conector +"upper(model.nombrePres) like :nombrePres ");
			conector = "and ";
		}
		if (Str.tieneValor(paternoPres)) {
			stringHqlQuery.append(conector +"upper(model.paternoPres) like :paternoPres ");
			conector = "and ";
		}
		if (Str.tieneValor(maternoPres)) {
			stringHqlQuery.append(conector +"upper(model.maternoPres) like :maternoPres ");
			conector = "and ";
		}
		if (fechaIni!= null) {
			stringHqlQuery.append(conector +"model.fechaAutentica between :fechaIni and :fechaFin ");
		}

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (Str.tieneValor(nombre)) {
			query.setParameter("nombre", "%"+nombre+"%");
		}
		if (Str.tieneValor(paterno)) {
			query.setParameter("paterno", "%"+paterno+"%");
		}
		if (Str.tieneValor(materno)) {
			query.setParameter("materno", "%"+materno+"%");
		}
		if (Str.tieneValor(nombrePres)) {
			query.setParameter("nombrePres", "%"+nombrePres+"%");
		}
		if (Str.tieneValor(paternoPres)) {
			query.setParameter("paternoPres", "%"+paternoPres+"%");
		}
		if (Str.tieneValor(maternoPres)) {
			query.setParameter("maternoPres", "%"+maternoPres+"%");
		}
		if (fechaIni != null) {
			query.setParameter("fechaIni", fechaIni);
			query.setParameter("fechaFin", fhFin);
		}
	}

}
