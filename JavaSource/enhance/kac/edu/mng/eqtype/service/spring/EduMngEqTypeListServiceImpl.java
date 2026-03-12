package enhance.kac.edu.mng.eqtype.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.eqtype.dao.EduMngEqTypeListDAO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;
import enhance.kac.edu.mng.eqtype.service.EduMngEqTypeListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngEqTypeListServiceTarget"
 * @spring.txbn id="eduMngEqTypeListService"
 * @spring.property name="eduMngEqTypeListDAO" ref="eduMngEqTypeListDAO"
 */
public class EduMngEqTypeListServiceImpl implements EduMngEqTypeListService
{
    private EduMngEqTypeListDAO eduMngEqTypeListDAO=null;
    
    public EduMngEqTypeListDAO getEduMngEqTypeListDAO()
    {
        return eduMngEqTypeListDAO;
    }

    public void setEduMngEqTypeListDAO(EduMngEqTypeListDAO eduMngEqTypeListDAO)
    {
        this.eduMngEqTypeListDAO = eduMngEqTypeListDAO;
    }

    public List findList(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduMngEqTypeListDAO.findList(eduMngEqTypeCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduMngEqTypeListDAO.deleteList(id,compNo);
            }
        }
        return result;
    }

    public String findTotalCount(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user)
    {
        return eduMngEqTypeListDAO.findTotalCount(eduMngEqTypeCommonDTO, user);
    }
}
