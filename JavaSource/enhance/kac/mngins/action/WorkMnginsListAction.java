package enhance.kac.mngins.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.form.WorkMnginsListForm;
import enhance.kac.mngins.service.WorkMnginsListService;

/**
 * 관리검사 - 목록 action
 * @author  kim21017
 * @version $Id: WorkMnginsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workMnginsList" name="workMnginsListForm"
 *                input="/enhance/kac/mngins/workMnginsList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMnginsList" path="/enhance/kac/mngins/workMnginsList.jsp"
 *                        redirect="false"
 */
public class WorkMnginsListAction extends AuthAction
{
    /** 조회 */
    public static final int BUY_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int BUY_LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMnginsListForm workMnginsListForm = (WorkMnginsListForm) form;
        
        switch (workMnginsListForm.getStrutsAction())
        {
            case WorkMnginsListAction.BUY_LIST_FIND:
                findBuyList(request, workMnginsListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMnginsListAction.BASE_SET_HEADER:
                setHeader(request, response, workMnginsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMnginsListAction.BUY_LIST_DELETE:
                deleteBuy(request, workMnginsListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkMnginsListAction.BASE_GRID_EXPORT:
            	findBuyList(request, workMnginsListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workMnginsList");
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkMnginsListForm workMnginsListForm) throws IOException
    {
        super.setHeader(request, response, workMnginsListForm.getListId(), workMnginsListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkMnginsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMnginsListForm
     * @throws IOException 
     * @throws Exception
     */
    private void findBuyList(HttpServletRequest request, WorkMnginsListForm workMnginsListForm, HttpServletResponse response,boolean excelExport) throws IOException 
    {
    	WorkMnginsListService workMnginsListService = (WorkMnginsListService) getBean("workMnginsListService");        

    	WorkMnginsCommonDTO workMnginsCommonDTO = workMnginsListForm.getWorkMnginsCommonDTO();
    	workMnginsCommonDTO.setCompNo(getUser(request).getCompNo());
    	workMnginsCommonDTO.setIsLoadMaxCount("Y".equals(workMnginsListForm.getIsLoadMaxCount())?true:false);
        workMnginsCommonDTO.setFirstRow(workMnginsListForm.getFirstRow());
        workMnginsCommonDTO.setOrderBy(workMnginsListForm.getOrderBy());
        workMnginsCommonDTO.setDirection(workMnginsListForm.getDirection());
        //리스트를 조회한다.
        List resultList = workMnginsListService.findBuyList(workMnginsCommonDTO,getUser(request));
 
        String totalCount = "";
        if(Integer.parseInt(workMnginsListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workMnginsListService.findTotalCount(workMnginsCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workMnginsListForm.getListId(),workMnginsListForm.getCurrentPageId(), workMnginsListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    /**
     * delete
     * @author  kim21017
     * @version $Id: WorkMnginsListAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsListForm
     * @param request
     */
    private void deleteBuy(HttpServletRequest request, WorkMnginsListForm workMnginsListForm) throws Exception
    {
    	WorkMnginsListService workMnginsListService = (WorkMnginsListService) getBean("workMnginsListService");        

    	String[] deleteRows = workMnginsListForm.getDeleteRows();    // sheet 내역
        
    	workMnginsListService.deleteBuy(deleteRows,getUser(request));
        
        setAjaxStatus(request);
    }
}
