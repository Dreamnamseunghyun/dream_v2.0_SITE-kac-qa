package intf.enhance.dymos.pda.masyscd.action;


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
import intf.enhance.dymos.pda.masyscd.form.IfSysCodeListForm;
import intf.enhance.dymos.pda.masyscd.service.IfSysCodeListService;

/**
 * 고장코드 - 목록 action
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/ifSysCodeList" name="ifSysCodeListForm"
 *                input="/enhance/dymos/pda/masyscd/ifSysCodeList.jsp" scope="request"
 *                validate="false"
 */
public class IfSysCodeListAction extends IfAuthAction
{
    /** 상태코드 */
    public static final String STATUS_LIST_FIND  = "STATUS_SND";
    /** WORK TYPE 조회  */
    public static final String WOTYPE_LIST_FIND  = "WOTYPE_SND";
    /** SHIFT TYPE 조회  */
    public static final String SHIFTTYPE_LIST_FIND  = "SHIFTTYPE_SND";
    /** SHIFT TYPE 조회  */
    public static final String EQCTG_TYPE_LIST_FIND  = "EQCTGTYPE_SND";
    /** 금형위치 조회  */
    public static final String EQMOLD_LOC_LIST_FIND  = "EQMOLDLOC_SND";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfSysCodeListForm ifSysCodeListForm = (IfSysCodeListForm) form;
        
        switch (ifSysCodeListForm.getServiceName())
        {
            case IfSysCodeListAction.STATUS_LIST_FIND:
                findStatusList(request, response, ifSysCodeListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;  
            case IfSysCodeListAction.WOTYPE_LIST_FIND:
                findWoTypeList(request, response, ifSysCodeListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break; 
            case IfSysCodeListAction.SHIFTTYPE_LIST_FIND:
                findShiftTypeList(request, response, ifSysCodeListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break; 
            case IfSysCodeListAction.EQCTG_TYPE_LIST_FIND:
            	findEqCtgTypeList(request, response, ifSysCodeListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case IfSysCodeListAction.EQMOLD_LOC_LIST_FIND:
            	findEqMoldLocList(request, response, ifSysCodeListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }
    
    private void findShiftTypeList(HttpServletRequest request,  HttpServletResponse response, IfSysCodeListForm ifSysCodeListForm) throws ParseException, IOException
    {
        IfSysCodeListService ifSysCodeListService = (IfSysCodeListService) getBean("ifSysCodeListService");        
        Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifSysCodeListService.findShiftTypeList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findEqCtgTypeList(HttpServletRequest request,  HttpServletResponse response, IfSysCodeListForm ifSysCodeListForm) throws ParseException, IOException
    {
    	IfSysCodeListService ifSysCodeListService = (IfSysCodeListService) getBean("ifSysCodeListService");        
    	Map map = getMapData(request);
    	//리스트를 조회한다.
    	List resultList = ifSysCodeListService.findEqCtgTypeList(map);
    	
    	// 조회한 List 를 form에 셋팅한다.
    	super.makeJsonResult(resultList, request, response);
    }
    
    private void findEqMoldLocList(HttpServletRequest request,  HttpServletResponse response, IfSysCodeListForm ifSysCodeListForm) throws ParseException, IOException
    {
    	IfSysCodeListService ifSysCodeListService = (IfSysCodeListService) getBean("ifSysCodeListService");        
    	Map map = getMapData(request);
    	//리스트를 조회한다.
    	List resultList = ifSysCodeListService.findEqMoldLocList(map);
    	
    	// 조회한 List 를 form에 셋팅한다.
    	super.makeJsonResult(resultList, request, response);
    }

    private void findWoTypeList(HttpServletRequest request,HttpServletResponse response, IfSysCodeListForm ifSysCodeListForm) throws ParseException, IOException
    {
        IfSysCodeListService ifSysCodeListService = (IfSysCodeListService) getBean("ifSysCodeListService");        
        Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifSysCodeListService.findWoTypeList(map);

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
     * @param ifSysCodeListForm
     * @throws IOException 
     * @throws ParseException 
     */
    private void findStatusList(HttpServletRequest request,HttpServletResponse response, IfSysCodeListForm ifSysCodeListForm) throws IOException, ParseException
    {
        IfSysCodeListService ifSysCodeListService = (IfSysCodeListService) getBean("ifSysCodeListService");        
        Map map = getMapData(request);
        //리스트를 조회한다.
        List resultList = ifSysCodeListService.findStatusList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }

    
}
