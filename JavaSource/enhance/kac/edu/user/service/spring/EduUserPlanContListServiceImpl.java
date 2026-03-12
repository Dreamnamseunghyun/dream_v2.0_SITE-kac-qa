package enhance.kac.edu.user.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.user.dao.EduUserPlanContListDAO;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.service.EduUserPlanContListService;

/**
 * 개인별훈련교과목 목록 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserPlanContListServiceTarget"
 * @spring.txbn id="eduUserPlanContListService"
 * @spring.property name="eduUserPlanContListDAO" ref="eduUserPlanContListDAO"
 */
public class EduUserPlanContListServiceImpl implements EduUserPlanContListService
{
    //개인별훈련계획 목록 DAO
    private EduUserPlanContListDAO eduUserPlanContListDAO = null;
    
    public EduUserPlanContListDAO getEduUserPlanContListDAO()
    {
        return eduUserPlanContListDAO;
    }

    public void setEduUserPlanContListDAO(EduUserPlanContListDAO eduUserPlanContListDAO)
    {
        this.eduUserPlanContListDAO = eduUserPlanContListDAO;
    }

    public List findList(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduUserPlanContListDAO.findList(eduUserPlanCommonDTO, user);
    }

    public String findTotalCount(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user)
    {
        return eduUserPlanContListDAO.findTotalCount(eduUserPlanCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduUserPlanContListDAO.deleteList(id,compNo);
            }
        }
        
        return result;
    }
}
