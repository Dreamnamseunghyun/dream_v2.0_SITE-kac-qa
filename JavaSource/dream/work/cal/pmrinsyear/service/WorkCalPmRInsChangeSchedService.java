package dream.work.cal.pmrinsyear.service;

import common.bean.User;
import dream.work.cal.pmrinsyear.form.WorkCalPmRInsChangeSchedForm;

/**
 * 점검일정 변경 service
 * @author  kim21017
 * @version $Id: WorkCalPmRInsChangeSchedService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkCalPmRInsChangeSchedService
{
    /**
     * Create Schedule
     * @author kim21017
     * @version $Id: WorkCalPmRInsChangeSchedService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     *
     * @param createRows
     * @param user
     * @return int
     * @throws Exception
     */
    public int changeSched(WorkCalPmRInsChangeSchedForm workCalPmRInsChangeSchedForm, User user) throws Exception;
}
