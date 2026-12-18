package finanmadrid.dominio.contabilidad;


public class ContableManejador// extends Manejador
{
//	private transient final CatTransaccionExtDAO transaDAO = new CatTransaccionExtDAO();
//	private transient final CatCuentasContablesExtDAO cccDAO = new CatCuentasContablesExtDAO();
//	private transient final CatGuiasExtDAO layerDAO = new CatGuiasExtDAO();
//
//	public void conta(ContaBean conta, ContaAsiento rever)
//	{
//		conta.setAsientos(new ArrayList<AsientosContables>());
//		guiaConta(conta, rever);
//	}
//	
//	private void guiaConta(ContaBean conta, ContaAsiento rever)
//	{
//		CatTransacciones transa = transaDAO.findById(conta.getIdTransaccion());
//		List<CatGuias> layers = layerDAO.findBy(transa); //pay
//		for(CatGuias layer : layers)
//		{
//			if (conta.getBank() !=null)
//			{
//				layer.setCatCuentasContables(getCtaBanco(layer, conta.getBank()));
//			}
//			mkAsiento(conta, layer, rever);
//		}
//	}
//	
//	private void mkAsiento(ContaBean conta, CatGuias layer, ContaAsiento rever)
//	{
//		AsientosContables asiento = new AsientosContables();
//		AsientosManejador manage = new AsientosManejador();
//		manage.setEqua(layer.getCampo());
//		if(conta.getVo() instanceof Number)
//		{
//			manage.setEqua(manage.getEqua().replaceAll("importe", conta.getVo() +""));
//		}else{
//			List<String>atts = Reflex.getLAtts(conta.getVo());
//			for(String att : atts)
//			{
//				Double solve = Reflex.getRValue(conta.getVo(), att);
//				if(solve != null)
//					manage.setEqua(manage.getEqua().replaceAll(att, solve.toString()));
//			}
//		}
//		manage.classer();
//		asiento.setImporte(manage.redex());
//		asienta(conta, layer, asiento, rever);
//	}	
//	
//	private void asienta(ContaBean conta, CatGuias layer, AsientosContables asiento, ContaAsiento rever)
//	{
//		if(asiento.getImporte() <= 0)
//			return;
//		asiento.setCatCuentasContables(layer.getCatCuentasContables());
//		asiento.setReverso(rever.getId());
//		switch(rever)
//		{
//			case ORDINARIO:
//				asiento.setNaturaleza(layer.getNaturaleza());
//				break;
//			case REVERSO:
//				asiento.setNaturaleza(layer.getNaturaleza().equals("C") ? "D" : "C");
//				break;
//		}
//		asiento.setOperaciones(conta.getOpera());
//		asiento.setReferencia(conta.getRefer());
//		if(conta.getCatRefer() != null)
//			asiento.setCatTiposReferencia(conta.getCatRefer());
//		asiento.setNumeroRecibo(conta.getRecibo());
//		asiento.setCatTransacciones(layer.getCatTransacciones());
//		
//		asiento.setContabilidad(conta.getConta());
//		conta.getAsientos().add(asiento);	
//	}
//
//	private CatCuentasContables getCtaBanco(CatGuias layer, CatBancos bank)
//	{
//		if(layer.getCondicion() != null && layer.getCondicion().equals("BANCO"))
//		{
//			for(CatCuentasContables ccc : cccDAO.findBy(bank))
//			{
//				return ccc;
//			}	
//		}
//		return layer.getCatCuentasContables();
//	}
}
