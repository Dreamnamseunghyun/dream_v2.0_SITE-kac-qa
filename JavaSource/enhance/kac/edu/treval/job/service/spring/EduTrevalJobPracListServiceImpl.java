package enhance.kac.edu.treval.job.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.treval.job.dao.EduTrevalJobPracListDAO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;
import enhance.kac.edu.treval.job.service.EduTrevalJobPracListService;

/**
 * 직무교육훈련실기 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduTrevalJobPracListServiceTarget"
 * @spring.txbn id="eduTrevalJobPracListService"
 * @spring.property name="eduTrevalJobPracListDAO" ref="eduTrevalJobPracListDAO"
 */
public class EduTrevalJobPracListServiceImpl implements EduTrevalJobPracListService
{
    private EduTrevalJobPracListDAO eduTrevalJobPracListDAO=null;
    
    public EduTrevalJobPracListDAO getEduTrevalJobPracListDAO()
    {
        return eduTrevalJobPracListDAO;
    }

    public void setEduTrevalJobPracListDAO(EduTrevalJobPracListDAO eduTrevalJobPracListDAO)
    {
        this.eduTrevalJobPracListDAO = eduTrevalJobPracListDAO;
    }

    public List findList(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduTrevalJobPracListDAO.findList(eduTrevalJobCommonDTO, eduTrevalJobPracCommonDTO, user);
    }

    public String findTotalCount(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO, User user)
    {
        return eduTrevalJobPracListDAO.findTotalCount(eduTrevalJobCommonDTO, eduTrevalJobPracCommonDTO, user);
    }
    
    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduTrevalJobPracListDAO.deleteList(id,compNo);
            }
        }
        return result;
    }
}
