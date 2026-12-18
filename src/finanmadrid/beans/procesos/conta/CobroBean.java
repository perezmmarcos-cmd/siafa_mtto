package finanmadrid.beans.procesos.conta;

import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * @author jbaldera
 * objeto para contabilizar movimientos, evoluciono de solo contabilizar cobros a contabilizar movimientos.
 */
public class CobroBean {
	
	
	private Operaciones opera;	
	private Double monto;
	private boolean provision;
	
	private GuiableOperacion guiableOperacion;
	private Transaccion transaccion;
	
	
	public CobroBean() {
		super();
	}

	public CobroBean(GuiableOperacion guiableOperacion, Transaccion transaccion) {
		super();
		this.guiableOperacion = guiableOperacion;
		this.transaccion = transaccion;
	}
	
	
	public GuiableOperacion getGuiableOperacion() {
		return guiableOperacion;
	}
	public void setGuiableOperacion(GuiableOperacion guiableOperacion) {
		this.guiableOperacion = guiableOperacion;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public boolean isProvision() {
		return provision;
	}
	public void setProvision(boolean facturar) {
		this.provision = facturar;
	}
	public Operaciones getOpera() {
		return opera;
	}
	public void setOpera(Operaciones opera) {
		this.opera = opera;
	}
	public Transaccion getTransaccion() {
		return transaccion;
	}
	public void setTransaccion(Transaccion transaccion) {
		this.transaccion = transaccion;
	}
	
}
