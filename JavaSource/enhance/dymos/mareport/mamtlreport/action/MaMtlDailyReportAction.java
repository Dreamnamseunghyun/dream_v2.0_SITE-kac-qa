package enhance.dymos.mareport.mamtlreport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mareport.mamtlreport.form.MaMtlDailyReportForm;

/**
 * 몬테레이 레포트  action
 * 
 * @author kim2107
 * @version $Id: MaMtlDailyReportAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maMtlDailyReport" name="maMtlDailyReportForm"
 *                input="/enhance/dymos/mareport/mamtlreport/maMtlDailyReport.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMtlDailyReport" path="/enhance/dymos/mareport/mamtlreport/maMtlDailyReport.jsp"
 *                        redirect="false"
 */
public class MaMtlDailyReportAction extends AuthAction
{
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMtlDailyReportForm maMtlDailyReportForm = (MaMtlDailyReportForm) form;
        
        switch (maMtlDailyReportForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.findForward("maMtlDailyReport");
                break;
        }
        return returnActionForward;
    }
    
}