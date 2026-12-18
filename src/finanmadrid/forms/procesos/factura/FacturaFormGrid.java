package finanmadrid.forms.procesos.factura;

import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Factura;
@SuppressWarnings("serial")
public class FacturaFormGrid  extends ValidatorForm implements ValueObject{
	
	private List<Factura> facturas;

	public List<Factura> getFacturas() {
		return facturas;
	}

	public void setFacturas(List<Factura> facturas) {
		this.facturas = facturas;
	}
	

}
