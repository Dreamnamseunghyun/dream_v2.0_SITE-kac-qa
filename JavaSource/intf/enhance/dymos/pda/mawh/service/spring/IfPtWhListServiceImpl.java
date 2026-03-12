package intf.enhance.dymos.pda.mawh.service.spring;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.mawh.dao.IfPtWhListDAO;
import intf.enhance.dymos.pda.mawh.service.IfPtWhListService;

/**
 * 부품창고 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="ifPtWhListServiceTarget"
 * @spring.txbn id="ifPtWhListService"
 * @spring.property name="ifPtWhListDAO" ref="ifPtWhListDAO"
 */
public class IfPtWhListServiceImpl implements IfPtWhListService
{
    private IfPtWhListDAO ifPtWhListDAO = null;

    public IfPtWhListDAO getIfPtWhListDAO() 
    {
		return ifPtWhListDAO;
	}

	public void setIfPtWhListDAO(IfPtWhListDAO ifPtWhListDAO) 
	{
		this.ifPtWhListDAO = ifPtWhListDAO;
	}

    public List findPtWhList(Map map)
    {      
        return ifPtWhListDAO.findPtWhList(map);
    }

}

