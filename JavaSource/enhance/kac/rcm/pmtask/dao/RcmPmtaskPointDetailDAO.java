package enhance.kac.rcm.pmtask.dao;

import common.bean.User;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointDetailDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;

/**
 * RCM 예방업무적용 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 */
public interface RcmPmtaskPointDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param rcmPmtaskPointCommonDTO
     * @param loginUser
     * @return
     */
    public RcmPmtaskPointDetailDTO findDetail(RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User loginUser);

    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmPmtaskPointDetailDTO
     * @return
     */
    public int updateDetail(RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO, User loginUser);
}