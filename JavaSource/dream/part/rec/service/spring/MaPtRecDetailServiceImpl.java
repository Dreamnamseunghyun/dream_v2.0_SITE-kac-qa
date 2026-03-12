package dream.part.rec.service.spring;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.part.rec.dao.MaPtRecDetailDAO;
import dream.part.rec.dto.MaPtRecDetailDTO;
import dream.part.rec.service.MaPtRecDetailService;

/**
 * 구매입고 - 상세 serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtRecDetailServiceTarget"
 * @spring.txbn id="maPtRecDetailService"
 * @spring.property name="maPtRecDetailDAO" ref="maPtRecDetailDAO"
 */
public class MaPtRecDetailServiceImpl implements MaPtRecDetailService
{
    private MaPtRecDetailDAO maPtRecDetailDAO = null;
    
    public MaPtRecDetailDAO getMaPtRecDetailDAO() 
    {
		return maPtRecDetailDAO;
	}

	public void setMaPtRecDetailDAO(MaPtRecDetailDAO maPtRecDetailDAO) 
	{
		this.maPtRecDetailDAO = maPtRecDetailDAO;
	}

	public MaPtRecDetailDTO findDetail(String compNo, String langId, String ptRecListId)throws Exception
    {
        MaPtRecDetailDTO maPtRecDetailDTO = maPtRecDetailDAO.findDetail(compNo, langId, ptRecListId);
        
        return maPtRecDetailDTO;
    }
	
	public String checkExist(String ptRecListId)
	{
	    return maPtRecDetailDAO.checkExistValue(ptRecListId);
	}
	
	public int insertDetail(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception
    {   
        return maPtRecDetailDAO.insertDetail(maPtRecDetailDTO);
    }
	
	public int updateDetail(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception
    {   
	    int resultCnt = 0;
	    String compNo = maPtRecDetailDTO.getCompNo();
	    String prRecListId = maPtRecDetailDTO.getPrRecListId();
	    
	    // 상태가 입고완료[C]가 아닌 경우만 Update 한다. 
        String preRecListStatus = maPtRecDetailDAO.findPrRecListStatus(compNo, prRecListId);
        if(!"C".equals(preRecListStatus))
        {
	        resultCnt = maPtRecDetailDAO.updateDetail(maPtRecDetailDTO);
	    }
        
        String isSerial = maPtRecDetailDTO.getIsSerial();
        //시리얼이 아닌경우 시리얼 테이블 삭제
        if(!"Y".equals(isSerial))
        {
        	maPtRecDetailDAO.deleteSerial(maPtRecDetailDTO);
        }
        //시리얼인경우 자재번호를 serial 테이블로 다시 저장
        else
        {
        	maPtRecDetailDAO.updateSerialPart(maPtRecDetailDTO);
        }
	    
        return resultCnt;
    }
	
	public int updatePtRecListStatus(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception
	{     
	    String compNo = maPtRecDetailDTO.getCompNo();
        String ptRecMode = maPtRecDetailDTO.getPtRecMode(); 
        String wcodeId = maPtRecDetailDTO.getWcodeId();
        String deptId = maPtRecDetailDTO.getDeptId();
        
        // 입고완료으로 상태를 변경할 경우 아래 프로시져를 호출한다. 
        //if("C".equals(ptRecMode))
        {
            // 이력 테이블 id를 생성후, 이력데이터 생성 및 프로시져 호출. 
            //String ptRecHistId = maPtRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
           // maPtRecDetailDAO.insertRecHistory(ptRecHistId, maPtRecDetailDTO);
           // maPtRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);
        }
        
        if("C".equals(ptRecMode)&&"Y".equals(maPtRecDetailDTO.getIsSerial()))
        {
        	List serialList = maPtRecDetailDAO.findSerialList(maPtRecDetailDTO);
            
            int pageMenuSize = serialList.size();

            Map tempMap = null;
            
            // List 수만큼 반복한다.
            for (int i=0; i<pageMenuSize; i++)
            {
                tempMap = (Map)serialList.get(i);
                
                // 해당 row map 의 user_group 과 object_type 을 추출한다.
                String prreclistSerialId = String.valueOf(tempMap.get("PRRECLISTSERIALID"));
                String partId = String.valueOf(tempMap.get("PARTID"));
                String serialNo     = (String)tempMap.get("SERIALNO");   
                String isEquipId     = String.valueOf(tempMap.get("EQUIPID"));  
                
//                System.out.println(isEquipId+"설비");
                //EqupId 가 비어있지 않다면 이전에 이미 확정을 해서 설비를 생성한 상태임.
                if("".equals(isEquipId)||isEquipId==null||"null".equals(isEquipId))
                {	
//                	System.out.println("실행");
                    String equipId = maPtRecDetailDAO.getNextSequence("SQAEQUIP_ID");
                    maPtRecDetailDAO.insertEquipment(serialNo, compNo,equipId,partId,deptId);
                    maPtRecDetailDAO.insertEqDevice(compNo, equipId, partId,wcodeId );
                    maPtRecDetailDAO.updateSerial(compNo, equipId, prreclistSerialId );
                }
                else
                {
                	maPtRecDetailDAO.updateEquipment(compNo,isEquipId,"S");
                }
            }
	
        }
        
        //시리얼 자재를 입고확정 취소할경우 설비를 
        else if("R".equals(ptRecMode)&&"Y".equals(maPtRecDetailDTO.getIsSerial()))
        {
        	List serialList = maPtRecDetailDAO.findSerialList(maPtRecDetailDTO);

            int pageMenuSize = serialList.size();

            Map tempMap = null;
            
            // List 수만큼 반복한다.
            for (int i=0; i<pageMenuSize; i++)
            {
                tempMap = (Map)serialList.get(i);
                
                // 해당 row map 의 user_group 과 object_type 을 추출한다. 
                String isEquipId     = String.valueOf(tempMap.get("EQUIPID")); 
                
                maPtRecDetailDAO.updateEquipment(compNo,isEquipId,"X");

            }
        }
        
	    return maPtRecDetailDAO.updatePtRecListStatus(maPtRecDetailDTO);
	}
    
    public String validPrRecListNo(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception
    {
        return maPtRecDetailDAO.validPrRecListNo(maPtRecDetailDTO);
    }
    
    public String validSerialCount(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception
    {
        return maPtRecDetailDAO.validSerialCount(maPtRecDetailDTO);
    }
}

