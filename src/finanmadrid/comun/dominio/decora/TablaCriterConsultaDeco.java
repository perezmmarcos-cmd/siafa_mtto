package finanmadrid.comun.dominio.decora;

import java.util.Date;

import org.displaytag.decorator.TableDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.model.TableModel;
import org.displaytag.properties.MediaTypeEnum;

import finanmadrid.persistencia.ext.dao.AmortizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.SaldosImpagadosExtDAO;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.SqlCriteriosConsulta;
import finanmadrid.persistencia.pojo.SqlSaldosAmortiza;

public class TablaCriterConsultaDeco extends TableDecorator
{	
	public String getNumContrato()
	{
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		if(vcc.getId().getOperaciones().getNumeroContrato() == null)
			return null;
		return vcc.getId().getOperaciones().getNumeroContrato();
	}
	
	public String getTipoPersona()
	{
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		if(vcc == null || vcc.getCatRoles() == null || vcc.getCatRoles().getDescripcion() == null)
			return null;
		return vcc.getCatRoles().getDescripcion();
	}
	
	public String getNombre(){
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		if(vcc.getNombre() == null)
			return null;
		return vcc.getNombre();
	}
	
	
	public Date getFechaActiv(){
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		if(vcc.getId().getOperaciones().getFechaActivacion() == null)
			return null;
		return vcc.getId().getOperaciones().getFechaActivacion();
	}
	
	public String getAmortizacion(){
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();		
		if(vcc.getAmortizacion() == null)
			return null;
		return vcc.getAmortizacion();
	}
	
	public String getDetalle(){
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		if(vcc.getDetalle() == null)
			return null;
		return vcc.getDetalle();
	}
	
	public String getSimulador(){
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		if(vcc.getSimulador() == null)
			return null;
		return vcc.getSimulador();
	}
	
	public String getCobros(){
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		if(vcc.getCobros() == null)
			return null;
		return vcc.getCobros();
	}
	
	public String getEstatus(){
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		if(vcc.getId().getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getDescripcion() == null)
			return null;
		return vcc.getId().getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getDescripcion();
	}
	
	
	
	private ImpColumnDecorator icd = null;
	private javax.servlet.jsp.PageContext pc = null;
	private MediaTypeEnum mte = null;
	
	public void init(javax.servlet.jsp.PageContext pageContext, java.lang.Object decorated, TableModel tableModel){
		pc = pageContext;
		
		mte = tableModel.getMedia();
		
	}
	
	
	public Object getMontoFinanciado(){
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		
		icd = new ImpColumnDecorator();			
		try {		
			if(vcc.getMontoFinanciado() == null)				
				return icd.decorate(new Double(0), pc, mte);
			
			return icd.decorate(vcc.getMontoFinanciado(), pc, mte);
		} catch (DecoratorException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			return null;
		}
	}
	
	
	private int identificaEstatus(){
		int bandera=0;
		String status= getEstatus();
		if (status.equals("CANCELADO") || status.equals("ANULADO") ){
			bandera=1;
			return bandera;
		}
		else{
			return bandera;
		}
	}
	
	/*public Object getInsoluto()
	{
		
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		SqlCobrosExtDAO cdao = new SqlCobrosExtDAO();
		//VwSaldosDetalleExtDAO vsddao = new VwSaldosDetalleExtDAO();
		icd = new ImpColumnDecorator();
		try 
		{
			if(vcc == null || vcc.getId()== null || vcc.getId().getOperaciones() == null || vcc.getId().getOperaciones().getIdOper() == null )
				return icd.decorate(new Double(0), pc, mte);
			//VwSaldosDetalle vsd = vsddao.findById(vcc.getId().getOperaciones().getIdOper());
			SqlDetalle detail = cdao.findDetById(vcc.getId().getOperaciones().getIdOper());
			if(detail == null)
				return icd.decorate(new Double(0), pc, mte);
			if(identificaEstatus()==0){ 
			return icd.decorate(detail.getInsoluto(), pc, mte);
			}
			else{
				return icd.decorate("", pc, mte);
			}
			
		} catch (DecoratorException e) {
			return null;
		}							 		
	}*/
	public Object getInsoluto()
	{
		
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		AmortizacionesExtDAO cdao = new AmortizacionesExtDAO();
		//VwSaldosDetalleExtDAO vsddao = new VwSaldosDetalleExtDAO();
		icd = new ImpColumnDecorator();
		try 
		{
			if(vcc == null || vcc.getId()== null || vcc.getId().getOperaciones() == null || vcc.getId().getOperaciones().getIdOper() == null )
				return icd.decorate(new Double(0), pc, mte);
			SqlSaldosAmortiza detail = cdao.findSaldosById(vcc.getId().getOperaciones().getIdOper());
			if(detail == null)
				return icd.decorate(new Double(0), pc, mte);
			if(identificaEstatus()==0){ 
			return icd.decorate(detail.getNoDevengado(), pc, mte);
			}
			else{
				return icd.decorate("", pc, mte);
			}
			
		} catch (DecoratorException e) {
			return null;
		}
	}
	public Object getImpImpagado()
	{
		SqlCriteriosConsulta vcc = (SqlCriteriosConsulta)getCurrentRowObject();
		SaldosImpagadosExtDAO sidao = new SaldosImpagadosExtDAO();
		icd = new ImpColumnDecorator();			
		try 
		{
			SaldosImpagados si = null;
			if(vcc != null && vcc.getId() != null && vcc.getId().getOperaciones() != null && vcc.getId().getOperaciones().getIdOper() != null)
			{
				si = sidao.findByIdAllSts(vcc.getId().getOperaciones().getIdOper());	
			}
			if(si == null || si.getSaldosImpagados() == null)
			{
				return icd.decorate(new Double(0), pc, mte);
			}
			if(identificaEstatus()==0){ 
			return icd.decorate(si.getSaldosImpagados().doubleValue(), pc, mte);
			}
			else{
				return icd.decorate("", pc, mte);
			}
			
		}catch (DecoratorException e) {
			return null;
		}	
		
	}
}
