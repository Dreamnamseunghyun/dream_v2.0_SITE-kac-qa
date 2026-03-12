package dream.pers.appreq.service.spring;

import common.bean.User;

import dream.pers.appreq.dao.AppReqPrcDetailDAO;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcDetailDTO;
import dream.pers.appreq.service.AppReqPrcDetailService;

/**
 * 결제요청내역 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: AppReqPrcDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="appReqPrcDetailServiceTarget"
 * @spring.txbn id="appReqPrcDetailService"
 * @spring.property name="appReqPrcDetailDAO" ref="appReqPrcDetailDAO"
 */
public class AppReqPrcDetailServiceImpl implements AppReqPrcDetailService
{
    private AppReqPrcDetailDAO appReqPrcDetailDAO = null;
    
    public AppReqPrcDetailDAO getAppReqPrcDetailDAO() {
		return appReqPrcDetailDAO;
	}

	public void setAppReqPrcDetailDAO(AppReqPrcDetailDAO appReqPrcDetailDAO) {
		this.appReqPrcDetailDAO = appReqPrcDetailDAO;
	}

	public AppReqPrcDetailDTO findDetail(AppReqPrcCommonDTO appReqPrcCommonDTO, User user) throws Exception
    {
        return appReqPrcDetailDAO.findDetail(appReqPrcCommonDTO, user);
    }
}
