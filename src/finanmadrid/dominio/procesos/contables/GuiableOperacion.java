package finanmadrid.dominio.procesos.contables;
/**
 * FIXME: Provisional solo por el cierre de septiembre 
 * 
 * @author amarroqu
 *
 */
public interface GuiableOperacion extends Guiable {
	
	public Long getIdOper();
	public Long getIdEstatusCartera();
	public Long getIdTipoCartera();
	
}
