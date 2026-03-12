package enhance.kac.edu.trplan.routine.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;

/**
 * 정기교육훈련  - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrplanRoutineListService
{     
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param eduTrplanRoutineCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findList(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO,User user) throws RemoteException, ServiceException;
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @param eduTrplanRoutineCommonDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO,User user);
}
