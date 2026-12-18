package finanmadrid.dominio.catalogos;


public class CatNivelesManejador //extends Manejador
{

//	private CatNivel1 niv1 = new CatNivel1();
//	private CatNivel1Id niv1Id = new CatNivel1Id();
//	private CatNivel1ExtDAO niv1DAO = new CatNivel1ExtDAO();
//	private CatNivel2 niv2 = new CatNivel2();
//	private CatNivel2Id niv2Id = new CatNivel2Id();
//	private CatNivel2ExtDAO niv2DAO = new CatNivel2ExtDAO();
//	private CatNivel3 niv3 = new CatNivel3();
//	private CatNivel3Id niv3Id = new CatNivel3Id();
//	private CatNivel3ExtDAO niv3DAO = new CatNivel3ExtDAO();
//	private CatNivel4 niv4 = new CatNivel4();
//	private CatNivel4Id niv4Id = new CatNivel4Id();
//	private CatNivel4ExtDAO niv4DAO = new CatNivel4ExtDAO();
//	private CatNivel5 niv5 = new CatNivel5();
//	private CatNivel5Id niv5Id = new CatNivel5Id();
//	private CatNivel5ExtDAO niv5DAO = new CatNivel5ExtDAO();
//	
//	public void cargaDatos(CatNivelesForm forma){
//		cargaCombos(forma);
//	}
//	
//	public void guardarDatos(CatNivelesForm forma){
//		if (Parser.isCad(forma.getCboNiveles())){
//			if (validaDatos(forma)){
//				if (guarda(forma)){
//					forma.setMsg("Los Datos se Guardaron Correctamente....");
//				}else{
//					forma.setMsg("Existio un Error al Guardar los Datos....");
//				}
//			}else{
//				forma.setMsg("Verifique los Datos a Guardar y vuelva a Intentarlo....");
//			}
//		}else{
//			forma.setMsg("Seleccione el Nivel a Registrar....");
//		}
//	}
//	
//	private boolean guarda(CatNivelesForm forma){
//		Session session = org.fmm.dao.HibernateSessionFactory.getSession();
//		Transaction tx = session.beginTransaction();
//		session.flush();
//		session.clear();
//		tx.begin();
//		String cveNivel = null, cveNivelP = null;
// 		try{
// 			
// 			if (forma.getCboNiveles().equals("3")){
// 				niv1Id.setCatCompanias(new CatCompanias());
// 				niv1Id.getCatCompanias().setId(new CatCompaniasId());
// 				niv1Id.getCatCompanias().getId().setIdCompania(1L);
// 				niv1Id.getCatCompanias().getId().setCatPaises(new CatPaises());
// 				niv1Id.getCatCompanias().getId().getCatPaises().setIdPais(1L);
// 				niv1Id.setIdNivel1(niv1DAO.maxIdNivel1());
// 				cveNivel = niv1Id.getIdNivel1().toString();
// 				cveNivelP = Parser.lpad(cveNivel,'0',4);
// 				niv1.setId(niv1Id);
// 				niv1.setCveNivel1(cveNivelP);
// 				niv1.setDescripcion(forma.getTxtNivel1());
// 				
// 				niv1DAO.attachDirty(niv1);
// 			}else{
// 				if (forma.getCboNiveles().equals("4")){
// 					
// 					niv1Id.setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
// 					niv1Id.setCatCompanias(new CatCompanias());
// 	 				niv1Id.getCatCompanias().setId(new CatCompaniasId());
// 	 				niv1Id.getCatCompanias().getId().setIdCompania(1L);
// 	 				niv1Id.getCatCompanias().getId().setCatPaises(new CatPaises());
// 	 				niv1Id.getCatCompanias().getId().getCatPaises().setIdPais(1L);
// 					
// 	 				niv2Id.setCatNivel1(new CatNivel1());
// 	 				niv2Id.getCatNivel1().setId(niv1Id);
// 					niv2Id.setIdNivel2(niv2DAO.maxIdNivel2());
// 					niv2.setId(niv2Id);
// 					cveNivel = niv2Id.getIdNivel2().toString();
// 	 				cveNivelP = Parser.lpad(cveNivel,'0',4);
// 	 				niv2.setCveNivel2(cveNivelP);
// 					niv2.setDescripcion(forma.getTxtNivel2());
// 	 				
// 	 				niv2DAO.attachDirty(niv2);
// 				}else{
// 					if (forma.getCboNiveles().equals("5")){
// 						
// 						niv1Id.setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
// 						niv1Id.setCatCompanias(new CatCompanias());
// 	 	 				niv1Id.getCatCompanias().setId(new CatCompaniasId());
// 	 	 				niv1Id.getCatCompanias().getId().setIdCompania(1L);
// 	 	 				niv1Id.getCatCompanias().getId().setCatPaises(new CatPaises());
// 	 	 				niv1Id.getCatCompanias().getId().getCatPaises().setIdPais(1L);
// 	 	 				
// 	 	 				niv3Id.setCatNivel2(new CatNivel2());
// 	 	 				niv2Id.setIdNivel2(Parser.mkLong(forma.getCboNivel2()));
// 	 	 				niv2Id.setCatNivel1(new CatNivel1());
// 	 	 				niv2Id.getCatNivel1().setId(niv1Id);
// 	 					niv2.setId(niv2Id);
// 	 					
// 	 					niv3Id.setCatNivel2(niv2);
// 						niv3Id.setIdNivel3(niv3DAO.maxIdNivel3());
// 						niv3.setId(niv3Id);
// 						cveNivel = niv3Id.getIdNivel3().toString();
// 	 	 				cveNivelP = Parser.lpad(cveNivel,'0',4);
// 	 	 				niv3.setCveNivel3(cveNivelP);
// 	 	 				niv3.setDescripcion(forma.getTxtNivel3());
// 	 	 				
// 	 	 				niv3DAO.attachDirty(niv3);
// 					}else{
// 						if (forma.getCboNiveles().equals("6")){
// 							
// 							niv1Id.setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
// 	 						niv1Id.setCatCompanias(new CatCompanias());
// 	 	 	 				niv1Id.getCatCompanias().setId(new CatCompaniasId());
// 	 	 	 				niv1Id.getCatCompanias().getId().setIdCompania(1L);
// 	 	 	 				niv1Id.getCatCompanias().getId().setCatPaises(new CatPaises());
// 	 	 	 				niv1Id.getCatCompanias().getId().getCatPaises().setIdPais(1L);
// 	 	 	 				
// 	 	 	 				niv2Id.setIdNivel2(Parser.mkLong(forma.getCboNivel2()));
// 	 	 	 				niv2Id.setCatNivel1(new CatNivel1());
// 	 	 	 				niv2Id.getCatNivel1().setId(niv1Id);
// 	 	 	 				niv2.setId(niv2Id);
// 	 	 	 				
// 							niv4Id.setCatNivel3(new CatNivel3());
// 							niv3Id.setIdNivel3(Parser.mkLong(forma.getCboNivel3()));
// 							niv3Id.setCatNivel2(niv2);
// 							niv3.setId(niv3Id);
// 							
// 							niv4Id.setIdNivel4(niv4DAO.maxIdNivel4());
// 							niv4Id.setCatNivel3(niv3);
// 							niv4.setId(niv4Id);
// 							cveNivel = niv4Id.getIdNivel4().toString();
// 	 	 	 				cveNivelP = Parser.lpad(cveNivel,'0',4);
// 							niv4.setCveNivel4(cveNivelP);
// 							niv4.setDescripcion(forma.getTxtNivel4());
// 							
// 							niv4DAO.attachDirty(niv4);
// 						}else{
// 							if (forma.getCboNiveles().equals("7")){
// 								niv1Id.setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
// 	 	 						niv1Id.setCatCompanias(new CatCompanias());
// 	 	 	 	 				niv1Id.getCatCompanias().setId(new CatCompaniasId());
// 	 	 	 	 				niv1Id.getCatCompanias().getId().setIdCompania(1L);
// 	 	 	 	 				niv1Id.getCatCompanias().getId().setCatPaises(new CatPaises());
// 	 	 	 	 				niv1Id.getCatCompanias().getId().getCatPaises().setIdPais(1L);
// 	 	 	 	 				
// 	 	 	 	 				niv2Id.setIdNivel2(Parser.mkLong(forma.getCboNivel2()));
// 	 	 	 	 				niv2Id.setCatNivel1(new CatNivel1());
// 	 	 	 	 				niv2Id.getCatNivel1().setId(niv1Id);
// 	 	 	 	 				niv2.setId(niv2Id);
// 	 	 	 	 				
// 	 	 	 	 				niv3Id.setIdNivel3(Parser.mkLong(forma.getCboNivel3()));
// 	 	 	 	 				niv3Id.setCatNivel2(niv2);
// 	 	 	 	 				niv3.setId(niv3Id);
// 	 	 	 	 				
// 	 	 	 	 				niv5Id.setCatNivel4(new CatNivel4());
// 	 	 	 	 				niv4Id.setCatNivel3(niv3);
// 	 	 	 	 				niv4Id.setIdNivel4(Parser.mkLong(forma.getCboNivel4()));
// 	 	 	 	 				niv4Id.setCatNivel3(niv3);
// 	 	 	 	 				niv4.setId(niv4Id);
// 	 	 	 	 				
// 	 	 	 	 				niv5Id.setIdNivel5(niv5DAO.maxIdNivel5());
// 	 	 	 	 				niv5Id.setCatNivel4(niv4);
// 	 	 	 	 				niv5.setId(niv5Id);
// 	 	 	 	 				cveNivel = niv5Id.getIdNivel5().toString();
// 	 	 	 	 				cveNivelP = Parser.lpad(cveNivel,'0',4);
// 	 	 	 	 				niv5.setCveNivel5(cveNivelP);
// 	 	 	 	 				niv5.setDescripcion(forma.getTxtNivel5());
// 	 	 	 	 				
// 	 	 	 	 				niv5DAO.attachDirty(niv5);
// 							}
// 						}
// 					}
// 				}
// 			}
// 			
// 			tx.commit();
// 			return true;
// 		}catch (Exception e) {
//			tx.rollback();
//			Logger.log(Logger.ERROR, "USUARIO: " + forma.getUsr() + " FECHA: " + new java.util.Date() + 
//				" catalogos CatNiveles.Manejador - guarda: " + e);
//			e.printStackTrace();
//			return false;
//		} finally {
//			session.close();
//		}
//	}
//	
//	private boolean validaDatos(CatNivelesForm forma){
//		if (forma.getCboNiveles().equals("3")){
//			if (Parser.isCad(forma.getTxtNivel1()))
//				return true;
//			else return false;
//		}else{
//			if (forma.getCboNiveles().equals("4")){
//				if (Parser.isCad(forma.getCboNivel1()) && (Parser.isCad(forma.getTxtNivel2())))
//					return true;
//				else
//					return false;
//			}else{
//				if (forma.getCboNiveles().equals("5")){
//					if (Parser.isCad(forma.getCboNivel1()) && Parser.isCad(forma.getCboNivel2()) && 
//						Parser.isCad(forma.getTxtNivel3()))
//						return true;
//					else
//						return false;
//				}else{
//					if (forma.getCboNiveles().equals("6")){
//						if (Parser.isCad(forma.getCboNivel1()) && Parser.isCad(forma.getCboNivel2()) && 
//							Parser.isCad(forma.getCboNivel3()) && Parser.isCad(forma.getTxtNivel4()))
//							return true;
//						else
//							return false;
//					}else{
//						if (forma.getCboNiveles().equals("7")){
//							if (Parser.isCad(forma.getCboNivel1()) && Parser.isCad(forma.getCboNivel2()) && 
//								Parser.isCad(forma.getCboNivel3()) && Parser.isCad(forma.getCboNivel3()) &&
//								Parser.isCad(forma.getTxtNivel5()))
//								return true;
//							else
//								return false;
//						}else{
//							return false;
//						}
//					}
//				}
//			}
//		}
//	}
//	
//	public void limpiaDatos(CatNivelesForm forma){
//		forma.setCboNiveles("");
//		forma.setCboPais("");
//		forma.setCboCia("");
//		forma.setCboNivel1("");
//		forma.setCboNivel2("");
//		forma.setCboNivel3("");
//		forma.setCboNivel4("");
//		forma.setCboNivel5("");
//		forma.setTxtNivel1("");
//		forma.setTxtNivel2("");
//		forma.setTxtNivel3("");
//		forma.setTxtNivel4("");
//		forma.setTxtNivel5("");
//		mostrarTextos(forma);
//	}
//	
//	public void cargaTxtCbo(CatNivelesForm forma){
//		forma.setMuestraCbo("S");
//		forma.setMuestraTxt("N");
//		forma.setMuestraCbo2("S");
//		forma.setMuestraTxt2("N");
//		forma.setMuestraCbo3("S");
//		forma.setMuestraTxt3("N");
//		forma.setMuestraCbo4("S");
//		forma.setMuestraTxt4("N");
//		forma.setMuestraCbo5("S");
//		forma.setMuestraTxt5("N");
//	}
//	
//	public void mostrarTextos(CatNivelesForm forma){
//		if (forma.getCboNiveles().equals("3")){
//			forma.setMuestraCbo("N");
//			forma.setMuestraTxt("S");
//			forma.setMuestraCbo2("N");
//			forma.setMuestraTxt2("N");
//			forma.setMuestraCbo3("N");
//			forma.setMuestraTxt3("N");
//			forma.setMuestraCbo4("N");
//			forma.setMuestraTxt4("N");
//			forma.setMuestraCbo5("N");
//			forma.setMuestraTxt5("N");
//		}else{
//			if (forma.getCboNiveles().equals("4")){
//				forma.setMuestraCbo("S");
//				forma.setMuestraTxt("N");
//				forma.setMuestraCbo2("N");
//				forma.setMuestraTxt2("S");
//				forma.setMuestraCbo3("N");
//				forma.setMuestraTxt3("N");
//				forma.setMuestraCbo4("N");
//				forma.setMuestraTxt4("N");
//				forma.setMuestraCbo5("N");
//				forma.setMuestraTxt5("N");
//			}else{
//				if (forma.getCboNiveles().equals("5")){
//					forma.setMuestraCbo("S");
//					forma.setMuestraTxt("N");
//					forma.setMuestraCbo2("S");
//					forma.setMuestraTxt2("N");
//					forma.setMuestraCbo3("N");
//					forma.setMuestraTxt3("S");
//					forma.setMuestraCbo4("N");
//					forma.setMuestraTxt4("N");
//					forma.setMuestraCbo5("N");
//					forma.setMuestraTxt5("N");
//				}else{
//					if (forma.getCboNiveles().equals("6")){
//						forma.setMuestraCbo("S");
//						forma.setMuestraTxt("N");
//						forma.setMuestraCbo2("S");
//						forma.setMuestraTxt2("N");
//						forma.setMuestraCbo3("S");
//						forma.setMuestraTxt3("N");
//						forma.setMuestraCbo4("N");
//						forma.setMuestraTxt4("S");
//						forma.setMuestraCbo5("N");
//						forma.setMuestraTxt5("N");
//					}else{
//						if (forma.getCboNiveles().equals("7")){
//							forma.setMuestraCbo("S");
//							forma.setMuestraTxt("N");
//							forma.setMuestraCbo2("S");
//							forma.setMuestraTxt2("N");
//							forma.setMuestraCbo3("S");
//							forma.setMuestraTxt3("N");
//							forma.setMuestraCbo4("S");
//							forma.setMuestraTxt4("N");
//							forma.setMuestraCbo5("N");
//							forma.setMuestraTxt5("S");
//						}else{
//							cargaTxtCbo(forma);
//						}
//					}
//				}
//			}
//		}
//	}
//	
//	private void cargaCombos(CatNivelesForm forma){
//		CatalogosManejador catMan = new CatalogosManejador();
//		forma.setLstNiveles(lstNiveles());
//		forma.setLstPais(catMan.lstPais());
//		forma.setLstCia(catMan.lstCompania());
//		forma.setLstNivel1(catMan.lstNivel1());
//		if (Parser.isCad(forma.getCboNivel1()))
//			forma.setLstNivel2(catMan.lstNivel2byPropertyIn("id.catNivel1.id.idNivel1", obtenIdsNivel2(forma)));
//		else
//			forma.setLstNivel2(lstDatos());
//		if (Parser.isCad(forma.getCboNivel2()))
//			forma.setLstNivel3(catMan.lstNivel3byPropertyIn("id.catNivel2.id.idNivel2", obtenIdsNivel3(forma)));
//		else
//			forma.setLstNivel3(lstDatos());
//		if (Parser.isCad(forma.getCboNivel3()))
//			forma.setLstNivel4(catMan.lstNivel4byPropertyIn("id.catNivel3.id.idNivel3", obtenIdsNivel4(forma)));
//		else
//			forma.setLstNivel4(lstDatos());
//		if (Parser.isCad(forma.getCboNivel4()))
//			forma.setLstNivel5(catMan.lstNivel5byPropertyIn("id.catNivel4.id.idNivel4", obtenIdsNivel5(forma)));
//		else
//			forma.setLstNivel5(lstDatos());
//	}
//	
//	public List lstDatos(){
//		List listaDatos = new ArrayList();
//		listaDatos.add(new NombreValor("Seleccione...",""));
//		listaDatos.add(new NombreValor("  ","1"));
//		return listaDatos;
//	}
//	
//	private List obtenIdsNivel2(CatNivelesForm forma){
//		String ID_PROCESOS = forma.getCboNivel1();
//		String[] idsNivel2 = ID_PROCESOS.split(",");
//		List Procesos = new ArrayList();
//		for (int i = 0; i < idsNivel2.length; i++) {
//			Procesos.add(new Long(idsNivel2[i]));
//		}		
//		return Procesos;
//	}
//	
//	private List obtenIdsNivel3(CatNivelesForm forma){
//		String ID_PROCESOS = forma.getCboNivel2();
//		String[] idsNivel3 = ID_PROCESOS.split(",");
//		List Procesos = new ArrayList();
//		for (int i = 0; i < idsNivel3.length; i++) {
//			Procesos.add(new Long(idsNivel3[i]));
//		}		
//		return Procesos;
//	}
//	
//	private List obtenIdsNivel4(CatNivelesForm forma){
//		String ID_PROCESOS = forma.getCboNivel3();
//		String[] idsNivel3 = ID_PROCESOS.split(",");
//		List Procesos = new ArrayList();
//		for (int i = 0; i < idsNivel3.length; i++) {
//			Procesos.add(new Long(idsNivel3[i]));
//		}		
//		return Procesos;
//	}
//	
//	private List obtenIdsNivel5(CatNivelesForm forma){
//		String ID_PROCESOS = forma.getCboNivel4();
//		String[] idsNivel3 = ID_PROCESOS.split(",");
//		List Procesos = new ArrayList();
//		for (int i = 0; i < idsNivel3.length; i++) {
//			Procesos.add(new Long(idsNivel3[i]));
//		}		
//		return Procesos;
//	}
//	
//	public List lstNiveles(){
//		List listaDatos = new ArrayList();
//		listaDatos.add(new NombreValor("Seleccione...",""));
//		listaDatos.add(new NombreValor("PAIS","1"));
//		listaDatos.add(new NombreValor("COMPAÑIA","2"));
//		listaDatos.add(new NombreValor("NIVEL 1","3"));
//		listaDatos.add(new NombreValor("NIVEL 2","4"));
//		listaDatos.add(new NombreValor("NIVEL 3","5"));
//		listaDatos.add(new NombreValor("NIVEL 4","6"));
//		listaDatos.add(new NombreValor("NIVEL 5","7"));
//		return listaDatos;
//	}
}
