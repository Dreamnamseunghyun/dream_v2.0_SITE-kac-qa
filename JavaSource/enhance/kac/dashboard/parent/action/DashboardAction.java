package enhance.kac.dashboard.parent.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.dashboard.parent.form.DashboardForm;

/**
 * 대시보드 부모창 Action
 * 
 * @author kim21017
 * @version $Id: DashboardAction.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/dashboard" name="dashboardForm"
 *                input="/enhance/kac/dashboard/parent/dashboard.jsp" scope="request"
 *                validate="false"
 */

public class DashboardAction extends AuthAction
{
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        DashboardForm dashboardForm = (DashboardForm) form;
        
        switch (dashboardForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
}
