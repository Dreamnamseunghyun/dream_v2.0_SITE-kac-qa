package intf.enhance.dymos.pda.mastck.service;

import java.util.List;
import java.util.Map;

import common.bean.User;
import intf.enhance.dymos.pda.mastck.dto.IfPtStckCommonDTO;

/**
 * 자재재고 - 목록 service
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface IfPtStckListService
{     
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @param map
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPtStckList(Map map, User loginUser) throws Exception;
    
    
    public int updateStockQty(List list, User loginUser) throws Exception;    
    
    

}
