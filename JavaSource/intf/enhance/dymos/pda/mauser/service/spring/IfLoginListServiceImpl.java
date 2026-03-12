package intf.enhance.dymos.pda.mauser.service.spring;

import intf.enhance.dymos.pda.mauser.dao.IfLoginListDAO;
import intf.enhance.dymos.pda.mauser.service.IfLoginListService;

import java.util.Map;

import org.json.simple.parser.ParseException;

/**
 * 작업결과 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: IfWoResultMstrListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="ifLoginListServiceTarget"
 * @spring.txbn id="ifLoginListService"
 * @spring.property name="ifLoginListDAO" ref="ifLoginListDAO"
 */
public class IfLoginListServiceImpl implements IfLoginListService
{
    private IfLoginListDAO ifLoginListDAO = null;

    

    public IfLoginListDAO getIfLoginListDAO() {
		return ifLoginListDAO;
	}


	public void setIfLoginListDAO(IfLoginListDAO ifLoginListDAO) {
		this.ifLoginListDAO = ifLoginListDAO;
	}


	public int saveLoginLog(Map map)
    {
    	return ifLoginListDAO.saveLoginLog(map);
    }

    
    
}

