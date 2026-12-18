package finanmadrid.dominio.catalogos;
import java.util.List;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.persistencia.DAO.RelPerfilObjetosDAO;
import finanmadrid.persistencia.ext.dao.CatObjetosExtDAO;
import finanmadrid.persistencia.ext.pojo.TreePerfil;
import finanmadrid.persistencia.ext.pojo.TreePerfilId;
import finanmadrid.persistencia.pojo.CatModulos;
import finanmadrid.persistencia.pojo.CatModulosId;
import finanmadrid.persistencia.pojo.CatObjetos;
import finanmadrid.persistencia.pojo.CatObjetosId;
import finanmadrid.persistencia.pojo.CatPantallas;
import finanmadrid.persistencia.pojo.CatPantallasId;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatSistemas;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;
import finanmadrid.persistencia.pojo.RelPerfilObjetosId;

public class TreePerfilesManejador {
	CatObjetosExtDAO catObj=new CatObjetosExtDAO();
	
	/**
	 * 
	 */
	public String   getTree(Long idPerfil ,String contexto){
		String tree=generateModulos(contexto,idPerfil);
		return tree;
	}
	
	
	/*
	 * 
	 */
	private String generateModulos(String contexto,Long idPerfil){
		CatalogosManejador cat = new CatalogosManejador();
		List<NombreValor> cm =(List<NombreValor>)cat.lstModulo(new CatModulos(new CatModulosId(null,new CatSistemas(new Long(1L),null)),null));
		String treeString="";
		int i=0;
		for(NombreValor val:cm){
			if(i!=0){
				TreePerfilId id=new TreePerfilId();
				TreePerfil tree=new TreePerfil();
				id.setIdModulo(Long.valueOf(val.getValor()));
				tree.setNombreModulo(val.getNombre());
				tree.setId(id);
				treeString+=addNodeModulo(tree);
			}
			i++;
		}		
		treeString+=generateScreenWithOut(contexto,idPerfil);
		return treeString;
	}

	/**
	 * 
	 * @param contexto
	 * @return
	 */
	private String generateScreenWithOut(String contexto,Long idPerfil){
		String treeString="";		
		finanmadrid.persistencia.ext.dao.CatPantallasExtDAO catPantalla=new finanmadrid.persistencia.ext.dao.CatPantallasExtDAO();
		List<CatPantallas> pantallas=catPantalla.findByPantallaWithOutAnt();
		for(CatPantallas pantalla:pantallas){
			pantalla.getNombre();
			 CatPantallasId pantallaId=pantalla.getId();			 
			 CatModulos catModulo=pantallaId.getCatModulos();			 
			 	TreePerfilId id=new TreePerfilId();
				TreePerfil tree=new TreePerfil();
				id.setIdModulo(catModulo.getId().getCveModulo());
				id.setIdPantalla(pantallaId.getCvePantalla());
				tree.setId(id);
				tree.setNombrePantalla(pantalla.getDescripcion());
				treeString+=addNodePantalla( tree , contexto);
				treeString+=addObjects(pantalla,idPerfil);
				treeString+=recursivaScreen(pantalla.getId().getCvePantalla(),contexto,idPerfil);
				
		}
	 return treeString;	
	}
	/**
	 * 
	 * @param idScreen
	 * @param contexto
	 * @return
	 */
	private String  recursivaScreen(Long idScreen,String contexto,Long idPerfil){
		String treeString="";		
			CatPantallas catPantallas=new CatPantallas();
			catPantallas.setCvePantallaAnt(idScreen);
			finanmadrid.persistencia.ext.dao.CatPantallasExtDAO catDao=new finanmadrid.persistencia.ext.dao.CatPantallasExtDAO();
			List<CatPantallas> pantallas= catDao.findBy(catPantallas);
			if(pantallas!=null&&!pantallas.isEmpty()){
				for(CatPantallas catPantallaChild:pantallas){					
					TreePerfilId id=new TreePerfilId();
					TreePerfil tree=new TreePerfil();
					id.setIdModulo( catPantallaChild.getId().getCatModulos().getId().getCveModulo());
					id.setIdPantalla(catPantallaChild.getId().getCvePantalla());			
					tree.setId(id);
					tree.setPantallaAnt(catPantallaChild.getCvePantallaAnt());
					tree.setNombrePantalla(catPantallaChild.getDescripcion());
					tree.setDescripcionPantalla(catPantallaChild.getDescripcion());
					treeString+=addNodePantalla(tree , contexto);
					treeString+=addObjects(catPantallaChild,idPerfil);
					treeString+=recursivaScreen(catPantallaChild.getId().getCvePantalla(),contexto,idPerfil);
				}
		}
		return treeString;
		
	}
	
	
	/**
	 * 
	 * @param pantalla
	 * @return
	 */
	private String addObjects(CatPantallas pantalla,Long idPerfil){
		String treeString="";
		CatObjetos catObjeto=new CatObjetos();
		CatObjetosId catObjetoId=new  CatObjetosId();
		catObjetoId.setCatPantallas(pantalla);
		catObjeto.setId(catObjetoId);
		CatObjetosExtDAO catObjetosDao=new CatObjetosExtDAO();
		List <CatObjetos> catObjetos = catObjetosDao.findByEntidad(pantalla);
		for(CatObjetos objeto:catObjetos){
			TreePerfilId id=new TreePerfilId();
			TreePerfil tree=new TreePerfil();						
			id.setIdModulo( pantalla.getId().getCatModulos().getId().getCveModulo());
			id.setIdPantalla(pantalla.getId().getCvePantalla());
			id.setIdObjeto(objeto.getId().getCveObjeto());
			tree.setId(id);
			tree.setExiste(findPerfilObjeto(objeto, idPerfil));
			tree.setNombreObjeto(objeto.getDescripcion());
			tree.setDescripcionObjeto(objeto.getDescripcion());
			treeString+=addNodeObjeto(tree);			
		}
		return treeString;
	}
	
	/**
	 * 
	 * @param objeto
	 * @param idPerfil
	 * @return
	 */
	private boolean findPerfilObjeto(CatObjetos objeto,Long idPerfil){
		RelPerfilObjetos relPerObj = new RelPerfilObjetos();
		relPerObj.setId(new RelPerfilObjetosId());
		relPerObj.getId().setCatPerfiles(new CatPerfiles());
		relPerObj.getId().getCatPerfiles();
		relPerObj.getId().getCatPerfiles().setCvePerfil(idPerfil);
		relPerObj.getId().setCatObjetos(objeto);
		RelPerfilObjetosDAO relPerfil=new RelPerfilObjetosDAO();
		RelPerfilObjetos objetoExiste=relPerfil.findById(relPerObj.getId());
		if(objetoExiste!=null){
			return true;
		}
		else{
			return false;
		}		
	}

	/**
	 * @author JESUSECHN
	 * @param add  1 add  and put var  2 only add object 3 look for the node
	 * @param level
	 * @param root
	 * @param dat
	 * @return
	 */
	public String addNodeModulo(TreePerfil tree){
			String temp="";		
			temp="\t root.appendChild(new Tree.TreeNode({text: '"+tree.getNombreModulo()+"',id:'"+tree.getId().getIdModulo()+"' ,checked : "+tree.getExiste()+"}));\n";		
			return temp;		
	}
	
	/**
	 * @author JESUSECHN
	 * @param add  1 add  and put var  2 only add object 3 look for the node
	 * @param level
	 * @param root
	 * @param dat
	 * @return
	 */
	public String addNodePantalla(TreePerfil tree ,String contexto){
			String temp="";		
			if(tree.getPantallaAnt()!=null){
				temp="\t tree.getNodeById('"+tree.getId().getIdModulo()+"-"+tree.getPantallaAnt()+"').appendChild(new Tree.TreeNode({text: '"+tree.getNombrePantalla()+"' , id:'"+tree.getId().getIdModulo()+"-"+tree.getId().getIdPantalla()+"' ,checked : "+tree.getExiste()+" ,icon:'"+contexto+"/images/prompt.gif' }));\n";
			}
			else{
				temp="\t tree.getNodeById('"+tree.getId().getIdModulo()+"').appendChild(new Tree.TreeNode({text: '"+tree.getNombrePantalla()+"' , id:'"+tree.getId().getIdModulo()+"-"+tree.getId().getIdPantalla()+"' ,checked : "+tree.getExiste()+",icon:'"+contexto+"/images/prompt.gif'}));\n";
			}
			return temp;		
	}
	
	/**
	 * @author JESUSECHN
	 * @param add  1 add  and put var  2 only add object 3 look for the node
	 * @param level
	 * @param root
	 * @param dat
	 * @return
	 */
	public String addNodeObjeto(TreePerfil tree){
			String temp="";	
			if(tree.getId().getIdObjeto()!=null && tree.getId().getIdObjeto().intValue() !=0)
			{
				temp="\t tree.getNodeById('"+tree.getId().getIdModulo()+"-"+tree.getId().getIdPantalla()+"').appendChild(new Tree.TreeNode({text: '"+tree.getDescripcionObjeto()+"' , id:'"+tree.getId().getIdModulo()+"-"+tree.getId().getIdPantalla()+"-"+tree.getId().getIdObjeto()+"' ,checked : "+tree.getExiste()+"}));\n";
			}
			return temp;		
	}	
}
