package dream.mgr.calc.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import common.struts.SuperAuthAction;

/**
 * Working Calendar - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/mgrCalc" name="mgrCalcForm"
 *                input="/dream/mgr/calc/mgrCalc.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="mgrCalc" path="/dream/mgr/calc/mgrCalc.jsp"
 *                        redirect="false"
 */
public class MgrCalcAction extends SuperAuthAction
{

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        
        returnActionForward = mapping.getInputForward();


        return returnActionForward;
    }

    
}
