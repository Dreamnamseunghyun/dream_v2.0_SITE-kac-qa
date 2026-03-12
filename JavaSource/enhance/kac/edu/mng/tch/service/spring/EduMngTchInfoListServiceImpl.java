package enhance.kac.edu.mng.tch.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.tch.dao.EduMngTchInfoListDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;
import enhance.kac.edu.mng.tch.service.EduMngTchInfoListService;

/**
 * 교관관리 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduMngTchInfoListServiceTarget"
 * @spring.txbn id="eduMngTchInfoListService"
 * @spring.property name="eduMngTchInfoListDAO" ref="eduMngTchInfoListDAO"
 */
public class EduMngTchInfoListServiceImpl implements EduMngTchInfoListService
{
    private EduMngTchInfoListDAO eduMngTchInfoListDAO=null;
    
    public EduMngTchInfoListDAO getEduMngTchInfoListDAO()
    {
        return eduMngTchInfoListDAO;
    }

    public void setEduMngTchInfoListDAO(EduMngTchInfoListDAO eduMngTchInfoListDAO)
    {
        this.eduMngTchInfoListDAO = eduMngTchInfoListDAO;
    }

    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduMngTchInfoListDAO.findList(eduMngTchCommonDTO, eduMngTchInfoCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                //교관관리
                result = result + eduMngTchInfoListDAO.deleteList(id,compNo);
            }
        }

        return result;
    }

    public String findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO, User user)
    {
        return eduMngTchInfoListDAO.findTotalCount(eduMngTchCommonDTO, eduMngTchInfoCommonDTO, user);
    }
}
