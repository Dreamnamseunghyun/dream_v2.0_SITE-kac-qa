package intf.enhance.dymos.pda.mawh.action;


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
import intf.enhance.dymos.pda.mawh.form.IfPtWhListForm;
import intf.enhance.dymos.pda.mawh.service.IfPtWhListService;

/**
 * 부품창고 - 목록 action
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/ifPtWhList" name="ifPtWhListForm"
 *                input="/enhance/dymos/pda/mawh/ifPtWhList.jsp" scope="request"
 *                validate="false"
 */
public class IfPtWhListAction extends IfAuthAction
{
    /** 조회 */
    public static final String PTWH_LIST_FIND 	= "PTWH_SND";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfPtWhListForm ifPtWhListForm = (IfPtWhListForm) form;
        
        switch (ifPtWhListForm.getServiceName())
        {
            case IfPtWhListAction.PTWH_LIST_FIND:
            	findPtWhList(request, ifPtWhListForm, response);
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
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param ifPtWhListForm
     * @throws ParseException 
     * @throws Exception
     */
    private void findPtWhList(HttpServletRequest request, IfPtWhListForm ifPtWhListForm, HttpServletResponse response) throws IOException, ParseException
    {
    	IfPtWhListService ifPtWhListService = (IfPtWhListService) getBean("ifPtWhListService");        

    	Map map = getMapData(request);
 
        List resultList = ifPtWhListService.findPtWhList(map);
        super.makeJsonResult(resultList, request, response);
    }

}
