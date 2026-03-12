package enhance.kac.edu.trplan.basic.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import org.apache.commons.collections.iterators.IteratorEnumeration;

import common.bean.User;
import enhance.kac.edu.trplan.basic.dao.EduTrplanBasicListDAO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicDetailDTO;
import enhance.kac.edu.trplan.basic.service.EduTrplanBasicListService;

/**
 * 초기교육훈련 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanBasicListServiceTarget"
 * @spring.txbn id="eduTrplanBasicListService"
 * @spring.property name="eduTrplanBasicListDAO" ref="eduTrplanBasicListDAO"
 */
public class EduTrplanBasicListServiceImpl implements EduTrplanBasicListService
{

    //초기교육훈련DAO
    private EduTrplanBasicListDAO eduTrplanBasicListDAO=null;
    public EduTrplanBasicListDAO getEduTrplanBasicListDAO()
    {
        return eduTrplanBasicListDAO;
    }


    public void setEduTrplanBasicListDAO(EduTrplanBasicListDAO eduTrplanBasicListDAO)
    {
        this.eduTrplanBasicListDAO = eduTrplanBasicListDAO;
    }


    public List findList(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduTrplanBasicListDAO.findList(eduTrplanBasicCommonDTO, user);
    }


    public String findTotalCount(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user)
    {
        return eduTrplanBasicListDAO.findTotalCount(eduTrplanBasicCommonDTO, user);
    }
}

