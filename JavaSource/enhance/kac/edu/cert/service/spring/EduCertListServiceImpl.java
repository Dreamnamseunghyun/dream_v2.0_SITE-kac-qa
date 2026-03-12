package enhance.kac.edu.cert.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.cert.dao.EduCertListDAO;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;
import enhance.kac.edu.cert.service.EduCertListService;

/**
 * 자격증마스터 목록 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduCertListServiceTarget"
 * @spring.txbn id="eduCertListService"
 * @spring.property name="eduCertListDAO" ref="eduCertListDAO"
 */
public class EduCertListServiceImpl implements EduCertListService
{
    //자격증마스터 목록 DAO
    private EduCertListDAO eduCertListDAO = null;
    
    public EduCertListDAO getEduCertListDAO()
    {
        return eduCertListDAO;
    }

    public void setEduCertListDAO(EduCertListDAO eduCertListDAO)
    {
        this.eduCertListDAO = eduCertListDAO;
    }

    public List findList(EduCertCommonDTO eduCertCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduCertListDAO.findList(eduCertCommonDTO, user);
    }

    public String findTotalCount(EduCertCommonDTO eduCertCommonDTO, User user)
    {
        return eduCertListDAO.findTotalCount(eduCertCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduCertListDAO.deleteList(id,compNo);
            }
        }
        
        return result;
    }
}
