package intf.kac.app.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.kac.app.dto.IntfAppDTO;
import intf.kac.app.form.IntfAppForm;
import intf.kac.app.service.IntfAppService;

/**
 * 일일작업 - 목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/intfApp" name="intfAppForm"
 *                input="/enhance/dymos/mawo/madaily/intfApp.jsp" scope="request"
 *                validate="false"
 */
public class IntfAppAction extends AuthAction
{
    /** Create 선택 Popup */
    public static final int INTF_APP_REQ      = 1001;

    public static final int INTF_MAIL_REQ      = 1002;
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IntfAppForm intfAppForm = (IntfAppForm) form;
        
        switch (intfAppForm.getStrutsAction())
        {
            case IntfAppAction.INTF_APP_REQ:
            	intfAppReq(request, intfAppForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case IntfAppAction.INTF_MAIL_REQ:
                intfMailReq(request, intfAppForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void intfAppReq(HttpServletRequest request, IntfAppForm intfAppForm) throws Exception
    {
        IntfAppService intfAppService = (IntfAppService) getBean("intfAppService");        

        IntfAppDTO intftAppDTO = intfAppForm.getIntfAppDTO();
        
        intftAppDTO.setCompNo(getUser(request).getCompNo());
        
        String result[]= intfAppService.xmlMake(intftAppDTO, getUser(request));
        //System.out.println(result+"제대로 결과받음?");
        setAjaxDesc(request, result);
    }
    
    private void intfMailReq(HttpServletRequest request, IntfAppForm intfAppForm) throws Exception
    {
        IntfAppService intfAppService = (IntfAppService) getBean("intfAppService");        

        IntfAppDTO intftAppDTO = intfAppForm.getIntfAppDTO();
        
        intftAppDTO.setCompNo(getUser(request).getCompNo());
        
        String result[]= intfAppService.mailReq(intftAppDTO, getUser(request));
        //System.out.println(result+"제대로 결과받음?");
        setAjaxDesc(request, result);
    }
}
