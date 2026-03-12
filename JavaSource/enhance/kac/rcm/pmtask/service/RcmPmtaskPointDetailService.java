package enhance.kac.rcm.pmtask.service;

import common.bean.User;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointDetailDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;

/**
 * RCM 예방업무적용 - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface RcmPmtaskPointDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param rcmPmtaskPointListDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public RcmPmtaskPointDetailDTO findDetail(RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User loginUser)throws Exception;
    
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param rcmPmtaskPointDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int updateDetail(RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO, User loginUser) throws Exception;
}
