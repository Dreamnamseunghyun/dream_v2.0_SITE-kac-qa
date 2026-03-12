package intf.enhance.dymos.pda.mastck.service.spring;

import intf.enhance.dymos.pda.mastck.dao.IfPtStckListDAO;
import intf.enhance.dymos.pda.mastck.service.IfPtStckListService;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;

/**
 * 자재재고 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="ifPtStckListServiceTarget"
 * @spring.txbn id="ifPtStckListService"
 * @spring.property name="ifPtStckListDAO" ref="ifPtStckListDAO"
 */
public class IfPtStckListServiceImpl implements IfPtStckListService
{
    private IfPtStckListDAO ifPtStckListDAO = null;

    public IfPtStckListDAO getIfPtStckListDAO() 
    {
		return ifPtStckListDAO;
	}

	public void setIfPtStckListDAO(IfPtStckListDAO ifPtStckListDAO) 
	{
		this.ifPtStckListDAO = ifPtStckListDAO;
	}

    public List findPtStckList(Map map, User loginUser) throws Exception
    {      
        return ifPtStckListDAO.findPtStckList(map, loginUser);
    }
    
    public int updateStockQty(List list, User loginUser) throws Exception
    {
    	//Type type = new TypeToken<List<Map<String, String>>>(){}.getType();

        int resultQty  = 0;
        for(Object obj : list)
        {
            Map map = (Map)obj;
            
            
            String ptStockAdjId = ifPtStckListDAO.getNextSequence("SQAPTSTOCKADJ_ID");
            //Insert PDA W/O Log
            ifPtStckListDAO.insertTxPartStockAdj(map, ptStockAdjId);

            
            //신규 bin 번호 저장.
            ifPtStckListDAO.savePartStockBinNo(map);
            
            //A Grade Parts(SAP) Qty is untouchable.
            if(CommonUtil.convertString(map.get("partGrade")) == "A") continue;
            
            //재고수량 조정..
            int oldStockQty = CommonUtil.parseInt(CommonUtil.convertString(map.get("stockQty")));     //12
		    int newStockQty = CommonUtil.parseInt(CommonUtil.convertString(map.get("newStockQty")));   //10
		    
		    // 수정된 재고수량이 기존수량보다 작을 경우, 수량차이만큼 출고처리 
	        if(oldStockQty > newStockQty) 
	        {
	            // TAPTISSHIST 생성 후, SP_PT_OUTSTOCK 호출 
	            String ptIssHistId = ifPtStckListDAO.getNextSequence("SQAPTISSHIST_ID");
	            ifPtStckListDAO.insertPtIssHistory(ptIssHistId, (oldStockQty-newStockQty), map);
	            ifPtStckListDAO.executeSpPtOutStock(ptIssHistId,map);
	        }
	        // 수정된 재고수량이 기존수량보다 클 경우, 수량차이만큼 입고처리 
	        else if(oldStockQty < newStockQty) 
	        {
	            // TAPTRECHIST 생성 후, SP_PT_INSTOCK 호출 
	            String ptRecHistId = ifPtStckListDAO.getNextSequence("SQAPTRECHIST_ID");
	            ifPtStckListDAO.insertPtRecHistory(ptRecHistId, (newStockQty-oldStockQty), map);
	            ifPtStckListDAO.executeSpPtInStock(ptRecHistId,map);
	        }

        }
        return resultQty;
    }
    
    
}

