package intf.enhance.dymos.pda.masyscd.service.spring;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.masyscd.dao.IfSysCodeListDAO;
import intf.enhance.dymos.pda.masyscd.service.IfSysCodeListService;


/**
 * 고장코드 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="ifSysCodeListServiceTarget"
 * @spring.txbn id="ifSysCodeListService"
 * @spring.property name="ifSysCodeListDAO" ref="ifSysCodeListDAO"
 */
public class IfSysCodeListServiceImpl implements IfSysCodeListService
{
    private IfSysCodeListDAO ifSysCodeListDAO = null;

    public IfSysCodeListDAO getIfSysCodeListDAO() 
    {
		return ifSysCodeListDAO;
	}

	public void setIfSysCodeListDAO(IfSysCodeListDAO ifSysCodeListDAO) 
	{
		this.ifSysCodeListDAO = ifSysCodeListDAO;
	}

    public List findStatusList(Map map)
    {
        return ifSysCodeListDAO.findStatusList(map);
    }

    public List findWoTypeList(Map map)
    {
        return ifSysCodeListDAO.findWoTypeList(map);
    }

    public List findShiftTypeList(Map map)
    {
        return ifSysCodeListDAO.findShiftTypeList(map);
    }
    
    public List findEqCtgTypeList(Map map)
    {
    	return ifSysCodeListDAO.findEqCtgTypeList(map);
    }
    
    public List findEqMoldLocList(Map map)
    {
    	return ifSysCodeListDAO.findEqMoldLocList(map);
    }
}

