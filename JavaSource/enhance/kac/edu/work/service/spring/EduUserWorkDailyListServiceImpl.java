package enhance.kac.edu.work.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.work.dao.EduUserWorkDailyListDAO;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.service.EduUserWorkDailyListService;

/**
 * 개인별근무표일정 목록 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserWorkDailyListServiceTarget"
 * @spring.txbn id="eduUserWorkDailyListService"
 * @spring.property name="eduUserWorkDailyListDAO" ref="eduUserWorkDailyListDAO"
 */
public class EduUserWorkDailyListServiceImpl implements EduUserWorkDailyListService
{
    //개인별훈련계획 목록 DAO
    private EduUserWorkDailyListDAO eduUserWorkDailyListDAO = null;
    
    public EduUserWorkDailyListDAO getEduUserWorkDailyListDAO()
    {
        return eduUserWorkDailyListDAO;
    }

    public void setEduUserWorkDailyListDAO(EduUserWorkDailyListDAO eduUserWorkDailyListDAO)
    {
        this.eduUserWorkDailyListDAO = eduUserWorkDailyListDAO;
    }

    public List findList(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduUserWorkDailyListDAO.findList(eduUserWorkCommonDTO, user);
    }

    public String findTotalCount(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user)
    {
        return eduUserWorkDailyListDAO.findTotalCount(eduUserWorkCommonDTO, user);
    }
}
