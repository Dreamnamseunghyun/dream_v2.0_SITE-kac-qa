package dream.mgr.dtchange.service;

import java.util.List;

import common.bean.User;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;


/**
 * Audit Trail service
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface MgrDtChangeListService
{     
    /**
     *  grid find
     * @author  youngjoo38
     * @version $Id$
     * @param mgrDtChangeListDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user);    
    
    public String findTotalCount(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user) throws Exception;
}
