package enhance.kac.edu.mng.prof.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.prof.dao.EduMngProfListDAO;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;
import enhance.kac.edu.mng.prof.service.EduMngProfListService;

/**
 * 교수목록 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduMngProfListServiceTarget"
 * @spring.txbn id="eduMngProfListService"
 * @spring.property name="eduMngProfListDAO" ref="eduMngProfListDAO"
 */
public class EduMngProfListServiceImpl implements EduMngProfListService
{

    //교수목록DAO
    private EduMngProfListDAO eduMngProfListDAO=null;
    public EduMngProfListDAO getEduMngProfListDAO()
    {
        return eduMngProfListDAO;
    }


    public void setEduMngProfListDAO(EduMngProfListDAO eduMngProfListDAO)
    {
        this.eduMngProfListDAO = eduMngProfListDAO;
    }


    public List findList(EduMngProfCommonDTO eduMngProfCommonDTO, User user) throws RemoteException, ServiceException
    {


        return eduMngProfListDAO.findList(eduMngProfCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                //교수목록
                result = result + eduMngProfListDAO.deleteList(id,compNo);
            }
        }


        return result;
    }


   

    public String findTotalCount(EduMngProfCommonDTO eduMngProfCommonDTO, User user)
    {
        return eduMngProfListDAO.findTotalCount(eduMngProfCommonDTO, user);
    }



}

