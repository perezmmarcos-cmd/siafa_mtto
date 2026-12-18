package finanmadrid.dominio.cobranza;

import finanmadrid.beans.cobranza.CarteraBean;
import finanmadrid.beans.cobranza.ZonarBean;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.EmpresaCarteraSubzona;
import finanmadrid.persistencia.pojo.EmpresaCarteraZona;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class CobranzaManejador extends SiafaManejador implements CobranzaService{
	//private transient final EmpresaCarteraSubzonaExtDAO ecszdao = new EmpresaCarteraSubzonaExtDAO();
	//private transient final CarteraExtDAO cdao = new CarteraExtDAO();
	//runner tree
	
	/*
	 * 
	 */
	public void eliminarVinculoReestructura(Long idOper) throws FinanMadridException{	
		try {
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.idOper = ? ", idOper);
			eliminar(fmatFtRelReestructurados);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error eliminarVinculoReestructura");
		}
	}
	
	/*
	 * 
	 */
	public void guardarCancelacionNuevaReestructurada(Long idProsOper) throws FinanMadridException{	
		try {
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.CANCELADO.getClave()));
			guardar(prospectoOperaciones);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarCancelacionNuevaReestructurada");
		}
	}
	
	
	public void asigna(CarteraBean carte, ZonarBean zonar){	
		zonar.setCand(null);
		zonar.setAsigCand(null);
		Long nid[] = carte.mkINivel();
		rootTree(zonar, nid, zonar);
		if(zonar.getCand() instanceof EmpresasCartera)
			carte.setEmpresa((EmpresasCartera)zonar.getCand());
		else if(zonar.getCand() instanceof EmpresaCarteraZona)
			carte.setEmpresa(((EmpresaCarteraZona)zonar.getCand()).getId().getEmpresasCartera());
		else if(zonar.getCand() instanceof EmpresaCarteraSubzona)
			carte.setEmpresa(((EmpresaCarteraSubzona)zonar.getCand()).getId().getEmpresaCarteraZona().getId().getEmpresasCartera());
	}
	
	private void rootTree(ZonarBean runner, Long nid[], ZonarBean root) {
		if(runner == null || root.getCand() != null){
			return;
		}
		if(nid[0] != null){
			carteTree(runner.getBranch(nid[0]), nid, root);
		}
		if(root.getCand() != null ){
			return;
		}
		root.setCand(runner.getVo());
	}
	
	private void carteTree(ZonarBean runner, Long nid[], ZonarBean root) {
		if(runner == null || root.getCand() != null){
			return;
		}
		if(runner.getVos() != null && nid[1] != null){
			for(ZonarBean emp : runner.getVos().values()){
				if(emp.getVos() != null && emp.getVos().containsKey(nid[1])){
					zoneTree(emp.getBranch(nid[1]), nid, root);
				}
			}
		}
		if(root.getCand() != null){
			return;
		}
		
		for(ZonarBean emp : runner.getVos().values()){
			root.setCand(emp.getVo());
			return;
		}
	}
	
	private void zoneTree(ZonarBean runner, Long nid[], ZonarBean root){
		if(runner == null || root.getCand() != null){
			return;
		}
		if(runner.getVos() == null ){
			root.setCand(runner.getVo());
			return;
		}
		if(nid[2] != null && runner.getVos().containsKey(nid[2])){
			szoneTree(runner.getBranch(nid[2]), root);
		}
		if(root.getCand() != null){
			return;
		}
	}

	private void szoneTree(ZonarBean runner, ZonarBean root) {
		if(runner == null || root.getCand() != null){
			return;
		}
		root.setCand(runner.getVo());
	}
}
