package dream.work.list.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.work.list.dto.WorkListRecListDTO;

/**
 * 유지보수-투입부품-재활용 - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface WorkListRecListService
{     
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @param workListRecListDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findPtIssList(WorkListRecListDTO workListRecListDTO,User user) throws RemoteException, ServiceException;

    public int deleteKey(String[] deleteRows,User user);

	/**
	 * 재활용자재 입력
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param workListRecListDTO
	 */
	public void insertList(WorkListRecListDTO workListRecListDTO);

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
	public String findTotalCount(WorkListRecListDTO workListRecListDTO,User user);

}
