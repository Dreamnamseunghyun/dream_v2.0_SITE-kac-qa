package intf.enhance.dymos.pda.masyscd.service;

import java.util.List;
import java.util.Map;



/**
 * 고장코드 - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface IfSysCodeListService
{     

	public List findStatusList(Map map);

    public List findWoTypeList(Map map);

    public List findShiftTypeList(Map map);    
    
    public List findEqCtgTypeList(Map map);
    
    public List findEqMoldLocList(Map map);
    
}
