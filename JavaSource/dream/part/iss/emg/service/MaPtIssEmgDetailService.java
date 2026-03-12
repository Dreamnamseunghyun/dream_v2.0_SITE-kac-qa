package dream.part.iss.emg.service;

import java.rmi.RemoteException;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.part.iss.emg.dto.MaPtIssEmgCommonDTO;
import dream.part.iss.emg.dto.MaPtIssEmgDetailDTO;


/**
 * 긴급출고 - 상세 service
 * 
 * @author ssong
 * @version $Id:$
 * @since 1.0
 */
public interface MaPtIssEmgDetailService
{    
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public MaPtIssEmgDetailDTO findDetail(MaPtIssEmgCommonDTO maPtIssEmgCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO, User loginUser) throws Exception;

    /**
     * 자재출고처리
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgDetailDTO
     * @param user
     * @return 
     * @throws ServiceException 
     * @throws RemoteException 
     */
    public void issueComp(MaPtIssEmgDetailDTO maPtIssEmgDetailDTO, User user) throws RemoteException, ServiceException;



}
