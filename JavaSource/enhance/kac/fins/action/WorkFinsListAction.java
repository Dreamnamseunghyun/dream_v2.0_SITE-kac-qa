package enhance.kac.fins.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.form.WorkFinsListForm;
import enhance.kac.fins.service.WorkFinsListService;

/**
 * 비행검사 - 목록 action
 * @author  kim21017
 * @version $Id: WorkFinsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workFinsList" name="workFinsListForm"
 *                input="/enhance/kac/fins/workFinsList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workFinsList" path="/enhance/kac/fins/workFinsList.jsp"
 *                        redirect="false"
 */
public class WorkFinsListAction extends AuthAction
{
    /** 조회 */
    public static final int BUY_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int BUY_LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkFinsListForm workFinsListForm = (WorkFinsListForm) form;
        
        switch (workFinsListForm.getStrutsAction())
        {
            case WorkFinsListAction.BUY_LIST_FIND:
                findBuyList(request, workFinsListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkFinsListAction.BASE_SET_HEADER:
                setHeader(request, response, workFinsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkFinsListAction.BUY_LIST_DELETE:
                deleteBuy(request, workFinsListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkFinsListAction.BASE_GRID_EXPORT:
            	findBuyList(request, workFinsListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workFinsList");
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkFinsListForm workFinsListForm) throws IOException
    {
        super.setHeader(request, response, workFinsListForm.getListId(), workFinsListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkFinsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workFinsListForm
     * @throws IOException 
     * @throws Exception
     */
    private void findBuyList(HttpServletRequest request, WorkFinsListForm workFinsListForm, HttpServletResponse response,boolean excelExport) throws IOException 
    {
    	WorkFinsListService workFinsListService = (WorkFinsListService) getBean("workFinsListService");        

    	WorkFinsCommonDTO workFinsCommonDTO = workFinsListForm.getWorkFinsCommonDTO();
    	workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
    	workFinsCommonDTO.setIsLoadMaxCount("Y".equals(workFinsListForm.getIsLoadMaxCount())?true:false);
        workFinsCommonDTO.setFirstRow(workFinsListForm.getFirstRow());
        workFinsCommonDTO.setOrderBy(workFinsListForm.getOrderBy());
        workFinsCommonDTO.setDirection(workFinsListForm.getDirection());
        //리스트를 조회한다.
        List resultList = workFinsListService.findBuyList(workFinsCommonDTO,getUser(request));
 
        String totalCount = "";
        if(Integer.parseInt(workFinsListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workFinsListService.findTotalCount(workFinsCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workFinsListForm.getListId(),workFinsListForm.getCurrentPageId(), workFinsListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    /**
     * delete
     * @author  kim21017
     * @version $Id: WorkFinsListAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsListForm
     * @param request
     */
    private void deleteBuy(HttpServletRequest request, WorkFinsListForm workFinsListForm) throws Exception
    {
    	WorkFinsListService workFinsListService = (WorkFinsListService) getBean("workFinsListService");        

    	String[] deleteRows = workFinsListForm.getDeleteRows();    // sheet 내역
        
    	workFinsListService.deleteBuy(deleteRows,getUser(request));
        
        setAjaxStatus(request);
    }
}
