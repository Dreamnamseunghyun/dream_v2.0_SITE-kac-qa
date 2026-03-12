package dream.work.pm.std.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecListDTO;
import dream.work.pm.std.form.WorkPmStdSpecListForm;
import dream.work.pm.std.service.WorkPmStdSpecListService;


/**
 * 설비제원(스펙) 목록
 * @author  kim21017
 * @version $Id: WorkPmStdSpecListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workPmStdSpecList" name="workPmStdSpecListForm"
 *                input="/dream/work/pm/std/workPmStdSpecList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workPmStdSpecList" path="/dream/work/pm/std/workPmStdSpecList.jsp"
 *                        redirect="false"
 */
public class WorkPmStdSpecListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_SPEC_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int EQ_MSTR_SPEC_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmStdSpecListForm workPmStdSpecListForm = (WorkPmStdSpecListForm) form;
        
        switch (workPmStdSpecListForm.getStrutsAction())
        {
            case WorkPmStdSpecListAction.EQ_MSTR_SPEC_LIST_FIND:
                findSpecList(request,response, workPmStdSpecListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmStdSpecListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, workPmStdSpecListForm.getListId(), workPmStdSpecListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmStdSpecListAction.EQ_MSTR_SPEC_LIST_DELETE:
            	deleteSpecList(request,workPmStdSpecListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkPmStdSpecListAction.BASE_GRID_EXPORT:
            	findSpecList(request,response, workPmStdSpecListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("workPmStdSpecList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: WorkPmStdSpecListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workPmStdSpecListForm
     * @throws Exception
     */
    private void findSpecList(HttpServletRequest request,HttpServletResponse response, WorkPmStdSpecListForm workPmStdSpecListForm) throws Exception
    {
        WorkPmStdSpecListService workPmStdSpecListService = (WorkPmStdSpecListService) getBean("workPmStdSpecListService");
        MaStdPointCommonDTO maStdPointCommonDTO = workPmStdSpecListForm.getMaStdPointCommonDTO();
        WorkPmStdSpecListDTO workPmStdSpecListDTO = workPmStdSpecListForm.getWorkPmStdSpecListDTO();
        
        List resultList = workPmStdSpecListService.findSpecList(maStdPointCommonDTO, workPmStdSpecListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, workPmStdSpecListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: WorkPmStdSpecListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workPmStdSpecListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, WorkPmStdSpecListForm workPmStdSpecListForm) throws Exception
    {
    	WorkPmStdSpecListService workPmStdSpecListService = (WorkPmStdSpecListService) getBean("workPmStdSpecListService");
        
    	String[] deleteRows = workPmStdSpecListForm.getDeleteRows();
    
    	workPmStdSpecListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}