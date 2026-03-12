package intf.enhance.dymos.erp.maerpeai.service.spring;

import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.rpc.ServiceException;

import common.bean.MwareConfig;
import common.bean.User;
import dream.part.iss.wo.dao.MaPtIssDetailDAO;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import dream.part.rec.dao.MaPtRecDetailDAO;
import dream.part.rec.dto.MaPtRecDetailDTO;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.Dymos_GMMSM000GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.Dymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.Dymos_GMMSD500GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.Dymos_GMMS_D500_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.Dymos_GMMSD100GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.Dymos_GMMS_D100_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.Dymos_GMMSD400GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.Dymos_GMMS_D400_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.Dymos_GMMSD110GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.Dymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.Dymos_GMMSD420GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.Dymos_GMMS_D420_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.Dymos_GMMSM000GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.Dymos_GMMS_M000_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.Dymos_GMMSD500GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.Dymos_GMMS_D500_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.Dymos_GMMSD100GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.Dymos_GMMS_D100_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.Dymos_GMMSD400GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.Dymos_GMMS_D400_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.Dymos_GMMSD110GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.Dymos_GMMS_D110_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.Dymos_GMMSD420GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.Dymos_GMMS_D420_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.Dymos_GMMSM000GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.Dymos_GMMS_M000_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.Dymos_GMMSD100GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.Dymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.Dymos_GMMSD400GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.Dymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.Dymos_GMMSD110GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.Dymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.Dymos_GMMSD420GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.Dymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.Dymos_GMMSD500GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.Dymos_GMMS_D500_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.Dymos_GMMSD100GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.Dymos_GMMS_D100_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.Dymos_GMMSD400GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.Dymos_GMMS_D400_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.GMMS_StockInfo;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.GMMS_StockInfoResponse;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.Dymos_GMMSD430GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.Dymos_GMMS_D430_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.Dymos_GMMSD110GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.Dymos_GMMS_D110_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.Dymos_GMMSD420GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.Dymos_GMMS_D420_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.Dymos_GMMSM000GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.Dymos_GMMS_M000_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.GMMS_StorageStockResponse;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.Dymos_GMMSD500GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.Dymos_GMMS_D500_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.Dymos_GMMSD100GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.Dymos_GMMS_D100_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.Dymos_GMMSD400GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.Dymos_GMMS_D400_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.Dymos_GMMSD110GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.Dymos_GMMS_D110_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.Dymos_GMMSD420GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.Dymos_GMMS_D420_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub;
import intf.enhance.dymos.erp.maerpeai.dao.MaErpIfDAO;
import intf.enhance.dymos.erp.maerpeai.service.MaErpIfService;

/**
 * ERP Interface serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maErpIfServiceTarget"
 * @spring.txbn id="maErpIfService"
 * @spring.property name="maErpIfDAO" ref="maErpIfDAO"
 * @spring.property name="maPtRecDetailDAO" ref="maPtRecDetailDAO"
 * @spring.property name="maPtIssDetailDAO" ref="maPtIssDetailDAO"
 */
public class MaErpIfServiceImpl implements MaErpIfService
{
    private MaErpIfDAO maErpIfDAO = null;

    private MaPtRecDetailDAO maPtRecDetailDAO = null;
    /** 자재출고확정 */
    private MaPtIssDetailDAO maPtIssDetailDAO = null;
    
    
    public MaPtIssDetailDAO getMaPtIssDetailDAO()
    {
        return maPtIssDetailDAO;
    }

    public void setMaPtIssDetailDAO(MaPtIssDetailDAO maPtIssDetailDAO)
    {
        this.maPtIssDetailDAO = maPtIssDetailDAO;
    }

    public MaPtRecDetailDAO getMaPtRecDetailDAO() 
    {
        return maPtRecDetailDAO;
    }

    public void setMaPtRecDetailDAO(MaPtRecDetailDAO maPtRecDetailDAO) 
    {
        this.maPtRecDetailDAO = maPtRecDetailDAO;
    }
    
	public MaErpIfDAO getMaErpIfDAO()
    {
        return maErpIfDAO;
    }

    public void setMaErpIfDAO(MaErpIfDAO maErpIfDAO)
    {
        this.maErpIfDAO = maErpIfDAO;
    }

    
    /* (non-Javadoc)
     * TAWAREHOUSE Table out_wcode(ERP 창고), out_plant(ERP 플랜트) 우선 입력 필요. 
     */
    public String[] partDelivery(String bwart, String budat,
            String werks, String lgort, String gsber, String kostl,
            String matnr, String menge, String meins, User loginUser, String ptisslistId)
    {
    	//werks : plant
    	 String[] rtnArr = new String[4];
    	 
    	if("1100".equals(werks)) //체코
    	{
    		Dymos_GMMSD100GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator locator = new Dymos_GMMSD100GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator();
            
            //locator.setDymos_GMMS_D100_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D100.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_D100_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            locator.setDymos_GMMS_D100_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D100.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_D100_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            
            Dymos_GMMS_D100_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub go;
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.GMMS_PartDeliveryResponse resp;
            String trnType = "E";
            //MaPtIssDetailDTO maPtIssDetailDTO = new MaPtIssDetailDTO();

            try
            {
                go = (Dymos_GMMS_D100_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub)locator.getDymos_GMMS_D100_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port();

//                System.out.println("유저/아이디:"+MwareConfig.getIfErpUserName());
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
           
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.HEADER();
                
                header.setBWART(bwart);
                header.setBUDAT(budat);
                header.setWERKS(werks);
                header.setLGORT(lgort);
                header.setGSBER(gsber);
                header.setKOSTL(kostl);
                header.setMATNR(matnr);
                
                header.setMENGE(menge);
                header.setMEINS(meins);
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.HEADER[] arr = {header};

                resp = go.GMMS_PartDelivery(arr);

                trnType = resp.getRESULT().getO_RTNTYP();
                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+trnType);
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");

                String erpNo    = resp.getRESULT().getMBLNR(); //문서번호
                String erpYyyy  = resp.getRESULT().getMJAHR(); //생성년
                
                System.out.println("문서번호: "+erpNo);
                System.out.println("생선년: "+erpYyyy);
                
                rtnArr[0] = trnType;
                rtnArr[1] = erpNo;
                rtnArr[2] = erpYyyy; 	
                rtnArr[3] = budat; //전기일
                
                String erpisssndId = maErpIfDAO.getNextSequence("SQAERPISSSND_ID");
                //(TXERPISSSND)자재출고
                maErpIfDAO.insertTxErpIssSndCzech(header, erpisssndId, ptisslistId);
                
                //(TXERPISSSNDLOG)자재출고로그
                maErpIfDAO.insertTxerpissSndLogCzech(resp.getRESULT(), erpisssndId, loginUser);
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            //인터페이스가 성공하면 업뎃
            if("S".equals(trnType))
            {
                //완료 후 입력
                MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                maPtIssCommonDTO.setPtisslistId(ptisslistId);
                
                MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                
                maPtIssDetailDTO.setErpIssNo(rtnArr[1]);
                maPtIssDetailDTO.setErpYyyy(rtnArr[2]);
                maPtIssDetailDTO.setBudat(rtnArr[3]);// 전기일
                maPtIssDetailDTO.setPtissStatus("C"); //완료
                
                //Erp No, Erp Yyyy update
                maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO, loginUser);
                String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                //출고이력 테이블 데이터 생성
                maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO, ptisshistId, "C"); //PTISS_MODE: C : 출고 , R :출고취소
                
                //SP_PT_OUTSTOCK 스케쥴러 실행
                maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO, ptisshistId);
            }
    	}
    	if("D400".equals(werks)) //Georgia
        {
            Dymos_GMMSD400GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator locator = new Dymos_GMMSD400GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator();
            
            locator.setDymos_GMMS_D400_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D400.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_D400_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            
            Dymos_GMMS_D400_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub go;
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.GMMS_PartDeliveryResponse resp;
            String trnType = "E";
            //MaPtIssDetailDTO maPtIssDetailDTO = new MaPtIssDetailDTO();

            try
            {
                go = (Dymos_GMMS_D400_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub)locator.getDymos_GMMS_D400_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port();

//                System.out.println("유저/아이디:"+MwareConfig.getIfErpUserName());
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
           
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.HEADER();
                
                header.setBWART(bwart);
                header.setBUDAT(budat);
                header.setWERKS(werks);
                header.setLGORT(lgort);
                header.setGSBER(gsber);
                header.setKOSTL(kostl);
                header.setMATNR(matnr);
                
                header.setMENGE(menge);
                header.setMEINS(meins);
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.HEADER[] arr = {header};
               

                resp = go.GMMS_PartDelivery(arr);

                trnType = resp.getRESULT().getO_RTNTYP();
                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+trnType);
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");

                String erpNo    = resp.getRESULT().getMBLNR(); //문서번호
                String erpYyyy  = resp.getRESULT().getMJAHR(); //생성년
                
                System.out.println("문서번호: "+erpNo);
                System.out.println("생선년: "+erpYyyy);
                
                rtnArr[0] = trnType;
                rtnArr[1] = erpNo;
                rtnArr[2] = erpYyyy;    
                rtnArr[3] = budat; //전기일
                
                String erpisssndId = maErpIfDAO.getNextSequence("SQAERPISSSND_ID");
                //(TXERPISSSND)자재출고
                maErpIfDAO.insertTxErpIssSndGeorgia(header, erpisssndId, ptisslistId);
                
                //(TXERPISSSNDLOG)자재출고로그
                maErpIfDAO.insertTxerpissSndLogGeorgia(resp.getRESULT(), erpisssndId, loginUser);
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            //인터페이스가 성공하면 업뎃
            if("S".equals(trnType))
            {
                //완료 후 입력
                MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                maPtIssCommonDTO.setPtisslistId(ptisslistId);
                
                MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
     
                maPtIssDetailDTO.setErpIssNo(rtnArr[1]);
                maPtIssDetailDTO.setErpYyyy(rtnArr[2]);
                maPtIssDetailDTO.setBudat(rtnArr[3]);// 전기일
                maPtIssDetailDTO.setPtissStatus("C"); //완료
                
                //Erp No, Erp Yyyy update
                maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO, loginUser);
                String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                //출고이력 테이블 데이터 생성
                maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO, ptisshistId, "C"); //PTISS_MODE: C : 출고 , R :출고취소
                
                //SP_PT_OUTSTOCK 스케쥴러 실행
                maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO, ptisshistId);
            }
        }
    	else if("D110".equals(werks)) //슬로바키아
    	{
    		//운영 IP 10.214.100.124:5520 
            //System.out.println("!!!!!"+"http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D110.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            Dymos_GMMSD110GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator locator = new Dymos_GMMSD110GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator();
            
            //locator.setDymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D110.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            locator.setDymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D110.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            
            Dymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub go;
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.GMMS_PartDeliveryResponse resp;
            String trnType = "E";
            //MaPtIssDetailDTO maPtIssDetailDTO = new MaPtIssDetailDTO();

            try
            {
                go = (Dymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub)locator.getDymos_GMMS_D110_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port();

            
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
           
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.HEADER();
                
                header.setBWART(bwart);
                header.setBUDAT(budat);
                header.setWERKS(werks);
                header.setLGORT(lgort);
                header.setGSBER(gsber);
                header.setKOSTL(kostl);
                header.setMATNR(matnr);
                
                header.setMENGE(menge);
                header.setMEINS(meins);
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.HEADER[] arr = {header};
               

                resp = go.GMMS_PartDelivery(arr);

                trnType = resp.getRESULT().getO_RTNTYP();
                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+trnType);
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");

                String erpNo    = resp.getRESULT().getMBLNR(); //문서번호
                String erpYyyy  = resp.getRESULT().getMJAHR(); //생성년
                
                System.out.println("문서번호: "+erpNo);
                System.out.println("생선년: "+erpYyyy);
                
                rtnArr[0] = trnType;
                rtnArr[1] = erpNo;
                rtnArr[2] = erpYyyy;
                rtnArr[3] = budat; //전기일
                
                String erpisssndId = maErpIfDAO.getNextSequence("SQAERPISSSND_ID");
                //(TXERPISSSND)자재출고
                maErpIfDAO.insertTxErpIssSndSlova(header, erpisssndId, ptisslistId);
                
                //(TXERPISSSNDLOG)자재출고로그
                maErpIfDAO.insertTxerpissSndLogSlova(resp.getRESULT(), erpisssndId, loginUser);
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            //인터페이스가 성공하면 업뎃
            if("S".equals(trnType))
            {
                //완료 후 입력
                MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                maPtIssCommonDTO.setPtisslistId(ptisslistId);
                
                MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                
                maPtIssDetailDTO.setErpIssNo(rtnArr[1]);
                maPtIssDetailDTO.setErpYyyy(rtnArr[2]);
                maPtIssDetailDTO.setBudat(rtnArr[3]);// 전기일
                maPtIssDetailDTO.setPtissStatus("C"); //완료
                
                //Erp No, Erp Yyyy update
                maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO, loginUser);
                String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                //출고이력 테이블 데이터 생성
                maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO, ptisshistId, "C"); //PTISS_MODE: C : 출고 , R :출고취소
                
                //SP_PT_OUTSTOCK 스케쥴러 실행
                maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO, ptisshistId);
            }
    	}
    	else if("1200".equals(werks)) //SLP
    	{
    	    Dymos_GMMSD420GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator locator = new Dymos_GMMSD420GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator();
            
            locator.setDymos_GMMS_D420_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D420.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_D420_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            
            Dymos_GMMS_D420_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub go;
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.GMMS_PartDeliveryResponse resp;
            String trnType = "E";
            //MaPtIssDetailDTO maPtIssDetailDTO = new MaPtIssDetailDTO();

            try
            {
                go = (Dymos_GMMS_D420_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub)locator.getDymos_GMMS_D420_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port();

                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
           
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.HEADER();
                
                String partBwart = maErpIfDAO.checkPartType(matnr);
                //출고유형 ERSA:101, HIBE:105 
                
                //header.setBWART(bwart);
                header.setBWART(partBwart);
                header.setBUDAT(budat);
                header.setWERKS(werks);
                header.setLGORT(lgort);
                header.setGSBER(gsber);
                header.setKOSTL(kostl);
                header.setMATNR(matnr);
                
                header.setMENGE(menge);
                header.setMEINS(meins);
                
                header.setCOMPNO(loginUser.getCompNo());
                header.setPTISSLISTID(ptisslistId);

                System.out.println("BWART:"+partBwart+" BUDAT:"+budat+" WERKS:"+werks);
                System.out.println("LGORT:"+lgort+" GSBER:"+gsber+" KOSTL:"+kostl);
                System.out.println("MATNR:"+matnr+" MENGE:"+menge+" MEINS:"+meins);
                System.out.println("COMPNO:"+loginUser.getCompNo()+" PTISSLISTID:"+ptisslistId);
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.HEADER[] arr = {header};
               

                resp = go.GMMS_PartDelivery(arr);

                trnType = resp.getRESULT().getO_RTNTYP();
                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+trnType);
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");

                rtnArr[0] = trnType;
                rtnArr[1] = "";
                rtnArr[2] = "";
                rtnArr[3] = budat; //전기일
                
                String erpisssndId = maErpIfDAO.getNextSequence("SQAERPISSSND_ID");
                //(TXERPISSSND)자재출고
                maErpIfDAO.insertTxErpIssSndSlp(header, erpisssndId, ptisslistId);
                
                //(TXERPISSSNDLOG)자재출고로그
                maErpIfDAO.insertTxerpissSndLogSlp(resp.getRESULT(), erpisssndId, loginUser);
                
                
                //인터페이스가 성공하면 업뎃
                if("S".equals(trnType))
                {
                    //완료 후 입력
                    MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                    maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                    maPtIssCommonDTO.setPtisslistId(ptisslistId);
                    
                    MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                    
                    maPtIssDetailDTO.setErpIssNo(rtnArr[1]);
                    maPtIssDetailDTO.setErpYyyy(rtnArr[2]);
                    maPtIssDetailDTO.setBudat(budat);// 전기일
                    maPtIssDetailDTO.setPtissStatus("C"); //완료
                    
                    //Erp No, Erp Yyyy update
                    maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO, loginUser);
                    String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                    //출고이력 테이블 데이터 생성
                    maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO, ptisshistId, "C"); //PTISS_MODE: C : 출고 , R :출고취소
                    
                    //SP_PT_OUTSTOCK 스케쥴러 실행
                    maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO, ptisshistId);
                }
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    	}
    	else if("1300".equals(werks)) //Brazil
        {
            Dymos_GMMSD500GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator locator = new Dymos_GMMSD500GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator();
            
            locator.setDymos_GMMS_D500_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D500.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_D500_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            
            Dymos_GMMS_D500_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub go;
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.GMMS_PartDeliveryResponse resp;
            String trnType = "E";
            //MaPtIssDetailDTO maPtIssDetailDTO = new MaPtIssDetailDTO();

            try
            {
                go = (Dymos_GMMS_D500_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub)locator.getDymos_GMMS_D500_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port();

                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
           
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.HEADER();
                
                String partBwart = maErpIfDAO.checkPartType(matnr);
                
                if("101".equals(partBwart)) //ERSA
                {
                    partBwart = "44";
                    lgort = "900E";
                }
                else //HIBE
                {
                    partBwart = "42";
                    lgort = "900B";
                }
                    
                //출고유형 ERSA:101, HIBE:105 
                
                //header.setBWART(bwart);
                header.setBWART(partBwart); //Movement Type
                header.setBUDAT(budat);   
                header.setWERKS(werks);  //Plant Code
                header.setLGORT(lgort);  //Warehouse Code
                header.setGSBER(gsber);  //Business Area
                header.setKOSTL(kostl);  //Cost Code
                header.setMATNR(matnr);  // Part No
                
                header.setMENGE(menge); //Qty
                header.setMEINS(meins);  //UOM
                
                header.setCOMPNO(loginUser.getCompNo());
                header.setPTISSLISTID(ptisslistId);

                System.out.println("BWART:"+partBwart+" BUDAT:"+budat+" WERKS:"+werks);
                System.out.println("LGORT:"+lgort+" GSBER:"+gsber+" KOSTL:"+kostl);
                System.out.println("MATNR:"+matnr+" MENGE:"+menge+" MEINS:"+meins);
                System.out.println("COMPNO:"+loginUser.getCompNo()+" PTISSLISTID:"+ptisslistId);
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.HEADER[] arr = {header};

                resp = go.GMMS_PartDelivery(arr);

                trnType = resp.getRESULT().getO_RTNTYP();
                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+trnType);
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");

                rtnArr[0] = trnType;
                rtnArr[1] = "";
                rtnArr[2] = "";
                rtnArr[3] = budat; //전기일
                
                String erpisssndId = maErpIfDAO.getNextSequence("SQAERPISSSND_ID");
                //(TXERPISSSND)자재출고
                maErpIfDAO.insertTxErpIssSndBrazil(header, erpisssndId, ptisslistId);
                
                //(TXERPISSSNDLOG)자재출고로그
                maErpIfDAO.insertTxerpissSndLogBrazil(resp.getRESULT(), erpisssndId, loginUser);
                
                
                //인터페이스가 성공하면 업뎃
                if("S".equals(trnType))
                {
                    //완료 후 입력
                    MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                    maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                    maPtIssCommonDTO.setPtisslistId(ptisslistId);
                    
                    MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                    
                    maPtIssDetailDTO.setErpIssNo(rtnArr[1]);
                    maPtIssDetailDTO.setErpYyyy(rtnArr[2]);
                    maPtIssDetailDTO.setBudat(budat);// 전기일
                    maPtIssDetailDTO.setPtissStatus("C"); //완료
                    
                    //Erp No, Erp Yyyy update
                    maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO, loginUser);
                    String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                    //출고이력 테이블 데이터 생성
                    maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO, ptisshistId, "C"); //PTISS_MODE: C : 출고 , R :출고취소
                    
                    //SP_PT_OUTSTOCK 스케쥴러 실행
                    maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO, ptisshistId);
                }
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    	else //Meat
    	{
    		//운영 IP 10.214.100.124:5520 
            //System.out.println("!!!!!"+"http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.M000.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            Dymos_GMMSM000GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator locator = new Dymos_GMMSM000GMMSPartDeliverySrcAdptGMMS_WS_PartDeliveryLocator();
            
            //locator.setDymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.M000.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            locator.setDymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.M000.GMMS.PartDelivery.Src.adpt.GMMS_WS_PartDelivery/Dymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port");
            
            Dymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub go;
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.GMMS_PartDeliveryResponse resp;
            String trnType = "E";
            //MaPtIssDetailDTO maPtIssDetailDTO = new MaPtIssDetailDTO();

            try
            {
                go = (Dymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_BinderStub)locator.getDymos_GMMS_M000_GMMS_PartDelivery_Src_adpt_GMMS_WS_PartDelivery_Port();

            
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
           
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.HEADER();
                
                header.setBWART(bwart);
                header.setBUDAT(budat);
                header.setWERKS(werks);
                header.setLGORT(lgort);
                header.setGSBER(gsber);
                header.setKOSTL(kostl);
                header.setMATNR(matnr);
                
                header.setMENGE(menge);
                header.setMEINS(meins);
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.HEADER[] arr = {header};
               

                resp = go.GMMS_PartDelivery(arr);

                trnType = resp.getRESULT().getO_RTNTYP();
                System.out.println("=================Brazil PT Issue INTERFACE=================");
                System.out.println("RESULT TYPE    : "+trnType);
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");

                String erpNo    = resp.getRESULT().getMBLNR(); //문서번호
                String erpYyyy  = resp.getRESULT().getMJAHR(); //생성년
                
                System.out.println("문서번호: "+erpNo);
                System.out.println("생선년: "+erpYyyy);
                
                rtnArr[0] = trnType;
                rtnArr[1] = erpNo;
                rtnArr[2] = erpYyyy;
                rtnArr[3] = budat; //전기일
                
                String erpisssndId = maErpIfDAO.getNextSequence("SQAERPISSSND_ID");
                //(TXERPISSSND)자재출고
                maErpIfDAO.insertTxErpIssSnd(header, erpisssndId, ptisslistId);
                
                //(TXERPISSSNDLOG)자재출고로그
                maErpIfDAO.insertTxerpissSndLog(resp.getRESULT(), erpisssndId, loginUser);
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            //출고 인터페이스가 성공하면 업뎃
            if("S".equals(trnType))
            {
                //완료 후 입력
                MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                maPtIssCommonDTO.setPtisslistId(ptisslistId);
                
                MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                
                maPtIssDetailDTO.setErpIssNo(rtnArr[1]);
                maPtIssDetailDTO.setErpYyyy(rtnArr[2]);
                maPtIssDetailDTO.setBudat(rtnArr[3]);// 전기일
                maPtIssDetailDTO.setPtissStatus("C"); //완료
                
                //Erp No, Erp Yyyy update
                maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO, loginUser);
                String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                //출고이력 테이블 데이터 생성
                maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO, ptisshistId, "C"); //PTISS_MODE: C : 출고 , R :출고취소
                
                //SP_PT_OUTSTOCK 스케쥴러 실행
                maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO, ptisshistId);
            }
    	}
       
    	
    	return rtnArr;
    }

    @Override
    public String[] partDeliveryCancel(String MJAHR, String MBLNR, String BUDAT, User loginUser, String[] erpArr, MaPtIssDetailDTO maPtIssDetailDTO)
    {
    	String[] rtnArr = new String[3];
    	String werks = erpArr[1];
    	
    	if("1100".equals(werks)) //체코
    	{
    		Dymos_GMMSD100GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator locator = new Dymos_GMMSD100GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator();
            
            locator.setDymos_GMMS_D100_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D100.GMMS.PartDeliveryCancel.Src.adpt.GMMS_WS_PartDeliveryCancel/Dymos_GMMS_D100_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port");
            
            Dymos_GMMS_D100_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub go;
            String trnType = "E";
            
            try
            {
                go = (Dymos_GMMS_D100_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub)locator.getDymos_GMMS_D100_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.HEADER();
                
                header.setMJAHR(MJAHR); //생성년
                header.setMBLNR(MBLNR); //문서번호
                header.setBUDAT(BUDAT); //전기일
             
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.HEADER[] arr = {header};
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.RESULT[] resultArr;

                resultArr = go.GMMS_PartDeliveryCancel(arr);

                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.RESULT result : resultArr)
                {
                    if(result == null) continue;
                    
                    trnType = result.getO_RTNTYP();
                    System.out.println("=================INTERFACE=================");
                    System.out.println("RESULT TYPE    : "+trnType);
                    System.out.println("RESULT MESSAGE : "+result.getO_RTNMSG());
                    System.out.println("===========================================");
                    
                    
                    String erpNo    = result.getMBLNR(); //문서번호
                    String erpYyyy  = result.getMJAHR(); //생성년
                    
                    System.out.println("문서번호: "+erpNo);
                    System.out.println("생선년: "+erpYyyy);

                    rtnArr[0] = trnType;
                    rtnArr[1] = erpNo;
                    rtnArr[2] = erpYyyy;

                    //(TXERPISSCAN)자재출고취소
                    maErpIfDAO.insertTxerpissCanCzech(header);
                    //(TXERPISSCANLOG)자재출고취소로그
                    maErpIfDAO.insertTxerpissCanLogCzech(result, loginUser);
                    
                    if("S".equals(trnType))
                    {   
                      //완료 후 입력
                        MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                        maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                        maPtIssCommonDTO.setPtisslistId(maPtIssDetailDTO.getPtisslistId());
                        
                        MaPtIssDetailDTO maPtIssDetailDTO2 = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                        
                        maPtIssDetailDTO2.setPtissStatus("X"); //취소
                        
                        String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                        maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO2, ptisshistId, "R"); //R:출고취소

                        //원래의 PTISSLIST를 업데이트? 
                        maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO2, loginUser);
                        
                        //SP_PT_OUTSTOCK 스케쥴러 실행
                        maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO2, ptisshistId);
                    }
                }
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }  
    	}
    	else if("D110".equals(werks)) //슬로바키아
    	{
    		Dymos_GMMSD110GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator locator = new Dymos_GMMSD110GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator();
            
            locator.setDymos_GMMS_D110_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D110.GMMS.PartDeliveryCancel.Src.adpt.GMMS_WS_PartDeliveryCancel/Dymos_GMMS_D110_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port");
            
            Dymos_GMMS_D110_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub go;
            String trnType = "E";
            
            try
            {
                go = (Dymos_GMMS_D110_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub)locator.getDymos_GMMS_D110_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.HEADER();
                
                header.setMJAHR(MJAHR); //생성년
                header.setMBLNR(MBLNR); //문서번호
                header.setBUDAT(BUDAT); //전기일
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.HEADER[] arr = {header};
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.RESULT[] resultArr;

                resultArr = go.GMMS_PartDeliveryCancel(arr);

                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.RESULT result : resultArr)
                {
                    if(result == null) continue;
                    
                    trnType = result.getO_RTNTYP();
                    System.out.println("=================INTERFACE=================");
                    System.out.println("RESULT TYPE    : "+trnType);
                    System.out.println("RESULT MESSAGE : "+result.getO_RTNMSG());
                    System.out.println("===========================================");
                    
                    
                    String erpNo    = result.getMBLNR(); //문서번호
                    String erpYyyy  = result.getMJAHR(); //생성년
                    
                    System.out.println("문서번호: "+erpNo);
                    System.out.println("생선년: "+erpYyyy);

                    rtnArr[0] = trnType;
                    rtnArr[1] = erpNo;
                    rtnArr[2] = erpYyyy;

                    //(TXERPISSCAN)자재출고취소
                    maErpIfDAO.insertTxerpissCanSlova(header);
                    //(TXERPISSCANLOG)자재출고취소로그
                    maErpIfDAO.insertTxerpissCanLogSlova(result, loginUser);
                    
                    if("S".equals(trnType))
                    {   
                      //완료 후 입력
                        MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                        maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                        maPtIssCommonDTO.setPtisslistId(maPtIssDetailDTO.getPtisslistId());
                        
                        MaPtIssDetailDTO maPtIssDetailDTO2 = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                        
                        maPtIssDetailDTO2.setPtissStatus("X"); //취소
                        
                        String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                        maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO2, ptisshistId, "R"); //R:출고취소

                        //원래의 PTISSLIST를 업데이트? 
                        maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO2, loginUser);
                        
                        //SP_PT_OUTSTOCK 스케쥴러 실행
                        maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO2, ptisshistId);
                    }
                }
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }  
    	}
    	else if("D400".equals(werks)) //Georgia
        {
            Dymos_GMMSD400GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator locator = new Dymos_GMMSD400GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator();
            
            locator.setDymos_GMMS_D400_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D400.GMMS.PartDeliveryCancel.Src.adpt.GMMS_WS_PartDeliveryCancel/Dymos_GMMS_D400_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port");
            
            Dymos_GMMS_D400_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub go;
            String trnType = "E";
            
            try
            {
                go = (Dymos_GMMS_D400_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub)locator.getDymos_GMMS_D400_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.HEADER();
                
                header.setMJAHR(MJAHR); //생성년
                header.setMBLNR(MBLNR); //문서번호
                header.setBUDAT(BUDAT); //전기일
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.HEADER[] arr = {header};
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.RESULT[] resultArr;

                resultArr = go.GMMS_PartDeliveryCancel(arr);

                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.RESULT result : resultArr)
                {
                    if(result == null) continue;
                    
                    trnType = result.getO_RTNTYP();
                    System.out.println("=================INTERFACE=================");
                    System.out.println("RESULT TYPE    : "+trnType);
                    System.out.println("RESULT MESSAGE : "+result.getO_RTNMSG());
                    System.out.println("===========================================");
                    
                    
                    String erpNo    = result.getMBLNR(); //문서번호
                    String erpYyyy  = result.getMJAHR(); //생성년
                    
                    System.out.println("문서번호: "+erpNo);
                    System.out.println("생선년: "+erpYyyy);

                    rtnArr[0] = trnType;
                    rtnArr[1] = erpNo;
                    rtnArr[2] = erpYyyy;

                    //(TXERPISSCAN)자재출고취소
                    maErpIfDAO.insertTxerpissCanGeorgia(header);
                    //(TXERPISSCANLOG)자재출고취소로그
                    maErpIfDAO.insertTxerpissCanLogGeorgia(result, loginUser);
                    
                    if("S".equals(trnType))
                    {   
                      //완료 후 입력
                        MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                        maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                        maPtIssCommonDTO.setPtisslistId(maPtIssDetailDTO.getPtisslistId());
                        
                        MaPtIssDetailDTO maPtIssDetailDTO2 = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                        
                        maPtIssDetailDTO2.setPtissStatus("X"); //취소
                        
                        String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                        maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO2, ptisshistId, "R"); //R:출고취소

                        //원래의 PTISSLIST를 업데이트? 
                        maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO2, loginUser);
                        
                        //SP_PT_OUTSTOCK 스케쥴러 실행
                        maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO2, ptisshistId);
                    }
                }
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }  
        }
    	else if("1200".equals(werks)) //SLP
        {
            Dymos_GMMSD420GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator locator = new Dymos_GMMSD420GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator();
            
            locator.setDymos_GMMS_D420_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D420.GMMS.PartDeliveryCancel.Src.adpt.GMMS_WS_PartDeliveryCancel/Dymos_GMMS_D420_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port");
            
            Dymos_GMMS_D420_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub go;
            String trnType = "E";
            
            try
            {
                go = (Dymos_GMMS_D420_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub)locator.getDymos_GMMS_D420_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.HEADER();
                // 0:저장위치, 1: 플랜트, 2: 사업영역, 3: 이동유형
                
                Date date = new Date();
                SimpleDateFormat ft = new SimpleDateFormat ("yyyyMMdd");
                
                String partBwart = maErpIfDAO.checkPartType(maPtIssDetailDTO.getPartNo());

                //header.setBWART(erpArr[3]);
                header.setBWART(partBwart);
                header.setBUDAT(maPtIssDetailDTO.getBudat());
                header.setWERKS(werks);
                header.setLGORT(erpArr[0]);
                header.setGSBER(erpArr[2]);
                header.setKOSTL(maPtIssDetailDTO.getCostCenter());
                header.setMATNR(maPtIssDetailDTO.getPartNo());

                header.setMENGE(maPtIssDetailDTO.getIssueQty());
                header.setMEINS(maPtIssDetailDTO.getUom());
                
                header.setBUDAT_C(ft.format(date));
                header.setCOMPNO(maPtIssDetailDTO.getCompNo());
                header.setPTISSLISTID(maPtIssDetailDTO.getPtisslistId());
                
                System.out.println("BWART:"+partBwart+" BUDAT:"+maPtIssDetailDTO.getBudat()+" WERKS:"+werks);
                System.out.println("LGORT:"+erpArr[0]+" GSBER:"+erpArr[2]+" KOSTL:"+maPtIssDetailDTO.getCostCenter());
                System.out.println("MATNR:"+maPtIssDetailDTO.getPartNo()+" MENGE:"+maPtIssDetailDTO.getIssueQty()+" MEINS:"+maPtIssDetailDTO.getUom());
                System.out.println("COMPNO:"+maPtIssDetailDTO.getCompNo()+" PTISSLISTID:"+maPtIssDetailDTO.getPtisslistId());
                
//                header.setMBLNR(MBLNR); //문서번호
//                header.setBUDAT(BUDAT); //전기일
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.HEADER[] arr = {header};
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.RESULT[] resultArr;

                resultArr = go.GMMS_PartDeliveryCancel(arr);

                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.RESULT result : resultArr)
                {
                    if(result == null) continue;
                    
                    trnType = result.getO_RTNTYP();
                    System.out.println("=================INTERFACE=================");
                    System.out.println("RESULT TYPE    : "+trnType);
                    System.out.println("RESULT MESSAGE : "+result.getO_RTNMSG());
                    System.out.println("===========================================");

                    rtnArr[0] = trnType;

                    //(TXERPISSCAN)자재출고취소
                    maErpIfDAO.insertTxerpissCanSlp(header);
                    //(TXERPISSCANLOG)자재출고취소로그
                    maErpIfDAO.insertTxerpissCanLogSlp(result, loginUser);
                    
                    if("S".equals(trnType))
                    {   
                      //완료 후 입력
                        MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                        maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                        maPtIssCommonDTO.setPtisslistId(maPtIssDetailDTO.getPtisslistId());
                        
                        MaPtIssDetailDTO maPtIssDetailDTO2 = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                        
                        maPtIssDetailDTO2.setPtissStatus("X"); //취소
                        
                        String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                        maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO2, ptisshistId, "R"); //R:출고취소

                        //원래의 PTISSLIST를 업데이트? 
                        maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO2, loginUser);
                        
                        //SP_PT_OUTSTOCK 스케쥴러 실행
                        maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO2, ptisshistId);
                    }
                    
                }
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }  
        }
    	else if("1300".equals(werks)) //Brazil
        {
            Dymos_GMMSD500GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator locator = new Dymos_GMMSD500GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator();
            
            locator.setDymos_GMMS_D500_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D500.GMMS.PartDeliveryCancel.Src.adpt.GMMS_WS_PartDeliveryCancel/Dymos_GMMS_D500_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port");
            
            Dymos_GMMS_D500_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub go;
            String trnType = "E";
            
            try
            {
                go = (Dymos_GMMS_D500_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub)locator.getDymos_GMMS_D500_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.HEADER();
                // 0:저장위치, 1: 플랜트, 2: 사업영역, 3: 이동유형
                
                Date date = new Date();
                SimpleDateFormat ft = new SimpleDateFormat ("yyyyMMdd");
                
                String partBwart = maErpIfDAO.checkPartType(maPtIssDetailDTO.getPartNo());

                if("101".equals(partBwart)) partBwart = "82";  //ERSA
                else partBwart = "81";   //HIBE
                
                //header.setBWART(erpArr[3]);
                header.setBWART(partBwart);
                header.setBUDAT(maPtIssDetailDTO.getBudat());
                header.setWERKS(werks);
                header.setLGORT(erpArr[0]);
                header.setGSBER(erpArr[2]);
                header.setKOSTL(maPtIssDetailDTO.getCostCenter());
                header.setMATNR(maPtIssDetailDTO.getPartNo());

                header.setMENGE(maPtIssDetailDTO.getIssueQty());
                header.setMEINS(maPtIssDetailDTO.getUom());
                
                header.setBUDAT_C(ft.format(date));
                header.setCOMPNO(maPtIssDetailDTO.getCompNo());
                header.setPTISSLISTID(maPtIssDetailDTO.getPtisslistId());
                
                System.out.println("BWART:"+partBwart+" BUDAT:"+maPtIssDetailDTO.getBudat()+" WERKS:"+werks);
                System.out.println("LGORT:"+erpArr[0]+" GSBER:"+erpArr[2]+" KOSTL:"+maPtIssDetailDTO.getCostCenter());
                System.out.println("MATNR:"+maPtIssDetailDTO.getPartNo()+" MENGE:"+maPtIssDetailDTO.getIssueQty()+" MEINS:"+maPtIssDetailDTO.getUom());
                System.out.println("COMPNO:"+maPtIssDetailDTO.getCompNo()+" PTISSLISTID:"+maPtIssDetailDTO.getPtisslistId());
                
//                header.setMBLNR(MBLNR); //문서번호
//                header.setBUDAT(BUDAT); //전기일
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.HEADER[] arr = {header};
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.RESULT[] resultArr;

                resultArr = go.GMMS_PartDeliveryCancel(arr);

                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.RESULT result : resultArr)
                {
                    if(result == null) continue;
                    
                    trnType = result.getO_RTNTYP();
                    System.out.println("=================INTERFACE=================");
                    System.out.println("RESULT TYPE    : "+trnType);
                    System.out.println("RESULT MESSAGE : "+result.getO_RTNMSG());
                    System.out.println("===========================================");

                    rtnArr[0] = trnType;

                    //(TXERPISSCAN)자재출고취소
                    maErpIfDAO.insertTxerpissCanBrazil(header);
                    //(TXERPISSCANLOG)자재출고취소로그
                    maErpIfDAO.insertTxerpissCanLogBrazil(result, loginUser);
                    
                    if("S".equals(trnType))
                    {   
                      //완료 후 입력
                        MaPtIssCommonDTO maPtIssCommonDTO = new MaPtIssCommonDTO();
                        maPtIssCommonDTO.setCompNo(loginUser.getCompNo());
                        maPtIssCommonDTO.setPtisslistId(maPtIssDetailDTO.getPtisslistId());
                        
                        MaPtIssDetailDTO maPtIssDetailDTO2 = maPtIssDetailDAO.findDetail(maPtIssCommonDTO, loginUser);
                        
                        maPtIssDetailDTO2.setPtissStatus("X"); //취소
                        
                        String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
                        maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO2, ptisshistId, "R"); //R:출고취소

                        //원래의 PTISSLIST를 업데이트? 
                        maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO2, loginUser);
                        
                        //SP_PT_OUTSTOCK 스케쥴러 실행
                        maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO2, ptisshistId);
                    }
                    
                }
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }  
        }
    	else
    	{
    		Dymos_GMMSM000GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator locator = new Dymos_GMMSM000GMMSPartDeliveryCancelSrcAdptGMMS_WS_PartDeliveryCancelLocator();
            
            locator.setDymos_GMMS_M000_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.M000.GMMS.PartDeliveryCancel.Src.adpt.GMMS_WS_PartDeliveryCancel/Dymos_GMMS_M000_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port");
            
            Dymos_GMMS_M000_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub go;
            String trnType = "E";
            
            try
            {
                go = (Dymos_GMMS_M000_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_BinderStub)locator.getDymos_GMMS_M000_GMMS_PartDeliveryCancel_Src_adpt_GMMS_WS_PartDeliveryCancel_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.HEADER();
                
                header.setMJAHR(MJAHR); //생성년
                header.setMBLNR(MBLNR); //문서번호
                header.setBUDAT(BUDAT); //전기일
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.HEADER[] arr = {header};
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.RESULT[] resultArr;

                resultArr = go.GMMS_PartDeliveryCancel(arr);

                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.RESULT result : resultArr)
                {
                    if(result == null) continue;
                    
                    trnType = result.getO_RTNTYP();
                    System.out.println("=================INTERFACE=================");
                    System.out.println("RESULT TYPE    : "+trnType);
                    System.out.println("RESULT MESSAGE : "+result.getO_RTNMSG());
                    System.out.println("===========================================");
                    
                    
                    String erpNo    = result.getMBLNR(); //문서번호
                    String erpYyyy  = result.getMJAHR(); //생성년
                    
                    System.out.println("문서번호: "+erpNo);
                    System.out.println("생선년: "+erpYyyy);

                    rtnArr[0] = trnType;
                    rtnArr[1] = erpNo;
                    rtnArr[2] = erpYyyy;

                    //(TXERPISSCAN)자재출고취소
                    maErpIfDAO.insertTxerpissCan(header);
                    //(TXERPISSCANLOG)자재출고취소로그
                    maErpIfDAO.insertTxerpissCanLog(result, loginUser);
                    
                }
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }  
    	}
    	
        return rtnArr;
    }

    //자재출고내역
    @Override
    public void partIssHistIfWhErp(String werks, String lgort, String gsber)
    {
    	if("1100".equals(werks)) //체코
    	{
    		//System.out.println("체코 불출 히스토리");
    		Dymos_GMMSD100GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator locator = new Dymos_GMMSD100GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator();
            //해당 I/F EndPoint 주소 정보설정
//              locator.setDymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://10.214.100.124:5520/ws/Dymos_GMMS.D100.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 
            locator.setDymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D100.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 

            Dymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub go;
            try
            {
                go = (Dymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub)locator.getDymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();
            

                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.HEADER();
                
                header.setI_WERKS(werks);  //플랜트 S111
                header.setI_LGORT(lgort);  //보전저장위치 S1190
   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.HEADER[] arr = {header};
                   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.GMMS_PartDeliveryHistResponse resp;

                resp = go.GMMS_PartDeliveryHist(arr);

            
                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");

                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.BODY[] bodyArr = resp.getBODY();

                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.BODY body : bodyArr)
                {
                   if(body == null) continue;
                   
                   System.out.println("전기일 :"+body.getBUDAT());
                   System.out.println("회사코드: "+body.getBUKRS());
                   System.out.println("이동유형: "+body.getBWART());
                   System.out.println("금액: "+body.getDMBTR());
                   System.out.println("품명: "+body.getMAKTX());
                   System.out.println("자재번호: "+body.getMATNR());
                   System.out.println("문서번호: "+body.getMBLNR());
                   System.out.println("단위: "+body.getMEINS());
                   System.out.println("수량: "+body.getMENGE());
                   System.out.println("생성년: "+body.getMJAHR());
                   System.out.println("출고단가: "+body.getVERPR());
                   System.out.println("풀랜트: "+body.getWERKS());
                   System.out.println("품번: "+body.getZEILE());
                   
                   cnt++;

                   //출고 내역 저장 or update? TXERPISSUE
                   maErpIfDAO.insertTxerpissueCzech(header, body);
                }

                //(TXERPISSUELOG)자재출고내역로그
                maErpIfDAO.insertTxerpissueLogCzech(header, resp.getRESULT());

                //SP_IF_UPD_TAERPISSHIST 자재출고내역 정리 프로시져 호출
                
            
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    	}
    	else if("D400".equals(werks)) //Georgia
    	{
    		Dymos_GMMSD400GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator locator = new Dymos_GMMSD400GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator();
            //해당 I/F EndPoint 주소 정보설정
//              locator.setDymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://10.214.100.124:5520/ws/Dymos_GMMS.D400.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 
            locator.setDymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D400.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 

            Dymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub go;
            try
            {
                go = (Dymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub)locator.getDymos_GMMS_D400_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();
            

                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.HEADER();
                
                header.setI_WERKS(werks);  //플랜트 S111
//                header.setI_LGORT(lgort);  //보전저장위치 S1190
                header.setI_LGORT("");
   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.HEADER[] arr = {header};
                   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.GMMS_PartDeliveryHistResponse resp;

                resp = go.GMMS_PartDeliveryHist(arr);

            
                System.out.println("=================Georgia ISS_HIST INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.BODY[] bodyArr = resp.getBODY();
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.BODY body : bodyArr)
                {
                   if(body == null) continue;
                   
                   System.out.println("전기일 :"+body.getBUDAT());
                   System.out.println("회사코드: "+body.getBUKRS());
                   System.out.println("이동유형: "+body.getBWART());
                   System.out.println("금액: "+body.getDMBTR());
                   System.out.println("품명: "+body.getMAKTX());
                   System.out.println("자재번호: "+body.getMATNR());
                   System.out.println("문서번호: "+body.getMBLNR());
                   System.out.println("단위: "+body.getMEINS());
                   System.out.println("수량: "+body.getMENGE());
                   System.out.println("생성년: "+body.getMJAHR());
                   System.out.println("출고단가: "+body.getVERPR());
                   System.out.println("풀랜트: "+body.getWERKS());
                   System.out.println("품번: "+body.getZEILE());
                   
                   cnt++;

                   //출고 내역 저장 or update? TXERPISSUE
                   maErpIfDAO.insertTxerpissueGeorgia(header, body);
                }
                
                //(TXERPISSUELOG)자재출고내역로그
                maErpIfDAO.insertTxerpissueLogGeorgia(header, resp.getRESULT());
                
                //SP_IF_UPD_TAERPISSHIST 자재출고내역 정리 프로시져 호출
                
            
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    	}
    	else if("D110".equals(werks)) //슬로바키아
        {
            Dymos_GMMSD110GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator locator = new Dymos_GMMSD110GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator();
            //해당 I/F EndPoint 주소 정보설정
//              locator.setDymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://10.214.100.124:5520/ws/Dymos_GMMS.D110.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 
            locator.setDymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D110.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 

            Dymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub go;
            try
            {
                go = (Dymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub)locator.getDymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();
            

                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.HEADER();
                
                header.setI_WERKS(werks);  //플랜트 S111
                header.setI_LGORT(lgort);  //보전저장위치 S1190
   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.HEADER[] arr = {header};
                   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.GMMS_PartDeliveryHistResponse resp;

                resp = go.GMMS_PartDeliveryHist(arr);

            
                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.BODY[] bodyArr = resp.getBODY();
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.BODY body : bodyArr)
                {
                   if(body == null) continue;
                   
                   System.out.println("전기일 :"+body.getBUDAT());
                   System.out.println("회사코드: "+body.getBUKRS());
                   System.out.println("이동유형: "+body.getBWART());
                   System.out.println("금액: "+body.getDMBTR());
                   System.out.println("품명: "+body.getMAKTX());
                   System.out.println("자재번호: "+body.getMATNR());
                   System.out.println("문서번호: "+body.getMBLNR());
                   System.out.println("단위: "+body.getMEINS());
                   System.out.println("수량: "+body.getMENGE());
                   System.out.println("생성년: "+body.getMJAHR());
                   System.out.println("출고단가: "+body.getVERPR());
                   System.out.println("풀랜트: "+body.getWERKS());
                   System.out.println("품번: "+body.getZEILE());
                   
                   cnt++;

                   //출고 내역 저장 or update? TXERPISSUE
                   maErpIfDAO.insertTxerpissueSlova(header, body);
                }
                
                //(TXERPISSUELOG)자재출고내역로그
                maErpIfDAO.insertTxerpissueLogSlova(header, resp.getRESULT());
                
                //SP_IF_UPD_TAERPISSHIST 자재출고내역 정리 프로시져 호출
                
            
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    	else if("1200".equals(werks)) //SLP 자재출고Hist
        {
            Dymos_GMMSD420GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator locator = new Dymos_GMMSD420GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator();
            //해당 I/F EndPoint 주소 정보설정
            locator.setDymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D420.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 

            Dymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub go;
            try
            {
                go = (Dymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub)locator.getDymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();

                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.HEADER();
                
                header.setI_WERKS(werks);  //플랜트 1200
                header.setI_LGORT(lgort);  //보전저장위치 5000
   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.HEADER[] arr = {header};
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.holders.BODYArrayHolder bodyHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.holders.BODYArrayHolder();
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.holders.RESULTHolder resultHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.holders.RESULTHolder();

                go.GMMS_PartDeliveryHist(arr, bodyHolder, resultHolder);

                System.out.println("=================SLP INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resultHolder.value.getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resultHolder.value.getO_RTNMSG());
                System.out.println("===============================================");

                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.BODY[] bodyArr =  bodyHolder.value;

                int cnt = 0;
                if(bodyArr != null)
                    for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.BODY body : bodyArr)
                    {
                       if(body == null) continue;
                       
                       System.out.println("전기일 :"+body.getBUDAT());
                       System.out.println("회사코드: "+body.getBUKRS());
                       System.out.println("이동유형: "+body.getBWART());
                       System.out.println("금액: "+body.getDMBTR());
                       System.out.println("품명: "+body.getMAKTX());
                       System.out.println("자재번호: "+body.getMATNR());
                       System.out.println("문서번호: "+body.getMBLNR());
                       System.out.println("단위: "+body.getMEINS());
                       System.out.println("수량: "+body.getMENGE());
                       System.out.println("생성년: "+body.getMJAHR());
                       System.out.println("출고단가: "+body.getVERPR());
                       System.out.println("풀랜트: "+body.getWERKS());
                       System.out.println("문서순번: "+body.getZEILE());
                       
                       cnt++;
    
                       //출고 내역 저장 or update? TXERPISSUE
                       maErpIfDAO.insertTxerpissueSlp(header, body);
                    }
  
                //(TXERPISSUELOG)자재출고내역로그
                maErpIfDAO.insertTxerpissueLogSlp(header, resultHolder.value);

                //SP_IF_UPD_TAERPISSHIST 자재출고내역 정리 프로시져 호출
                
            
            }
            catch (ServiceException e)
            {
                System.out.println("Service Exception!!!");
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                System.out.println("Remote Exception!!!!");
                System.out.println("e.getMessage() = " + e.getMessage());
                System.out.println("e.toString() = " + e.toString());
                // TODO Auto-generated catch block
                e. printStackTrace();
            }
        }
    	else if("1300".equals(werks)) //Brazil 자재출고Hist
        {
            Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator locator = new Dymos_GMMSD500GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator();
            //해당 I/F EndPoint 주소 정보설정
            locator.setDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D500.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 

            Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub go;
            try
            {
                go = (Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub)locator.getDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();

                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.HEADER();
                
                header.setI_WERKS(werks);  //플랜트 1200
                header.setI_LGORT(lgort);  //보전저장위치 5000
   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.HEADER[] arr = {header};
                
//                intf.maerp.GMMS_WS_PartDeliveryHist.brazil.holders.BODYArrayHolder bodyHolder = new intf.maerp.GMMS_WS_PartDeliveryHist.slp.holders.BODYArrayHolder();
//                intf.maerp.GMMS_WS_PartDeliveryHist.brazil.holders.RESULTHolder resultHolder = new intf.maerp.GMMS_WS_PartDeliveryHist.slp.holders.RESULTHolder();
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.GMMS_PartDeliveryHistResponse resp;

                resp = go.GMMS_PartDeliveryHist(arr);

                System.out.println("=================SLP INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===============================================");

                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.BODY[] bodyArr =  resp.getBODY();

                int cnt = 0;
                if(bodyArr != null)
                    for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.BODY body : bodyArr)
                    {
                       if(body == null) continue;
                       
                       System.out.println("전기일 :"+body.getBUDAT());
                       System.out.println("회사코드: "+body.getBUKRS());
                       System.out.println("이동유형: "+body.getBWART());
                       System.out.println("금액: "+body.getDMBTR());
                       System.out.println("품명: "+body.getMAKTX());
                       System.out.println("자재번호: "+body.getMATNR());
                       System.out.println("문서번호: "+body.getMBLNR());
                       System.out.println("단위: "+body.getMEINS());
                       System.out.println("수량: "+body.getMENGE());
                       System.out.println("생성년: "+body.getMJAHR());
                       System.out.println("출고단가: "+body.getVERPR());
                       System.out.println("풀랜트: "+body.getWERKS());
                       System.out.println("문서순번: "+body.getZEILE());
                       
                       cnt++;
    
                       //출고 내역 저장 or update? TXERPISSUE
                       maErpIfDAO.insertTxerpissueBrazil(header, body);
                    }
  
                //(TXERPISSUELOG)자재출고내역로그
                maErpIfDAO.insertTxerpissueLogBrazil(header, resp.getRESULT());

                //SP_IF_UPD_TAERPISSHIST 자재출고내역 정리 프로시져 호출
                
            
            }
            catch (ServiceException e)
            {
                System.out.println("Service Exception!!!");
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                System.out.println("Remote Exception!!!!");
                System.out.println("e.getMessage() = " + e.getMessage());
                System.out.println("e.toString() = " + e.toString());
                // TODO Auto-generated catch block
                e. printStackTrace();
            }

        }
    	else
    	{
    		Dymos_GMMSM000GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator locator = new Dymos_GMMSM000GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator();
            //해당 I/F EndPoint 주소 정보설정
//              locator.setDymos_GMMS_M000_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://10.214.100.124:5520/ws/Dymos_GMMS.M000.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_M000_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 
            locator.setDymos_GMMS_M000_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.M000.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_M000_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 

            Dymos_GMMS_M000_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub go;
            try
            {
                go = (Dymos_GMMS_M000_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_BinderStub)locator.getDymos_GMMS_M000_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();
            

                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.HEADER();
                
                header.setI_WERKS(werks);  //플랜트 S111
                header.setI_LGORT(lgort);  //보전저장위치 S1190
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.HEADER[] arr = {header};
                   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.GMMS_PartDeliveryHistResponse resp;

                resp = go.GMMS_PartDeliveryHist(arr);

            
                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.BODY[] bodyArr = resp.getBODY();
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.BODY body : bodyArr)
                {
                   if(body == null) continue;
                   
                   System.out.println("전기일 :"+body.getBUDAT());
                   System.out.println("회사코드: "+body.getBUKRS());
                   System.out.println("이동유형: "+body.getBWART());
                   System.out.println("금액: "+body.getDMBTR());
                   System.out.println("품명: "+body.getMAKTX());
                   System.out.println("자재번호: "+body.getMATNR());
                   System.out.println("문서번호: "+body.getMBLNR());
                   System.out.println("단위: "+body.getMEINS());
                   System.out.println("수량: "+body.getMENGE());
                   System.out.println("생성년: "+body.getMJAHR());
                   System.out.println("출고단가: "+body.getVERPR());
                   System.out.println("풀랜트: "+body.getWERKS());
                   System.out.println("품번: "+body.getZEILE());
                   
                   cnt++;

                   //출고 내역 저장 or update? TXERPISSUE
                   maErpIfDAO.insertTxerpissue(header, body);
                }
                
                //(TXERPISSUELOG)자재출고내역로그
                maErpIfDAO.insertTxerpissueLog(header, resp.getRESULT());
                
                //SP_IF_UPD_TAERPISSHIST 자재출고내역 정리 프로시져 호출
                
            
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    	}

    }

    @Override
    public void partStockIfWhErp(String bukrs, String werks, String lgort, String matnr, String gsber)
    {
    	if("1100".equals(werks)) //체코
    	{
    		Dymos_GMMSD100GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator locator = new Dymos_GMMSD100GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator();
            //해당 I/F EndPoint 주소 정보설정
        	//    locator.setDymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://10.214.100.124:5520/ws/Dymos_GMMS.D100.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D100_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 
            locator.setDymos_GMMS_D100_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D100.GMMS.StorageStock.Src.adpt.GMMS_WS_StorageStock/Dymos_GMMS_D100_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port"); 

            Dymos_GMMS_D100_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub go;
            
            try
            {
                go = (Dymos_GMMS_D100_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub)locator.getDymos_GMMS_D100_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.HEADER();
                
                header.setI_LGORT(lgort);  //보전저장위치
                header.setI_WERKS(werks);  //플랜트
                header.setI_BUKRS(bukrs);   //회사코드  
                header.setI_MATNR(matnr);   //품번 (옵션)
        
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.HEADER[] arr = {header};
                   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.GMMS_StorageStockResponse resp = go.GMMS_StorageStock(arr);

                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.BODY[] bodyArr = resp.getBODY();
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.BODY body : bodyArr)
                {
                   if(body == null) continue;

                   cnt++;
                   System.out.println("회사코드 bucks:"+body.getBUKRS());
                   System.out.println("크기/치수 groes:"+body.getGROES());
                   System.out.println("사용가능 재고 labst:"+body.getLABST());
                   System.out.println("저장위치 lgort:"+body.getLGORT());
                   System.out.println("품명: "+body.getMAKTX());
                   System.out.println("품번: "+body.getMATNR());
                   System.out.println("기본단위: "+body.getMEINS());
                   System.out.println("가격단위: "+body.getPEINH());
                   System.out.println("이동평균가: "+body.getVERPR());
                   System.out.println("플랜트: "+body.getWERKS());
                   
                   //TXERPSTKDAY 재고수신내역
                   maErpIfDAO.insertTxerpstkDayCzech(body);

                }
     
                //(TXERPSTKDAYLOG)재고조회로그
                maErpIfDAO.insertTxerpstkDayLogCzech(header, resp.getRESULT());
                
                //SP_IF_UPD_TAPTSTOCK  (TXERPSTKDAY 재고를 업데이트하는 Procedure 호출)
                
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    	}
    	else if("D110".equals(werks))  //슬로바키아
    	{
    		Dymos_GMMSD110GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator locator = new Dymos_GMMSD110GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator();
            //해당 I/F EndPoint 주소 정보설정
        	//    locator.setDymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://10.214.100.124:5520/ws/Dymos_GMMS.D110.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D110_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 
            locator.setDymos_GMMS_D110_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D110.GMMS.StorageStock.Src.adpt.GMMS_WS_StorageStock/Dymos_GMMS_D110_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port"); 

            Dymos_GMMS_D110_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub go;
            
            try
            {
                go = (Dymos_GMMS_D110_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub)locator.getDymos_GMMS_D110_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.HEADER();

                header.setI_LGORT(lgort);  //보전저장위치
                header.setI_WERKS(werks);  //플랜트
                header.setI_BUKRS(bukrs);   //회사코드  
                header.setI_MATNR(matnr);   //품번 (옵션)
        
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.HEADER[] arr = {header};
                   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.GMMS_StorageStockResponse resp = go.GMMS_StorageStock(arr);

                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.BODY[] bodyArr = resp.getBODY();
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.BODY body : bodyArr)
                {
                   if(body == null) continue;

                   cnt++;
                   System.out.println("회사코드 bucks:"+body.getBUKRS());
                   System.out.println("크기/치수 groes:"+body.getGROES());
                   System.out.println("사용가능 재고 labst:"+body.getLABST());
                   System.out.println("저장위치 lgort:"+body.getLGORT());
                   System.out.println("품명: "+body.getMAKTX());
                   System.out.println("품번: "+body.getMATNR());
                   System.out.println("기본단위: "+body.getMEINS());
                   System.out.println("가격단위: "+body.getPEINH());
                   System.out.println("이동평균가: "+body.getVERPR());
                   System.out.println("플랜트: "+body.getWERKS());
                   
                   //TXERPSTKDAY 재고수신내역
                   maErpIfDAO.insertTxerpstkDaySlova(body);

                }
     
                //(TXERPSTKDAYLOG)재고조회로그
                maErpIfDAO.insertTxerpstkDayLogSlova(header, resp.getRESULT());
                
                //SP_IF_UPD_TAPTSTOCK  (TXERPSTKDAY 재고를 업데이트하는 Procedure 호출)
                
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    	}
    	else if("D400".equals(werks))  //Georgia
        {
            Dymos_GMMSD400GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator locator = new Dymos_GMMSD400GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator();
            //해당 I/F EndPoint 주소 정보설정
            locator.setDymos_GMMS_D400_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D400.GMMS.StorageStock.Src.adpt.GMMS_WS_StorageStock/Dymos_GMMS_D400_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port"); 

            Dymos_GMMS_D400_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub go;
            
            try
            {
                go = (Dymos_GMMS_D400_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub)locator.getDymos_GMMS_D400_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.HEADER();

                header.setI_LGORT(lgort);  //보전저장위치
                header.setI_WERKS(werks);  //플랜트
                header.setI_BUKRS(bukrs);   //회사코드  
                header.setI_MATNR(matnr);   //품번 (옵션)
//                header.setI_MATNR("GT710201608150012");
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.HEADER[] arr = {header};
                   
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.GMMS_StorageStockResponse resp = go.GMMS_StorageStock(arr);

                System.out.println("=================Georgia INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===========================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY[] bodyArr = resp.getBODY();
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY body : bodyArr)
                {
                   if(body == null) continue;

                   cnt++;
                   System.out.println("회사코드 bucks:"+body.getBUKRS());
                   System.out.println("크기/치수 groes:"+body.getGROES());
                   System.out.println("사용가능 재고 labst:"+body.getLABST());
                   System.out.println("저장위치 lgort:"+body.getLGORT());
                   System.out.println("품명: "+body.getMAKTX());
                   System.out.println("품번: "+body.getMATNR());
                   System.out.println("기본단위: "+body.getMEINS());
                   System.out.println("가격단위: "+body.getPEINH());
                   System.out.println("이동평균가: "+body.getVERPR());
                   System.out.println("플랜트: "+body.getWERKS());
                   
                   //TXERPSTKDAY 재고수신내역
                   maErpIfDAO.insertTxerpstkDayGeorgia(body);

                }
     
                //(TXERPSTKDAYLOG)재고조회로그
                maErpIfDAO.insertTxerpstkDayLogGeorgia(header, resp.getRESULT());
                
                //SP_IF_UPD_TAPTSTOCK  (TXERPSTKDAY 재고를 업데이트하는 Procedure 호출)
                
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    	else if("1200".equals(werks))  //SLP 재고수량
        {
            Dymos_GMMSD420GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator locator = new Dymos_GMMSD420GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator();
            //해당 I/F EndPoint 주소 정보설정
            //    locator.setDymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://10.214.100.124:5520/ws/Dymos_GMMS.D420.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 
            locator.setDymos_GMMS_D420_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D420.GMMS.StorageStock.Src.adpt.GMMS_WS_StorageStock/Dymos_GMMS_D420_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port"); 

            Dymos_GMMS_D420_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub go;
            
            try
            {
                go = (Dymos_GMMS_D420_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub)locator.getDymos_GMMS_D420_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.HEADER();

                header.setI_LGORT(lgort);  //보전저장위치
                header.setI_WERKS(werks);  //플랜트
                header.setI_BUKRS(bukrs);   //회사코드  
                header.setI_MATNR(matnr);   //품번 (옵션)
        
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.HEADER[] arr = {header};
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.holders.BODYArrayHolder bodyHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.holders.BODYArrayHolder();
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.holders.RESULTHolder resultHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.holders.RESULTHolder();

                
                go.GMMS_StorageStock(arr, bodyHolder, resultHolder);

                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resultHolder.value.getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resultHolder.value.getO_RTNMSG());
                System.out.println("===========================================");

                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.BODY[] bodyArr =  bodyHolder.value;
                
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.BODY body : bodyArr)
                {
                   if(body == null) continue;

                   cnt++;
                   System.out.println("회사코드 bucks:"+body.getBUKRS());
                   System.out.println("크기/치수 groes:"+body.getGROES());
                   System.out.println("사용가능 재고 labst:"+body.getLABST());
                   System.out.println("저장위치 lgort:"+body.getLGORT());
                   System.out.println("품명: "+body.getMAKTX());
                   System.out.println("품번: "+body.getMATNR());
                   System.out.println("기본단위: "+body.getMEINS());
                   System.out.println("가격단위: "+body.getPEINH());
                   System.out.println("이동평균가: "+body.getVERPR());
                   System.out.println("플랜트: "+body.getWERKS());
                   
                   //TXERPSTKDAY 재고수신내역
                   maErpIfDAO.insertTxerpstkDaySlp(body);

                }
     
                //(TXERPSTKDAYLOG)재고조회로그
                maErpIfDAO.insertTxerpstkDayLogSlp(header, resultHolder.value);
                
                //SP_IF_UPD_TAPTSTOCK  (TXERPSTKDAY 재고를 업데이트하는 Procedure 호출)
                
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    	else if("1300".equals(werks))  //Brazil 재고수량
        {
	        Dymos_GMMSD500GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator locator = new Dymos_GMMSD500GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator();
	        //해당 I/F EndPoint 주소 정보설정
	        //    locator.setDymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_PortEndpointAddress("http://10.214.100.124:5520/ws/Dymos_GMMS.D500.GMMS.PartDeliveryHist.Src.adpt.GMMS_WS_PartDeliveryHist/Dymos_GMMS_D500_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port"); 
	        locator.setDymos_GMMS_D500_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D500.GMMS.StorageStock.Src.adpt.GMMS_WS_StorageStock/Dymos_GMMS_D500_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port"); 
	        
	        Dymos_GMMS_D500_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub go;
	        
	        try
	        {
	            go = (Dymos_GMMS_D500_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub)locator.getDymos_GMMS_D500_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port();
	            
	            go.setUsername(MwareConfig.getIfErpUserName());
	            go.setPassword(MwareConfig.getIfErpPassword());
	            
	            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.HEADER();
	            
	            header.setI_LGORT(lgort);  //보전저장위치
	            header.setI_WERKS(werks);  //플랜트
	            header.setI_BUKRS(bukrs);   //회사코드  
	            header.setI_MATNR(matnr);   //품번 (옵션)
	            
	            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.HEADER[] arr = {header};
//                intf.maerp.GMMS_WS_StorageStock.slp.holders.BODYArrayHolder bodyHolder = new intf.maerp.GMMS_WS_StorageStock.slp.holders.BODYArrayHolder();
//                intf.maerp.GMMS_WS_StorageStock.slp.holders.RESULTHolder resultHolder = new intf.maerp.GMMS_WS_StorageStock.slp.holders.RESULTHolder();
	            
	            
	            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.GMMS_StorageStockResponse resp = go.GMMS_StorageStock(arr);
	            
	            System.out.println("=================INTERFACE=================");
	            System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
	            System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
	            System.out.println("===========================================");
	            
	            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.BODY[] bodyArr = resp.getBODY();
	            
	            int cnt = 0;
	            if(bodyArr != null)
	                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.BODY body : bodyArr)
	                {
	                    if(body == null) continue;
	                    
	                    cnt++;
	                    System.out.println("회사코드 bucks:"+body.getBUKRS());
	                    System.out.println("크기/치수 groes:"+body.getGROES());
	                    System.out.println("사용가능 재고 labst:"+body.getLABST());
	                    System.out.println("저장위치 lgort:"+body.getLGORT());
	                    System.out.println("품명: "+body.getMAKTX());
	                    System.out.println("품번: "+body.getMATNR());
	                    System.out.println("기본단위: "+body.getMEINS());
	                    System.out.println("가격단위: "+body.getPEINH());
	                    System.out.println("이동평균가: "+body.getVERPR());
	                    System.out.println("플랜트: "+body.getWERKS());
	                    
	                    //TXERPSTKDAY 재고수신내역
	                    maErpIfDAO.insertTxerpstkDayBrazil(body);
	                    
	                }
	            
	            //(TXERPSTKDAYLOG)재고조회로그
	            maErpIfDAO.insertTxerpstkDayLogBrazil(header, resp.getRESULT());
	            
	            //SP_IF_UPD_TAPTSTOCK  (TXERPSTKDAY 재고를 업데이트하는 Procedure 호출)
	            
	        }
	        catch (ServiceException e)
	        {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	        catch (RemoteException e)
	        {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }

        }
    	else
    	{
	        Dymos_GMMSM000GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator locator = new Dymos_GMMSM000GMMSStorageStockSrcAdptGMMS_WS_StorageStockLocator();
	        //해당 I/F EndPoint 주소 정보설정
	        locator.setDymos_GMMS_M000_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.M000.GMMS.StorageStock.Src.adpt.GMMS_WS_StorageStock/Dymos_GMMS_M000_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port"); 
	
	        Dymos_GMMS_M000_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub go;
	        
	        try
	        {
	            go = (Dymos_GMMS_M000_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_BinderStub)locator.getDymos_GMMS_M000_GMMS_StorageStock_Src_adpt_GMMS_WS_StorageStock_Port();
	       
	            go.setUsername(MwareConfig.getIfErpUserName());
	            go.setPassword(MwareConfig.getIfErpPassword());
	            
	            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.HEADER();
	            
	            header.setI_LGORT(lgort);  //보전저장위치
	            header.setI_WERKS(werks);  //플랜트
	            header.setI_BUKRS(bukrs);   //회사코드  
	            header.setI_MATNR(matnr);   //품번 (옵션)
	    
	            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.HEADER[] arr = {header};
	               
	            GMMS_StorageStockResponse resp = go.GMMS_StorageStock(arr);
	
	            System.out.println("=================INTERFACE=================");
	            System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
	            System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
	            System.out.println("===========================================");
	            
	            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.BODY[] bodyArr = resp.getBODY();
	    
	            int cnt = 0;
	            if(bodyArr != null)
	            for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.BODY body : bodyArr)
	            {
	               if(body == null) continue;
	
	               cnt++;
	               System.out.println("회사코드 bucks:"+body.getBUKRS());
	               System.out.println("크기/치수 groes:"+body.getGROES());
	               System.out.println("사용가능 재고 labst:"+body.getLABST());
	               System.out.println("저장위치 lgort:"+body.getLGORT());
	               System.out.println("품명: "+body.getMAKTX());
	               System.out.println("품번: "+body.getMATNR());
	               System.out.println("기본단위: "+body.getMEINS());
	               System.out.println("가격단위: "+body.getPEINH());
	               System.out.println("이동평균가: "+body.getVERPR());
	               System.out.println("플랜트: "+body.getWERKS());
	               
	               //TXERPSTKDAY 재고수신내역
	               maErpIfDAO.insertTxerpstkDay(body);
	
	            }
	 
	            //(TXERPSTKDAYLOG)재고조회로그
	            maErpIfDAO.insertTxerpstkDayLog(header, resp.getRESULT());
	            
	            //SP_IF_UPD_TAPTSTOCK  (TXERPSTKDAY 재고를 업데이트하는 Procedure 호출)
	            
	        }
	        catch (ServiceException e)
	        {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	        catch (RemoteException e)
	        {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
    	}
    	
    }
    
    /**
     * GR
     * @param gsber  사업영역
     * @param werks  플랜트
     * @param lgort  저장위치
     * @param budatF 입고전기일자 From
     * @param budatT 입고전기일자 To
     * @throws Exception 
     */
    public void stockInfoIf(String gsber, String werks, String lgort, String budatF, String budatT, String compNo) throws Exception
    {
    	if("1100".equals(werks)) //체코
    	{
    		Dymos_GMMSD100GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator locator = new Dymos_GMMSD100GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator();
            //해당 I/F EndPoint 주소 정보설정
        	locator.setDymos_GMMS_D100_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D100.GMMS.StockInfo.Src.adpt.GMMS_WS_StockInfo/Dymos_GMMS_D100_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port"); 

        	Dymos_GMMS_D100_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub go;
            
            try
            {
                go = (Dymos_GMMS_D100_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub)locator.getDymos_GMMS_D100_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.HEADER();
                
                header.setI_LGORT(lgort);  //보전저장위치
                header.setI_WERKS(werks);  //플랜트
                header.setI_BUDAT_F(budatF);
                header.setI_BUDAT_T(budatT);

                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.holders.BODYArrayHolder bodyHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.holders.BODYArrayHolder();
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.holders.RESULTHolder resultHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.holders.RESULTHolder();

                go.GMMS_StockInfo(header, bodyHolder, resultHolder); 

                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resultHolder.value.getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resultHolder.value.getO_RTNMSG());
                System.out.println("===========================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.BODY[] bodyArr =  bodyHolder.value;
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.BODY body : bodyArr)
                {
                   if(body == null) continue;

                   cnt++;
                   System.out.println("MBLNR	입고번호:"+body.getMBLNR());
                   System.out.println("MJAHR	입고년도:"+body.getMJAHR());
                   System.out.println("ZEILE	입고순번:"+body.getZEILE());
                   System.out.println("LGORT	입고창고:"+body.getLGORT());
                   System.out.println("LIFNR	거래처: "+body.getLIFNR());
                   System.out.println("NAME1	거래처 명: "+body.getNAME1());
                   System.out.println("BWART	자재 입고유형: "+body.getBWART());
                   System.out.println("BTEXT	자재 입고유형 내역[입고,입고취소]: "+body.getBTEXT());
                   System.out.println("BUDAT	입고일자: "+body.getBUDAT());
                   System.out.println("MATNR	품목코드: "+body.getMATNR());
                   System.out.println("MAKTX	품목명: "+body.getMAKTX());
                   System.out.println("MENGE	입고수량: "+body.getMENGE());
                   System.out.println("MEINS	단위: "+body.getMEINS());
                   System.out.println("EBELN	구매오더: "+body.getEBELN());
                   System.out.println("EBELP	구매오더항목: "+body.getEBELP());
                   System.out.println("BEDAT	구매증빙일: "+body.getBEDAT());
                   System.out.println("BANFN	구매요청: "+body.getBANFN());
                   System.out.println("BNFPO	구매요청항목: "+body.getBNFPO());
                   System.out.println("BADAT	구매요청일자: "+body.getBADAT());
                   System.out.println("AFNAM	구매요청자: "+body.getAFNAM());
                   
                   //새로 입력된 입고데이터면...
                   if("0".equals(maErpIfDAO.isRecExist(body.getMBLNR(), body.getMJAHR(), body.getZEILE())))
                   {
                       String prreclistId = maErpIfDAO.getNextSequence("SQAPRRECLIST_ID");
                       //TXPTERPRECLIST 부품입고내역에 입력하고...
                       maErpIfDAO.insertTxpterpreclistCzech(body, compNo, prreclistId);
    
                       //무상입고에 입력된 데이터가 아니라면...
                       if("0".equals(maPtRecDetailDAO.checkExistValue(prreclistId)))
                       {
//                           maErpIfDAO.insertPtRecDetail(body, compNo, prreclistId);
//                          
//                           User user = new User();
//                           user.setLangId("ko");
//                           user.setCompNo(compNo);
//                           
//                           MaPtRecDetailDTO maPtRecDetailDTO = maPtRecDetailDAO.findDetail(user, prreclistId);
//                           String ptRecHistId = maPtRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
//                           maPtRecDetailDTO.setCompNo(compNo);
//                           maPtRecDetailDTO.setPtRecMode("101".equals(body.getBWART())?"C":"W");
//                           
//                           maPtRecDetailDAO.insertRecHistory(ptRecHistId, maPtRecDetailDTO);
//                           maPtRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);
                       }
                   }

                }
     
                //(TXPTERPRECLISTLOG) 부품입고내역로그
                maErpIfDAO.insertTxpterpreclistLogCzech(header, resultHolder.value);
                
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    	}
    	else if("D110".equals(werks))  //슬로바키아
    	{
    		Dymos_GMMSD110GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator locator = new Dymos_GMMSD110GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator();
            //해당 I/F EndPoint 주소 정보설정
        	locator.setDymos_GMMS_D110_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D110.GMMS.StockInfo.Src.adpt.GMMS_WS_StockInfo/Dymos_GMMS_D110_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port"); 

        	Dymos_GMMS_D110_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub go;
            
            try
            {
                go = (Dymos_GMMS_D110_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub)locator.getDymos_GMMS_D110_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.HEADER();
                
                header.setI_LGORT(lgort);  //보전저장위치
                header.setI_WERKS(werks);  //플랜트
                header.setI_BUDAT_F(budatF);
                header.setI_BUDAT_T(budatT);

                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.holders.BODYArrayHolder bodyHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.holders.BODYArrayHolder();
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.holders.RESULTHolder resultHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.holders.RESULTHolder();

                go.GMMS_StockInfo(header, bodyHolder, resultHolder); 

                System.out.println("=================INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resultHolder.value.getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resultHolder.value.getO_RTNMSG());
                System.out.println("===========================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.BODY[] bodyArr =  bodyHolder.value;
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.BODY body : bodyArr)
                {
                   if(body == null) continue;

                   cnt++;
                   System.out.println("MBLNR	입고번호:"+body.getMBLNR());
                   System.out.println("MJAHR	입고년도:"+body.getMJAHR());
                   System.out.println("ZEILE	입고순번:"+body.getZEILE());
                   System.out.println("LGORT	입고창고:"+body.getLGORT());
                   System.out.println("LIFNR	거래처: "+body.getLIFNR());
                   System.out.println("NAME1	거래처 명: "+body.getNAME1());
                   System.out.println("BWART	자재 입고유형: "+body.getBWART());
                   System.out.println("BTEXT	자재 입고유형 내역[입고,입고취소]: "+body.getBTEXT());
                   System.out.println("BUDAT	입고일자: "+body.getBUDAT());
                   System.out.println("MATNR	품목코드: "+body.getMATNR());
                   System.out.println("MAKTX	품목명: "+body.getMAKTX());
                   System.out.println("MENGE	입고수량: "+body.getMENGE());
                   System.out.println("MEINS	단위: "+body.getMEINS());
                   System.out.println("EBELN	구매오더: "+body.getEBELN());
                   System.out.println("EBELP	구매오더항목: "+body.getEBELP());
                   System.out.println("BEDAT	구매증빙일: "+body.getBEDAT());
                   System.out.println("BANFN	구매요청: "+body.getBANFN());
                   System.out.println("BNFPO	구매요청항목: "+body.getBNFPO());
                   System.out.println("BADAT	구매요청일자: "+body.getBADAT());
                   System.out.println("AFNAM	구매요청자: "+body.getAFNAM());
                   
                   if("0".equals(maErpIfDAO.isRecExist(body.getMBLNR(), body.getMJAHR(), body.getZEILE())))
                   {
                       String prreclistId = maErpIfDAO.getNextSequence("SQAPRRECLIST_ID");
                       //TXPTERPRECLIST 부품입고내역
                       maErpIfDAO.insertTxpterpreclistSlova(body, compNo, prreclistId);
    
                       if("0".equals(maPtRecDetailDAO.checkExistValue(prreclistId)))
                       {
//                           maErpIfDAO.insertPtRecDetailSlova(body, compNo, prreclistId);
//                          
//                           User user = new User();
//                           user.setLangId("ko");
//                           user.setCompNo(compNo);
//                           
//                           MaPtRecDetailDTO maPtRecDetailDTO = maPtRecDetailDAO.findDetail(user, prreclistId);
//                           String ptRecHistId = maPtRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
//                           maPtRecDetailDTO.setCompNo(compNo);
//                           maPtRecDetailDTO.setPtRecMode("101".equals(body.getBWART())?"C":"W");
//                           
//                           maPtRecDetailDAO.insertRecHistory(ptRecHistId, maPtRecDetailDTO);
//                           maPtRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);
                       }
                   }
                }
     
                //(TXPTERPRECLISTLOG) 부품입고내역로그
                maErpIfDAO.insertTxpterpreclistLogSlova(header, resultHolder.value);
                
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
    	}
        else if("D400".equals(werks))  //Georgia GR
        {
            String[] lgortArr = {"",lgort};
            
            for(String _lgort : lgortArr)
            {
                lgort = _lgort;
                Dymos_GMMSD400GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator locator = new Dymos_GMMSD400GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator();
                //해당 I/F EndPoint 주소 정보설정
                locator.setDymos_GMMS_D400_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D400.GMMS.StockInfo.Src.adpt.GMMS_WS_StockInfo/Dymos_GMMS_D400_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port"); 

                Dymos_GMMS_D400_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub go;
                
                try
                {
                    go = (Dymos_GMMS_D400_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub)locator.getDymos_GMMS_D400_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port();
               
                    go.setUsername(MwareConfig.getIfErpUserName());
                    go.setPassword(MwareConfig.getIfErpPassword());
                    
                    intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.HEADER();
                    
                    
                    header.setI_LGORT(lgort);  //보전저장위치
//                    header.setI_LGORT(""); 
                    header.setI_WERKS(werks);  //플랜트
                    header.setI_BUDAT_F(budatF);
                    header.setI_BUDAT_T(budatT);
                    
                    GMMS_StockInfo gmmsStockInfo = new GMMS_StockInfo();
                    gmmsStockInfo.setHEADER(header);

                    GMMS_StockInfoResponse res = go.GMMS_StockInfo(gmmsStockInfo);

                    System.out.println("=================Georgia GR INTERFACE=================");
                    System.out.println("RESULT TYPE    : "+res.getRESULT().getO_RTNTYP());
                    System.out.println("RESULT MESSAGE : "+res.getRESULT().getO_RTNMSG());
                    System.out.println("===========================================");
                    
                    intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.BODY[] bodyArr = res.getBODY();

                    int cnt = 0;
                    if(bodyArr != null)
                    for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.BODY body : bodyArr)
                    {
                       if(body == null) continue;

                       cnt++;
                       System.out.println("MBLNR    입고번호:"+body.getMBLNR());
                       System.out.println("MJAHR    입고년도:"+body.getMJAHR());
                       System.out.println("ZEILE    입고순번:"+body.getZEILE());
                       System.out.println("LGORT    입고창고:"+body.getLGORT());
                       System.out.println("LIFNR    거래처: "+body.getLIFNR());
                       System.out.println("NAME1    거래처 명: "+body.getNAME1());
                       System.out.println("BWART    자재 입고유형: "+body.getBWART());
                       System.out.println("BTEXT    자재 입고유형 내역[입고,입고취소]: "+body.getBTEXT());
                       System.out.println("BUDAT    입고일자: "+body.getBUDAT());
                       System.out.println("MATNR    품목코드: "+body.getMATNR());
                       System.out.println("MAKTX    품목명: "+body.getMAKTX());
                       System.out.println("MENGE    입고수량: "+body.getMENGE());
                       System.out.println("MEINS    단위: "+body.getMEINS());
                       System.out.println("EBELN    구매오더: "+body.getEBELN());
                       System.out.println("EBELP    구매오더항목: "+body.getEBELP());
                       System.out.println("BEDAT    구매증빙일: "+body.getBEDAT());
                       System.out.println("BANFN    구매요청: "+body.getBANFN());
                       System.out.println("BNFPO    구매요청항목: "+body.getBNFPO());
                       System.out.println("BADAT    구매요청일자: "+body.getBADAT());
                       System.out.println("AFNAM    구매요청자: "+body.getAFNAM());
                       System.out.println("NETPR    발주단가: "+body.getNETPR());
                       System.out.println("PEINH    단가단위: "+body.getPEINH());
                       System.out.println("NETWR    입고 금액(발주 단가 기준산정): "+body.getNETWR());
                       System.out.println("WAERS    통화: "+body.getWAERS());
                       
                       maErpIfDAO.insertGrVendor(compNo,body.getLIFNR(),body.getNAME1());
                       
                       if("0".equals(maErpIfDAO.isRecExist(body.getMBLNR(), body.getMJAHR(), body.getZEILE())))
                       {
                           String fcreclistId = maErpIfDAO.getNextSequence("SQAFCRECLIST_ID"); //무상입고 ID
                           //TXPTERPRECLIST 부품입고내역
                           maErpIfDAO.insertTxpterpreclistGeorgia(body, compNo, fcreclistId);
        
                           if("0".equals(maPtRecDetailDAO.checkExistNonValue(fcreclistId)))
                           {
//                               String curAmt = maErpIfDAO.getCurrency(compNo, body.getWAERS());
//                               
//                               //화폐 단위에 따라 UnitPrice 업데이트 
//                               double unitCurAmt = Double.parseDouble(body.getNETPR()) * Double.parseDouble(curAmt);
//                               double totCurAmt = unitCurAmt * Double.parseDouble(body.getMENGE());
//                               body.setNETPR(unitCurAmt+"");
//                               body.setNETWR(totCurAmt+"" );
//                               
//                               //Non Value REC
//                               maErpIfDAO.insertPtRecDetailGeorgia(body, compNo, fcreclistId);
//                              
//                               User user = new User();
//                               user.setLangId("ko");
//                               user.setCompNo(compNo);
//                               
//                               MaPtRecDetailDTO maPtRecDetailDTO = maPtRecDetailDAO.findDetail(user, fcreclistId);
//                               String ptRecHistId = maPtRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
//                               maPtRecDetailDTO.setCompNo(compNo);
//                               maPtRecDetailDTO.setPtRecMode("101".equals(body.getBWART())?"C":"W");
//                               
//                               maPtRecDetailDAO.insertRecHistory(ptRecHistId, maPtRecDetailDTO);
//                               maPtRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);
                           }
                       }
                    }
         
                    //(TXPTERPRECLISTLOG) 부품입고내역로그
                    maErpIfDAO.insertTxpterpreclistLogGeorgia(header, res.getRESULT());
                    
                }
                catch (ServiceException e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                catch (RemoteException e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
    	else if("D430".equals(werks))  //몬테레이
        {
    	    String[] lgortArr = {"",lgort};
            
            for(String _lgort : lgortArr)
            {
                Dymos_GMMSD430GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator locator = new Dymos_GMMSD430GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator();
                //해당 I/F EndPoint 주소 정보설정
                locator.setDymos_GMMS_D430_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D430.GMMS.StockInfo.Src.adpt.GMMS_WS_StockInfo/Dymos_GMMS_D430_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port"); 
    
                Dymos_GMMS_D430_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub go;
                
                try
                {
                    go = (Dymos_GMMS_D430_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub)locator.getDymos_GMMS_D430_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port();
               
                    go.setUsername(MwareConfig.getIfErpUserName());
                    go.setPassword(MwareConfig.getIfErpPassword());
                    
                    intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.HEADER();
                    
                    header.setI_LGORT(_lgort);  //보전저장위치
                    header.setI_WERKS(werks);  //플랜트
                    header.setI_BUDAT_F(budatF);
                    header.setI_BUDAT_T(budatT);
    
                    intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.holders.BODYArrayHolder bodyHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.holders.BODYArrayHolder();
                    intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.holders.RESULTHolder resultHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.holders.RESULTHolder();
    
                    go.GMMS_StockInfo(header, bodyHolder, resultHolder); 
    
                    System.out.println("=================INTERFACE=================");
                    System.out.println("RESULT TYPE    : "+resultHolder.value.getO_RTNTYP());
                    System.out.println("RESULT MESSAGE : "+resultHolder.value.getO_RTNMSG());
                    System.out.println("===========================================");
                    
                    intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.BODY[] bodyArr =  bodyHolder.value;
            
                    int cnt = 0;
                    if(bodyArr != null)
                    for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.BODY body : bodyArr)
                    {
                       if(body == null) continue;
    
                       cnt++;
                       System.out.println("MBLNR    입고번호:"+body.getMBLNR());
                       System.out.println("MJAHR    입고년도:"+body.getMJAHR());
                       System.out.println("ZEILE    입고순번:"+body.getZEILE());
                       System.out.println("LGORT    입고창고:"+body.getLGORT());
                       System.out.println("LIFNR    거래처: "+body.getLIFNR());
                       System.out.println("NAME1    거래처 명: "+body.getNAME1());
                       System.out.println("BWART    자재 입고유형: "+body.getBWART());
                       System.out.println("BTEXT    자재 입고유형 내역[입고,입고취소]: "+body.getBTEXT());
                       System.out.println("BUDAT    입고일자: "+body.getBUDAT());
                       System.out.println("MATNR    품목코드: "+body.getMATNR());
                       System.out.println("MAKTX    품목명: "+body.getMAKTX());
                       System.out.println("MENGE    입고수량: "+body.getMENGE());
                       System.out.println("MEINS    단위: "+body.getMEINS());
                       System.out.println("EBELN    구매오더: "+body.getEBELN());
                       System.out.println("EBELP    구매오더항목: "+body.getEBELP());
                       System.out.println("BEDAT    구매증빙일: "+body.getBEDAT());
                       System.out.println("BANFN    구매요청: "+body.getBANFN());
                       System.out.println("BNFPO    구매요청항목: "+body.getBNFPO());
                       System.out.println("BADAT    구매요청일자: "+body.getBADAT());
                       System.out.println("AFNAM    구매요청자: "+body.getAFNAM());
                       System.out.println("NETPR    발주단가: "+body.getNETPR());
                       System.out.println("PEINH    단가단위: "+body.getPEINH());
                       System.out.println("NETWR    입고 금액(발주 단가 기준산정): "+body.getNETWR());
                       System.out.println("WAERS    통화: "+body.getWAERS());
                       
                       if("0".equals(maErpIfDAO.isRecExist(body.getMBLNR(), body.getMJAHR(), body.getZEILE())))
                       {
                           String fcreclistId = maErpIfDAO.getNextSequence("SQAFCRECLIST_ID"); //무상입고 ID
                           //TXPTERPRECLIST 부품입고내역
                           maErpIfDAO.insertTxpterpreclistMonterrey(body, compNo, fcreclistId);
        
                           if("0".equals(maPtRecDetailDAO.checkExistNonValue(fcreclistId)))
                           {
                               String curAmt = maErpIfDAO.getCurrency(compNo, body.getWAERS());
                               
                               //화폐 단위에 따라 UnitPrice 업데이트 
                               double unitCurAmt = Double.parseDouble(body.getNETPR()) * Double.parseDouble(curAmt);
                               double totCurAmt = unitCurAmt * Double.parseDouble(body.getMENGE());
                               body.setNETPR(unitCurAmt+"");
                               body.setNETWR(totCurAmt+"" );
                               
                               //Non Value REC
                               maErpIfDAO.insertPtRecDetailMonterrey(body, compNo, fcreclistId);
                              
    /*                           User user = new User();
                               user.setLangId("ko");
                               user.setCompNo(compNo);
                               
                               MaPtRecDetailDTO maPtRecDetailDTO = maPtRecDetailDAO.findDetail(user, fcreclistId);
                               String ptRecHistId = maPtRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
                               maPtRecDetailDTO.setCompNo(compNo);
                               maPtRecDetailDTO.setPtRecMode("101".equals(body.getBWART())?"C":"W");
                               
                               maPtRecDetailDAO.insertRecHistory(ptRecHistId, maPtRecDetailDTO);
                               maPtRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);*/
                           }
                       }
                    }
         
                    //(TXPTERPRECLISTLOG) 부품입고내역로그
                    maErpIfDAO.insertTxpterpreclistLogMonterrey(header, resultHolder.value);
                    
                }
                catch (ServiceException e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                catch (RemoteException e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
    	else if("1200".equals(werks))  //SLP GR
        {
    	    Dymos_GMMSD420GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator locator = new Dymos_GMMSD420GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator();
            //해당 I/F EndPoint 주소 정보설정
            locator.setDymos_GMMS_D420_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D420.GMMS.StockInfo.Src.adpt.GMMS_WS_StockInfo/Dymos_GMMS_D420_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port"); 

            Dymos_GMMS_D420_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub go;
            
            try
            {
                go = (Dymos_GMMS_D420_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub)locator.getDymos_GMMS_D420_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port();
           
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.HEADER();
                
                header.setI_LGORT(lgort);  //보전저장위치
                header.setI_WERKS(werks);  //플랜트
                header.setI_BUDAT_F(budatF);
                header.setI_BUDAT_T(budatT);

                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.holders.BODYArrayHolder bodyHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.holders.BODYArrayHolder();
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.holders.RESULTHolder resultHolder = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.holders.RESULTHolder();

                go.GMMS_StockInfo(header, bodyHolder, resultHolder); 

                System.out.println("=================SLP INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resultHolder.value.getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resultHolder.value.getO_RTNMSG());
                System.out.println("===============================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.BODY[] bodyArr =  bodyHolder.value;
        
                int cnt = 0;
                if(bodyArr != null)
                for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.BODY body : bodyArr)
                {
                   if(body == null) continue;

                   cnt++;
                   System.out.println("MBLNR    입고번호:"+body.getMBLNR());
                   System.out.println("MJAHR    입고년도:"+body.getMJAHR());
                   System.out.println("ZEILE    입고순번:"+body.getZEILE());
                   System.out.println("LGORT    입고창고:"+body.getLGORT());
                   System.out.println("LIFNR    거래처: "+body.getLIFNR());
                   System.out.println("NAME1    거래처 명: "+body.getNAME1());
                   System.out.println("BWART    자재 입고유형: "+body.getBWART());
                   System.out.println("BTEXT    자재 입고유형 내역[입고,입고취소]: "+body.getBTEXT());
                   System.out.println("BUDAT    입고일자: "+body.getBUDAT());
                   System.out.println("MATNR    품목코드: "+body.getMATNR());
                   System.out.println("MAKTX    품목명: "+body.getMAKTX());
                   System.out.println("MENGE    입고수량: "+body.getMENGE());
                   System.out.println("MEINS    단위: "+body.getMEINS());
                   System.out.println("EBELN    구매오더: "+body.getEBELN());
                   System.out.println("EBELP    구매오더항목: "+body.getEBELP());
                   System.out.println("BEDAT    구매증빙일: "+body.getBEDAT());
                   System.out.println("BANFN    구매요청: "+body.getBANFN());
                   System.out.println("BNFPO    구매요청항목: "+body.getBNFPO());
                   System.out.println("BADAT    구매요청일자: "+body.getBADAT());
                   System.out.println("AFNAM    구매요청자: "+body.getAFNAM());
                   System.out.println("NETPR    단가: "+body.getNETPR());
                   System.out.println("NETWR    입고금액: "+body.getNETWR());
                   System.out.println("WAERS    통화: "+body.getWAERS());
                   
                   if("0".equals(maErpIfDAO.isRecExist(body.getMBLNR(), body.getMJAHR(), body.getZEILE())))
                   {
                       
                       String curAmt = maErpIfDAO.getCurrency(compNo, body.getWAERS());
                       
                       //화폐 단위에 따라 UnitPrice 업데이트 
                       double unitCurAmt = Double.parseDouble(body.getNETPR()) * Double.parseDouble(curAmt);
                       double totCurAmt = unitCurAmt * Double.parseDouble(body.getMENGE());
                       body.setNETPR(unitCurAmt+"");
                       body.setNETWR(totCurAmt+"" );
                       
                       System.out.println("유닛프라이스:"+unitCurAmt+"  토탈프라이스:"+totCurAmt);
                       
                       String prreclistId = maErpIfDAO.getNextSequence("SQAPRRECLIST_ID");
                       //TXPTERPRECLIST 부품입고내역
                       maErpIfDAO.insertTxpterpreclistSlp(body, compNo, prreclistId);
    
                       if("0".equals(maPtRecDetailDAO.checkExistValue(prreclistId)))
                       {
//                           maErpIfDAO.insertPtRecDetailSlp(body, compNo, prreclistId);
//                          
//                           User user = new User();
//                           user.setLangId("ko");
//                           user.setCompNo(compNo);
//                           
//                           MaPtRecDetailDTO maPtRecDetailDTO = maPtRecDetailDAO.findDetail(user, prreclistId);
//                           String ptRecHistId = maPtRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
//                           maPtRecDetailDTO.setCompNo(compNo);
////                           maPtRecDetailDTO.setPtRecMode("101".equals(body.getBWART())?"C":"W"); 
//                           maPtRecDetailDTO.setPtRecMode("C"); //20:입고, 19:입고취소
//                           
//                           maPtRecDetailDAO.insertRecHistory(ptRecHistId, maPtRecDetailDTO);
//                           maPtRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);
                       }
                   }
                }
     
                //(TXPTERPRECLISTLOG) 부품입고내역로그
                //maErpIfDAO.insertTxpterpreclistLogSlp(header, resultHolder.value);
                
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    	else if("1300".equals(werks))  //Brazil GR
        {
            Dymos_GMMSD500GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator locator = new Dymos_GMMSD500GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator();
            //해당 I/F EndPoint 주소 정보설정
            locator.setDymos_GMMS_D500_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_PortEndpointAddress("http://"+MwareConfig.getIfErpUrl()+"/ws/Dymos_GMMS.D500.GMMS.StockInfo.Src.adpt.GMMS_WS_StockInfo/Dymos_GMMS_D500_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port"); 
            
            Dymos_GMMS_D500_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub go;
            
            try
            {
                go = (Dymos_GMMS_D500_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_BinderStub)locator.getDymos_GMMS_D500_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port();
                
                go.setUsername(MwareConfig.getIfErpUserName());
                go.setPassword(MwareConfig.getIfErpPassword());
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.HEADER header = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.HEADER();
                
                header.setI_LGORT(lgort);  //보전저장위치
                header.setI_WERKS(werks);  //플랜트
                header.setI_BUDAT_F(budatF);
                header.setI_BUDAT_T(budatT);
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.GMMS_StockInfo gmmsStockInfo = new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.GMMS_StockInfo();
                gmmsStockInfo.setHEADER(header);
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.GMMS_StockInfoResponse resp =  go.GMMS_StockInfo(gmmsStockInfo); 
                
                System.out.println("=================SLP INTERFACE=================");
                System.out.println("RESULT TYPE    : "+resp.getRESULT().getO_RTNTYP());
                System.out.println("RESULT MESSAGE : "+resp.getRESULT().getO_RTNMSG());
                System.out.println("===============================================");
                
                intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.BODY[] bodyArr =  resp.getBODY();
                
                int cnt = 0;
                if(bodyArr != null)
                    for(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.BODY body : bodyArr)
                    {
                        if(body == null) continue;
                        
                        cnt++;
                        System.out.println("MBLNR    입고번호:"+body.getMBLNR());
                        System.out.println("MJAHR    입고년도:"+body.getMJAHR());
                        System.out.println("ZEILE    입고순번:"+body.getZEILE());
                        System.out.println("LGORT    입고창고:"+body.getLGORT());
                        System.out.println("LIFNR    거래처: "+body.getLIFNR());
                        System.out.println("NAME1    거래처 명: "+body.getNAME1());
                        System.out.println("BWART    자재 입고유형: "+body.getBWART());
                        System.out.println("BTEXT    자재 입고유형 내역[입고,입고취소]: "+body.getBTEXT());
                        System.out.println("BUDAT    입고일자: "+body.getBUDAT());
                        System.out.println("MATNR    품목코드: "+body.getMATNR());
                        System.out.println("MAKTX    품목명: "+body.getMAKTX());
                        System.out.println("MENGE    입고수량: "+body.getMENGE());
                        System.out.println("MEINS    단위: "+body.getMEINS());
                        System.out.println("EBELN    구매오더: "+body.getEBELN());
                        System.out.println("EBELP    구매오더항목: "+body.getEBELP());
                        System.out.println("BEDAT    구매증빙일: "+body.getBEDAT());
                        System.out.println("BANFN    구매요청: "+body.getBANFN());
                        System.out.println("BNFPO    구매요청항목: "+body.getBNFPO());
                        System.out.println("BADAT    구매요청일자: "+body.getBADAT());
                        System.out.println("AFNAM    구매요청자: "+body.getAFNAM());
                        System.out.println("NETPR    단가: "+body.getNETPR());
                        System.out.println("NETWR    입고금액: "+body.getNETWR());
                        System.out.println("WAERS    통화: "+body.getWAERS());
                        
                        if("0".equals(maErpIfDAO.isRecExist(body.getMBLNR(), body.getMJAHR(), body.getZEILE())))
                        {
                            
                            String curAmt = maErpIfDAO.getCurrency(compNo, body.getWAERS());
                            
                            //화폐 단위에 따라 UnitPrice 업데이트 
                            double unitCurAmt = Double.parseDouble(body.getNETPR()) * Double.parseDouble(curAmt);
                            double totCurAmt = unitCurAmt * Double.parseDouble(body.getMENGE());
                            body.setNETPR(unitCurAmt+"");
                            body.setNETWR(totCurAmt+"" );
                            
                            System.out.println("유닛프라이스:"+unitCurAmt+"  토탈프라이스:"+totCurAmt);
                            
                            String prreclistId = maErpIfDAO.getNextSequence("SQAPRRECLIST_ID");
                            //TXPTERPRECLIST 부품입고내역
                            maErpIfDAO.insertTxpterpreclistBrazil(body, compNo, prreclistId);
                            
                            if("0".equals(maPtRecDetailDAO.checkExistValue(prreclistId)))
                            {
//                                maErpIfDAO.insertPtRecDetailBrazil(body, compNo, prreclistId);
//                                
//                                User user = new User();
//                                user.setLangId("ko");
//                                user.setCompNo(compNo);
//                                
//                                MaPtRecDetailDTO maPtRecDetailDTO = maPtRecDetailDAO.findDetail(user, prreclistId);
//                                String ptRecHistId = maPtRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
//                                maPtRecDetailDTO.setCompNo(compNo);
////                           maPtRecDetailDTO.setPtRecMode("101".equals(body.getBWART())?"C":"W"); 
//                                maPtRecDetailDTO.setPtRecMode("C"); //20:입고, 19:입고취소
//                                
//                                maPtRecDetailDAO.insertRecHistory(ptRecHistId, maPtRecDetailDTO);
//                                maPtRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);
                            }
                        }
                    }
                
                //(TXPTERPRECLISTLOG) 부품입고내역로그
                //maErpIfDAO.insertTxpterpreclistLogSlp(header, resultHolder.value);
                
            }
            catch (ServiceException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            catch (RemoteException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
    

    @Override
    public void updateStock(String wcodeId)
    {
        maErpIfDAO.updateStock(wcodeId);
    }
	
}
