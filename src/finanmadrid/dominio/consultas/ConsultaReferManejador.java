package finanmadrid.dominio.consultas;

import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.apertura.solicitud.fisica.RefPersonalBean;
import finanmadrid.beans.apertura.solicitud.fisica.SolicitudFisicaBean;
import finanmadrid.beans.apertura.solicitud.moral.RefComercialBean;
import finanmadrid.beans.apertura.solicitud.moral.SolicitudMoralBean;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;
import finanmadrid.forms.consulta.ConsultaReferForm;
import finanmadrid.persistencia.ext.pojo.ReferConsPojo;

public class ConsultaReferManejador extends Manejador  
{
	public void cargarDatos(Object obj)
	{
		ConsultaReferForm forma = (ConsultaReferForm)obj;		
		Long idProsOper = forma.getIdProsOper();
		if(idProsOper == null)
			return;
		SolicitudManejador sol = new SolicitudManejador();
		SolicitudOperacionBean so = new SolicitudOperacionBean();
		so.setIdProsOper(idProsOper);
		sol.mkSolOpera(so);
		
		ReferConsPojo [] rcpPersonal= null;
		ReferConsPojo [] rcpMoral= null;
		
		int cuenta = 0;
		
		RefPersonalBean rpb = null;		
		SolicitudFisicaBean sfb = so.getSolFisBean();
	
		if(sfb!=null)
		{
			rcpPersonal= new ReferConsPojo[sfb.getRefPers().size()];
			for(Object vo : sfb.getRefPers())
			{
				rpb = (RefPersonalBean)vo;
				rcpPersonal[cuenta] = new ReferConsPojo();				
				rcpPersonal[cuenta].setNombre(rpb.getRefer().getName());				
				rcpPersonal[cuenta].setParentTitular(rpb.getRefer().getParentescos());
				rcpPersonal[cuenta].setTelef(rpb.getTel().getTele());
				rcpPersonal[cuenta].setTipo("FISICA");
				++cuenta;
			}
		}
		
		
		 
		
		
		RefComercialBean rcb = null;
		SolicitudMoralBean smb = so.getSolMorBean();
		cuenta=0;
		if(smb!=null){
			rcpMoral= new ReferConsPojo[smb.getRefComer().size()];
			
			for(Object vo : smb.getRefComer())
			{							
				rcb = (RefComercialBean) vo;	
				rcpMoral[cuenta] = new ReferConsPojo();
				
				rcpMoral[cuenta].setNombre(rcb.getRefComer().getRazonSocial());
				rcpMoral[cuenta].setTelef(smb.getTitular().getAllTel());
				rcpMoral[cuenta].setParentTitular("Referencia Comercial...");
				rcpMoral[cuenta].setTipo("MORAL");
				++cuenta;
			}
			
		}
		
		if(rcpPersonal!= null && rcpMoral != null){
			ReferConsPojo [] referenc = new ReferConsPojo [rcpPersonal.length + rcpMoral.length];
			int cuentaElem = 0;
			for(int i = 0; i<rcpPersonal.length;i++){
				
				referenc[cuentaElem] = rcpPersonal[i];
				++cuentaElem;
			}
			
			for(int i = 0 ; i<rcpMoral.length;i++){
				
				referenc[cuentaElem] = rcpMoral[i];
				++cuentaElem;
			}
			
			forma.setArrayRefer(referenc);
		}else if(rcpPersonal!= null){
			forma.setArrayRefer(rcpPersonal);
		}else if(rcpMoral != null){
			forma.setArrayRefer(rcpMoral);
		}else{
			forma.setArrayRefer(null);
		}
	}
	
	
}
