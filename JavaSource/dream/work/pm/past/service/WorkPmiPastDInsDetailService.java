package dream.work.pm.past.service;

import common.bean.User;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsDetailDTO;

/**
 * WorkPmiPastDIns Page - Detail Service
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsDetailService.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 */
public interface WorkPmiPastDInsDetailService
{
    public WorkPmiPastDInsDetailDTO findDetail(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception;
}
