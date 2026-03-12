package enhance.kac.edu.course.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseEqListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.service.EduCourseEqListService;

/**
 * 교육훈련과정 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduCourseEqListServiceTarget"
 * @spring.txbn id="eduCourseEqListService"
 * @spring.property name="eduCourseEqListDAO" ref="eduCourseEqListDAO"
 */
public class EduCourseEqListServiceImpl implements EduCourseEqListService
{

    //교육훈련과정DAO
    private EduCourseEqListDAO eduCourseEqListDAO=null;
    public EduCourseEqListDAO getEduCourseEqListDAO()
    {
        return eduCourseEqListDAO;
    }


    public void setEduCourseEqListDAO(EduCourseEqListDAO eduCourseEqListDAO)
    {
        this.eduCourseEqListDAO = eduCourseEqListDAO;
    }


    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user) throws RemoteException, ServiceException
    {


        return eduCourseEqListDAO.findList(eduCourseCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                
                //교육훈련과정
                result = result + eduCourseEqListDAO.deleteList(id,compNo);
            }
        }


        return result;
    }


   

    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        return eduCourseEqListDAO.findTotalCount(eduCourseCommonDTO, user);
    }



}

