package enhance.kac.bd.mng.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;

/**
 * 장애보고 - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface KacBdListService
{     
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param kacBdCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findBdList(KacBdCommonDTO kacBdCommonDTO,User user) throws RemoteException, ServiceException;

    public int deleteKey(String[] deleteRows,String compNo);


    public String findTotalCount(KacBdCommonDTO kacBdCommonDTO,User user);
}
