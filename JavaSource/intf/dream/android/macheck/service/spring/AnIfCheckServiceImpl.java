package intf.dream.android.macheck.service.spring;

import java.util.List;
import java.util.Map;

import intf.dream.android.macheck.dao.AnIfCheckDAO;
import intf.dream.android.macheck.service.AnIfCheckService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anIfCheckServiceTarget"
 * @spring.txbn id="anIfCheckService"
 * @spring.property name="anIfCheckDAO" ref="anIfCheckDAO"
 */
public class AnIfCheckServiceImpl implements AnIfCheckService
{
    private AnIfCheckDAO anIfCheckDAO = null;

	public AnIfCheckDAO getAnIfCheckDAO() {
		return anIfCheckDAO;
	}
	public void setAnIfCheckDAO(AnIfCheckDAO anIfCheckDAO) {
		this.anIfCheckDAO = anIfCheckDAO;
	}
	
	public List deviceCheck(Map map)
	{      
		return anIfCheckDAO.deviceCheck(map);
	}
	public List skinCheck(Map map)
	{      
		return anIfCheckDAO.skinCheck(map);
	}
	public List versionCheck(Map map)
	{      
		return anIfCheckDAO.versionCheck(map);
	}
}

