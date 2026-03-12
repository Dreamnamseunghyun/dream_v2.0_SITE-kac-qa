package intf.enhance.dymos.pda.mastck.action;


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
import intf.enhance.dymos.pda.mastck.form.IfPtStckListForm;
import intf.enhance.dymos.pda.mastck.service.IfPtStckListService;

/**
 * 자재재고 - 목록 action
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/ifPtStckList" name="ifPtStckListForm"
 *                input="/enhance/dymos/pda/mastck/ifPtStckList.jsp" scope="request"
 *                validate="false"
 */
public class IfPtStckListAction extends IfAuthAction
{
    /** 조회 */
    public static final String PTSTCK_LIST_FIND 	= "PTSTOCK_SND";
    /** 재고,bin 저장  */
    public static final String PTSTCK_LIST_REC      = "PTSTOCK_REC";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfPtStckListForm ifPtStckListForm = (IfPtStckListForm) form;
        
        switch (ifPtStckListForm.getServiceName())
        {
            case IfPtStckListAction.PTSTCK_LIST_FIND:
            	findPtStckList(request, ifPtStckListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case IfPtStckListAction.PTSTCK_LIST_REC:
            	savePtStckList(request, ifPtStckListForm, response);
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
     * @param ifPtStckListForm
     * @throws ParseException 
     * @throws Exception
     */
    private void findPtStckList(HttpServletRequest request, IfPtStckListForm ifPtStckListForm, HttpServletResponse response) throws IOException, ParseException, Exception
    {
    	IfPtStckListService ifPtStckListService = (IfPtStckListService) getBean("ifPtStckListService");        

    	Map map = getMapData(request);
    	
        //리스트를 조회한다.
        List resultList = ifPtStckListService.findPtStckList(map, getUser(request));
        super.makeJsonResult(resultList, request, response);
    }
    
    
    private void savePtStckList(HttpServletRequest request, IfPtStckListForm ifPtStckListForm, HttpServletResponse response) throws IOException, ParseException, Exception
    {
    	IfPtStckListService ifPtStckListService = (IfPtStckListService) getBean("ifPtStckListService");        
    	
    	List list = getListData(request);
    	
        int qty = ifPtStckListService.updateStockQty(list, getUser(request));
        
    	
    	setMessage(response, "","OK");
    }
    
    
}
