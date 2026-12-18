package finanmadrid.dominio.contabilidad;

import java.util.Calendar;
import java.util.Date;

@SuppressWarnings("unchecked")
public class GenerarContables //extends Manejador 
{
	
//	protected final transient CatGuiasExtDAO layerDAO = new CatGuiasExtDAO();
	
	/**
	 * Obtener el periodo contable
	 * 
	 * @return
	 */
//	public CatPeriodosContables getPeriodo() {
//		CatPeriodosContablesDAO dao = new CatPeriodosContablesDAO();
//		List<CatPeriodosContables> valores = dao.findByAbierto("S");
//		CatPeriodosContables catPeriodo = new CatPeriodosContables();
//		for (CatPeriodosContables cat : valores) {
//			catPeriodo = cat;
//		}
//		return catPeriodo;
//	}

	/**
	 * Get contables
	 * 
	 * @param valores
	 * @param periodo
	 * @return
	 * @throws ParseException
	 */
//	protected Date getFecha(String periodo) //throws ParseException 
//	{
//		try {
//			SimpleDateFormat format = new SimpleDateFormat("yyyyMM");
//			Date fecha = null;
//			Date fechaPeriodo = null;
//			fecha = format.parse(periodo);
//			Calendar calendario = new GregorianCalendar();
//			Calendar calPeriodo = new GregorianCalendar();
//			calPeriodo.setTime(fecha);
//			if (calendario.getTimeInMillis() > calPeriodo.getTimeInMillis()) {
//				calPeriodo.set(Calendar.DATE, calPeriodo.getActualMaximum(Calendar.DAY_OF_MONTH));
//			} else {
//				calPeriodo.setTime(calendario.getTime());
//			}
//			fechaPeriodo = calPeriodo.getTime();
//
//			return fechaPeriodo;
//		} catch (ParseException e) {
//			e.printStackTrace();
//			return null;
//		}
//	}
	
//	protected Date getFecha(Date periodo) //throws ParseException 
//	{
//		Date fechaPeriodo = null;
//		Calendar calendario = new GregorianCalendar();
//		Calendar calPeriodo = new GregorianCalendar();
//		calPeriodo.setTime(periodo);
//		if (calendario.getTimeInMillis() > calPeriodo.getTimeInMillis()) {
//			calPeriodo.set(Calendar.DATE, calPeriodo.getActualMaximum(Calendar.DAY_OF_MONTH));
//		} else {
//			calPeriodo.setTime(calendario.getTime());
//		}
//		fechaPeriodo = calPeriodo.getTime();
//
//		return fechaPeriodo;
//
//	}
	
	
	/**
	 * Regresa la fecha aplicable a al asiento contable, será el día calendario en que se genere la contabilidad. 
	 * 
	 * @param idPeriodo
	 * @return Fecha final del periodo mas un dia.
	 *  
	 */
	protected Date findFechaContable() {
		Calendar fecha = Calendar.getInstance();
		return fecha.getTime();
	}
	
	
	
	
	
//	public void asiento(ValueObject objeto, List<AsientosContables> asienta) throws Exception 
//	{
//		GeneraBean bean = (GeneraBean) objeto;
//		CatGuias guia = new CatGuias();
//		List<CatGuias> valores = new ArrayList<CatGuias>();
//		HashMap<String, String> valoresRemplazo = new HashMap<String, String>();
//		valoresRemplazo.put("__ID", bean.getContrato());
//		layerDAO.setValoresRemplazo(valoresRemplazo);
//		if (Parser.isCad(bean.getIdTransaccion())) 
//		{
//			guia.setCatTransacciones(new CatTransacciones());
//			guia.getCatTransacciones().setIdTransaccion( Parser.mkLong(bean.getIdTransaccion()));
//			valores = layerDAO.findByExample(guia);
//			for (CatGuias guias : valores) 
//			{					
//				List<?> importes = layerDAO.regresaImporte(guias, bean.getCondicion());
//				if (bean.getTipoMovimiento().equals("R")) 
//				{
//					if(guias.getNaturaleza().equals("C"))
//					{
//						guias.setNaturaleza("D");
//					}else{
//						guias.setNaturaleza("C");
//					}
//				}
//				for (Object o : importes) 
//				{
//					if(o==null || Double.parseDouble("" + o)  <= 0 )
//						continue;
//					AsientosContables contable = new AsientosContables();
//					contable.setImporte(Double.parseDouble("" + o));
//					contable.setCatCuentasContables(guias.getCatCuentasContables());
//					contable.setOperaciones(new Operaciones());
//					contable.getOperaciones().setIdOper(Parser.mkLong(bean.getIdProceso()));
//					contable.setReferencia(bean.getReferencia());
//					contable.setNaturaleza(guias.getNaturaleza());
//					contable.setCatTransacciones(guias.getCatTransacciones());
//					contable.setReverso(ContaAsiento.ORDINARIO.getId());
//					contable.setCatTiposReferencia(bean.getCatReferencia());
//					contable.setContabilidad(bean.getConta());
//					asienta.add(contable);
//				}
//			}			
//		}
//	}
	
//	public Contabilidad creaContabilidad(CatPeriodosContables periodo) {
//		Contabilidad conta = new Contabilidad();
//		if (periodo != null) {
//			conta.setCatPeriodosContables(periodo);
//		} else {
//			conta.setCatPeriodosContables(getPeriodo());
//		}
//		conta.setFechaContable(findFechaContable());
//		return conta;
//	}

	
//	public void creaContabilidad(Contable vo, CatPeriodosContables periodo) {
//		vo.setConta(creaContabilidad(periodo));
//	}

	
//	public void guardaBitacora(Long audUsuario, Long idContabilidad)
//	{
//		BitContabilidadDAO bitContaDAO = new BitContabilidadDAO();
//		BitContabilidad bitConta = new BitContabilidad();
//		bitConta.setAudFecha(new Date());
//		bitConta.setAudUsuario(audUsuario);
//		bitConta.setIdContabilidad(idContabilidad);		
//		Session session = HibernateSessionFactory.getSession();
//		Transaction tx = session.beginTransaction();
//		tx.begin();
//		
//		try {
//			bitContaDAO.attachDirty(bitConta);
//			tx.commit();
//		} catch (Exception e) {
//			tx.rollback();
//			//e.printStackTrace();
//		} finally {
//			session.close();
//		}
//	}

}
