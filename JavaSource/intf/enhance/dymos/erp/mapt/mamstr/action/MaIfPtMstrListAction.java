package intf.enhance.dymos.erp.mapt.mamstr.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.enhance.dymos.erp.mapt.mamstr.dto.MaIfPtMstrCommonDTO;
import intf.enhance.dymos.erp.mapt.mamstr.form.MaIfPtMstrListForm;
import intf.enhance.dymos.erp.mapt.mamstr.service.MaIfPtMstrListService;

/**
 * 자재마스터 Interface - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maIfPtMstrList" name="maIfPtMstrListForm"
 *                input="/intf/enhance/dymos/erp/mapt/mamstr/maIfPtMstrList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIfPtMstrList" path="/intf/enhance/dymos/erp/mapt/mamstr/maIfPtMstrList.jsp"
 *                        redirect="false"
 */
public class MaIfPtMstrListAction extends AuthAction
{
    /** 조회 */
    public static final int MSTR_LIST_FIND = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIfPtMstrListForm maIfPtMstrListForm = (MaIfPtMstrListForm) form;
        
        switch (maIfPtMstrListForm.getStrutsAction())
        {
            case MaIfPtMstrListAction.BASE_SET_HEADER:
                setHeader(request, response, maIfPtMstrListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIfPtMstrListAction.MSTR_LIST_FIND:
                findList(request, response, maIfPtMstrListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaIfPtMstrListAction.BASE_GRID_EXPORT:
            	findList(request, response, maIfPtMstrListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maIfPtMstrList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaIfPtMstrListForm maIfPtMstrListForm) throws IOException
    {
        super.setHeader(request, response, maIfPtMstrListForm.getListId(), maIfPtMstrListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maIfPtMstrListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaIfPtMstrListForm maIfPtMstrListForm) throws IOException
    {
    	MaIfPtMstrListService maIfPtMstrListService = (MaIfPtMstrListService) getBean("maIfPtMstrListService");        

    	MaIfPtMstrCommonDTO maIfPtMstrCommonDTO = maIfPtMstrListForm.getMaIfPtMstrCommonDTO();
        //리스트를 조회한다.
        List resultList = maIfPtMstrListService.findList(maIfPtMstrCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maIfPtMstrListForm.getListId());
    }
}
