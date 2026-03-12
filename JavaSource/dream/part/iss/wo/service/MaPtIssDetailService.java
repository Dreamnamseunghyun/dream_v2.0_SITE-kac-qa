package dream.part.iss.wo.service;

import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;

import javax.xml.rpc.ServiceException;

import com.sap.conn.jco.JCoException;

import common.bean.User;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import dream.part.rec.dto.MaPtRecDetailDTO;


/**
 * 자재출고확정 - 상세 service
 * 
 * @author ssong
 * @version $Id:$
 * @since 1.0
 */
public interface MaPtIssDetailService
{    
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public MaPtIssDetailDTO findDetail(MaPtIssCommonDTO maPtIssCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser) throws Exception;
 
    /**
     * detail update
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser) throws Exception;

    /**
     * 자재출고처리
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @param user
     * @return 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws JCoException 
     */
    public List<Map> issuePart(MaPtIssDetailDTO maPtIssDetailDTO, User user) throws RemoteException, ServiceException, JCoException;

    /**
     * 출고 취소
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @param user
     * @return 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws JCoException 
     */
    public List<Map> cancelIssuePart(MaPtIssDetailDTO maPtIssDetailDTO, User user) throws RemoteException, ServiceException, JCoException;

    
    
    /**
     * valid No
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     * @throws Exception
     */
    public String validSerialCount(MaPtIssDetailDTO maPtIssDetailDTO) throws Exception;

	public String getStockQty(MaPtIssDetailDTO maPtIssDetailDTO, User user);
    
    
}
