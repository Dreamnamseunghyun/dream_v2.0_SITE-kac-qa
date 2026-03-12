package dream.mgr.dtchange.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeDetailDTO;

/**
 * 상세 dao
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 */
public interface MgrDtChangeDetailDAO extends BaseJdbcDaoSupportIntf
{
	/**
     * Detail 조희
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