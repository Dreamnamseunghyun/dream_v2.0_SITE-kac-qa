package dream.work.pm.past.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsDetailDTO;

/**
 * WorkPmiPastDIns Page - Detail DAO
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsDetailDAO.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 *
 */
public interface WorkPmiPastDInsDetailDAO extends BaseJdbcDaoSupportIntf       
{
    public WorkPmiPastDInsDetailDTO findDetail(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception;
}
