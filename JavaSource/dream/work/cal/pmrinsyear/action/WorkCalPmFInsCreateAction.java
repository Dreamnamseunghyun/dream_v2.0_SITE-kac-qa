package dream.work.cal.pmrinsyear.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.work.cal.pmrinsyear.form.WorkCalPmFInsCreateForm;
import dream.work.cal.pmrinsyear.service.WorkCalPmFInsCreateService;

/**
 * 비행점검 일정생성 POP action
 * @author  kim21017
 * @version $Id: WorkCalPmFInsCreateAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workCalPmFInsCreate" name="workCalPmFInsCreateForm"
 *                input="/dream/work/cal/pmfinsyear/workCalPmFInsCreate.jsp" scope="request"
 *                validate="false"
 */
public class WorkCalPmFInsCreateAction extends SuperAuthAction
{
    /** 일정생성 */
    public static final int WORK_CAL_PM_FINS_CREATE		= 1001;

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkCalPmFInsCreateForm workCalPmFInsCreateForm = (WorkCalPmFInsCreateForm) form;

        switch (workCalPmFInsCreateForm.getStrutsAction())
        {
            case WorkCalPmFInsCreateAction.WORK_CAL_PM_FINS_CREATE:
            	createSched(request, workCalPmFInsCreateForm);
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
     * @version $Id: WorkCalPmFInsCreateAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     *
     * @param request
     * @param workCalPmFInsCreateForm
     */
    private void createSched(HttpServletRequest request, WorkCalPmFInsCreateForm workCalPmFInsCreateForm) throws Exception
    {
    	WorkCalPmFInsCreateService workCalPmFInsCreateService = (WorkCalPmFInsCreateService) getBean("workCalPmFInsCreateService");

    	String[] isValid = workCalPmFInsCreateService.createSched(workCalPmFInsCreateForm, getUser(request));

    	setAjaxDesc(request, isValid);
    }
}
