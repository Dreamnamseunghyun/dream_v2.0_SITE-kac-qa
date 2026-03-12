package intf.enhance.dymos.pda.maemp.service.spring;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.maemp.dao.IfEmpListDAO;
import intf.enhance.dymos.pda.maemp.dto.IfEmpCommonDTO;
import intf.enhance.dymos.pda.maemp.service.IfEmpListService;

/**
 * 사원 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="ifEmpListServiceTarget"
 * @spring.txbn id="ifEmpListService"
 * @spring.property name="ifEmpListDAO" ref="ifEmpListDAO"
 */
public class IfEmpListServiceImpl implements IfEmpListService
{
    private IfEmpListDAO ifEmpListDAO = null;

    public IfEmpListDAO getIfEmpListDAO() 
    {
		return ifEmpListDAO;
	}

	public void setIfEmpListDAO(IfEmpListDAO ifEmpListDAO) 
	{
		this.ifEmpListDAO = ifEmpListDAO;
	}

	public List findWkCtrList(Map map)
    {      
        return ifEmpListDAO.findWkCtrList(map);
    }
	public List findDeptList(Map map)
	{      
		return ifEmpListDAO.findDeptList(map);
	}
	public List findEmpList(Map map)
	{      
		return ifEmpListDAO.findEmpList(map);
	}
}

