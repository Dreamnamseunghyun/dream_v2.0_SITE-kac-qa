package intf.enhance.dymos.pda.madept.service;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.madept.dto.IfDeptCommonDTO;

/**
 * 보전부서 - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface IfDeptListService
{     
    /**
     *  grid find
     * @author  ssong
     * @version $Id: $
     * @param map
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findDeptList(Map map);    

}
