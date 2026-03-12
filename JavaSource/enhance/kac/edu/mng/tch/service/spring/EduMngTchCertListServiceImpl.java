package enhance.kac.edu.mng.tch.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.tch.dao.EduMngTchCertListDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCertCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.service.EduMngTchCertListService;

/**
 * 교관관리 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduMngTchCertListServiceTarget"
 * @spring.txbn id="eduMngTchCertListService"
 * @spring.property name="eduMngTchCertListDAO" ref="eduMngTchCertListDAO"
 */
public class EduMngTchCertListServiceImpl implements EduMngTchCertListService
{
    private EduMngTchCertListDAO eduMngTchCertListDAO=null;
    
    public EduMngTchCertListDAO getEduMngTchCertListDAO()
    {
        return eduMngTchCertListDAO;
    }

    public void setEduMngTchCertListDAO(EduMngTchCertListDAO eduMngTchCertListDAO)
    {
        this.eduMngTchCertListDAO = eduMngTchCertListDAO;
    }

    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchCertCommonDTO eduMngTchCertCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduMngTchCertListDAO.findList(eduMngTchCommonDTO, eduMngTchCertCommonDTO, user);
    }

    public String findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchCertCommonDTO eduMngTchCertCommonDTO, User user)
    {
        return eduMngTchCertListDAO.findTotalCount(eduMngTchCommonDTO, eduMngTchCertCommonDTO, user);
    }
}
