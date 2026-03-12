package intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia;

public class GMMS_WS_PartDeliveryHist_PortTypeProxy implements GMMS_WS_PartDeliveryHist_PortType {
  private String _endpoint = null;
  private GMMS_WS_PartDeliveryHist_PortType gMMS_WS_PartDeliveryHist_PortType = null;
  
  public GMMS_WS_PartDeliveryHist_PortTypeProxy() {
    _initGMMS_WS_PartDeliveryHist_PortTypeProxy();
  }
  
  public GMMS_WS_PartDeliveryHist_PortTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initGMMS_WS_PartDeliveryHist_PortTypeProxy();
  }
  
  private void _initGMMS_WS_PartDeliveryHist_PortTypeProxy() {
    try {
      gMMS_WS_PartDeliveryHist_PortType = (new Dymos_GMMSD400GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator()).getDymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();
      if (gMMS_WS_PartDeliveryHist_PortType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryHist_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryHist_PortType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (gMMS_WS_PartDeliveryHist_PortType != null)
      ((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryHist_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public GMMS_WS_PartDeliveryHist_PortType getGMMS_WS_PartDeliveryHist_PortType() {
    if (gMMS_WS_PartDeliveryHist_PortType == null)
      _initGMMS_WS_PartDeliveryHist_PortTypeProxy();
    return gMMS_WS_PartDeliveryHist_PortType;
  }
  
  public GMMS_PartDeliveryHistResponse GMMS_PartDeliveryHist(HEADER[] parameters) throws java.rmi.RemoteException{
    if (gMMS_WS_PartDeliveryHist_PortType == null)
      _initGMMS_WS_PartDeliveryHist_PortTypeProxy();
    return gMMS_WS_PartDeliveryHist_PortType.GMMS_PartDeliveryHist(parameters);
  }
  
  
}