package mapfre.services;

import hildebrando.framework.logging.Logger;

import java.net.MalformedURLException;
import java.util.Collection;
import java.util.HashMap;

import javax.xml.namespace.QName;

import org.codehaus.xfire.XFireRuntimeException;
import org.codehaus.xfire.aegis.AegisBindingProvider;
import org.codehaus.xfire.annotations.AnnotationServiceFactory;
import org.codehaus.xfire.annotations.jsr181.Jsr181WebAnnotations;
import org.codehaus.xfire.client.XFireProxyFactory;
import org.codehaus.xfire.jaxb2.JaxbTypeRegistry;
import org.codehaus.xfire.service.Endpoint;
import org.codehaus.xfire.service.Service;
import org.codehaus.xfire.transport.TransportManager;

import finanmadrid.comun.dominio.DataHard;

@SuppressWarnings("unchecked")
public class EmisionTWClient 
{
	private static XFireProxyFactory proxyFactory = new XFireProxyFactory();
	private HashMap endpoints = new HashMap();
	private Service service0;

	public EmisionTWClient() {
		create0();
		Endpoint EmisionTWSoapLocalEndpointEP = service0.addEndpoint(new QName("http://tempuri.org/WsEmisionTW/EmisionTW",
			"EmisionTWSoapLocalEndpoint"), new QName("http://tempuri.org/WsEmisionTW/EmisionTW","EmisionTWSoapLocalBinding"), 
			"xfire.local://EmisionTW");
		endpoints.put(new QName("http://tempuri.org/WsEmisionTW/EmisionTW","EmisionTWSoapLocalEndpoint"), 
			EmisionTWSoapLocalEndpointEP);
		Endpoint EmisionTWSoapEP = service0.addEndpoint(new QName("http://tempuri.org/WsEmisionTW/EmisionTW", "EmisionTWSoap"),
			new QName("http://tempuri.org/WsEmisionTW/EmisionTW","EmisionTWSoap"), DataHard.ADDWS);
		endpoints.put(new QName("http://tempuri.org/WsEmisionTW/EmisionTW","EmisionTWSoap"), EmisionTWSoapEP);
		Logger.log(Logger.INFO, "serviced: " + DataHard.ADDWS);
	}

	public Object getEndpoint(Endpoint endpoint) {
		try {
			return proxyFactory.create((endpoint).getBinding(), (endpoint).getUrl());
		} catch (MalformedURLException e) {
			throw new XFireRuntimeException("Invalid URL", e);
		}
	}

	public Object getEndpoint(QName name) {
		Endpoint endpoint = ((Endpoint) endpoints.get((name)));
		if ((endpoint) == null) {
			throw new IllegalStateException("No such endpoint!");
		}
		return getEndpoint((endpoint));
	}

	public Collection getEndpoints() {
		return endpoints.values();
	}

	private void create0() {
		TransportManager tm = (org.codehaus.xfire.XFireFactory.newInstance()
				.getXFire().getTransportManager());
		HashMap props = new HashMap();
		props.put("annotations.allow.interface", true);
		AnnotationServiceFactory asf = new AnnotationServiceFactory(new Jsr181WebAnnotations(), tm, new AegisBindingProvider(
			new JaxbTypeRegistry()));
		asf.setBindingCreationEnabled(false);
		service0 = asf.create((mapfre.services.EmisionTWSoap.class), props);
		{
			asf.createSoap11Binding(service0, 
				new QName("http://tempuri.org/WsEmisionTW/EmisionTW", "EmisionTWSoap"),"http://schemas.xmlsoap.org/soap/http");
		}
		{
			asf.createSoap11Binding(service0, 
				new QName("http://tempuri.org/WsEmisionTW/EmisionTW", "EmisionTWSoapLocalBinding"), "urn:xfire:transport:local");
		}
	}

	public EmisionTWSoap getEmisionTWSoapLocalEndpoint() {
		return ((EmisionTWSoap) (this).getEndpoint(new QName("http://tempuri.org/WsEmisionTW/EmisionTW",
			"EmisionTWSoapLocalEndpoint")));
	}

	public EmisionTWSoap getEmisionTWSoapLocalEndpoint(String url) {
		EmisionTWSoap var = getEmisionTWSoapLocalEndpoint();
		org.codehaus.xfire.client.Client.getInstance(var).setUrl(url);
		return var;
	}

	public EmisionTWSoap getEmisionTWSoap() {
		return ((EmisionTWSoap) (this).getEndpoint(new QName("http://tempuri.org/WsEmisionTW/EmisionTW", "EmisionTWSoap")));
	}

	public EmisionTWSoap getEmisionTWSoap(String url) {
		EmisionTWSoap var = getEmisionTWSoap();
		org.codehaus.xfire.client.Client.getInstance(var).setUrl(url);
		return var;
	}
}
