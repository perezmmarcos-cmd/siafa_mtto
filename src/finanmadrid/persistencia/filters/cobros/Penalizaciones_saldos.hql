
select  new Penalizaciones(p.idPenalizacion
		, p.catTiposPenalizacion.idTipoPenalizacion
		, p.operaciones.idOper
		, p.aux1
		, max(nvl(p.importe,0)) - sum(nvl(cp.importe,0)) 
		, max(nvl(p.iva,0)) - sum(nvl(cp.iva,0)) 
		, p.importeAnterior
		, p.fechaVigencia ) 			
from Penalizaciones as p
left join p.cobrosPenalizacions as cp 
where p.operaciones.idOper = 21311 and p.aux1 = 4
group by p.idPenalizacion, p.catTiposPenalizacion.idTipoPenalizacion, p.operaciones.idOper, p.aux1,  p.importeAnterior, p.fechaVigencia


