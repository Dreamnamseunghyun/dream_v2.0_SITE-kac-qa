package enhance.dymos.mareport.maczechreport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mareport.maczechreport.form.MaCzechReportForm;

/**
 * 체코 레포트  action
 * 
 * @author kim2107
 * @version $Id: MaCzechReportAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maCzechReport" name="maCzechReportForm"
 *                input="/enhance/dymos/mareport/maczechreport/maCzechReport.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maCzechReport" path="/enhance/dymos/mareport/maczechreport/maCzechReport.jsp"
 *                        redirect="false"
 */
public class MaCzechReportAction extends AuthAction
{
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaCzechReportForm maCzechReportForm = (MaCzechReportForm) form;
        
        switch (maCzechReportForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.findForward("maCzechReport");
                break;
        }
        return returnActionForward;
    }
    
}