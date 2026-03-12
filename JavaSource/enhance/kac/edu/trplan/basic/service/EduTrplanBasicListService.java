package enhance.kac.edu.trplan.basic.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;

/**
 * 초기교육훈련  - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrplanBasicListService
{     
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param eduTrplanBasicCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findList(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO,User user) throws RemoteException, ServiceException;
   
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @param eduTrplanBasicCommonDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO,User user);
}
