package dream.pers.appreq.service.spring;

import java.util.List;

import common.bean.User;
import dream.pers.appreq.dao.AppReqPrcListDAO;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.service.AppReqPrcListService;

/**
 * 결제요청내역 목록 serviceimpl
 * @author kim21017
 * @version $Id: AppReqPrcListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="appReqPrcListServiceTarget"
 * @spring.txbn id="appReqPrcListService"
 * @spring.property name="appReqPrcListDAO" ref="appReqPrcListDAO"
 */
public class AppReqPrcListServiceImpl implements AppReqPrcListService
{
    private AppReqPrcListDAO appReqPrcListDAO = null;

    public AppReqPrcListDAO getAppReqPrcListDAO() {
		return appReqPrcListDAO;
	}

	public void setAppReqPrcListDAO(AppReqPrcListDAO appReqPrcListDAO) {
		this.appReqPrcListDAO = appReqPrcListDAO;
	}

	public List findApprList(AppReqPrcCommonDTO appReqPrcCommonDTO, User user)
    {      
        return appReqPrcListDAO.findApprList(appReqPrcCommonDTO, user);
    }
	public String findTotalCount(AppReqPrcCommonDTO appReqPrcCommonDTO,User user)
    {
        return appReqPrcListDAO.findTotalCount(appReqPrcCommonDTO, user);
    }
}

