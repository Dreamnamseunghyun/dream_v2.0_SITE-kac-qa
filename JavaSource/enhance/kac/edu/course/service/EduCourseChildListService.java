package enhance.kac.edu.course.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정 - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduCourseChildListService
{     
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param eduCourseChildCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findList(EduCourseCommonDTO eduCourseCommonDTO,User user) throws RemoteException, ServiceException;
    /**
     * 삭제
     * @author  hyosung
     * @version $Id:$
     * @param deleteRows
     * @param compNo
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public int deleteKey(String[] deleteRows,String compNo);

    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @param eduCourseChildCommonDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO,User user);
}
