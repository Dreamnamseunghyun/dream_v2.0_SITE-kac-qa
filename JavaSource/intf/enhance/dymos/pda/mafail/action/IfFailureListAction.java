package intf.enhance.dymos.pda.mafail.action;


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
import intf.enhance.dymos.pda.mafail.form.IfFailureListForm;
import intf.enhance.dymos.pda.mafail.service.IfFailureListService;

/**
 * 고장코드 - 목록 action
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/ifFailureList" name="ifFailureListForm"
 *                input="/enhance/dymos/pda/mafail/ifFailureList.jsp" scope="request"
 *                validate="false"
 */
public class IfFailureListAction extends IfAuthAction
{
    /** 조회 */
    public static final String FAILURE_LIST_FIND = "FAIL_SND";
    /** 상태코드 */
    public static final String STATUS_LIST_FIND  = "STATUS_SND";
    /** WORK TYPE 조회  */
    public static final String WOTYPE_LIST_FIND  = "WOTYPE_SND";
    /** SHIFT TYPE 조회  */
    public static final String SHIFTTYPE_LIST_FIND  = "SHIFTTYPE_SND";
    
    public static final String EQLOC_LIST_FIND = "EQLOC_SND";
    
    public static final String EQCTGTYPE_LIST_FIND = "EQCTGTYPE_SND";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfFailureListForm ifFailureListForm = (IfFailureListForm) form;
        
        switch (ifFailureListForm.getServiceName())
        {
            case IfFailureListAction.FAILURE_LIST_FIND:
                findList(request, response, ifFailureListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;   
            case IfFailureListAction.STATUS_LIST_FIND:
                findStatusList(request, response, ifFailureListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;  
            case IfFailureListAction.WOTYPE_LIST_FIND:
                findWoTypeList(request, response, ifFailureListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break; 
            case IfFailureListAction.SHIFTTYPE_LIST_FIND:
                findShiftTypeList(request, response, ifFailureListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break; 
            case IfFailureListAction.EQLOC_LIST_FIND:
            	findEqLocList(request, response, ifFailureListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case IfFailureListAction.EQCTGTYPE_LIST_FIND:
            	findEqCtgTypeList(request, response, ifFailureListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }
    
    private void findShiftTypeList(HttpServletRequest request,  HttpServletResponse response, IfFailureListForm ifFailureListForm) throws ParseException, IOException
    {
        IfFailureListService ifFailureListService = (IfFailureListService) getBean("ifFailureListService");        
        Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifFailureListService.findShiftTypeList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void findEqLocList(HttpServletRequest request,  HttpServletResponse response, IfFailureListForm ifFailureListForm) throws ParseException, IOException
    {
    	IfFailureListService ifFailureListService = (IfFailureListService) getBean("ifFailureListService");        
    	Map map = getMapData(request);
    	//리스트를 조회한다.
    	List resultList = ifFailureListService.findEqLocList(map);
    	
    	// 조회한 List 를 form에 셋팅한다.
    	super.makeJsonResult(resultList, request, response);
    }
    private void findEqCtgTypeList(HttpServletRequest request,  HttpServletResponse response, IfFailureListForm ifFailureListForm) throws ParseException, IOException
    {
    	IfFailureListService ifFailureListService = (IfFailureListService) getBean("ifFailureListService");        
    	Map map = getMapData(request);
    	//리스트를 조회한다.
    	List resultList = ifFailureListService.findEqCtgTypeList(map);
    	
    	// 조회한 List 를 form에 셋팅한다.
    	super.makeJsonResult(resultList, request, response);
    }

    private void findWoTypeList(HttpServletRequest request,HttpServletResponse response, IfFailureListForm ifFailureListForm) throws ParseException, IOException
    {
        IfFailureListService ifFailureListService = (IfFailureListService) getBean("ifFailureListService");        
        Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifFailureListService.findWoTypeList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }

    /**
     * 상태 코드 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param ifFailureListForm
     * @throws IOException 
     * @throws ParseException 
     */
    private void findStatusList(HttpServletRequest request,HttpServletResponse response, IfFailureListForm ifFailureListForm) throws IOException, ParseException
    {
        IfFailureListService ifFailureListService = (IfFailureListService) getBean("ifFailureListService");        
        Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifFailureListService.findStatusList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }

    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param ifFailureListForm
     * @throws ParseException 
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, IfFailureListForm ifFailureListForm) throws IOException, ParseException
    {
    	IfFailureListService ifFailureListService = (IfFailureListService) getBean("ifFailureListService");        
    	Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifFailureListService.findList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
}
