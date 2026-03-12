package intf.enhance.dymos.erp.mapt.mastock.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import intf.enhance.dymos.erp.mapt.mastock.dto.MaIfPtStockCommonDTO;
import intf.enhance.dymos.erp.mapt.mastock.form.MaIfPtStockListForm;
import intf.enhance.dymos.erp.mapt.mastock.service.MaIfPtStockListService;

/**
 * 재고 Interface - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maIfPtStockList" name="maIfPtStockListForm"
 *                input="/intf/enhance/dymos/erp/mapt/mastock/maIfPtStockList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIfPtStockList" path="/intf/enhance/dymos/erp/mapt/mastock/maIfPtStockList.jsp"
 *                        redirect="false"
 */
public class MaIfPtStockListAction extends AuthAction
{
    /** 조회 */
    public static final int STOCK_LIST_FIND = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIfPtStockListForm maIfPtStockListForm = (MaIfPtStockListForm) form;
        
        switch (maIfPtStockListForm.getStrutsAction())
        {
            case MaIfPtStockListAction.BASE_SET_HEADER:
                setHeader(request, response, maIfPtStockListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIfPtStockListAction.STOCK_LIST_FIND:
                findList(request, response, maIfPtStockListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaIfPtStockListAction.BASE_GRID_EXPORT:
            	findList(request, response, maIfPtStockListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maIfPtStockList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaIfPtStockListForm maIfPtStockListForm) throws IOException
    {
        super.setHeader(request, response, maIfPtStockListForm.getListId(), maIfPtStockListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maIfPtStockListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaIfPtStockListForm maIfPtStockListForm) throws IOException
    {
    	MaIfPtStockListService maIfPtStockListService = (MaIfPtStockListService) getBean("maIfPtStockListService");        

    	MaIfPtStockCommonDTO maIfPtStockCommonDTO = maIfPtStockListForm.getMaIfPtStockCommonDTO();
        //리스트를 조회한다.
        List resultList = maIfPtStockListService.findList(maIfPtStockCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maIfPtStockListForm.getListId());
    }
}
