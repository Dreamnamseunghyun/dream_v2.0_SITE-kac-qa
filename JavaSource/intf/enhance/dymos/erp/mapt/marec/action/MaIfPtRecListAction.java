package intf.enhance.dymos.erp.mapt.marec.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.enhance.dymos.erp.mapt.marec.dto.MaIfPtRecCommonDTO;
import intf.enhance.dymos.erp.mapt.marec.form.MaIfPtRecListForm;
import intf.enhance.dymos.erp.mapt.marec.service.MaIfPtRecListService;

/**
 * Interface - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maIfPtRecList" name="maIfPtRecListForm"
 *                input="/intf/enhance/dymos/erp/mapt/marec/maIfPtRecList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIfPtRecList" path="/intf/enhance/dymos/erp/mapt/marec/maIfPtRecList.jsp"
 *                        redirect="false"
 */
public class MaIfPtRecListAction extends AuthAction
{
    /** 조회 */
    public static final int REC_LIST_FIND = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIfPtRecListForm maIfPtRecListForm = (MaIfPtRecListForm) form;
        
        switch (maIfPtRecListForm.getStrutsAction())
        {
            case MaIfPtRecListAction.BASE_SET_HEADER:
                setHeader(request, response, maIfPtRecListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIfPtRecListAction.REC_LIST_FIND:
                findList(request, response, maIfPtRecListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaIfPtRecListAction.BASE_GRID_EXPORT:
            	findList(request, response, maIfPtRecListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maIfPtRecList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaIfPtRecListForm maIfPtRecListForm) throws IOException
    {
        super.setHeader(request, response, maIfPtRecListForm.getListId(), maIfPtRecListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maIfPtRecListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaIfPtRecListForm maIfPtRecListForm) throws IOException
    {
    	MaIfPtRecListService maIfPtRecListService = (MaIfPtRecListService) getBean("maIfPtRecListService");        

    	MaIfPtRecCommonDTO maIfPtRecCommonDTO = maIfPtRecListForm.getMaIfPtRecCommonDTO();
        //리스트를 조회한다.
        List resultList = maIfPtRecListService.findList(maIfPtRecCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maIfPtRecListForm.getListId());
    }
}
