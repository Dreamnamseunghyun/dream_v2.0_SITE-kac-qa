package enhance.kac.edu.mng.tool.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.tool.dao.EduMngToolListDAO;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;
import enhance.kac.edu.mng.tool.service.EduMngToolListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngToolListServiceTarget"
 * @spring.txbn id="eduMngToolListService"
 * @spring.property name="eduMngToolListDAO" ref="eduMngToolListDAO"
 */
public class EduMngToolListServiceImpl implements EduMngToolListService
{
    private EduMngToolListDAO eduMngToolListDAO=null;
    
    public EduMngToolListDAO getEduMngToolListDAO()
    {
        return eduMngToolListDAO;
    }

    public void setEduMngToolListDAO(EduMngToolListDAO eduMngToolListDAO)
    {
        this.eduMngToolListDAO = eduMngToolListDAO;
    }

    public List findList(EduMngToolCommonDTO eduMngToolCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduMngToolListDAO.findList(eduMngToolCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduMngToolListDAO.deleteList(id,compNo);
            }
        }
        return result;
    }

    public String findTotalCount(EduMngToolCommonDTO eduMngToolCommonDTO, User user)
    {
        return eduMngToolListDAO.findTotalCount(eduMngToolCommonDTO, user);
    }
}
