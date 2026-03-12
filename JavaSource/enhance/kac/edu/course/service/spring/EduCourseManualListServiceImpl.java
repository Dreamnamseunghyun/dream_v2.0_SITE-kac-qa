package enhance.kac.edu.course.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.course.dao.EduCourseManualListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.service.EduCourseManualListService;

/**
 * 교육훈련과정 - 목록 serviceimpl
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="eduCourseManualListServiceTarget"
 * @spring.txbn id="eduCourseManualListService"
 * @spring.property name="eduCourseManualListDAO" ref="eduCourseManualListDAO"
 */
public class EduCourseManualListServiceImpl implements EduCourseManualListService
{

    //교육훈련과정DAO
    private EduCourseManualListDAO eduCourseManualListDAO=null;
    public EduCourseManualListDAO getEduCourseManualListDAO()
    {
        return eduCourseManualListDAO;
    }


    public void setEduCourseManualListDAO(EduCourseManualListDAO eduCourseManualListDAO)
    {
        this.eduCourseManualListDAO = eduCourseManualListDAO;
    }


    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user) throws RemoteException, ServiceException
    {


        return eduCourseManualListDAO.findList(eduCourseCommonDTO, user);
    }


    public int deleteKey(String[] deleteRows,String compNo)
    {
        int result = 0;
     
        if(!deleteRows.equals(null)){
            for(String id : deleteRows)
            {
                //결재문서 삭제 
                result=result + eduCourseManualListDAO.deleteApp(id, compNo);
                //교육훈련과정
                result = result + eduCourseManualListDAO.deleteList(id,compNo);
            }
        }


        return result;
    }


   

    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        return eduCourseManualListDAO.findTotalCount(eduCourseCommonDTO, user);
    }



}

