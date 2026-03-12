package intf.enhance.dymos.pda.maemp.service;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.maemp.dto.IfEmpCommonDTO;

/**
 * 사원 - 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface IfEmpListService
{     
    /**
     *  grid find
     * @author  
     * @version $Id:  $
     * @param map
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findWkCtrList(Map map);       
    public List findDeptList(Map map);       
    public List findEmpList(Map map);       

}
