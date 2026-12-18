package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.beans.consulta.TablaAmortizacionBean;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.consulta.AmortizacionForm;
import finanmadrid.forms.consulta.TablaAmortizacionForm;
import finanmadrid.persistencia.ext.dao.BasePagosExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class AmortizacionManejador extends Manejador
{
	protected transient final OperacionesExtDAO odao = new OperacionesExtDAO();
	private transient final BasePagosExtDAO bpdao = new BasePagosExtDAO();
	private transient final VwClientesProspectoExtDAO vcpdao = new VwClientesProspectoExtDAO();
	
	public void mkBean(AmortizacionForm bean, Long idProsOper)
	{
		if(idProsOper == null)
			return;
		bean.setClient(vcpdao.findById(idProsOper));
		bean.setOper(odao.findByIdProsOper(idProsOper));
		if(bean.getOper() == null)
			return;
		bean.setLstAmortiza(findAmortizaOper(bean.getOper().getIdOper()));
	}
	
	public List<SqlAmortizaciones> findAmortizaOper(Long idOper)
	{
		return bpdao.mkAmortizaOper(idOper);
	}
	
	public int pagosAmortiza(List<SqlAmortizaciones> amortiza)
	{
		int pagos = 0;
		for(SqlAmortizaciones amor : amortiza)
		{
			switch(AmortizaDeco.getStatus(amor))
			{
				case PAGADO:
					pagos++;
			}
		}
		return pagos;
	}
	
	private void getOpera(TablaAmortizacionBean bean, Long idOper, Long idProsOper)
	{
		if(idOper != null)
		{
			bean.setOperaciones(odao.findById(idOper));
			return;
		}
		if(idProsOper != null)
		{
			bean.setOperaciones(odao.findByIdProsOper(idProsOper));
		}
	}
	private void mkBean(Long idOper, Long idProsOper,  TablaAmortizacionBean bean,List<FmatfTBitComisionInteres> listaComisionesInteres
			, List<FmatfTSaldoComisionInteres> listaFmatfTSaldoComisionInteres){
		if(bean.getOperaciones() == null)
			return;
		VwClientesProspectoExtDAO vwClientesProspectoExtDAO = new VwClientesProspectoExtDAO();
		VwClientesProspecto cliente = vwClientesProspectoExtDAO.findById(idProsOper);
		bean.setVwclientesprospecto(cliente);
		
		bean.setLstAmortiza(findAmortizaOper(idOper));
		if(!bean.getLstAmortiza().isEmpty()){
			for (SqlAmortizaciones element : bean.getLstAmortiza()) {
				if(listaComisionesInteres != null){
					for (FmatfTBitComisionInteres fmatfTBitComisionInteres : listaComisionesInteres) {
						if(element.getId().getNumeroRecibo().equals(fmatfTBitComisionInteres.getRecibo())){
							element.setComisionInteres(fmatfTBitComisionInteres.getComision());
							element.setComisionIva(fmatfTBitComisionInteres.getIva_comision());
						}
					}					
				}
			}
		}
		Double comisionInteresPagada = 0.0;
		if(!bean.getLstAmortiza().isEmpty()){
			for (SqlAmortizaciones element : bean.getLstAmortiza()) {
				if(listaFmatfTSaldoComisionInteres != null){
					for (FmatfTSaldoComisionInteres fmatfTSaldoComisionInteres : listaFmatfTSaldoComisionInteres) {
						if(element.getId().getNumeroRecibo().equals(fmatfTSaldoComisionInteres.getRecibo())){
							if(fmatfTSaldoComisionInteres.getComision()!= null){
								 comisionInteresPagada = comisionInteresPagada + fmatfTSaldoComisionInteres.getComision();
								 element.setPagoComisionInteres(comisionInteresPagada);
							}
						}
					}	
					comisionInteresPagada =0.0;
				}
			}
		}
		Double comisionIvaPagada = 0.0;
		if(!bean.getLstAmortiza().isEmpty()){
			for (SqlAmortizaciones element : bean.getLstAmortiza()) {
				if(listaFmatfTSaldoComisionInteres != null){
					for (FmatfTSaldoComisionInteres fmatfTSaldoComisionInteres : listaFmatfTSaldoComisionInteres) {
						if(element.getId().getNumeroRecibo().equals(fmatfTSaldoComisionInteres.getRecibo())){
							if(fmatfTSaldoComisionInteres.getIva_comision()!= null){
								comisionIvaPagada = comisionIvaPagada+fmatfTSaldoComisionInteres.getIva_comision();
								element.setPagoComisionIva(comisionIvaPagada);
							}
						}

					}		
					comisionIvaPagada =0.0;

				}
			}
		}

	}
	
	public void cargarDatos (Object obj, List<FmatfTBitComisionInteres> listaComisionesInteres, List<FmatfTSaldoComisionInteres> listaFmatfTSaldoComisionInteres){
		TablaAmortizacionForm forma = (TablaAmortizacionForm)obj;
		TablaAmortizacionBean bean = new TablaAmortizacionBean();
		getOpera(bean, Parser.mkLong(forma.getIdOper()), Parser.mkLong(forma.getIdProsOper()));
		Long idProsOper = null;
		if(forma.getIdOper()!= null){
			if(!"".equals(forma.getIdOper())){
				OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();
				Operaciones opera = operacionesExtDAO.findByIdOper(Parser.mkLong(forma.getIdOper()));
				idProsOper = opera.getProspectoOperaciones().getIdProsOper();
			}
		}
		
		mkBean(Parser.mkLong(forma.getIdOper()), idProsOper,bean,listaComisionesInteres,listaFmatfTSaldoComisionInteres);
		forma.setLstTablaAmortiza(bean.getLstAmortiza());
		forma.setFechaFirma(Parser.shDate(bean.getOperaciones().getFechaFirma()));
		forma.setDblInteres(bean.getSumaInteres());		
		forma.setDblAmortizacion(bean.getSumaAmortizacion());
		forma.setDblIva(bean.getSumaIva());
		forma.setDblMensualidad(bean.getSumaMensualidad());
		forma.setDblMoratorios(bean.getSumaMoratorios());
				
		forma.setTxtContrato(bean.getOperaciones().getNumeroContrato());
		forma.setTxtReferencia(bean.getOperaciones().getReferenciaUnica());
		forma.setTxtNombreCliente(Decora.getFullName(bean.getVwclientesprospecto()));
		
		forma.setIdOper(bean.getOperaciones().getIdOper().toString());
		
	}
}