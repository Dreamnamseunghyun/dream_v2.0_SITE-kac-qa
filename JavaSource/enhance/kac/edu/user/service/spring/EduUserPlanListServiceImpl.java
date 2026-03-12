package enhance.kac.edu.user.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.user.dao.EduUserPlanListDAO;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.service.EduUserPlanListService;

/**
 * 개인별훈련계획 목록 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserPlanListServiceTarget"
 * @spring.txbn id="eduUserPlanListService"
 * @spring.property name="eduUserPlanListDAO" ref="eduUserPlanListDAO"
 */
public class EduUserPlanListServiceImpl implements EduUserPlanListService
{
    //개인별훈련계획 목록 DAO
    private EduUserPlanListDAO eduUserPlanListDAO = null;
    
    public EduUserPlanListDAO getEduUserPlanListDAO()
    {
        return eduUserPlanListDAO;
    }

    public void setEduUserPlanListDAO(EduUserPlanListDAO eduUserPlanListDAO)
    {
        this.eduUserPlanListDAO = eduUserPlanListDAO;
    }

    public List findList(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduUserPlanListDAO.findList(eduUserPlanCommonDTO, user);
    }

    public String findTotalCount(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user)
    {
        return eduUserPlanListDAO.findTotalCount(eduUserPlanCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduUserPlanListDAO.deleteList(id,compNo);
            }
        }
        
        return result;
    }
}
