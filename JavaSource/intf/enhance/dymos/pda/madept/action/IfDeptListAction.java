package intf.enhance.dymos.pda.madept.action;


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
import intf.enhance.dymos.pda.madept.dto.IfDeptCommonDTO;
import intf.enhance.dymos.pda.madept.form.IfDeptListForm;
import intf.enhance.dymos.pda.madept.service.IfDeptListService;

/**
 * 보전부서 - 목록 action
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/ifDeptList" name="ifDeptListForm"
 *                input="/enhance/dymos/pda/madept/ifDeptList.jsp" scope="request"
 *                validate="false"
 */
public class IfDeptListAction extends IfAuthAction
{
    /** 조회 */
    public static final String DEPT_LIST_FIND = "DEPT_SND";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfDeptListForm ifDeptListForm = (IfDeptListForm) form;
        
        switch (ifDeptListForm.getServiceName())
        {
            case IfDeptListAction.DEPT_LIST_FIND:
                findList(request, response, ifDeptListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param ifDeptListForm
     * @throws ParseException 
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, IfDeptListForm ifDeptListForm) throws IOException, ParseException
    {
    	IfDeptListService ifDeptListService = (IfDeptListService) getBean("ifDeptListService");        

    	Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifDeptListService.findDeptList(map);

        super.makeJsonResult(resultList, request, response);
    }

}
