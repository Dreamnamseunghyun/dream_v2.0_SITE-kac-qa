package dream.part.iss.wo.service.spring;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.xml.rpc.ServiceException;

import com.sap.conn.jco.JCoException;

import common.bean.User;
import dream.part.iss.wo.dao.MaPtIssDetailDAO;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import dream.part.iss.wo.dto.PartIssWoRecListDTO;
import dream.part.iss.wo.service.MaPtIssDetailService;
import dream.part.iss.wo.service.PartIssWoRecListService;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.dto.MaPtBuyReqListDTO;
import dream.work.list.service.MaWoResultPartDetailService;
import intf.enhance.dymos.erp.maerpeai.service.MaErpIfService;
import intf.kac.sap.service.KacSapIntfService;

/**
 * 자재출고확정 - 상세 serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtIssDetailServiceTarget"
 * @spring.txbn id="maPtIssDetailService"
 * @spring.property name="maPtIssDetailDAO" ref="maPtIssDetailDAO"
 * @spring.property name="maErpIfService" ref="maErpIfService"
 * @spring.property name="kacSapIntfService" ref="kacSapIntfService"
 * @spring.property name="partIssWoRecListService" ref="partIssWoRecListService"
 * @spring.property name="maWoResultPartDetailService" ref="maWoResultPartDetailService"
 */
public class MaPtIssDetailServiceImpl implements MaPtIssDetailService
{
    private MaPtIssDetailDAO maPtIssDetailDAO = null;
    
    private MaErpIfService maErpIfService = null;
    
    private KacSapIntfService kacSapIntfService = null;
    
    private PartIssWoRecListService partIssWoRecListService = null;
    
    private MaWoResultPartDetailService maWoResultPartDetailService = null;


    public MaWoResultPartDetailService getMaWoResultPartDetailService() {
		return maWoResultPartDetailService;
	}

	public void setMaWoResultPartDetailService(MaWoResultPartDetailService maWoResultPartDetailService) {
		this.maWoResultPartDetailService = maWoResultPartDetailService;
	}

	public PartIssWoRecListService getPartIssWoRecListService() {
		return partIssWoRecListService;
	}

	public void setPartIssWoRecListService(PartIssWoRecListService partIssWoRecListService) {
		this.partIssWoRecListService = partIssWoRecListService;
	}

	public KacSapIntfService getKacSapIntfService() {
		return kacSapIntfService;
	}

	public void setKacSapIntfService(KacSapIntfService kacSapIntfService) {
		this.kacSapIntfService = kacSapIntfService;
	}

	public MaErpIfService getMaErpIfService()
    {
        return maErpIfService;
    }

    public void setMaErpIfService(MaErpIfService maErpIfService)
    {
        this.maErpIfService = maErpIfService;
    }

    public MaPtIssDetailDAO getMaPtIssDetailDAO() 
    {
		return maPtIssDetailDAO;
	}

	public void setMaPtIssDetailDAO(MaPtIssDetailDAO maPtIssDetailDAO) 
	{
		this.maPtIssDetailDAO = maPtIssDetailDAO;
	}

	public MaPtIssDetailDTO findDetail(MaPtIssCommonDTO maPtIssCommonDTO, User user)throws Exception
    {
        MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailDAO.findDetail(maPtIssCommonDTO,user);
        
        return maPtIssDetailDTO;
    }
	
	public int insertDetail(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser) throws Exception
    {   
	    int result = 0;
	    
	    //TAWOPART KEY 생성
	    String wopartId    = maPtIssDetailDAO.getNextSequence("SQAWOPART_ID");
	    maPtIssDetailDTO.setWopartId(wopartId);
	    
	    maPtIssDetailDTO.getPartId();
	    maPtIssDetailDTO.getPtisslistId();
	    
	    
	    //TAWOPARTS 입력
	    result = maPtIssDetailDAO.insertWoPart(maPtIssDetailDTO);
	    //TAPTISSLIST 입력
	    result = maPtIssDetailDAO.insertPtIssList(maPtIssDetailDTO, loginUser);
	    
	    if(maPtIssDetailDTO.getIsSerial()!="Y"){
	    result = maPtIssDetailDAO.serialPartDelete(maPtIssDetailDTO, loginUser);
	    }
	    
        return result;
    }
	
	public int updateDetail(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser) throws Exception
    {   
	    int result = 0;
	    
	    //ptisslist_id에서 part_id가 아닌 것들 삭제 
	    //TAWOPARTS  수정
	    result=+ maPtIssDetailDAO.updateWoPart(maPtIssDetailDTO);
	    //TAPTISSLIST 수정
	    result=+ maPtIssDetailDAO.updatePtIssList(maPtIssDetailDTO);
	    
	    result =+ maPtIssDetailDAO.serialPartDelete(maPtIssDetailDTO, loginUser);
	    
	    
	    return result;
    }

    @Override
    public List<Map> issuePart(MaPtIssDetailDTO maPtIssDetailDTO, User user) throws RemoteException, ServiceException, JCoException
    {
        String rtnValue = "S";
        String[] rtnArr = new String[7];
        List<Map> rtnList = new ArrayList<Map>();

        String ptpritemId = maPtIssDetailDAO.getNextSequence("SQAPTPRITEM_ID");
        String ptprlistId = maPtIssDetailDAO.getNextSequence("SQAPTPRLIST_ID");
        System.out.println("ptprlistId:::::::::::::::::::::::::::::" + ptprlistId);
        System.out.println("ptpritemId:::::::::::::::::::::::::::::" + ptpritemId);

        /**
         * A:저장품,B:부외예비품,C:비용재고
         */
        // 0:저장위치, 1: 플랜트, 2: 사업영역, 3: 이동유형
        String[] erpCodeArr = maPtIssDetailDAO.getErpWcode(maPtIssDetailDTO);
        
        if("Y".equals(maPtIssDetailDTO.getIsSerial()))
        {
        	//=============================
        	//Serial Parts 출고
        	//=============================        	
           
            List result=maPtIssDetailDAO.serialUnit(maPtIssDetailDTO, user);
            Hashtable menuPathTable = new Hashtable();
            int pageMenuSize = result.size();
            Map tempMap = null;

			for (int i=0; i<pageMenuSize; i++)
			{
				tempMap = (Map)result.get(i);
				// 해당 row map 의 user_group 과 object_type 을 추출한다.
				String equipId = String.valueOf(tempMap.get("EQUIPID"));
				String serialNo = String.valueOf(tempMap.get("SERIALNO"));
				String ptisslistSerialId = String.valueOf(tempMap.get("ptisslistSerialId"));
				String wcodeId = String.valueOf(tempMap.get("wcodeId"));
				String charg = String.valueOf(tempMap.get("charg"));
				String issStatus = String.valueOf(tempMap.get("issStatus"));
				String sPartId = String.valueOf(tempMap.get("partId"));
				
				if("S".equals(issStatus)) continue;
				
				String[] erpSerialCodeArr = maPtIssDetailDAO.getErpWcode(wcodeId);

				//System.out.println("시리얼자재!!"+maPtIssDetailDTO.getPartNo()+"   "+erpSerialCodeArr[1]+"   "+erpSerialCodeArr[0]+"   "+charg+"   "+"1"+"   "+maPtIssDetailDTO.getBwartCode()+ "  "+serialNo+"   "+serialNo+"");
				
				Map sPtIssMap = kacSapIntfService.serialPartIssueIntf(maPtIssDetailDTO.getPartNo(), erpSerialCodeArr[1], erpSerialCodeArr[0], charg, "1",maPtIssDetailDTO.getBwartCode(), serialNo ,serialNo ,user, "");

				/*
				 * SAP 과의 인터페이스 안할 때 사용
              	Map<String,String> sPtIssMap = new HashMap<String, String>();
              	sPtIssMap.put("rtnType","S");
              	sPtIssMap.put("rtnMsg","시리얼자재 출고 성공");
              	sPtIssMap.put("erpissNo","1000000001");
              	sPtIssMap.put("erpYyyy","2018");
              	sPtIssMap.put("budat","20180228");
              	*/
				
				if("S".equals(sPtIssMap.get("rtnType")))
				{					
					maPtIssDetailDAO.eqUpdateIss(maPtIssDetailDTO,equipId); //Make Part Equip Running, And Set Parent EQuipment 
					maPtIssDetailDAO.eqUpdateIssWc(equipId); //Put Parts Equipment out of Warehouse 
					
					maPtIssDetailDAO.eqHistory(maPtIssDetailDTO, user,equipId,"R");
					
					maPtIssDetailDAO.updatePtStock(sPartId, wcodeId, charg, "-1");
					//결과 업데이트 
					maPtIssDetailDAO.updateResult(ptisslistSerialId, String.valueOf(sPtIssMap.get("erpissNo")),String.valueOf(sPtIssMap.get("erpYyyy")),String.valueOf(sPtIssMap.get("budat")));
				}
				
				//각각 출고 상태 업데이트 
				maPtIssDetailDAO.updateSerialStatus(ptisslistSerialId, "S".equals(sPtIssMap.get("rtnType"))?"S":String.valueOf(sPtIssMap.get("rtnType")));
				
				sPtIssMap.put("partNo", maPtIssDetailDTO.getPartNo()+"["+serialNo+"]");
				sPtIssMap.put("partGrade", "S");
				
				rtnList.add(sPtIssMap);
			}
        }
        else
        {
        	//재활용이 아닌경우만 여기서 처리 
        	if(!"R".equals(maPtIssDetailDTO.getPartGrade()))
        	{
        		//일반자재 
        		String issStatus = maPtIssDetailDTO.getIssStatus();
        		
        		if(!"S".equals(issStatus))
        		{
        			//=============================
        			//일반자재 출고
        			//=============================
        			Map<String,String> rtnMap = kacSapIntfService.partIssueIntf(maPtIssDetailDTO.getPartNo(), erpCodeArr[1], erpCodeArr[0], maPtIssDetailDTO.getCharg(), maPtIssDetailDTO.getIssueQty(),maPtIssDetailDTO.getBwartCode(), user, "", maPtIssDetailDTO.getPtisslistId());
        			
        			/*
    				 * SAP 과의 인터페이스 안할 때 사용
        			Map<String,String> rtnMap = new HashMap<String, String>();
        			rtnMap.put("rtnType","S");
        			rtnMap.put("rtnMsg","일반 자재 출고 성공");
        			rtnMap.put("erpissNo","1000000001");
        			rtnMap.put("erpYyyy","2018");
        			rtnMap.put("budat","20180228");
        			*/
        			rtnArr[0] = rtnMap.get("rtnType");  //성공여부 S:성공
        			rtnArr[1] = rtnMap.get("erpissNo");  
        			rtnArr[2] = rtnMap.get("erpYyyy");
        			rtnArr[3] = rtnMap.get("budat");
        			rtnArr[4] = rtnMap.get("rtnMsg");
        			
        			if("S".equals(rtnMap.get("rtnType")))
        			{
        			// SAP 과의 인터페이스 안할 때 주석
        			maPtIssDetailDTO.setPtissStatus("C"); //완료
        			
        				maPtIssDetailDAO.updateIssDate(maPtIssDetailDTO);
        				
        				maPtIssDetailDTO.setErpIssNo(rtnMap.get("erpissNo"));
        				maPtIssDetailDTO.setErpYyyy(rtnMap.get("erpYyyy"));
        				maPtIssDetailDTO.setBudat(rtnMap.get("budat"));// 전기일
        				
//        				maPtIssDetailDAO.updatePtStock(maPtIssDetailDTO.getPartId(), maPtIssDetailDTO.getWcodeId(), maPtIssDetailDTO.getCharg(), "-"+maPtIssDetailDTO.getIssueQty());
        			// SAP 과의 인터페이스 안할 때 주석
        			//Erp No, Erp Yyyy update. SAP 과의 인터페이스 안할 때 주석
        			maPtIssDetailDAO.updateErpPtIssList(maPtIssDetailDTO, user);
        			String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
        			//출고이력 테이블 데이터 생성. SAP 과의 인터페이스 안할 때 주석
        			maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO, ptisshistId, "C"); //PTISS_MODE: C : 출고 , R :출고취소
        			
        			//SP_PT_OUTSTOCK 스케쥴러 실행. SAP 과의 인터페이스 안할 때 주석
        			maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO, ptisshistId);
        				
        			}
        			
        			//각각 출고 상태 업데이트 
        			maPtIssDetailDAO.updateNormalStatus(maPtIssDetailDTO.getPtisslistId(), "S".equals(rtnMap.get("rtnType"))?"S":String.valueOf(rtnMap.get("rtnType")));
        			
        			
        			rtnMap.put("partNo", maPtIssDetailDTO.getPartNo()+","+maPtIssDetailDTO.getPartGradeDesc());
        			rtnMap.put("partGrade", "N");
        			
        			rtnList.add(rtnMap);
        		}
        	
        	}
        }
        
        
        //=============================
        //재활용품 출고
        //=============================
        PartIssWoRecListDTO partIssWoRecListDTO = new PartIssWoRecListDTO();
        partIssWoRecListDTO.setPtisslistId(maPtIssDetailDTO.getPtisslistId());
        //재활용품 여부
        List<Map> recPtList = partIssWoRecListService.findPtIssList(partIssWoRecListDTO, user);
        Map<String,String> rmap;
        for(Map rstMap : recPtList)
        {
        	String wname = String.valueOf(rstMap.get("WNAME"));
        	String recptisslistId = String.valueOf(rstMap.get("RECPTISSLISTID"));
        	String issStatus = String.valueOf(rstMap.get("ISSSTATUS"));
        	String recptstockId = String.valueOf(rstMap.get("RECPTSTOCKID"));
        	
        	if("S".equals(issStatus)) continue;
        	
//        	System.out.println("재활용품"+String.valueOf(rstMap.get("WERKS"))+"  "+ String.valueOf(rstMap.get("LGORT"))+"   "+ String.valueOf(rstMap.get("PARTNO")));

        	rmap = kacSapIntfService.recPartIssueIntf(String.valueOf(rstMap.get("WERKS")), String.valueOf(rstMap.get("LGORT")), String.valueOf(rstMap.get("PARTNO")),
        			String.valueOf(rstMap.get("Z_SPDAT")), String.valueOf(rstMap.get("Z_SEQNO")), user.getCompNo());
        
        	/*
			 * SAP 과의 인터페이스 안할 때 사용
        	rmap = new HashMap<String, String>();
        	rmap.put("rtnType","S");
        	rmap.put("rtnMsg","재활용 자재 출고 성공");
        	rmap.put("erpissNo","1000000001");
        	rmap.put("erpYyyy","2018");
        	rmap.put("budat","20180228");
    		*/
        	
        	if("S".equals(rmap.get("rtnType"))) partIssWoRecListService.updateStatus(recptstockId,"C");
        	
        	rtnArr[5] = rmap.get("rtnType");  //성공여부 S:성공
        	rtnArr[6] = rmap.get("rtnMsg");  
        	
        	rmap.put("partNo", maPtIssDetailDTO.getPartNo()+"["+wname+"]");
        	rmap.put("partGrade", "R");

        	rtnList.add(rmap);
        	
        	//각각 출고 상태 업데이트 
			maPtIssDetailDAO.updateRecycleStatus(recptisslistId, "S".equals(rmap.get("rtnType"))?"C":String.valueOf(rmap.get("rtnType")));
			
        }

        boolean isIssed = true;
        for(Map<String,String> rtn : rtnList)
        {
        	if(!"S".equals(rtn.get("rtnType"))) isIssed = false;
        }
        
        if(isIssed)
        {
        	maPtIssDetailDAO.updateTotalStatus(maPtIssDetailDTO.getPtisslistId(), "C");
        }
        
        maPtIssDetailDAO.insertTaptprList(maPtIssDetailDTO, ptprlistId, user);
    	maPtIssDetailDAO.insertTaptprItem(maPtIssDetailDTO, ptpritemId, ptprlistId, user);
    
        return rtnList;
    }

    @Override
    public List<Map> cancelIssuePart(MaPtIssDetailDTO maPtIssDetailDTO, User user) throws RemoteException, ServiceException, JCoException
    {               
        String[] rtnArr = new String[4];
        List<Map> rtnList = new ArrayList<Map>();
        
        if("Y".equals(maPtIssDetailDTO.getIsSerial())){
            
            List result=maPtIssDetailDAO.serialUnit(maPtIssDetailDTO, user);
            Hashtable menuPathTable = new Hashtable();
            int pageMenuSize = result.size();
            Map tempMap = null;
           
            // List 수만큼 반복한다.
            for (int i=0; i<pageMenuSize; i++)
            {
                tempMap = (Map)result.get(i);
                // 해당 row map 의 user_group 과 object_type 을 추출한다.
                String equipId = String.valueOf(tempMap.get("EQUIPID"));
                String erpIssNo = String.valueOf(tempMap.get("erpIssNo"));
                String erpYyyy = String.valueOf(tempMap.get("erpYyyy"));
                String budat = String.valueOf(tempMap.get("budat"));
                String serialNo = String.valueOf(tempMap.get("serialNo"));
                String ptisslistSerialId = String.valueOf(tempMap.get("ptisslistSerialId"));
				String issStatus = String.valueOf(tempMap.get("issStatus"));
				String sPartId = String.valueOf(tempMap.get("partId"));
				String wcodeId = String.valueOf(tempMap.get("wcodeId"));
				String charg = String.valueOf(tempMap.get("charg"));
				
				if("X".equals(issStatus)) continue; //이미 취소가 된 건은 패스 
				
                Map<String,String> resultRtn = kacSapIntfService.cancelPartIssueIntf(erpIssNo, erpYyyy, budat, user, maPtIssDetailDTO);
               
                /*
    			 * SAP 과의 인터페이스 안할 때 사용
                Map<String,String> resultRtn = new HashMap<String, String>();
                resultRtn.put("rtnType","S");
                resultRtn.put("rtnMsg","취소가 성공했습니다.");
                resultRtn.put("erpissNo","1000000001");
                resultRtn.put("erpYyyy","2018");
                resultRtn.put("budat","20180228");
    			*/
                
                if("S".equals(resultRtn.get("rtnType")))
               	{                
                	maPtIssDetailDAO.eqCancleIss(maPtIssDetailDTO,equipId);
                	maPtIssDetailDAO.eqCancleIssWc(maPtIssDetailDTO,equipId);
                	
                	maPtIssDetailDAO.updatePtStock(sPartId, wcodeId, charg, "+1");

                	//각각 출고 상태 업데이트 
                	maPtIssDetailDAO.updateSerialStatus(ptisslistSerialId, "S".equals(resultRtn.get("rtnType"))?"X":String.valueOf(resultRtn.get("rtnType")));
                }

				
				
                resultRtn.put("partNo", maPtIssDetailDTO.getPartNo()+"["+serialNo+"]");
                resultRtn.put("partGrade", "S");

            	rtnList.add(resultRtn);
            }
         }
        else
        {
        	//재활용이 아닌경우만 여기서 처리 
        	if(!"R".equals(maPtIssDetailDTO.getPartGrade()))
        	{    		
        		String issStatus = maPtIssDetailDTO.getIssStatus();
        		
        		if(!"X".equals(issStatus)) //출고취소가 안된건만 출고취소 처리
        		{
        			Map<String,String> rtnMap = kacSapIntfService.cancelPartIssueIntf(maPtIssDetailDTO.getErpIssNo(), maPtIssDetailDTO.getErpYyyy(), maPtIssDetailDTO.getBudat(), user, maPtIssDetailDTO);
        			
        			/*
        			 * SAP 과의 인터페이스 안할 때 사용
        			Map<String,String> rtnMap = new HashMap<String, String>();
        			rtnMap.put("rtnType","S");
        			rtnMap.put("rtnMsg","노멀자재 취소가 성공했습니다.");
        			rtnMap.put("erpissNo","1000000001");
        			rtnMap.put("erpYyyy","2018");
        			rtnMap.put("budat","20180228");
        			*/
        			
        			rtnArr[0] = rtnMap.get("rtnType");
        			rtnArr[1] = rtnMap.get("erpIssNo");
        			rtnArr[2] = rtnMap.get("erpYyyy");
        			
        			//성공하면...
        			if("S".equals(rtnArr[0]))
        			{   
        				maPtIssDetailDTO.setPtissStatus("X"); //취소
        				
        				//수량조정 
        				maPtIssDetailDAO.updatePtStock(maPtIssDetailDTO.getPartId(), maPtIssDetailDTO.getWcodeId(), maPtIssDetailDTO.getCharg(), "+"+maPtIssDetailDTO.getIssueQty());
        			
        			//SAP 과의 인터페이스 안할 때 주석
        			String ptisshistId = maPtIssDetailDAO.getNextSequence("SQAPTISSHIST_ID");
        			maPtIssDetailDAO.insertPtIssHist(maPtIssDetailDTO, ptisshistId, "R"); //R:출고취소
        			
        			//SP_PT_OUTSTOCK 스케쥴러 실행. SAP 과의 인터페이스 안할 때 주석
        			maPtIssDetailDAO.execSP_PT_OUTSTOCK(maPtIssDetailDTO, ptisshistId);

        				//각각 출고 상태 업데이트 
        				maPtIssDetailDAO.updateNormalStatus(maPtIssDetailDTO.getPtisslistId(), "S".equals(rtnMap.get("rtnType"))?"X":String.valueOf(rtnMap.get("rtnType")));
        			}
        			
        			
        			
        			rtnMap.put("partNo", maPtIssDetailDTO.getPartNo()+"["+maPtIssDetailDTO.getPartGradeDesc()+"]");
        			rtnMap.put("partGrade", "N");
        			
        			rtnList.add(rtnMap);
        		}
        	}
        }
      
        
        PartIssWoRecListDTO partIssWoRecListDTO = new PartIssWoRecListDTO();
        partIssWoRecListDTO.setPtisslistId(maPtIssDetailDTO.getPtisslistId());
        //재활용품 여부
        List<Map> recPtList = partIssWoRecListService.findPtIssList(partIssWoRecListDTO, user);
        
        for(Map rstMap : recPtList)
        {
        	String wname = String.valueOf(rstMap.get("WNAME"));
        	String recptisslistId = String.valueOf(rstMap.get("RECPTISSLISTID"));
        	String issStatus = String.valueOf(rstMap.get("ISSSTATUS"));
        	
        	if("X".equals(issStatus)) continue;  //이미 출고 취소가 된 건은 패스 
        	
        	Map<String,String> rmap = kacSapIntfService.cancelRecPartIssueIntf(String.valueOf(rstMap.get("WERKS")), String.valueOf(rstMap.get("LGORT")), String.valueOf(rstMap.get("PARTNO")),
        			String.valueOf(rstMap.get("Z_SPDAT")), String.valueOf(rstMap.get("Z_SEQNO")), user.getCompNo());
        
        	/*
			 * SAP 과의 인터페이스 안할 때 사용
        	Map<String,String> rmap = new HashMap<String, String>();
        	rmap.put("rtnType","S");
        	rmap.put("rtnMsg","재활용 자재 출고 취소 성공");
        	rmap.put("erpissNo","1000000001");
        	rmap.put("erpYyyy","2018");
        	rmap.put("budat","20180228");
        	*/
        	
        	if("S".equals(rmap.get("rtnType")))
        	{
        		partIssWoRecListService.updateStatus(String.valueOf(rstMap.get("RECPTSTOCKID")),"R");

        		//각각 출고 상태 업데이트 
        		maPtIssDetailDAO.updateRecycleStatus(recptisslistId, "S".equals(rmap.get("rtnType"))?"X":String.valueOf(rmap.get("rtnType")));
        	}
        
			
			
        	rmap.put("partNo", maPtIssDetailDTO.getPartNo()+"["+wname+"]");
        	rmap.put("partGrade", "R");

        	rtnList.add(rmap);
        }
        
        boolean isIssed = true;
        for(Map<String,String> rtn : rtnList)
        {
        	if(!"S".equals(rtn.get("rtnType"))) isIssed = false;
        }
        
        if(isIssed)
        {
        	maPtIssDetailDAO.updateTotalStatus(maPtIssDetailDTO.getPtisslistId(), "W");
        }
        
        return rtnList;
    }
    
    public String validSerialCount(MaPtIssDetailDTO maPtIssDetailDTO) throws Exception
    {
        return maPtIssDetailDAO.validSerialCount(maPtIssDetailDTO);
    }

	@Override
	public String getStockQty(MaPtIssDetailDTO maPtIssDetailDTO, User user) 
	{
		return maWoResultPartDetailService.getStockQty(maPtIssDetailDTO.getPartId(), maPtIssDetailDTO.getWcodeId(), maPtIssDetailDTO.getPartGrade(), maPtIssDetailDTO.getCharg(), maPtIssDetailDTO.getIsSerial(), user);
	}

}

