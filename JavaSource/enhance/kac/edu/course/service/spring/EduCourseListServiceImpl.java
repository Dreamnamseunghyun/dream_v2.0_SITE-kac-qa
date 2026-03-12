package enhance.kac.edu.course.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.service.EduCourseListService;

/**
 * 교육훈련과정 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduCourseListServiceTarget"
 * @spring.txbn id="eduCourseListService"
 * @spring.property name="eduCourseListDAO" ref="eduCourseListDAO"
 */
public class EduCourseListServiceImpl implements EduCourseListService
{

    //교육훈련과정DAO
    private EduCourseListDAO eduCourseListDAO=null;
    public EduCourseListDAO getEduCourseListDAO()
    {
        return eduCourseListDAO;
    }


    public void setEduCourseListDAO(EduCourseListDAO eduCourseListDAO)
    {
        this.eduCourseListDAO = eduCourseListDAO;
    }


    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user) throws RemoteException, ServiceException
    {


        return eduCourseListDAO.findList(eduCourseCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                //입교,자격증,설비,교범
                result =result + eduCourseListDAO.deleteCont(id, compNo);
                result =result + eduCourseListDAO.deleteChild(id, compNo);
                result =result + eduCourseListDAO.deleteCerti(id, compNo);
                result =result + eduCourseListDAO.deleteEq(id, compNo);
                result =result + eduCourseListDAO.deleteManual(id, compNo);
                
                //교육훈련과정
                result = result + eduCourseListDAO.deleteList(id,compNo);
            }
        }


        return result;
    }


   

    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        return eduCourseListDAO.findTotalCount(eduCourseCommonDTO, user);
    }



}

