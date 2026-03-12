package dream.part.iss.wo.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.part.iss.wo.dto.PartIssWoRecListDTO;

/**
 * 자재출고확정 - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface PartIssWoRecListService
{     
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @param partIssWoRecListDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findPtIssList(PartIssWoRecListDTO partIssWoRecListDTO,User user) throws RemoteException, ServiceException;

    public int deleteKey(String[] deleteRows);

	/**
	 * 재활용자재 입력
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param partIssWoRecListDTO
	 */
	public void insertList(PartIssWoRecListDTO partIssWoRecListDTO);

	/**
	 * Update Status
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param valueOf
	 * @param string
	 */
	public void updateStatus(String stockId, String status);


}
