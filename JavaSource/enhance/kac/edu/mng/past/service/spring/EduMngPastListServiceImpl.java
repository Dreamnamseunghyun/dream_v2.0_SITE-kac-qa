package enhance.kac.edu.mng.past.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.past.dao.EduMngPastListDAO;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;
import enhance.kac.edu.mng.past.service.EduMngPastListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngPastListServiceTarget"
 * @spring.txbn id="eduMngPastListService"
 * @spring.property name="eduMngPastListDAO" ref="eduMngPastListDAO"
 */
public class EduMngPastListServiceImpl implements EduMngPastListService
{
    private EduMngPastListDAO eduMngPastListDAO=null;
    
    public EduMngPastListDAO getEduMngPastListDAO()
    {
        return eduMngPastListDAO;
    }

    public void setEduMngPastListDAO(EduMngPastListDAO eduMngPastListDAO)
    {
        this.eduMngPastListDAO = eduMngPastListDAO;
    }

    public List findList(EduMngPastCommonDTO eduMngPastCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduMngPastListDAO.findList(eduMngPastCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduMngPastListDAO.deleteList(id,compNo);
            }
        }
        return result;
    }

    public String findTotalCount(EduMngPastCommonDTO eduMngPastCommonDTO, User user)
    {
        return eduMngPastListDAO.findTotalCount(eduMngPastCommonDTO, user);
    }
}
