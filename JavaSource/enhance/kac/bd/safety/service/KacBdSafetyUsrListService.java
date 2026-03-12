package enhance.kac.bd.safety.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;

/**
 * 안전컨설팅 - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface KacBdSafetyUsrListService
{     
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param kacBdSafetyUsrCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findSafetyList(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO,User user) throws RemoteException, ServiceException;
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param deleteRows
     * @param compNo
     * @since   1.0
     * 
     * @return 조회 결과 
     */
    public int deleteKey(String[] deleteRows,String compNo);

    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param kacBdSafetyUsrCommonDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     */
    public String findTotalCount(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO,User user);
}
