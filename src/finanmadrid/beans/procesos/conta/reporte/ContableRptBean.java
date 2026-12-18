package finanmadrid.beans.procesos.conta.reporte;

import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;

public class ContableRptBean 
{
	private VwLayoutContables layout;
	private Date rinit;
	private Date rend;
	
	
	
	public ContableRptBean() {
		super();
	}

	public ContableRptBean(Long idTransaccion, String numContrato, Long cveTipoProceso, Long cveBanco, Long cveTipoCobro,Date rinit, Date rend, Long idPeriodo) {
		super();
		this.layout =  new VwLayoutContables();
		this.layout.setIdTransaccion(idTransaccion);
		this.layout.setNumCtoCompleto(numContrato);
		this.layout.setIdProceso(cveTipoProceso);
		this.layout.setIdBanco(cveBanco);
		this.layout.setIdTipoCobro(cveTipoCobro);
		this.rinit = Parser.mkDateIni(rinit);
		this.rend = Parser.mkDateFin(rend);
		this.layout.setIdPeriodo(idPeriodo);
	}

	public ContableRptBean(Long idTransaccion, String numContrato, Long cveTipoProceso, Long cveBanco, Long cveTipoCobro, Long cveCartera,Date rinit, Date rend, Long idPeriodo) {
		super();
		this.layout =  new VwLayoutContables();
		this.layout.setIdTransaccion(idTransaccion);
		this.layout.setNumCtoCompleto(numContrato);
		this.layout.setIdProceso(cveTipoProceso);
		this.layout.setIdBanco(cveBanco);
		this.layout.setIdTipoCobro(cveTipoCobro);
		this.layout.setIdPropietario(cveCartera);
		this.rinit = Parser.mkDateIni(rinit);
		this.rend = Parser.mkDateFin(rend);
		this.layout.setIdPeriodo(idPeriodo);
	}
	
	
	
	public VwLayoutContables getLayout() {
		return layout;
	}
	public void setLayout(VwLayoutContables layout) {
		this.layout = layout;
	}
	public Date getRinit() {
		return rinit;
	}
	public void setRinit(Date rinit) {
		this.rinit = rinit;
	}
	public Date getRend() {
		return rend;
	}
	public void setRend(Date rend) {
		this.rend = rend;
	}
}
