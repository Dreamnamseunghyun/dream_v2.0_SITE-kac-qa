package dream.part.iss.wo.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;

/**
 * 자재출고확정 - 목록 service
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface MaPtIssListService
{     
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @param maPtIssCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findPtIssList(MaPtIssCommonDTO maPtIssCommonDTO,User user) throws RemoteException, ServiceException;

    public int deleteKey(String[] deleteRows, String[] deleteRowsExt);


    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @param maPtIssCommonDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(MaPtIssCommonDTO maPtIssCommonDTO,User user);
}
