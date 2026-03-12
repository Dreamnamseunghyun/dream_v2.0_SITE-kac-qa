package enhance.kac.edu.mng.tch.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.tch.dao.EduMngTchListDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.service.EduMngTchListService;

/**
 * 교관관리 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduMngTchListServiceTarget"
 * @spring.txbn id="eduMngTchListService"
 * @spring.property name="eduMngTchListDAO" ref="eduMngTchListDAO"
 */
public class EduMngTchListServiceImpl implements EduMngTchListService
{
    //교관관리DAO
    private EduMngTchListDAO eduMngTchListDAO=null;
    
    public EduMngTchListDAO getEduMngTchListDAO()
    {
        return eduMngTchListDAO;
    }
    public void setEduMngTchListDAO(EduMngTchListDAO eduMngTchListDAO)
    {
        this.eduMngTchListDAO = eduMngTchListDAO;
    }
    
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, User user) throws RemoteException, ServiceException
    {
       return eduMngTchListDAO.findList(eduMngTchCommonDTO, user);
    }

    public String findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, User user)
    {
        return eduMngTchListDAO.findTotalCount(eduMngTchCommonDTO, user);
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + eduMngTchListDAO.deleteList(id,compNo);
            }
        return result;
    }
}
