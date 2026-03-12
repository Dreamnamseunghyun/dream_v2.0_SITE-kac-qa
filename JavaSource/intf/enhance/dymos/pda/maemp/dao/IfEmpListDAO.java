package intf.enhance.dymos.pda.maemp.dao;

import java.util.List;
import java.util.Map;
/**
 * 사원 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface IfEmpListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param map
     * @return List
     */
    public List findEmpList(Map map);
    
    public List findWkCtrList(Map map);

    public List findDeptList(Map map);
}