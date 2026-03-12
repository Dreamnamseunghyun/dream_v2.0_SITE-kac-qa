package dream.work.mng.field.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;
import dream.work.mng.field.form.WorkMngFieldMngForm;
import dream.work.mng.field.service.WorkMngFieldMngService;

/**
 * WorkMng Page - List Action
 * 
 * @author hyosung
 * @version $Id: WorkMngFieldMngAction.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts:action path="/workMngFieldMng" name="workMngFieldMngForm"
 *                input="/dream/work/mng/field/workMngFieldMng.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngFieldMng" path="/dream/work/mng/field/workMngFieldMng.jsp"
 *                        redirect="false"
 */

public class WorkMngFieldMngAction extends AuthAction
{
	//일반 페이지 적용시 AuthAction 으로 변경해야합니다.
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMngFieldMngForm workMngFieldMngForm = (WorkMngFieldMngForm) form;
        
        switch (workMngFieldMngForm.getStrutsAction())
        {
            case WorkMngFieldMngAction.BASE_SET_HEADER:
                setHeader(request, response, workMngFieldMngForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkMngFieldMngAction.LIST_FIND:
                findList(request, response, workMngFieldMngForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case WorkMngFieldMngAction.BASE_GRID_EXPORT:
            	findList(request, response, workMngFieldMngForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workMngFieldMng");
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkMngFieldMngForm workMngFieldMngForm) throws IOException
    {
        super.setHeader(request, response, workMngFieldMngForm.getListId(), workMngFieldMngForm.getCurrentPageId()); 
    }
    
    /**
     * FIND LIST
     * @author  hyosung
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param workMngFieldMngForm
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, WorkMngFieldMngForm workMngFieldMngForm, boolean excelExport) throws Exception
    {
    	WorkMngFieldMngService workMngFieldMngService = (WorkMngFieldMngService) getBean("workMngFieldMngService");
    	WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO = workMngFieldMngForm.getWorkMngFieldMngCommonDTO();
    	workMngFieldMngCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	//Paging
    	workMngFieldMngCommonDTO.setIsLoadMaxCount("Y".equals(workMngFieldMngForm.getIsLoadMaxCount())?true:false);
    	workMngFieldMngCommonDTO.setFirstRow(workMngFieldMngForm.getFirstRow());
    	workMngFieldMngCommonDTO.setOrderBy(workMngFieldMngForm.getOrderBy());
    	workMngFieldMngCommonDTO.setDirection(workMngFieldMngForm.getDirection());
    	
    	List resultList = workMngFieldMngService.findWorkMngFieldMng(workMngFieldMngCommonDTO, getUser(request));
        //Paging
        String totalCount = "";
        if(Integer.parseInt(workMngFieldMngForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workMngFieldMngService.findTotalCount(workMngFieldMngCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,workMngFieldMngForm.getListId(),workMngFieldMngForm.getCurrentPageId(), workMngFieldMngForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
}
