package enhance.dymos.mawo.madaily.service.spring;

import java.util.List;

import common.bean.User;
import enhance.dymos.mawo.madaily.dao.MaWoDailyWoListDAO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.service.MaWoDailyWoListService;

/**
 * 작업 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoDailyWoListServiceTarget"
 * @spring.txbn id="maWoDailyWoListService"
 * @spring.property name="maWoDailyWoListDAO" ref="maWoDailyWoListDAO"
 */
public class MaWoDailyWoListServiceImpl implements MaWoDailyWoListService
{
    private MaWoDailyWoListDAO maWoDailyWoListDAO = null;

    public MaWoDailyWoListDAO getMaWoDailyWoListDAO() 
    {
        return maWoDailyWoListDAO;
    }

    public void setMaWoDailyWoListDAO(MaWoDailyWoListDAO maWoDailyWoListDAO) 
    {
        this.maWoDailyWoListDAO = maWoDailyWoListDAO;
    }

    public List findList(MaWoDailyCommonDTO maWoDailyCommonDTO, User user)
    {      
        return maWoDailyWoListDAO.findList(maWoDailyCommonDTO, user);
    }

}