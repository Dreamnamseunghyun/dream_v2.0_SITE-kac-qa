package dream.part.stk.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.PartStkRecListDTO;

/**
 * service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface PartStkRecListService
{     
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @param partStkRecListDTO
     * @since   1.0
     * 
     * @return findList
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findRecList(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO,User user) throws RemoteException, ServiceException;

    public String findTotalCount(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO,User user);
    
}
