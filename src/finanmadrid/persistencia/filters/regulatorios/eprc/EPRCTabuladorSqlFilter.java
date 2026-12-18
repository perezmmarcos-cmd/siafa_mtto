package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class EPRCTabuladorSqlFilter extends SqlFilter {
	
	
	public static final int LIMITE_SUPERIOR = 1;
	public static final int LIMITE_INFERIOR = 2;
	
	private Long cveTipoTabulacion;
	private Long idTipoCartera;
	private Integer atrasos;
	private Double valor;
	private int limite;
	
	

	public EPRCTabuladorSqlFilter(Long cveTipoTabulacion, Long idTipoCartera, Integer atrasos, Double valor, int limite) {
		super();
		this.cveTipoTabulacion = cveTipoTabulacion;
		this.idTipoCartera = idTipoCartera;
		this.atrasos = atrasos;
		this.valor = valor;
		this.limite = limite;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select et.valor   ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from FMATF_T_EPRC_TABULADOR et  ");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append(" where et.id_tipo_cartera = :idTipoCartera ");
		stringSqlQuery.append(" and et.cve_tipo_tabulacion = :cveTipoTabulacion ");
		
		if (atrasos != null && atrasos.equals(1)) {
			stringSqlQuery.append(" and et.atrasos = :atrasos ");
		} else {
			stringSqlQuery.append(" and et.atrasos is null ");
		}
		
		if (valor == null) {
			stringSqlQuery.append(" and (et.minimo  is null and et.maximo is null) ");
		} else {
			if (LIMITE_INFERIOR == limite) {
				stringSqlQuery.append(" and ((et.minimo <= :valor and et.maximo > :valor) or (et.minimo is null and et.maximo > :valor) or (et.minimo <= :valor and et.maximo is null)) ");
				
			} else if (LIMITE_SUPERIOR == limite) {
				stringSqlQuery.append(" and ((et.minimo < :valor and et.maximo >= :valor) or (et.minimo is null and et.maximo >= :valor) or (et.minimo < :valor and et.maximo is null)) ");
			}
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idTipoCartera", idTipoCartera);
		
		query.setParameter("cveTipoTabulacion", cveTipoTabulacion);
				
		if (atrasos != null && atrasos.equals(1)) {
			query.setParameter("atrasos", atrasos);	
		}
		
		if (valor != null) {
			query.setParameter("valor", valor);	
		}
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
	}

}

