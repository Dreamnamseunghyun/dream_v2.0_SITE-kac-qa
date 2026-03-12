package dream.mgr.at.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.mgr.at.dto.MgrAtCommonDTO;
import dream.mgr.at.dto.MgrAtDetailDTO;

/**
 * 상세 dao
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 */
public interface MgrAtDetailDAO extends BaseJdbcDaoSupportIntf
{
	/**
     * Detail 조희
     * @author youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param mgrAtDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public MgrAtDetailDTO findDetail(MgrAtCommonDTO mgrAtCommonDTO, User user) throws Exception;
}