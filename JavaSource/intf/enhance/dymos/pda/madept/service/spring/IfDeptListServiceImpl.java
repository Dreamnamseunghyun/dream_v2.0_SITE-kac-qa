package intf.enhance.dymos.pda.madept.service.spring;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.madept.dao.IfDeptListDAO;
import intf.enhance.dymos.pda.madept.dto.IfDeptCommonDTO;
import intf.enhance.dymos.pda.madept.service.IfDeptListService;

/**
 * 보전부서 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="ifDeptListServiceTarget"
 * @spring.txbn id="ifDeptListService"
 * @spring.property name="ifDeptListDAO" ref="ifDeptListDAO"
 */
public class IfDeptListServiceImpl implements IfDeptListService
{
    private IfDeptListDAO ifDeptListDAO = null;

    public IfDeptListDAO getIfDeptListDAO() 
    {
		return ifDeptListDAO;
	}

	public void setIfDeptListDAO(IfDeptListDAO ifDeptListDAO) 
	{
		this.ifDeptListDAO = ifDeptListDAO;
	}

	public List findDeptList(Map map)
    {      
        List list = ifDeptListDAO.findDeptList(map);
        
        return list;
    }
}

