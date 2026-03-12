package dream.pers.appreq.service.spring;

import java.util.List;

import common.bean.User;

import dream.pers.appreq.dao.AppReqPrcLineListDAO;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcLineListDTO;
import dream.pers.appreq.service.AppReqPrcLineListService;

/**
 * 결재요청목록 결재선 목록 serviceimpl
 * @author kim21017
 * @version $Id: AppReqPrcLineListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="appReqPrcLineListServiceTarget"
 * @spring.txbn id="appReqPrcLineListService"
 * @spring.property name="appReqPrcLineListDAO" ref="appReqPrcLineListDAO"
 */
public class AppReqPrcLineListServiceImpl implements AppReqPrcLineListService
{
    private AppReqPrcLineListDAO appReqPrcLineListDAO = null;

    public AppReqPrcLineListDAO getAppReqPrcLineListDAO() {
		return appReqPrcLineListDAO;
	}
	public void setAppReqPrcLineListDAO(AppReqPrcLineListDAO appReqPrcLineListDAO) {
		this.appReqPrcLineListDAO = appReqPrcLineListDAO;
	}
	
	public List findList(AppReqPrcCommonDTO appReqPrcCommonDTO, AppReqPrcLineListDTO appReqPrcLineListDTO, User user)
    {      
        return appReqPrcLineListDAO.findList(appReqPrcCommonDTO, appReqPrcLineListDTO, user);
    }
}

