package enhance.dymos.mareport.maslovakreport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mareport.maslovakreport.form.MaSlovakReportForm;

/**
 * 슬로박 레포트  action
 * 
 * @author kim2107
 * @version $Id: MaSlovakReportAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maSlovakReport" name="maSlovakReportForm"
 *                input="/enhance/dymos/mareport/maslovakreport/maSlovakReport.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maSlovakReport" path="/enhance/dymos/mareport/maslovakreport/maSlovakReport.jsp"
 *                        redirect="false"
 */
public class MaSlovakReportAction extends AuthAction
{
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaSlovakReportForm maSlovakReportForm = (MaSlovakReportForm) form;
        
        switch (maSlovakReportForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.findForward("maSlovakReport");
                break;
        }
        return returnActionForward;
    }
    
}