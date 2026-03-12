package enhance.kac.edu.work.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.work.dao.EduUserWorkListDAO;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.service.EduUserWorkListService;

/**
 * 개인별근무표 목록 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserWorkListServiceTarget"
 * @spring.txbn id="eduUserWorkListService"
 * @spring.property name="eduUserWorkListDAO" ref="eduUserWorkListDAO"
 */
public class EduUserWorkListServiceImpl implements EduUserWorkListService
{
    //개인별근무표 목록 DAO
    private EduUserWorkListDAO eduUserWorkListDAO = null;
    
    public EduUserWorkListDAO getEduUserWorkListDAO()
    {
        return eduUserWorkListDAO;
    }

    public void setEduUserWorkListDAO(EduUserWorkListDAO eduUserWorkListDAO)
    {
        this.eduUserWorkListDAO = eduUserWorkListDAO;
    }

    public List findList(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user) throws RemoteException, ServiceException
    {
        return eduUserWorkListDAO.findList(eduUserWorkCommonDTO, user);
    }

    public String findTotalCount(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user)
    {
        return eduUserWorkListDAO.findTotalCount(eduUserWorkCommonDTO, user);
    }

    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
              //시설종류를 한번만 저장하도록 수정하여 사용하지 않음.
//                result = result + eduUserWorkListDAO.deleteDailyEqTypeList(id,compNo);
                result = result + eduUserWorkListDAO.deleteDailyList(id,compNo);
                result = result + eduUserWorkListDAO.deleteList(id,compNo);
            }
        }
        
        return result;
    }
}
