package intf.enhance.dymos.pda.mauser.action;


import intf.enhance.dymos.pda.mauser.dto.IfLoginCommonDTO;
import intf.enhance.dymos.pda.mauser.form.IfLoginListForm;
import intf.enhance.dymos.pda.mauser.service.IfLoginListService;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.json.simple.parser.ParseException;

import common.struts.IfAuthAction;

/**
 * 작업결과 - 목록 action
 * @author  kim21017
 * @version $Id: IfWoResultMstrListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/ifLoginList" name="ifLoginListForm"
 *                input="/enhance/dymos/pda//mauser/ifLoginList.jsp" scope="request"
 *                validate="false"
 */
public class IfLoginListAction extends IfAuthAction
{
    /** 로그인 로그 */
    public static final String LOGIN_USER_LIST 	= "LOGINUSER_SND";
    
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfLoginListForm ifLoginListForm = (IfLoginListForm) form;
        
        //DTO 세팅
        ifLoginListForm.setIfLoginCommonDTO((IfLoginCommonDTO)makeDTO(request, IfLoginCommonDTO.class));
        
        switch (ifLoginListForm.getServiceName())
        {
            case IfLoginListAction.LOGIN_USER_LIST:
            	saveLoginLog(request, ifLoginListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }


    private void saveLoginLog(HttpServletRequest request, IfLoginListForm ifLoginListForm,HttpServletResponse response) throws IOException, ParseException
    {
    	IfLoginListService ifLoginListService = (IfLoginListService) getBean("ifLoginListService");        

    	Map map = getMapData(request);
        int qty = ifLoginListService.saveLoginLog(map);
        
        setMessage(response, "","OK");
        
    }

}
