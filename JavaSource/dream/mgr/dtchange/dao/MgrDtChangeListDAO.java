package dream.mgr.dtchange.dao;

import java.util.List;

import common.bean.User;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;


/**
 * Audit Trail DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface MgrDtChangeListDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param mgrDtChangeListDTO
     * @return List
     */
    public List findList(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user);
 
    public String findTotalCount(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user) throws Exception;
}