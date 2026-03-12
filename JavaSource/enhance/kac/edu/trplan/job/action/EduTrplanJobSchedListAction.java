package enhance.kac.edu.trplan.job.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;
import enhance.kac.edu.trplan.job.form.EduTrplanJobSchedListForm;
import enhance.kac.edu.trplan.job.service.EduTrplanJobSchedListService;

/**
 * 직무교육훈련 교과목 목록
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduTrplanJobSchedList" name="eduTrplanJobSchedListForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobSchedList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrplanJobSchedListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_TRPLAN_JOB_SCHED_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int EDU_TRPLAN_JOB_SCHED_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanJobSchedListForm eduTrplanJobSchedListForm = (EduTrplanJobSchedListForm) form;
        
        switch (eduTrplanJobSchedListForm.getStrutsAction())
        {
        
            case EduTrplanJobSchedListAction.EDU_TRPLAN_JOB_SCHED_LIST_FIND:
                findList(request,response, eduTrplanJobSchedListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanJobSchedListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, eduTrplanJobSchedListForm.getListId(), eduTrplanJobSchedListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanJobSchedListAction.EDU_TRPLAN_JOB_SCHED_LIST_DELETE:
            	deleteList(request,eduTrplanJobSchedListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobSchedListAction.BASE_GRID_EXPORT:
            	findList(request,response, eduTrplanJobSchedListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findList(HttpServletRequest request,HttpServletResponse response, EduTrplanJobSchedListForm eduTrplanJobSchedListForm, boolean excelExport) throws Exception
    {
        EduTrplanJobSchedListService eduTrplanJobSchedListService = (EduTrplanJobSchedListService) getBean("eduTrplanJobSchedListService");
        EduTrplanJobCommonDTO eduTrplanJobCommonDTO = eduTrplanJobSchedListForm.getEduTrplanJobCommonDTO();
        EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO = eduTrplanJobSchedListForm.getEduTrplanJobSchedListDTO();
        
        List resultList = eduTrplanJobSchedListService.findList(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduTrplanJobSchedListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrplanJobSchedListService.findTotalCount(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrplanJobSchedListForm.getListId(),eduTrplanJobSchedListForm.getCurrentPageId(), eduTrplanJobSchedListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }

    private void deleteList(HttpServletRequest request, EduTrplanJobSchedListForm eduTrplanJobSchedListForm) throws Exception
    {
    	EduTrplanJobSchedListService eduTrplanJobSchedListService = (EduTrplanJobSchedListService) getBean("eduTrplanJobSchedListService");
    	String[] deleteRows = eduTrplanJobSchedListForm.getDeleteRows();
    	
    	eduTrplanJobSchedListService.deleteList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}
