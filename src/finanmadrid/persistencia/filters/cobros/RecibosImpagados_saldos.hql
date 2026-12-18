

select new VwRecibosPendientes( a.id.operaciones.idOper
	, a.id.numeroRecibo
	, a.fechaFin
	, max(a.amortizacion) + max(a.extra) - sum(case when ca.amortizacion is null then 0 else ca.amortizacion end) 
	, max(a.interes) - sum(case when ca.interes is null then 0 else ca.interes end) 
	, max(a.iva) - sum(case when ca.iva is null then 0 else ca.iva end) 
	, max(a.amortizacion) + max(a.extra) + max(a.interes) +max(a.iva)
	, max(a.insoluto)
	)

from Amortizaciones as a
left join a.cobrosAmortizacions as ca
where a.id.operaciones.idOper = 21616 and a.fechaFin <= to_date('31122014','ddmmrrrr')
group by a.id.operaciones.idOper, a.id.numeroRecibo, a.fechaFin
having max(a.amortizacion) + max(a.extra) + max(a.interes) + max(a.iva) 
> sum(case when ca.amortizacion is null then 0 else ca.amortizacion end) 
  + sum(case when ca.interes is null then 0 else ca.interes end) 
  + sum(case when ca.iva is null then 0 else ca.iva end)
order by a.id.numeroRecibo

