package finanmadrid.dominio.contabilidad;


public class GeneraFolioProceso extends GenerarContables {

	
	/**
	public BitProcesos extraeMaximo(String idUsr, Date FechaAud,
			String DescProceso, String idTransaccion, CatPeriodosContables periodo)
			throws FinanMadridException {
		BitProcesosExtDAO bitProcesosExtDAO = new BitProcesosExtDAO();
		BitProcesosDAO dao = new BitProcesosDAO();
		Long Maximo = bitProcesosExtDAO.findMax(periodo);
		BitProcesos bitProcesos = new BitProcesos();
		BitProcesosId bitProcesosId = new BitProcesosId();
		
		
		bitProcesos.setAudFecha(FechaAud);
		bitProcesos.setAudUsuario(Parser.mkLong(idUsr));
		bitProcesos.setDescripcion(DescProceso);
		bitProcesos.setFechaHora(new Date());
		bitProcesos.setStatusProceso("N");
		bitProcesosId.setCatPeriodosContables(getPeriodo());
		
		bitProcesosId.setIdBitacora(Maximo);
		bitProcesos.setId(bitProcesosId);
		
		bitProcesos.setCatTransacciones(new CatTransacciones());
		bitProcesos.getCatTransacciones().setIdTransaccion(
				new Long(idTransaccion));
		try {
			Transaction tx = dao.getSession().beginTransaction();
			tx.begin();
			dao.attachDirty(bitProcesos);
			tx.commit();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(
					ConstantesException.INSERCION_INVALIDA);
		}

		return bitProcesos;
	}*/
}
