package finanmadrid.beans.contabilidad;

import java.util.List;

import finanmadrid.beans.procesos.conta.Contable;
import finanmadrid.constantes.SiafaConstantes.ContaAsiento;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatTiposReferencia;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Operaciones;

@Deprecated
public class ContaBean implements Contable, Cloneable
{
	public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException e) {
            throw new InternalError(e.toString());
        }
    }
	
	private Operaciones opera;
	private CatBancos bank;
	private Contabilidad conta;
	private CatTiposReferencia catRefer;
	private Long idTransaccion;
	private Long recibo;
	private Long refer;
	private Object vo;	
	private List<AsientosContables> asientos;
	private ContaAsiento rever = ContaAsiento.ORDINARIO;
	
	public Contabilidad getConta() {
		return conta;
	}
	public void setConta(Contabilidad conta) {
		this.conta = conta;
	}
	public List<AsientosContables> getAsientos() {
		return asientos;
	}
	public void setAsientos(List<AsientosContables> asientos) {
		this.asientos = asientos;
	}
	public Object getVo() {
		return vo;
	}
	public void setVo(Object vo) {
		this.vo = vo;
	}
	public Long getIdTransaccion() {
		return idTransaccion;
	}
	public void setIdTransaccion(Long idTransaccion) {
		this.idTransaccion = idTransaccion;
	}
	public CatBancos getBank() {
		return bank;
	}
	public void setBank(CatBancos bank) {
		this.bank = bank;
	}
	public Long getRecibo() {
		return recibo;
	}
	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}
	public Long getRefer() {
		return refer;
	}
	public void setRefer(Long refer) {
		this.refer = refer;
	}
	public CatTiposReferencia getCatRefer() {
		return catRefer;
	}
	public void setCatRefer(CatTiposReferencia catRefer) {
		this.catRefer = catRefer;
	}
	public Operaciones getOpera() {
		return opera;
	}
	public void setOpera(Operaciones opera) {
		this.opera = opera;
	}
	public ContaAsiento getRever() {
		return rever;
	}
	public void setRever(ContaAsiento rever) {
		this.rever = rever;
	}	
}
