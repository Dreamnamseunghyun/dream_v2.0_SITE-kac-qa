package dream.policy.android.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import dream.policy.android.form.PolicyAndroidForm;

/**
 * 안드로이드 정책 Action
 * 
 * @author kim21017
 * @version $Id: PolicyAndroidAction.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/policyAndroid" name="policyAndroidForm"
 *                input="/dream/policy/android/policyAndroid.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="policyAndroid" path="/dream/policy/android/policyAndroid.jsp"
 *                        redirect="false"
 */

public class PolicyAndroidAction extends SuperAuthAction
{
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        PolicyAndroidForm policyAndroidForm = (PolicyAndroidForm) form;
        
        switch (policyAndroidForm.getStrutsAction())
        {
            default:
                returnActionForward = mapping.findForward("policyAndroid");
                break;
        }
        return returnActionForward;
    }
}
