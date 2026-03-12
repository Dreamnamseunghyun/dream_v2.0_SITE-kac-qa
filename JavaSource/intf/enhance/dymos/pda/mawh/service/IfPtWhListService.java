package intf.enhance.dymos.pda.mawh.service;

import java.util.List;
import java.util.Map;

import common.bean.User;
import intf.enhance.dymos.pda.mawh.dto.IfPtWhCommonDTO;

/**
 * 자재재고 - 목록 service
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface IfPtWhListService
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
    public List findPtWhList(Map map);


}
