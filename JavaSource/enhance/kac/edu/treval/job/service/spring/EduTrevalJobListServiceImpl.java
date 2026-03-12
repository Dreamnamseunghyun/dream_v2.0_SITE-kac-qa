package enhance.kac.edu.treval.job.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.treval.job.dao.EduTrevalJobListDAO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.service.EduTrevalJobListService;

/**
 * 직무교육훈련실기 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduTrevalJobListServiceTarget"
 * @spring.txbn id="eduTrevalJobListService"
 * @spring.property name="eduTrevalJobListDAO" ref="eduTrevalJobListDAO"
 */
public class EduTrevalJobListServiceImpl implements EduTrevalJobListService
{
    private EduTrevalJobListDAO eduTrevalJobListDAO=null;

    public EduTrevalJobListDAO getEduTrevalJobListDAO()
    {
        return eduTrevalJobListDAO;
    }

    public void setEduTrevalJobListDAO(EduTrevalJobListDAO eduTrevalJobListDAO)
    {
        this.eduTrevalJobListDAO = eduTrevalJobListDAO;
    }

    public List findList(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduTrevalJobListDAO.findList(eduTrevalJobCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                //직무교육훈련실기
                result = result + eduTrevalJobListDAO.deleteList(id,compNo);
            }
        }
        return result;
    }

    public String findTotalCount(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user)
    {
        return eduTrevalJobListDAO.findTotalCount(eduTrevalJobCommonDTO, user);
    }
}
