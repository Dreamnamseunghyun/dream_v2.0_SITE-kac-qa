package dream.work.cal.pmrinsyear.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.work.cal.pmrinsyear.form.WorkCalPmRInsChangeSchedForm;
import dream.work.cal.pmrinsyear.service.WorkCalPmRInsChangeSchedService;

/**
 * 점검일정 변경 action
 * @author  kim21017
 * @version $Id: WorkCalPmRInsChangeSchedAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workCalPmRInsChangeSched" name="workCalPmRInsChangeSchedForm"
 *                input="/dream/work/cal/pmfinsyear/workCalPmRInsChangeSched.jsp" scope="request"
 *                validate="false"
 */
public class WorkCalPmRInsChangeSchedAction extends SuperAuthAction
{
    /** 일정변경 */
    public static final int WORK_CAL_PM_RINS_CHANGE		= 1001;

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkCalPmRInsChangeSchedForm workCalPmRInsChangeSchedForm = (WorkCalPmRInsChangeSchedForm) form;

        switch (workCalPmRInsChangeSchedForm.getStrutsAction())
        {
            case WorkCalPmRInsChangeSchedAction.WORK_CAL_PM_RINS_CHANGE:
            	changeSched(request, workCalPmRInsChangeSchedForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    /**
     * Create Schedule
     * @author  kim21017
     * @version $Id: WorkCalPmRInsChangeSchedAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     *
     * @param request
     * @param workCalPmRInsChangeSchedForm
     */
    private void changeSched(HttpServletRequest request, WorkCalPmRInsChangeSchedForm workCalPmRInsChangeSchedForm) throws Exception
    {
    	WorkCalPmRInsChangeSchedService workCalPmRInsChangeSchedService = (WorkCalPmRInsChangeSchedService) getBean("workCalPmRInsChangeSchedService");

    	workCalPmRInsChangeSchedService.changeSched(workCalPmRInsChangeSchedForm, getUser(request));

    	setAjaxStatus(request);
    }
}
