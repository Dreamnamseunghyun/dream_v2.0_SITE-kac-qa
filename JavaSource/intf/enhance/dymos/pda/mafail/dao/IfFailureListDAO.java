package intf.enhance.dymos.pda.mafail.dao;

import java.util.List;
import java.util.Map;

/**
 * 고장코드 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface IfFailureListDAO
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
    public List findList(Map map);

    public List findStatusList(Map map);

    public List findWoTypeList(Map map);

    public List findShiftTypeList(Map map);
    
    public List findEqLocList(Map map);
    
    public List findEqCtgTypeList(Map map);
}