package finanmadrid.dominio.procesos.contables;
/**
 * Todos aquellos objetos que estan referenciados en la tabla Cat_guias
 * 
 * @author amarroqu
 *
 */
public interface Guiable {
	
	public Long getNumeroRecibo();
	public Long getReferencia();
	public Long getTipoReferencia();
    public Long getIdBanco();
    
}
