package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlReporte0415 implements Serializable {

	private static final long serialVersionUID = 7126527512991096656L;
	
	private Long idTipoCartera;
	private Long idEstatusCartera;
	private Date dia;
	
	private Integer sldoPromedio = 0;
	private Integer cartera = 0;
	private Integer intereses = 0;
	private Integer comisiones = 0;
	
	public SqlReporte0415() {
		super();
	}
	
	

	public SqlReporte0415(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}


	public SqlReporte0415(Long idTipoCartera, Long idEstatusCartera, Date dia) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.idEstatusCartera = idEstatusCartera;
		this.dia = dia;
	}

	public SqlReporte0415(Long idTipoCartera, Long idEstatusCartera, Date dia, Integer sldoPromedio, Integer cartera, Integer intereses, Integer comisiones) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.idEstatusCartera = idEstatusCartera;
		this.dia = dia;
		this.sldoPromedio = sldoPromedio;
		this.cartera = cartera;
		this.intereses = intereses;
		this.comisiones = comisiones;
	}
	
	
	public String getTipoCartera() {
		String etiqueta = "TOTAL";
		
		TipoCartera tipoCartera = TipoCartera.getById(this.idTipoCartera);
		if (tipoCartera != null) {
			etiqueta = tipoCartera.name();
		}
		
		return etiqueta;
	}
	
	public String getEstatusCartera() {
		String etiqueta = "";
		
		EstatusCartera estatusCartera = EstatusCartera.getById(this.idEstatusCartera);
		if (estatusCartera != null) {
			etiqueta = estatusCartera.name();
		}
		
		return etiqueta;
	}
	
	
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public Long getIdEstatusCartera() {
		return idEstatusCartera;
	}

	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	public Date getDia() {
		return dia;
	}

	public void setDia(Date dia) {
		this.dia = dia;
	}

	public Integer getSldoPromedio() {
		return sldoPromedio;
	}

	public void setSldoPromedio(Integer sldoPromedio) {
		this.sldoPromedio = sldoPromedio;
	}

	public Integer getCartera() {
		return cartera;
	}

	public void setCartera(Integer cartera) {
		this.cartera = cartera;
	}

	public Integer getIntereses() {
		return intereses;
	}

	public void setIntereses(Integer intereses) {
		this.intereses = intereses;
	}

	public Integer getComisiones() {
		return comisiones;
	}

	public void setComisiones(Integer comisiones) {
		this.comisiones = comisiones;
	}
	
}
