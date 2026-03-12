package dream.work.pm.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.work.pm.list.dto.MaPmPlanPopupDTO;
import dream.work.pm.list.form.MaPmPlanPopupForm;
import dream.work.pm.list.service.MaPmPlanPopupService;

/**
 * 설비종류 - 상세 action
 * 
 * @author jung7126
 * @version $Id:maPmPlanPopupAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maPmPlanPopup" name="maPmPlanPopupForm"
 *                input="/dream/work/pm/list/maPmPlanPopup.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maPmFInsPlanPopup" name="maPmPlanPopupForm"
 *                input="/dream/work/pm/list/maPmFInsPlanPopup.jsp" scope="request"
 *                validate="false"
 */
public class MaPmPlanPopupAction extends SuperAuthAction
{
    /** 일정추가 */
    public static final int PM_EVENT_INSERT 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaPmPlanPopupForm maPmPlanPopupForm = (MaPmPlanPopupForm) form;
        
        switch (maPmPlanPopupForm.getStrutsAction())
        {
            case MaPmPlanPopupAction.PM_EVENT_INSERT:
                // 페이지 조회
                eventInsert(maPmPlanPopupForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * Event Insert
     * @author  kim21017
     * @version $Id: MaPmMstrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailForm
     * @param request
     */
    private void eventInsert(MaPmPlanPopupForm maPmPlanPopupForm, HttpServletRequest request) throws Exception
    {
        MaPmPlanPopupService maPmPlanPopupService = (MaPmPlanPopupService) getBean("maPmPlanPopupService");
        MaPmPlanPopupDTO maPmPlanPopupDTO=maPmPlanPopupForm.getMaPmPlanPopupDTO();
        
        maPmPlanPopupService.insertPminsSched(maPmPlanPopupDTO,getUser(request));
        setAjaxStatus(request);
    }
}