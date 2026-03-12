package intf.enhance.dymos.pda.maemp.action;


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
import intf.enhance.dymos.pda.maemp.dto.IfEmpCommonDTO;
import intf.enhance.dymos.pda.maemp.form.IfEmpListForm;
import intf.enhance.dymos.pda.maemp.service.IfEmpListService;

/**
 * 사원 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/ifEmpList" name="ifEmpListForm"
 *                input="/enhance/dymos/pda/maemp/ifEmpList.jsp" scope="request"
 *                validate="false"
 */
public class IfEmpListAction extends IfAuthAction
{
    /** 조회 */
    public static final String EMP_LIST_FIND   = "EMP_SND";
    
    public static final String WKCTR_LIST_FIND = "WKCTR_SND";

    //삭제해야됨.
    public static final String DEPT_LIST_FIND = "DEPT_SND";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfEmpListForm ifEmpListForm = (IfEmpListForm) form;
        
        switch (ifEmpListForm.getServiceName())
        {
            case IfEmpListAction.EMP_LIST_FIND:
                findList(request, response, ifEmpListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
                
            case IfEmpListAction.WKCTR_LIST_FIND:
            	findWkCtrList(request, response, ifEmpListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            	
            case IfEmpListAction.DEPT_LIST_FIND:
            	findDeptList(request, response, ifEmpListForm);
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
     * @param ifEmpListForm
     * @throws ParseException 
     * @throws Exception
     */
    private void findWkCtrList(HttpServletRequest request, HttpServletResponse response, IfEmpListForm ifEmpListForm)  throws IOException, ParseException
    {
    	IfEmpListService ifEmpListService = (IfEmpListService) getBean("ifEmpListService");        

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = ifEmpListService.findWkCtrList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findDeptList(HttpServletRequest request, HttpServletResponse response, IfEmpListForm ifEmpListForm)  throws IOException, ParseException
    {
    	IfEmpListService ifEmpListService = (IfEmpListService) getBean("ifEmpListService");        

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = ifEmpListService.findDeptList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findList(HttpServletRequest request, HttpServletResponse response, IfEmpListForm ifEmpListForm)  throws IOException, ParseException
    {
    	IfEmpListService ifEmpListService = (IfEmpListService) getBean("ifEmpListService");        

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = ifEmpListService.findEmpList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
}
