package enhance.kac.edu.course.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseCertiListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.service.EduCourseCertiListService;

/**
 * 교육훈련과정 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduCourseCertiListServiceTarget"
 * @spring.txbn id="eduCourseCertiListService"
 * @spring.property name="eduCourseCertiListDAO" ref="eduCourseCertiListDAO"
 */
public class EduCourseCertiListServiceImpl implements EduCourseCertiListService
{

    //교육훈련과정DAO
    private EduCourseCertiListDAO eduCourseCertiListDAO=null;
    public EduCourseCertiListDAO getEduCourseCertiListDAO()
    {
        return eduCourseCertiListDAO;
    }


    public void setEduCourseCertiListDAO(EduCourseCertiListDAO eduCourseCertiListDAO)
    {
        this.eduCourseCertiListDAO = eduCourseCertiListDAO;
    }


    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user) throws RemoteException, ServiceException
    {


        return eduCourseCertiListDAO.findList(eduCourseCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                
                //교육훈련과정
                result = result + eduCourseCertiListDAO.deleteList(id,compNo);
            }
        }


        return result;
    }


    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        return eduCourseCertiListDAO.findTotalCount(eduCourseCommonDTO, user);
    }



}

