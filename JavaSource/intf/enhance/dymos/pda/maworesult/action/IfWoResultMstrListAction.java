package intf.enhance.dymos.pda.maworesult.action;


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
import intf.enhance.dymos.pda.maworesult.dto.IfWoResultMstrCommonDTO;
import intf.enhance.dymos.pda.maworesult.form.IfWoResultMstrListForm;
import intf.enhance.dymos.pda.maworesult.service.IfWoResultMstrListService;

/**
 * 작업결과 - 목록 action
 * @author  kim21017
 * @version $Id: IfWoResultMstrListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/ifWoResultMstrList" name="ifWoResultMstrListForm"
 *                input="/enhance/dymos/pda//maworesult/ifWoResultMstrList.jsp" scope="request"
 *                validate="false"
 */
public class IfWoResultMstrListAction extends IfAuthAction
{
    /** 오더계획 */
    public static final String WO_RESULT_LIST_FIND 	= "WKOR_SND";
    /** 오더결과 저장 */
    public static final String WO_RESULT_SAVE       = "WO_REC";
    /** 자재 출고 
    public static final String WO_PART_SAVE         = "ISS_REC";*/
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfWoResultMstrListForm ifWoResultMstrListForm = (IfWoResultMstrListForm) form;
        
        //DTO 세팅
        ifWoResultMstrListForm.setIfWoResultMstrCommonDTO((IfWoResultMstrCommonDTO)makeDTO(request, IfWoResultMstrCommonDTO.class));
        
        switch (ifWoResultMstrListForm.getServiceName())
        {
            case IfWoResultMstrListAction.WO_RESULT_LIST_FIND:
            	findWoResultMstrList(request, ifWoResultMstrListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case IfWoResultMstrListAction.WO_RESULT_SAVE:
                saveWoResult(request, ifWoResultMstrListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
           /* case IfWoResultMstrListAction.WO_PART_SAVE:
                saveWoPart(request, ifWoResultMstrListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;*/
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }

    /*private void saveWoPart(HttpServletRequest request,IfWoResultMstrListForm ifWoResultMstrListForm,HttpServletResponse response) throws IOException
    {
        IfWoResultMstrListService ifWoResultMstrListService = (IfWoResultMstrListService) getBean("ifWoResultMstrListService");        

        List list = getListData(request);
        int qty = ifWoResultMstrListService.saveWoPart(list);
        
        setMessage(response, "", "OK");
    }*/

    private void saveWoResult(HttpServletRequest request, IfWoResultMstrListForm ifWoResultMstrListForm,HttpServletResponse response) throws IOException, ParseException
    {
        IfWoResultMstrListService ifWoResultMstrListService = (IfWoResultMstrListService) getBean("ifWoResultMstrListService");        

        List list = getListData(request);
        int qty = ifWoResultMstrListService.saveWoResult(list);
        
        setMessage(response, "", "OK");
    }

    /**
     * grid find
     * @author  kim2107
     * @version $Id: IfWoResultMstrListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param ifWoResultMstrListForm
     * @throws ParseException 
     * @throws Exception
     */
    private void findWoResultMstrList(HttpServletRequest request, IfWoResultMstrListForm ifWoResultMstrListForm, HttpServletResponse response) throws IOException, ParseException
    {
    	IfWoResultMstrListService ifWoResultMstrListService = (IfWoResultMstrListService) getBean("ifWoResultMstrListService");        

    	Map map = getMapData(request);

        List resultList = ifWoResultMstrListService.findWoResultMstrList(map);
        super.makeJsonResult(resultList, request, response);

    }
}
