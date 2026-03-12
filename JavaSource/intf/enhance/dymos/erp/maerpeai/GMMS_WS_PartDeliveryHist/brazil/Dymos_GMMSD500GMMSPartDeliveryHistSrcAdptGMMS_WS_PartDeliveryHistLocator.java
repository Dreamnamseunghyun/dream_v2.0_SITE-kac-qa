/**
 * Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil;

public class Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator extends org.apache.axis.client.Service implements intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHist {

    public Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator() {
    }


    public Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port
    private java.lang.String Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port_address = "http://10.214.100.222:5510/ws/Dymos_GMMS.D500.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port";

    public java.lang.String getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortAddress() {
        return Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortWSDDServiceName = "Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port";

    public java.lang.String getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortWSDDServiceName() {
        return Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortWSDDServiceName;
    }

    public void setDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortWSDDServiceName(java.lang.String name) {
        Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortWSDDServiceName = name;
    }

    public intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.GMMS_WS_PartDeliveryHist_PortType getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port(endpoint);
    }

    public intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.GMMS_WS_PartDeliveryHist_PortType getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub _stub = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub(portAddress, this);
            _stub.setPortName(getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress(java.lang.String address) {
        Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.GMMS_WS_PartDeliveryHist_PortType.class.isAssignableFrom(serviceEndpointInterface)) {
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub _stub = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub(new java.net.URL(Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port_address), this);
                _stub.setPortName(getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port".equals(inputPortName)) {
            return getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://DYMOS_EAI/Dymos_GMMS/D500/GMMS/PartDeliveryHist/Src/adpt/GMMS_WS_PartDeliveryHist", "Dymos_GMMS.D500.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://DYMOS_EAI/Dymos_GMMS/D500/GMMS/PartDeliveryHist/Src/adpt/GMMS_WS_PartDeliveryHist", "Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port".equals(portName)) {
            setDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
