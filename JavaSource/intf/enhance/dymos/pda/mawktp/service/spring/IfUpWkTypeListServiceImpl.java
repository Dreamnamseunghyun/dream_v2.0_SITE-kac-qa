package intf.enhance.dymos.pda.mawktp.service.spring;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.mawktp.dao.IfUpWkTypeListDAO;
import intf.enhance.dymos.pda.mawktp.service.IfUpWkTypeListService;

/**
 * 보전부서 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 *
 * @spring.bean id="ifUpWkTypeListServiceTarget"
 * @spring.txbn id="ifUpWkTypeListService"
 * @spring.property name="ifUpWkTypeListDAO" ref="ifUpWkTypeListDAO"
 */
public class IfUpWkTypeListServiceImpl implements IfUpWkTypeListService
{
    private IfUpWkTypeListDAO ifUpWkTypeListDAO = null;

   

	public IfUpWkTypeListDAO getIfUpWkTypeListDAO() {
		return ifUpWkTypeListDAO;
	}



	public void setIfUpWkTypeListDAO(IfUpWkTypeListDAO ifUpWkTypeListDAO) {
		this.ifUpWkTypeListDAO = ifUpWkTypeListDAO;
	}



	public List findUpWkTypeList(Map map)
    {
        List list = ifUpWkTypeListDAO.findUpWkTypeList(map);

        return list;
    }
}

