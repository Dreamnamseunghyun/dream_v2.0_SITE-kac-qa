package enhance.kac.edu.course.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseContListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.service.EduCourseContListService;

/**
 * 교육훈련과정 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduCourseContListServiceTarget"
 * @spring.txbn id="eduCourseContListService"
 * @spring.property name="eduCourseContListDAO" ref="eduCourseContListDAO"
 */
public class EduCourseContListServiceImpl implements EduCourseContListService
{

    //교육훈련과정DAO
    private EduCourseContListDAO eduCourseContListDAO=null;
    public EduCourseContListDAO getEduCourseContListDAO()
    {
        return eduCourseContListDAO;
    }


    public void setEduCourseContListDAO(EduCourseContListDAO eduCourseContListDAO)
    {
        this.eduCourseContListDAO = eduCourseContListDAO;
    }


    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user) throws RemoteException, ServiceException
    {


        return eduCourseContListDAO.findList(eduCourseCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                
                //교육훈련과정
                result = result + eduCourseContListDAO.deleteList(id,compNo);
            }
        }


        return result;
    }


   

    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        return eduCourseContListDAO.findTotalCount(eduCourseCommonDTO, user);
    }



}

