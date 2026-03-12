package dream.work.pm.past.dao;

import java.util.List;

import common.bean.User;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;

/**
 * WorkPmiPastDInsPoint Page - List DAO
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointListDAO.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 *
 */
public interface WorkPmiPastDInsPointListDAO
{
    public List findList(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception;
    public String findTotalCount(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception;
}
