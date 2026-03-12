package dream.part.rep.service.spring;

import java.util.Map;

import com.sap.conn.jco.JCoTable;

import common.bean.User;
import dream.part.rep.dao.MaPtRepDetailDAO;
import dream.part.rep.dto.MaPtRepCommonDTO;
import dream.part.rep.dto.MaPtRepDetailDTO;
import dream.part.rep.service.MaPtRepDetailService;
import intf.kac.sap.service.KacSapIntfService;

/**
 * 부품수리 - 상세 serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtRepDetailServiceTarget"
 * @spring.txbn id="maPtRepDetailService"
 * @spring.property name="maPtRepDetailDAO" ref="maPtRepDetailDAO"
 * @spring.property name="kacSapIntfService" ref="kacSapIntfService"
 */
public class MaPtRepDetailServiceImpl implements MaPtRepDetailService
{
    private MaPtRepDetailDAO maPtRepDetailDAO = null;
    
    private KacSapIntfService kacSapIntfService = null;
    
    
    public KacSapIntfService getKacSapIntfService() {
		return kacSapIntfService;
	}

	public void setKacSapIntfService(KacSapIntfService kacSapIntfService) {
		this.kacSapIntfService = kacSapIntfService;
	}

	public MaPtRepDetailDAO getMaPtRepDetailDAO() 
    {
		return maPtRepDetailDAO;
	}

	public void setMaPtRepDetailDAO(MaPtRepDetailDAO maPtRepDetailDAO) 
	{
		this.maPtRepDetailDAO = maPtRepDetailDAO;
	}

	public MaPtRepDetailDTO findDetail(MaPtRepCommonDTO maPtRepCommonDTO, User loginUser)throws Exception
    {
        return maPtRepDetailDAO.findDetail(maPtRepCommonDTO, loginUser);
    }
	
	public int insertDetail(MaPtRepDetailDTO maPtRepDetailDTO, User loginUser) throws Exception
    {   
        return maPtRepDetailDAO.insertDetail(maPtRepDetailDTO, loginUser);
    }
	
	public int updateDetail(MaPtRepDetailDTO maPtRepDetailDTO, User loginUser) throws Exception
    {        
        return maPtRepDetailDAO.updateDetail(maPtRepDetailDTO, loginUser);
    }
	
	public int updatePtRepairListStatus(MaPtRepDetailDTO maPtRepDetailDTO, User loginUser) throws Exception
	{      
	    String ptRepairListStatus = maPtRepDetailDTO.getPtRepairListStatus();
        String isSerial = maPtRepDetailDTO.getIsSerial();
        
        if("Y".equals(isSerial))
        {
            //시리얼 자재, 외주수리의뢰
            if("S".equals(ptRepairListStatus))
            {
            	maPtRepDetailDAO.updateEquipment(maPtRepDetailDTO, loginUser,"O");
            	maPtRepDetailDAO.insertEqHistory(maPtRepDetailDTO, loginUser,"O");
            	
            	maPtRepDetailDAO.updatePtRepairListStatus(maPtRepDetailDTO, loginUser);
            }
            //사내수리 완료
            else if("L".equals(ptRepairListStatus)||"V".equals(ptRepairListStatus))
            {
            	
            	String[] wcodeArr = kacSapIntfService.getWcode(maPtRepDetailDTO.getWcodeId()); //0 plant 1 wcode
            	//SAP 재활용 입고 로직 
            	Map rtnMap = kacSapIntfService.recPartRecIntf(maPtRepDetailDTO.getPartNo(),wcodeArr[0], wcodeArr[1], "1" , maPtRepDetailDTO.getCompNo());
            	
            	//성공했을때만...
            	if("S".equals(rtnMap.get("rtnType")))
            	{

            		JCoTable table = (JCoTable)rtnMap.get("rtnTable");
            		
            		for (int i = 0; i < table.getNumRows(); i++) {
            			table.setRow(i);

            			//이 정보로  TARECPTSTOCK Table에 재활용품 입력 with EquipId, SerialNo
            			maPtRepDetailDAO.insertRecptStock(table, maPtRepDetailDTO);
            			
            			//TAPTSERNR 시리얼 자재 상태를 "W"로 업데이트 (자재번호, 창고, 시리얼)
            			maPtRepDetailDAO.updateSernr(maPtRepDetailDTO.getPartId(), maPtRepDetailDTO.getWcodeId(), maPtRepDetailDTO.getSerialNo(), loginUser.getCompNo(), "W");
            		}
            	
            		maPtRepDetailDAO.updateEquipment(maPtRepDetailDTO, loginUser,"S"); //예비설비
            		maPtRepDetailDAO.insertEqHistory(maPtRepDetailDTO, loginUser,"S");
            		maPtRepDetailDAO.updatePtRepairListStatus(maPtRepDetailDTO, loginUser);
    	        }
            	
            }
            //수리 불가
            else if("X".equals(ptRepairListStatus))
            {
            	maPtRepDetailDAO.updateEquipment(maPtRepDetailDTO, loginUser,"D");
            	maPtRepDetailDAO.insertEqHistory(maPtRepDetailDTO, loginUser,"D");
            	
            	maPtRepDetailDAO.updatePtRepairListStatus(maPtRepDetailDTO, loginUser);
            }  
        }
        else //일반자재의 경우 
        {
        	// 사내입고, 외주수리입고 처리 
            if("L".equals(ptRepairListStatus) || "V".equals(ptRepairListStatus))
            {
            	//SAP 재활용 입고 
            	String[] wcodeArr = kacSapIntfService.getWcode(maPtRepDetailDTO.getWcodeId()); //0 plant 1 wcode
            	//SAP 재활용 입고 로직 
            	Map rtnMap = kacSapIntfService.recPartRecIntf(maPtRepDetailDTO.getPartNo(),wcodeArr[0], wcodeArr[1], "1" , maPtRepDetailDTO.getCompNo());
            	
            	//성공했을때만...
            	if("S".equals(rtnMap.get("rtnType")))
            	{
            		JCoTable table = (JCoTable)rtnMap.get("rtnTable");
            		
            		for (int i = 0; i < table.getNumRows(); i++) {
            			table.setRow(i);

            			//이 정보로  TARECPTSTOCK Table에 재활용품 입력 with EquipId, SerialNo
            			maPtRepDetailDAO.insertRecptStock(table, maPtRepDetailDTO);
            		}
            		
            		maPtRepDetailDAO.updatePtRepairListStatus(maPtRepDetailDTO, loginUser);
    	        }

            }
            else if("X".equals(ptRepairListStatus))
            {
            	maPtRepDetailDAO.updatePtRepairListStatus(maPtRepDetailDTO, loginUser);
            } 
        }
        
	    return 0;
	}
	
	public int updatePtRepairListStatusCancel(MaPtRepDetailDTO maPtRepDetailDTO, User loginUser) throws Exception
	{   
	    // 수리 취소 시 상태 업데이트전, 기존 상태를 조회한다.  
	    String ptRepairListStatus = maPtRepDetailDAO.findPtRepairListStatus(maPtRepDetailDTO, loginUser);
	    
        // 수리대기 상태로 변경하기전, 사내수리(L) or 외주수리(V) 인 경우 입고이력에 "취소"를 등록해 재고가 차감될수있게 한다. 
        if("L".equals(ptRepairListStatus) || "V".equals(ptRepairListStatus))
        {
            String ptRecHistId = maPtRepDetailDAO.getNextSequence("SQAPTRECHIST_ID");
            maPtRepDetailDTO.setPtRecHistId(ptRecHistId);
            maPtRepDetailDAO.insertRecHistory(maPtRepDetailDTO, loginUser);
            maPtRepDetailDAO.executeSpPtInstock(maPtRepDetailDTO, loginUser);
        }
	    // 입고이력 취소 처리 후 상태를 변경한다. 
	    return maPtRepDetailDAO.updatePtRepairListStatus(maPtRepDetailDTO, loginUser);
	}
    
    public String validPtRepairListNo(MaPtRepDetailDTO maPtRepDetailDTO, User loginUser) throws Exception
    {
        return maPtRepDetailDAO.validPtRepairListNo(maPtRepDetailDTO, loginUser);
    }
}
