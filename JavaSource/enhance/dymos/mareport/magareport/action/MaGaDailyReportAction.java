package enhance.dymos.mareport.magareport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mareport.magareport.form.MaGaDailyReportForm;

/**
 * ga 레포트  action
 * 
 * @author kim2107
 * @version $Id: MaGaDailyReportAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maGaDailyReport" name="maGaDailyReportForm"
 *                input="/enhance/dymos/mareport/magareport/maGaDailyReport.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maGaDailyReport" path="/enhance/dymos/mareport/magareport/maGaDailyReport.jsp"
 *                        redirect="false"
 */
public class MaGaDailyReportAction extends AuthAction
{
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaGaDailyReportForm maGaDailyReportForm = (MaGaDailyReportForm) form;
        
        switch (maGaDailyReportForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.findForward("maGaDailyReport");
                break;
        }
        return returnActionForward;
    }
    
}