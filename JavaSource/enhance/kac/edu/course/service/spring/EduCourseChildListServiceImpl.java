package enhance.kac.edu.course.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseChildListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.service.EduCourseChildListService;

/**
 * 교육훈련과정 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduCourseChildListServiceTarget"
 * @spring.txbn id="eduCourseChildListService"
 * @spring.property name="eduCourseChildListDAO" ref="eduCourseChildListDAO"
 */
public class EduCourseChildListServiceImpl implements EduCourseChildListService
{

    //교육훈련과정DAO
    private EduCourseChildListDAO eduCourseChildListDAO=null;
    public EduCourseChildListDAO getEduCourseChildListDAO()
    {
        return eduCourseChildListDAO;
    }


    public void setEduCourseChildListDAO(EduCourseChildListDAO eduCourseChildListDAO)
    {
        this.eduCourseChildListDAO = eduCourseChildListDAO;
    }


    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user) throws RemoteException, ServiceException
    {


        return eduCourseChildListDAO.findList(eduCourseCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                
                //교육훈련과정
                result = result + eduCourseChildListDAO.deleteList(id,compNo);
            }
        }


        return result;
    }


   

    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        return eduCourseChildListDAO.findTotalCount(eduCourseCommonDTO, user);
    }



}

