package dream.work.cal.pmrinsyear.service;

import common.bean.User;
import dream.work.cal.pmrinsyear.form.WorkCalPmFInsCreateForm;

/**
 * 비행점검 일정생성 POP service
 * @author  kim21017
 * @version $Id: WorkCalPmFInsCreateService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkCalPmFInsCreateService
{
    /**
     * Create Schedule
     * @author kim21017
     * @version $Id: WorkCalPmFInsCreateService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     *
     * @param createRows
     * @param user
     * @return int
     * @throws Exception
     */
    public String[] createSched(WorkCalPmFInsCreateForm workCalPmFInsCreateForm, User user) throws Exception;
}
