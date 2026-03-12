package enhance.dymos.mareport.mabzreport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mareport.mabzreport.form.MaBzReportForm;

/**
 * 몬테레이 레포트  action
 * 
 * @author kim2107
 * @version $Id: MaBzReportAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maBzReport" name="maBzReportForm"
 *                input="/enhance/dymos/mareport/mabzreport/maBzReport.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBzReport" path="/enhance/dymos/mareport/mabzreport/maBzReport.jsp"
 *                        redirect="false"
 */
public class MaBzReportAction extends AuthAction
{
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaBzReportForm maBzReportForm = (MaBzReportForm) form;
        
        switch (maBzReportForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.findForward("maBzReport");
                break;
        }
        return returnActionForward;
    }
    
}