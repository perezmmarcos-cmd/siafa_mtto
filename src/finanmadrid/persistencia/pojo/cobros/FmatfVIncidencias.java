package finanmadrid.persistencia.pojo.cobros;

import java.math.BigDecimal;
import java.util.Date;

/**
 * FmatfVIncidencias entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfVIncidencias implements java.io.Serializable {

	
	// Fields
		private FmatfVIncidenciasId id;
		private Date fechaVencimiento;
		private Date fechaLiquidacion;
		private BigDecimal diasAtraso;
		private BigDecimal pagadoDespuesGracia;
		private BigDecimal debeMenos100Mas30dias;
		private BigDecimal debeMas100Mas5dias;

		// Constructors

		/** default constructor */
		public FmatfVIncidencias() {
		}

		/** minimal constructor */
		public FmatfVIncidencias(Long idOper, Long numeroRecibo) {
			this.id = new FmatfVIncidenciasId(numeroRecibo, idOper);
		}
		
		public FmatfVIncidencias(FmatfVIncidenciasId id) {
			this.id = id;
		}

		/** full constructor */
		public FmatfVIncidencias(Long idOper, Long numeroRecibo,
				Date fechaVencimiento, Date fechaLiquidacion,
				BigDecimal diasAtraso, BigDecimal pagadoDespuesGracia,
				BigDecimal debeMenos100Mas30dias, BigDecimal debeMas100Mas5dias) {
			this.id = new FmatfVIncidenciasId(numeroRecibo, idOper);
			this.fechaVencimiento = fechaVencimiento;
			this.fechaLiquidacion = fechaLiquidacion;
			this.diasAtraso = diasAtraso;
			this.pagadoDespuesGracia = pagadoDespuesGracia;
			this.debeMenos100Mas30dias = debeMenos100Mas30dias;
			this.debeMas100Mas5dias = debeMas100Mas5dias;
		}

		// Property accessors
		public FmatfVIncidenciasId getId() {
			return id;
		}

		public void setId(FmatfVIncidenciasId id) {
			this.id = id;
		}

		public Date getFechaVencimiento() {
			return this.fechaVencimiento;
		}

		public void setFechaVencimiento(Date fechaVencimiento) {
			this.fechaVencimiento = fechaVencimiento;
		}

		public Date getFechaLiquidacion() {
			return this.fechaLiquidacion;
		}

		public void setFechaLiquidacion(Date fechaLiquidacion) {
			this.fechaLiquidacion = fechaLiquidacion;
		}

		public BigDecimal getDiasAtraso() {
			return this.diasAtraso;
		}

		public void setDiasAtraso(BigDecimal diasAtraso) {
			this.diasAtraso = diasAtraso;
		}

		public BigDecimal getPagadoDespuesGracia() {
			return this.pagadoDespuesGracia;
		}

		public void setPagadoDespuesGracia(BigDecimal pagadoDespuesGracia) {
			this.pagadoDespuesGracia = pagadoDespuesGracia;
		}

		public BigDecimal getDebeMenos100Mas30dias() {
			return this.debeMenos100Mas30dias;
		}

		public void setDebeMenos100Mas30dias(BigDecimal debeMenos100Mas30dias) {
			this.debeMenos100Mas30dias = debeMenos100Mas30dias;
		}

		public BigDecimal getDebeMas100Mas5dias() {
			return this.debeMas100Mas5dias;
		}

		public void setDebeMas100Mas5dias(BigDecimal debeMas100Mas5dias) {
			this.debeMas100Mas5dias = debeMas100Mas5dias;
		}

		public boolean equals(Object other) {
			if ((this == other))
				return true;
			if ((other == null))
				return false;
			if (!(other instanceof FmatfVIncidencias))
				return false;
			FmatfVIncidencias castOther = (FmatfVIncidencias) other;

			return ((this.getId() == castOther.getId()) || (this
					.getId() != null && castOther.getId() != null && this
					.getId().equals(castOther.getId())));

		}

		public int hashCode() {
			int result = 17;

			result = 37 * result
					+ (getId() == null ? 0 : this.getId().hashCode());
			
			return result;
		}

}