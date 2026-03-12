package enhance.dymos.mareport.mamtlreport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mareport.mamtlreport.form.MaMtlReportForm;

/**
 * 몬테레이 레포트  action
 * 
 * @author kim2107
 * @version $Id: MaMtlReportAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maMtlReport" name="maMtlReportForm"
 *                input="/enhance/dymos/mareport/mamtlreport/maMtlReport.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMtlReport" path="/enhance/dymos/mareport/mamtlreport/maMtlReport.jsp"
 *                        redirect="false"
 */
public class MaMtlReportAction extends AuthAction
{
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMtlReportForm maMtlReportForm = (MaMtlReportForm) form;
        
        switch (maMtlReportForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.findForward("maMtlReport");
                break;
        }
        return returnActionForward;
    }
    
}