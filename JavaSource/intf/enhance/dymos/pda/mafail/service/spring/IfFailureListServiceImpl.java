package intf.enhance.dymos.pda.mafail.service.spring;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.mafail.dao.IfFailureListDAO;
import intf.enhance.dymos.pda.mafail.service.IfFailureListService;


/**
 * 고장코드 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="ifFailureListServiceTarget"
 * @spring.txbn id="ifFailureListService"
 * @spring.property name="ifFailureListDAO" ref="ifFailureListDAO"
 */
public class IfFailureListServiceImpl implements IfFailureListService
{
    private IfFailureListDAO ifFailureListDAO = null;

    public IfFailureListDAO getIfFailureListDAO() 
    {
		return ifFailureListDAO;
	}

	public void setIfFailureListDAO(IfFailureListDAO ifFailureListDAO) 
	{
		this.ifFailureListDAO = ifFailureListDAO;
	}

	public List findList(Map map)
    {      
        return ifFailureListDAO.findList(map);
    }

    public List findStatusList(Map map)
    {
        return ifFailureListDAO.findStatusList(map);
    }

    public List findWoTypeList(Map map)
    {
        return ifFailureListDAO.findWoTypeList(map);
    }

    public List findShiftTypeList(Map map)
    {
        return ifFailureListDAO.findShiftTypeList(map);
    }
    
    public List findEqLocList(Map map)
    {
    	return ifFailureListDAO.findEqLocList(map);
    }
    public List findEqCtgTypeList(Map map)
    {
    	return ifFailureListDAO.findEqCtgTypeList(map);
    }
}

