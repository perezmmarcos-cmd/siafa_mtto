package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.beans.apertura.solicitud.AvalBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.apertura.solicitud.moral.MoralBean;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;
import finanmadrid.forms.consulta.ConsultaAvalForm;
import finanmadrid.persistencia.ext.pojo.AvalesPojo;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;

public class ConsultaAvalManejador extends Manejador 
{
	public void cargarDatos(Object obj)
	{
		ConsultaAvalForm forma = (ConsultaAvalForm)obj;		
		Long idProsOper = new Long(forma.getIdProsOper());
		if(idProsOper == null)
			return;
		SolicitudManejador sol = new SolicitudManejador();
		SolicitudOperacionBean so = new SolicitudOperacionBean();
		so.setIdProsOper(idProsOper);
		sol.mkSolOpera(so);
		
		AvalesPojo [] avp= new AvalesPojo[so.getAvales().size()];
		int cuenta =0;
		
		for(AvalBean ab : so.getAvales())
		{
			List<DomiciliosExt> doms = null;
			if(ab.getMora()!=null)
			{
				MoralBean perMor = ab.getMora();
				avp[cuenta] = new AvalesPojo();
				avp[cuenta].setNombre(perMor.getMoral().getRazonsocial());
				avp[cuenta].setRfc(perMor.getMoral().getRfc());
				avp[cuenta].setTipo("MORAL");
				avp[cuenta].setTel(perMor.getAllTel());
				doms = perMor.getDoms(); 
			}
			
			if(ab.getFis()!=null)
			{
				avp[cuenta] = new AvalesPojo();
				if(ab.getFis().getCatTele() != null && !ab.getFis().getCatTele().isEmpty())
					avp[cuenta].setTel(ab.getFis().getCatTele().get(0).getTele()); 				
				avp[cuenta].setNombre(ab.getFis().getFis().getName());
				avp[cuenta].setRfc(ab.getFis().getFis().getRfc());
				avp[cuenta].setTipo("FISICA");
				doms = ab.getFis().getCatDom();
			}
			if(doms != null)
			{
				for(DomiciliosExt dom : doms)
				{
					avp[cuenta].setDomicilio(dom.getDomAll());
				}
			}
			++cuenta;
		}		
		forma.setArrayAva2(avp);
	}
	
}
