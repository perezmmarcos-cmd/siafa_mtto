package finanmadrid.dominio.contabilidad;

import finanmadrid.persistencia.DAO.AmortizacionesDAO;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.CatStatusRecibo;
import finanmadrid.persistencia.pojo.Operaciones;

public class ActualizaStatusProceso extends GenerarContables{

	public void vigenteExigible(Long idOper){
		AmortizacionesDAO dao = new AmortizacionesDAO();
		Amortizaciones amortizaciones = new Amortizaciones();
		AmortizacionesId amortizacionesId = new AmortizacionesId();
		Operaciones operaciones = new Operaciones();
		operaciones.setIdOper(idOper);
		amortizacionesId.setOperaciones(operaciones);
		amortizaciones.setId(amortizacionesId);
		CatStatusRecibo catStatusRecibo = new CatStatusRecibo();
		catStatusRecibo.setIdStatusRecibo(new Long (2));
		amortizaciones.setCatStatusRecibo(catStatusRecibo);
		
		dao.attachDirty(amortizaciones);
	}
	
	public void vencidoExigible(Long idOper){
		AmortizacionesDAO dao = new AmortizacionesDAO();
		Amortizaciones amortizaciones = new Amortizaciones();
		AmortizacionesId amortizacionesId = new AmortizacionesId();
		Operaciones operaciones = new Operaciones();
		operaciones.setIdOper(idOper);
		amortizacionesId.setOperaciones(operaciones);
		amortizaciones.setId(amortizacionesId);
		CatStatusRecibo catStatusRecibo = new CatStatusRecibo();
		catStatusRecibo.setIdStatusRecibo(new Long (3));
		amortizaciones.setCatStatusRecibo(catStatusRecibo);
		
		dao.attachDirty(amortizaciones);
	}
	
	public void vigenteNoexigible (Long idOper){
		AmortizacionesDAO dao = new AmortizacionesDAO();
		Amortizaciones amortizaciones = new Amortizaciones();
		AmortizacionesId amortizacionesId = new AmortizacionesId();
		Operaciones operaciones = new Operaciones();
		operaciones.setIdOper(idOper);
		amortizacionesId.setOperaciones(operaciones);
		amortizaciones.setId(amortizacionesId);
		CatStatusRecibo catStatusRecibo = new CatStatusRecibo();
		catStatusRecibo.setIdStatusRecibo(new Long (1));
		amortizaciones.setCatStatusRecibo(catStatusRecibo);
		
		dao.attachDirty(amortizaciones);
	}
}
