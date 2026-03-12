package intf.enhance.dymos.erp.mapt.mapo.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.enhance.dymos.erp.mapt.mapo.dto.MaIfPtPoCommonDTO;
import intf.enhance.dymos.erp.mapt.mapo.form.MaIfPtPoListForm;
import intf.enhance.dymos.erp.mapt.mapo.service.MaIfPtPoListService;

/**
 * 구매청구 Interface - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maIfPtPoList" name="maIfPtPoListForm"
 *                input="/intf/enhance/dymos/erp/mapt/mapo/maIfPtPoList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIfPtPoList" path="/intf/enhance/dymos/erp/mapt/mapo/maIfPtPoList.jsp"
 *                        redirect="false"
 */
public class MaIfPtPoListAction extends AuthAction
{
    /** 조회 */
    public static final int PO_LIST_FIND = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIfPtPoListForm maIfPtPoListForm = (MaIfPtPoListForm) form;
        
        switch (maIfPtPoListForm.getStrutsAction())
        {
            case MaIfPtPoListAction.BASE_SET_HEADER:
                setHeader(request, response, maIfPtPoListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIfPtPoListAction.PO_LIST_FIND:
                findList(request, response, maIfPtPoListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaIfPtPoListAction.BASE_GRID_EXPORT:
            	findList(request, response, maIfPtPoListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maIfPtPoList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaIfPtPoListForm maIfPtPoListForm) throws IOException
    {
        super.setHeader(request, response, maIfPtPoListForm.getListId(), maIfPtPoListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maIfPtPoListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaIfPtPoListForm maIfPtPoListForm) throws IOException
    {
    	MaIfPtPoListService maIfPtPoListService = (MaIfPtPoListService) getBean("maIfPtPoListService");        

    	MaIfPtPoCommonDTO maIfPtPoCommonDTO = maIfPtPoListForm.getMaIfPtPoCommonDTO();
        //리스트를 조회한다.
        List resultList = maIfPtPoListService.findList(maIfPtPoCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maIfPtPoListForm.getListId());
    }
}
