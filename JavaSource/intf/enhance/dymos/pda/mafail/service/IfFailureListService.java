package intf.enhance.dymos.pda.mafail.service;

import java.util.List;
import java.util.Map;



/**
 * 고장코드 - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface IfFailureListService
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
    public List findList(Map map);

    public List findStatusList(Map map);

    public List findWoTypeList(Map map);

    public List findShiftTypeList(Map map);  
    
    public List findEqLocList(Map map);  
    
    public List findEqCtgTypeList(Map map);    
}
