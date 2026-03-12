package dream.part.stk.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.MaPtStckPutDateListDTO;

/**
 * service
 * @author  euna0207
 * @version $Id:$
 * @since   1.0
 */
public interface MaPtStckPutDateListService
{     
    /**
     * grid find
     * @author  euna0207
     * @version $Id:$
     * @param maPtStckPutDateListDTO
     * @since   1.0
     * 
     * @return findList
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findRecList(MaPtStckPutDateListDTO maPtStckPutDateListDTO,MaPtStckDetailDTO maPtStckDetailDTO,User user) throws RemoteException, ServiceException;

    public String findTotalCount(MaPtStckPutDateListDTO maPtStckPutDateListDTO,MaPtStckDetailDTO maPtStckDetailDTO,User user);
    
}
