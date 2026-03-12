package intf.enhance.dymos.erp.mapt.maisserp.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.enhance.dymos.erp.mapt.maisserp.dto.MaIfPtIssErpCommonDTO;
import intf.enhance.dymos.erp.mapt.maisserp.form.MaIfPtIssErpListForm;
import intf.enhance.dymos.erp.mapt.maisserp.service.MaIfPtIssErpListService;

/**
 * 자재출고처리내역 Interface - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maIfPtIssErpList" name="maIfPtIssErpListForm"
 *                input="/intf/enhance/dymos/erp/mapt/maisserp/maIfPtIssErpList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIfPtIssErpList" path="/intf/enhance/dymos/erp/mapt/maisserp/maIfPtIssErpList.jsp"
 *                        redirect="false"
 */
public class MaIfPtIssErpListAction extends AuthAction
{
    /** 조회 */
    public static final int ISSERP_LIST_FIND = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIfPtIssErpListForm maIfPtIssErpListForm = (MaIfPtIssErpListForm) form;
        
        switch (maIfPtIssErpListForm.getStrutsAction())
        {
            case MaIfPtIssErpListAction.BASE_SET_HEADER:
                setHeader(request, response, maIfPtIssErpListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIfPtIssErpListAction.ISSERP_LIST_FIND:
                findList(request, response, maIfPtIssErpListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaIfPtIssErpListAction.BASE_GRID_EXPORT:
            	findList(request, response, maIfPtIssErpListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maIfPtIssErpList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaIfPtIssErpListForm maIfPtIssErpListForm) throws IOException
    {
        super.setHeader(request, response, maIfPtIssErpListForm.getListId(), maIfPtIssErpListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maIfPtIssErpListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaIfPtIssErpListForm maIfPtIssErpListForm) throws IOException
    {
    	MaIfPtIssErpListService maIfPtIssErpListService = (MaIfPtIssErpListService) getBean("maIfPtIssErpListService");        

    	MaIfPtIssErpCommonDTO maIfPtIssErpCommonDTO = maIfPtIssErpListForm.getMaIfPtIssErpCommonDTO();
        //리스트를 조회한다.
        List resultList = maIfPtIssErpListService.findList(maIfPtIssErpCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maIfPtIssErpListForm.getListId());
    }
}
