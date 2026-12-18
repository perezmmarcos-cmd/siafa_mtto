package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class SqlRptMultivaVencidos implements Serializable {

	private Long contrato;
	private Date fechaVencimientoRia; 
	private Long recibosImpagados;
	private Long mesesAtraso;
	  
	private Double capitalT12;
	private Double interesT12;
	private Double ivaT12;
	
	private Double capitalT11;
	private Double interesT11;
	private Double ivaT11;
	
	private Double capitalT10;
	private Double interesT10;
	private Double ivaT10;
	
	private Double capitalT9;
	private Double interesT9;
	private Double ivaT9;
	
	private Double capitalT8;
	private Double interesT8;
	private Double ivaT8;

	private Double capitalT7;
	private Double interesT7;
	private Double ivaT7;

	private Double capitalT6;
	private Double interesT6;
	private Double ivaT6;

	private Double capitalT5;
	private Double interesT5;
	private Double ivaT5;

	private Double capitalT4;
	private Double interesT4;
	private Double ivaT4;

	private Double capitalT3;
	private Double interesT3;
	private Double ivaT3;

	private Double capitalT2;
	private Double interesT2;
	private Double ivaT2;

	private Double capitalT1;
	private Double interesT1;
	private Double ivaT1;

	private Double capitalT0;
	private Double interesT0;
	private Double ivaT0;

	private Double total;
	
	public SqlRptMultivaVencidos() {
		super();
	}


	public SqlRptMultivaVencidos(Long contrato, Date fechaVencimientoRia, Long recibosImpagados, Long mesesAtraso, Double capitalT12, Double interesT12, Double ivaT12, Double capitalT11,
			Double interesT11, Double ivaT11, Double capitalT10, Double interesT10, Double ivaT10, Double capitalT9, Double interesT9, Double ivaT9, Double capitalT8, Double interesT8, Double ivaT8,
			Double capitalT7, Double interesT7, Double ivaT7, Double capitalT6, Double interesT6, Double ivaT6, Double capitalT5, Double interesT5, Double ivaT5, Double capitalT4, Double interesT4,
			Double ivaT4, Double capitalT3, Double interesT3, Double ivaT3, Double capitalT2, Double interesT2, Double ivaT2, Double capitalT1, Double interesT1, Double ivaT1, Double capitalT0,
			Double interesT0, Double ivaT0, Double total) {
		super();
		this.contrato = contrato;
		this.fechaVencimientoRia = fechaVencimientoRia;
		this.recibosImpagados = recibosImpagados;
		this.mesesAtraso = mesesAtraso;
		this.capitalT12 = capitalT12;
		this.interesT12 = interesT12;
		this.ivaT12 = ivaT12;
		this.capitalT11 = capitalT11;
		this.interesT11 = interesT11;
		this.ivaT11 = ivaT11;
		this.capitalT10 = capitalT10;
		this.interesT10 = interesT10;
		this.ivaT10 = ivaT10;
		this.capitalT9 = capitalT9;
		this.interesT9 = interesT9;
		this.ivaT9 = ivaT9;
		this.capitalT8 = capitalT8;
		this.interesT8 = interesT8;
		this.ivaT8 = ivaT8;
		this.capitalT7 = capitalT7;
		this.interesT7 = interesT7;
		this.ivaT7 = ivaT7;
		this.capitalT6 = capitalT6;
		this.interesT6 = interesT6;
		this.ivaT6 = ivaT6;
		this.capitalT5 = capitalT5;
		this.interesT5 = interesT5;
		this.ivaT5 = ivaT5;
		this.capitalT4 = capitalT4;
		this.interesT4 = interesT4;
		this.ivaT4 = ivaT4;
		this.capitalT3 = capitalT3;
		this.interesT3 = interesT3;
		this.ivaT3 = ivaT3;
		this.capitalT2 = capitalT2;
		this.interesT2 = interesT2;
		this.ivaT2 = ivaT2;
		this.capitalT1 = capitalT1;
		this.interesT1 = interesT1;
		this.ivaT1 = ivaT1;
		this.capitalT0 = capitalT0;
		this.interesT0 = interesT0;
		this.ivaT0 = ivaT0;
		this.total = total;
	}



	public Long getContrato() {
		return contrato;
	}

	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}


	public Date getFechaVencimientoRia() {
		return fechaVencimientoRia;
	}

	public void setFechaVencimientoRia(Date fechaVencimientoRia) {
		this.fechaVencimientoRia = fechaVencimientoRia;
	}

	public Long getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	public Long getMesesAtraso() {
		return mesesAtraso;
	}

	public void setMesesAtraso(Long mesesAtraso) {
		this.mesesAtraso = mesesAtraso;
	}

	public Double getCapitalT12() {
		return capitalT12;
	}

	public void setCapitalT12(Double capitalT12) {
		this.capitalT12 = capitalT12;
	}

	public Double getInteresT12() {
		return interesT12;
	}

	public void setInteresT12(Double interesT12) {
		this.interesT12 = interesT12;
	}

	public Double getIvaT12() {
		return ivaT12;
	}

	public void setIvaT12(Double ivaT12) {
		this.ivaT12 = ivaT12;
	}

	public Double getCapitalT11() {
		return capitalT11;
	}

	public void setCapitalT11(Double capitalT11) {
		this.capitalT11 = capitalT11;
	}

	public Double getInteresT11() {
		return interesT11;
	}

	public void setInteresT11(Double interesT11) {
		this.interesT11 = interesT11;
	}

	public Double getIvaT11() {
		return ivaT11;
	}

	public void setIvaT11(Double ivaT11) {
		this.ivaT11 = ivaT11;
	}

	public Double getCapitalT10() {
		return capitalT10;
	}

	public void setCapitalT10(Double capitalT10) {
		this.capitalT10 = capitalT10;
	}

	public Double getInteresT10() {
		return interesT10;
	}

	public void setInteresT10(Double interesT10) {
		this.interesT10 = interesT10;
	}

	public Double getIvaT10() {
		return ivaT10;
	}

	public void setIvaT10(Double ivaT10) {
		this.ivaT10 = ivaT10;
	}

	public Double getCapitalT9() {
		return capitalT9;
	}

	public void setCapitalT9(Double capitalT9) {
		this.capitalT9 = capitalT9;
	}

	public Double getInteresT9() {
		return interesT9;
	}

	public void setInteresT9(Double interesT9) {
		this.interesT9 = interesT9;
	}

	public Double getIvaT9() {
		return ivaT9;
	}

	public void setIvaT9(Double ivaT9) {
		this.ivaT9 = ivaT9;
	}

	public Double getCapitalT8() {
		return capitalT8;
	}

	public void setCapitalT8(Double capitalT8) {
		this.capitalT8 = capitalT8;
	}

	public Double getInteresT8() {
		return interesT8;
	}

	public void setInteresT8(Double interesT8) {
		this.interesT8 = interesT8;
	}

	public Double getIvaT8() {
		return ivaT8;
	}

	public void setIvaT8(Double ivaT8) {
		this.ivaT8 = ivaT8;
	}

	public Double getCapitalT7() {
		return capitalT7;
	}

	public void setCapitalT7(Double capitalT7) {
		this.capitalT7 = capitalT7;
	}

	public Double getInteresT7() {
		return interesT7;
	}

	public void setInteresT7(Double interesT7) {
		this.interesT7 = interesT7;
	}

	public Double getIvaT7() {
		return ivaT7;
	}

	public void setIvaT7(Double ivaT7) {
		this.ivaT7 = ivaT7;
	}

	public Double getCapitalT6() {
		return capitalT6;
	}

	public void setCapitalT6(Double capitalT6) {
		this.capitalT6 = capitalT6;
	}

	public Double getInteresT6() {
		return interesT6;
	}

	public void setInteresT6(Double interesT6) {
		this.interesT6 = interesT6;
	}

	public Double getIvaT6() {
		return ivaT6;
	}

	public void setIvaT6(Double ivaT6) {
		this.ivaT6 = ivaT6;
	}

	public Double getCapitalT5() {
		return capitalT5;
	}

	public void setCapitalT5(Double capitalT5) {
		this.capitalT5 = capitalT5;
	}

	public Double getInteresT5() {
		return interesT5;
	}

	public void setInteresT5(Double interesT5) {
		this.interesT5 = interesT5;
	}

	public Double getIvaT5() {
		return ivaT5;
	}

	public void setIvaT5(Double ivaT5) {
		this.ivaT5 = ivaT5;
	}

	public Double getCapitalT4() {
		return capitalT4;
	}

	public void setCapitalT4(Double capitalT4) {
		this.capitalT4 = capitalT4;
	}

	public Double getInteresT4() {
		return interesT4;
	}

	public void setInteresT4(Double interesT4) {
		this.interesT4 = interesT4;
	}

	public Double getIvaT4() {
		return ivaT4;
	}

	public void setIvaT4(Double ivaT4) {
		this.ivaT4 = ivaT4;
	}

	public Double getCapitalT3() {
		return capitalT3;
	}

	public void setCapitalT3(Double capitalT3) {
		this.capitalT3 = capitalT3;
	}

	public Double getInteresT3() {
		return interesT3;
	}

	public void setInteresT3(Double interesT3) {
		this.interesT3 = interesT3;
	}

	public Double getIvaT3() {
		return ivaT3;
	}

	public void setIvaT3(Double ivaT3) {
		this.ivaT3 = ivaT3;
	}

	public Double getCapitalT2() {
		return capitalT2;
	}

	public void setCapitalT2(Double capitalT2) {
		this.capitalT2 = capitalT2;
	}

	public Double getInteresT2() {
		return interesT2;
	}

	public void setInteresT2(Double interesT2) {
		this.interesT2 = interesT2;
	}

	public Double getIvaT2() {
		return ivaT2;
	}

	public void setIvaT2(Double ivaT2) {
		this.ivaT2 = ivaT2;
	}

	public Double getCapitalT1() {
		return capitalT1;
	}

	public void setCapitalT1(Double capitalT1) {
		this.capitalT1 = capitalT1;
	}

	public Double getInteresT1() {
		return interesT1;
	}

	public void setInteresT1(Double interesT1) {
		this.interesT1 = interesT1;
	}

	public Double getIvaT1() {
		return ivaT1;
	}

	public void setIvaT1(Double ivaT1) {
		this.ivaT1 = ivaT1;
	}

	public Double getCapitalT0() {
		return capitalT0;
	}

	public void setCapitalT0(Double capitalT0) {
		this.capitalT0 = capitalT0;
	}

	public Double getInteresT0() {
		return interesT0;
	}

	public void setInteresT0(Double interesT0) {
		this.interesT0 = interesT0;
	}

	public Double getIvaT0() {
		return ivaT0;
	}

	public void setIvaT0(Double ivaT0) {
		this.ivaT0 = ivaT0;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}
	
}