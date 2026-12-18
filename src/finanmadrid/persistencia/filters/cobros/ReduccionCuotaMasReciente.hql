select max(ca.id.amortizaciones.id.numeroRecibo) as numeroRecibo 
from DetCobros dc
inner join dc.cobrosAmortizacions as ca
where dc.catTipoAplicacionCobro.idTipoAplicacionCobro in (3,12) 
and ca.id.amortizaciones.id.operaciones.idOper = 20421


