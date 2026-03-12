package intf.enhance.dymos.pda.mawkgrp.service.spring;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.mawkgrp.dao.IfWkCtrListDAO;
import intf.enhance.dymos.pda.mawkgrp.service.IfWkCtrListService;

/**
 * 보전부서 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 *
 * @spring.bean id="ifWkCtrListServiceTarget"
 * @spring.txbn id="ifWkCtrListService"
 * @spring.property name="ifWkCtrListDAO" ref="ifWkCtrListDAO"
 */
public class IfWkCtrListServiceImpl implements IfWkCtrListService
{
    private IfWkCtrListDAO ifWkCtrListDAO = null;

    public IfWkCtrListDAO getIfWkCtrListDAO()
    {
		return ifWkCtrListDAO;
	}

	public void setIfWkCtrListDAO(IfWkCtrListDAO ifWkCtrListDAO)
	{
		this.ifWkCtrListDAO = ifWkCtrListDAO;
	}

	public List findWkCtrList(Map map)
    {
        List list = ifWkCtrListDAO.findWkCtrList(map);

        return list;
    }
}

