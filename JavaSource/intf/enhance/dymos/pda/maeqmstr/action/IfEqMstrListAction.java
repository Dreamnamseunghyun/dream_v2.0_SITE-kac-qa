package intf.enhance.dymos.pda.maeqmstr.action;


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
import intf.enhance.dymos.pda.maeqmstr.dto.IfEqMstrCommonDTO;
import intf.enhance.dymos.pda.maeqmstr.form.IfEqMstrListForm;
import intf.enhance.dymos.pda.maeqmstr.service.IfEqMstrListService;


/**
 * 설비마스터 - Interface action
 * @author  kim21017
 * @version $Id: IfEqMstrListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/ifEqMstrList" name="ifEqMstrListForm"
 *                input="/enhance/dymos/pda/maeqmstr/ifEqMstrList.jsp" scope="request"
 *                validate="false"
 */
public class IfEqMstrListAction extends IfAuthAction
{
    /** 조회 */
    public static final String EQ_MSTR_LIST_FIND 	= "EQMSTR_SND";
    /** 조회 */
    public static final String EQ_MSTR_MOLD_LIST_FIND 	= "EQMSTR_MOLD_SND";
    /** 금형이동 */
    public static final String EQ_STR_LOC_LIST_SAVE	= "EQMSTR_STRLOC_SAVE";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfEqMstrListForm ifEqMstrListForm = (IfEqMstrListForm) form;
        
        switch (ifEqMstrListForm.getServiceName())
        {
            case IfEqMstrListAction.EQ_MSTR_LIST_FIND:
            	findEqMstrList(request, ifEqMstrListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
                
            case IfEqMstrListAction.EQ_MSTR_MOLD_LIST_FIND:
            	findEqMstrMoldList(request, ifEqMstrListForm, response);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
                
            case IfEqMstrListAction.EQ_STR_LOC_LIST_SAVE:
            	saveEqStrLocList(request, ifEqMstrListForm, response);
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
     * @author  kim2107
     * @version $Id: IfEqMstrListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param ifEqMstrListForm
     * @throws ParseException 
     * @throws Exception
     */
    private void findEqMstrList(HttpServletRequest request, IfEqMstrListForm ifEqMstrListForm, HttpServletResponse response) throws IOException, ParseException
    {
    	IfEqMstrListService ifEqMstrListService = (IfEqMstrListService) getBean("ifEqMstrListService");        

    	Map map = getMapData(request);
    	
        //리스트를 조회한다.
        List resultList = ifEqMstrListService.findEqMstrList(map);
        
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findEqMstrMoldList(HttpServletRequest request, IfEqMstrListForm ifEqMstrListForm, HttpServletResponse response) throws IOException, ParseException
    {
    	IfEqMstrListService ifEqMstrListService = (IfEqMstrListService) getBean("ifEqMstrListService");        
    	
    	Map map = getMapData(request);
    	
    	//리스트를 조회한다.
    	List resultList = ifEqMstrListService.findEqMstrMoldList(map);
    	
    	super.makeJsonResult(resultList, request, response);
    }
    
    
    private void saveEqStrLocList(HttpServletRequest request, IfEqMstrListForm ifEqMstrListForm, HttpServletResponse response) throws IOException, ParseException
    {
    	IfEqMstrListService ifEqMstrListService = (IfEqMstrListService) getBean("ifEqMstrListService");        
    	
    	List list = getListData(request);
    	
        int qty = ifEqMstrListService.saveEqStrLocList(list, getUser(request));

        setMessage(response, "", "OK");
        
    }
}
