package enhance.kac.bd.safety.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;

/**
 * 안전컨설팅 - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface KacBdSafetyListService
{     
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param kacBdSafetyCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findSafetyList(KacBdSafetyCommonDTO kacBdSafetyCommonDTO,User user) throws RemoteException, ServiceException;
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
     * @param kacBdSafetyCommonDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(KacBdSafetyCommonDTO kacBdSafetyCommonDTO,User user);
}
