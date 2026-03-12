package dream.part.adj.service.spring;

import java.util.Map;

import common.bean.User;
import dream.part.adj.dao.MaPtFcRecDetailDAO;
import dream.part.adj.dto.MaPtFcRecDetailDTO;
import dream.part.adj.service.MaPtFcRecDetailService;
import intf.kac.sap.service.KacSapIntfService;

/**
 * 무상입고 - 상세 serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtFcRecDetailServiceTarget"
 * @spring.txbn id="maPtFcRecDetailService"
 * @spring.property name="maPtFcRecDetailDAO" ref="maPtFcRecDetailDAO"
 * @spring.property name="kacSapIntfService" ref="kacSapIntfService"
 */
public class MaPtFcRecDetailServiceImpl implements MaPtFcRecDetailService
{
    private MaPtFcRecDetailDAO maPtFcRecDetailDAO = null;
    private KacSapIntfService kacSapIntfService = null;
    
    public KacSapIntfService getKacSapIntfService() {
		return kacSapIntfService;
	}

	public void setKacSapIntfService(KacSapIntfService kacSapIntfService) {
		this.kacSapIntfService = kacSapIntfService;
	}

	public MaPtFcRecDetailDAO getMaPtFcRecDetailDAO() 
    {
		return maPtFcRecDetailDAO;
	}

	public void setMaPtFcRecDetailDAO(MaPtFcRecDetailDAO maPtFcRecDetailDAO) 
	{
		this.maPtFcRecDetailDAO = maPtFcRecDetailDAO;
	}

	public MaPtFcRecDetailDTO findDetail(User user, String fcRecListId)throws Exception
    {
        MaPtFcRecDetailDTO maPtFcRecDetailDTO = maPtFcRecDetailDAO.findDetail(user, fcRecListId);
        
        return maPtFcRecDetailDTO;
    }
	
	public int insertDetail(MaPtFcRecDetailDTO maPtFcRecDetailDTO) throws Exception
    {   
        return maPtFcRecDetailDAO.insertDetail(maPtFcRecDetailDTO);
    }
	
	public int updateDetail(MaPtFcRecDetailDTO maPtFcRecDetailDTO) throws Exception
    {   
	    int resultCnt = 0;
	    String compNo = maPtFcRecDetailDTO.getCompNo();
	    String fcRecListId = maPtFcRecDetailDTO.getFcRecListId();
	    
	    // 상태가 입고완료[C]가 아닌 경우만 Update 한다. 
        String fcRecListStatus = maPtFcRecDetailDAO.findFcRecListStatus(compNo, fcRecListId);
        if(!"C".equals(fcRecListStatus))
        {
	        resultCnt = maPtFcRecDetailDAO.updateDetail(maPtFcRecDetailDTO);
	    }
	    
        return resultCnt;
    }
	
	public String[] updatePtFcRecListStatus(MaPtFcRecDetailDTO maPtFcRecDetailDTO) throws Exception
	{     
	    String compNo = maPtFcRecDetailDTO.getCompNo();
        String ptRecMode = maPtFcRecDetailDTO.getFcRecMode(); 
        Map<String,String> rtnMap = null;
        String[] rtnArr = new String[2];
        
        //부외예비품
        if("B".equals(maPtFcRecDetailDTO.getRcreclistType()))
        {
        	//자재번호, 플랜트, 저장위치, 수량, 회사번호 
        	rtnMap = kacSapIntfService.partRecIntf(maPtFcRecDetailDTO.getPartNo(), maPtFcRecDetailDTO.getPlant(), maPtFcRecDetailDTO.getWcode(),maPtFcRecDetailDTO.getRecQty(), compNo);
            
        	if("S".equals(rtnMap.get("rtnType")))
        	{	
        		maPtFcRecDetailDAO.updateGrDate(maPtFcRecDetailDTO,compNo);
        		// 이력 테이블 id를 생성후, 이력데이터 생성 및 프로시져 호출. 
        		String ptRecHistId = maPtFcRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
        		maPtFcRecDetailDAO.insertRecHistory(ptRecHistId, maPtFcRecDetailDTO);
//        		maPtFcRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);
        		
        		maPtFcRecDetailDAO.updatePtFcRecListStatus(maPtFcRecDetailDTO);
        		
        		//해당자재 재고 호출
//        		kacSapIntfService.partSotckIntf(maPtFcRecDetailDTO.getPartNo(), maPtFcRecDetailDTO.getPlant(), maPtFcRecDetailDTO.getWcode(), compNo); //자재번호, 플랜트
        	}
        }
        else //재활용품
        {
        	//자재번호, 플랜트 , 저장위치, 수량 
        	rtnMap = kacSapIntfService.recPartRecIntf(maPtFcRecDetailDTO.getPartNo(), maPtFcRecDetailDTO.getPlant(), maPtFcRecDetailDTO.getWcode(),maPtFcRecDetailDTO.getRecQty(), compNo);
        	if("S".equals(rtnMap.get("rtnType")))
        	{
        		//입고이력 테이블 생성
        		String ptRecHistId = maPtFcRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
        		maPtFcRecDetailDAO.insertRecHistory(ptRecHistId, maPtFcRecDetailDTO);
        		
        		//재활용품목록 Interface호출
//        		kacSapIntfService.recPartStockIntf(compNo);
        		
        		maPtFcRecDetailDAO.updatePtFcRecListStatus(maPtFcRecDetailDTO);
        	}
        }
        
        rtnArr[0] = rtnMap.get("rtnType");  //성공여부 S:성공
        rtnArr[1] = rtnMap.get("rtnMsg");
        
        return rtnArr;
	}
    
    public String validFcRecListNo(MaPtFcRecDetailDTO maPtFcRecDetailDTO) throws Exception
    {
        return maPtFcRecDetailDAO.validFcRecListNo(maPtFcRecDetailDTO);
    }
}
