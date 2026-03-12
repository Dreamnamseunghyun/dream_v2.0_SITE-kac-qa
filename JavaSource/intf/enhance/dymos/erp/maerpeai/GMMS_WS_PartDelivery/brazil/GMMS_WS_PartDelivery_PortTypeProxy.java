package intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil;

public class GMMS_WS_PartDelivery_PortTypeProxy implements intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.GMMS_WS_PartDelivery_PortType {
  private String _endpoint = null;
  private intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.GMMS_WS_PartDelivery_PortType gMMS_WS_PartDelivery_PortType = null;
  
  public GMMS_WS_PartDelivery_PortTypeProxy() {
    _initGMMS_WS_PartDelivery_PortTypeProxy();
  }
  
  public GMMS_WS_PartDelivery_PortTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initGMMS_WS_PartDelivery_PortTypeProxy();
  }
  
  private void _initGMMS_WS_PartDelivery_PortTypeProxy() {
    try {
      gMMS_WS_PartDelivery_PortType = (new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.Dymos_GMMSD500GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator()).getDymos_GMMS_D500_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port();
      if (gMMS_WS_PartDelivery_PortType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)gMMS_WS_PartDelivery_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)gMMS_WS_PartDelivery_PortType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (gMMS_WS_PartDelivery_PortType != null)
      ((javax.xml.rpc.Stub)gMMS_WS_PartDelivery_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.GMMS_WS_PartDelivery_PortType getGMMS_WS_PartDelivery_PortType() {
    if (gMMS_WS_PartDelivery_PortType == null)
      _initGMMS_WS_PartDelivery_PortTypeProxy();
    return gMMS_WS_PartDelivery_PortType;
  }
  
  public intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.GMMS_PartDeliveryResponse GMMS_PartDelivery(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.HEADER[] parameters) throws java.rmi.RemoteException{
    if (gMMS_WS_PartDelivery_PortType == null)
      _initGMMS_WS_PartDelivery_PortTypeProxy();
    return gMMS_WS_PartDelivery_PortType.GMMS_PartDelivery(parameters);
  }
  
  
}