package dream.work.mng.er.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;
import dream.work.mng.er.form.WorkMngErMngForm;
import dream.work.mng.er.service.WorkMngErMngService;

/**
 * WorkMngErMng Page - List Action
 * 
 * @author hyosung
 * @version $Id: WorkMngErMngAction.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts:action path="/workMngErMng" name="workMngErMngForm"
 *                input="/dream/work/mng/er/workMngErMng.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngErMng" path="/dream/work/mng/er/workMngErMng.jsp"
 *                        redirect="false"
 */

public class WorkMngErMngAction extends AuthAction
{
	//일반 페이지 적용시 AuthAction 으로 변경해야합니다.
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMngErMngForm workMngErMngForm = (WorkMngErMngForm) form;
        
        switch (workMngErMngForm.getStrutsAction())
        {
            case WorkMngErMngAction.BASE_SET_HEADER:
                setHeader(request, response, workMngErMngForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngErMngAction.LIST_FIND:
                findList(request, response, workMngErMngForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case WorkMngErMngAction.BASE_GRID_EXPORT:
            	findList(request, response, workMngErMngForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workMngErMng");
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkMngErMngForm workMngErMngForm) throws IOException
    {
        super.setHeader(request, response, workMngErMngForm.getListId(), workMngErMngForm.getCurrentPageId()); 
    }
    
    /**
     * FIND LIST
     * @author  hyosung
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param workMngErMngForm
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, WorkMngErMngForm workMngErMngForm, boolean excelExport) throws Exception
    {
    	WorkMngErMngService workMngErMngService = (WorkMngErMngService) getBean("workMngErMngService");
    	WorkMngErMngCommonDTO workMngErMngCommonDTO = workMngErMngForm.getWorkMngErMngCommonDTO();
    	workMngErMngCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	//Paging
    	workMngErMngCommonDTO.setIsLoadMaxCount("Y".equals(workMngErMngForm.getIsLoadMaxCount())?true:false);
    	workMngErMngCommonDTO.setFirstRow(workMngErMngForm.getFirstRow());
    	workMngErMngCommonDTO.setOrderBy(workMngErMngForm.getOrderBy());
    	workMngErMngCommonDTO.setDirection(workMngErMngForm.getDirection());
    	
    	List resultList = workMngErMngService.findWorkMngErMng(workMngErMngCommonDTO, getUser(request));
        //Paging
        String totalCount = "";
        if(Integer.parseInt(workMngErMngForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workMngErMngService.findTotalCount(workMngErMngCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workMngErMngForm.getListId(),workMngErMngForm.getCurrentPageId(), workMngErMngForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
}
