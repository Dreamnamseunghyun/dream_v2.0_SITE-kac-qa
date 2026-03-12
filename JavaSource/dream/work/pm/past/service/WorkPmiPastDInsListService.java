package dream.work.pm.past.service;

import java.util.List;

import common.bean.User;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;

/**
 * WorkPmiPastDIns Page - List Service
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsListService.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 */
public interface WorkPmiPastDInsListService
{
    public List findList(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception;
    public String findTotalCount(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception;
}
