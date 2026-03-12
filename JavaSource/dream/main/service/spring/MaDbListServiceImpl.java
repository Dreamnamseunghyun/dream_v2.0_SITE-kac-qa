package dream.main.service.spring;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.main.dao.MaDbListDAO;
import dream.main.dto.MaDbListDTO;
import dream.main.service.MaDbListService;

/**
 * Dashboard - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="maDbListServiceTarget"
 * @spring.txbn id="maDbListService"
 * @spring.property name="maDbListDAO" ref="maDbListDAO"
 */
public class MaDbListServiceImpl implements MaDbListService
{
    private MaDbListDAO maDbListDAO = null;
    
    private static int cntNum = 1;

    public MaDbListDAO getMaDbListDAO() 
    {
		return maDbListDAO;
	}

	public void setMaDbListDAO(MaDbListDAO maDbListDAO) 
	{
		this.maDbListDAO = maDbListDAO;
	}

	public List findDbList(MaDbListDTO maDbListDTO, User user)
    {      
	    //List alarmCode = maDbListDAO.findAlarmCode(user);
	    String param1 = "A";
	    List alarmCode = maDbListDAO.findMainNoticeCode(user, param1);
	    Map resultMap = new HashMap();
	    List list = null;
	    for(Object obj : alarmCode)
	    {
	        Map alarmMap = (Map)obj;
	        resultMap.put(String.valueOf(alarmMap.get("CODE")), String.valueOf(alarmMap.get("DESCRIPTION")));
	    }
        
	    list = maDbListDAO.findDbList(maDbListDTO, resultMap, user);
	    
        return list;
    }

	public List findDbList2(MaDbListDTO maDbListDTO, User user)
	{      
        //List alarmCode = maDbListDAO.findAlarmCode(user);
        String param1 = "B";
        List alarmCode = maDbListDAO.findMainNoticeCode(user, param1);
	    Map resultMap = new HashMap();
	    List list = null;
	    for(Object obj : alarmCode)
	    {
	        Map alarmMap = (Map)obj;
	        resultMap.put(String.valueOf(alarmMap.get("CODE")), String.valueOf(alarmMap.get("DESCRIPTION")));
	    }
	    
	    list = maDbListDAO.findDbList2(maDbListDTO, resultMap, user);
	    
	    return list;
	}
	
	public List findDbList3(MaDbListDTO maDbListDTO, User user)
	{      
        //List alarmCode = maDbListDAO.findAlarmCode(user);
        String param1 = "C";
        List alarmCode = maDbListDAO.findMainNoticeCode(user, param1);
	    Map resultMap = new HashMap();
	    List list = null;
	    for(Object obj : alarmCode)
	    {
	        Map alarmMap = (Map)obj;
	        resultMap.put(String.valueOf(alarmMap.get("CODE")), String.valueOf(alarmMap.get("DESCRIPTION")));
	    }
	    
	    list = maDbListDAO.findDbList3(maDbListDTO, resultMap, user);
	    
	    return list;
	}
	
	public List findDbList4(MaDbListDTO maDbListDTO, User user)
	{      
        //List alarmCode = maDbListDAO.findAlarmCode(user);
        String param1 = "D";
        List alarmCode = maDbListDAO.findMainNoticeCode(user, param1);
	    Map resultMap = new HashMap();
	    List list = null;
	    for(Object obj : alarmCode)
	    {
	        Map alarmMap = (Map)obj;
	        resultMap.put(String.valueOf(alarmMap.get("CODE")), String.valueOf(alarmMap.get("DESCRIPTION")));
	    }
	    
	    list = maDbListDAO.findDbList4(maDbListDTO, resultMap, user);
	    
	    return list;
	}
	
	public List findDbList5(MaDbListDTO maDbListDTO, User user)
	{      
        //List alarmCode = maDbListDAO.findAlarmCode(user);
        String param1 = "E";
        List alarmCode = maDbListDAO.findMainNoticeCode(user, param1);
        String chargeProf = maDbListDAO.findChargeProf(user);
	    Map resultMap = new HashMap();
	    List list = null;
	    for(Object obj : alarmCode)
	    {
	        Map alarmMap = (Map)obj;
	        if("E04".equals(String.valueOf(alarmMap.get("CODE"))))
	        {
	            if("Y".equals(chargeProf))
	            {
	                resultMap.put(String.valueOf(alarmMap.get("CODE")), String.valueOf(alarmMap.get("DESCRIPTION")));
	            }
	        }
	        else
	        {
	            resultMap.put(String.valueOf(alarmMap.get("CODE")), String.valueOf(alarmMap.get("DESCRIPTION")));
	        }
	    }
	    
	    list = maDbListDAO.findDbList5(maDbListDTO, resultMap, user);
	    
	    return list;
	}
	
	public List findDbList6(MaDbListDTO maDbListDTO, User user)
	{      
        //List alarmCode = maDbListDAO.findAlarmCode(user);
        String param1 = "F";
        List alarmCode = maDbListDAO.findMainNoticeCode(user, param1);
	    Map resultMap = new HashMap();
	    List list = null;
	    for(Object obj : alarmCode)
	    {
	        Map alarmMap = (Map)obj;
	        resultMap.put(String.valueOf(alarmMap.get("CODE")), String.valueOf(alarmMap.get("DESCRIPTION")));
	    }
	    
	    list = maDbListDAO.findDbList6(maDbListDTO, resultMap, user);
	    
	    return list;
	}
}
