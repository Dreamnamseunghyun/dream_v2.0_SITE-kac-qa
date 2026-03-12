package enhance.dymos.mareport.mabzreport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mareport.mabzreport.form.MaBzDailyReportForm;

/**
 * 몬테레이 레포트  action
 * 
 * @author kim2107
 * @version $Id: MaBzDailyReportAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maBzDailyReport" name="maBzDailyReportForm"
 *                input="/enhance/dymos/mareport/mabzreport/maBzDailyReport.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBzDailyReport" path="/enhance/dymos/mareport/mabzreport/maBzDailyReport.jsp"
 *                        redirect="false"
 */
public class MaBzDailyReportAction extends AuthAction
{
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaBzDailyReportForm maBzDailyReportForm = (MaBzDailyReportForm) form;
        
        switch (maBzDailyReportForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.findForward("maBzDailyReport");
                break;
        }
        return returnActionForward;
    }
    
}