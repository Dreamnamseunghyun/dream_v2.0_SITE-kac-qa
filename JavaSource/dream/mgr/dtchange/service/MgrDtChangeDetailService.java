package dream.mgr.dtchange.service;

import common.bean.User;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeDetailDTO;

/**
 * 상세 service
 * 
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 */
public interface MgrDtChangeDetailService
{   
	/**
     * find detail
     * @author youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param mgrDtChangeDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public MgrDtChangeDetailDTO findDetail(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user) throws Exception;
}
