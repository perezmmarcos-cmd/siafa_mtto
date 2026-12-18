package services.interfaces;

public interface Service extends java.rmi.Remote  {
    public String metodoExterno()throws java.rmi.RemoteException,Exception;
    public String metodoExterno2()throws java.rmi.RemoteException;
}

