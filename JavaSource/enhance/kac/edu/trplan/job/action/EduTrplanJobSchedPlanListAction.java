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
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;
import enhance.kac.edu.trplan.job.form.EduTrplanJobSchedPlanListForm;
import enhance.kac.edu.trplan.job.service.EduTrplanJobSchedPlanListService;

/**
 * 직무교육훈련 교과목 목록
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduTrplanJobSchedPlanList" name="eduTrplanJobSchedPlanListForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobSchedPlanList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrplanJobSchedPlanListAction extends AuthAction
{
    public static final int EDU_TRPLAN_JOB_SCHED_PLANLIST_FIND 		= 1001;
    public static final int EDU_TRPLAN_JOB_SCHED_PLANLIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanJobSchedPlanListForm eduTrplanJobSchedPlanListForm = (EduTrplanJobSchedPlanListForm) form;
        
        switch (eduTrplanJobSchedPlanListForm.getStrutsAction())
        {
        
            case EduTrplanJobSchedPlanListAction.EDU_TRPLAN_JOB_SCHED_PLANLIST_FIND:
                findList(request,response, eduTrplanJobSchedPlanListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanJobSchedPlanListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, eduTrplanJobSchedPlanListForm.getListId(), eduTrplanJobSchedPlanListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanJobSchedPlanListAction.EDU_TRPLAN_JOB_SCHED_PLANLIST_DELETE:
            	deleteList(request,eduTrplanJobSchedPlanListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobSchedPlanListAction.BASE_GRID_EXPORT:
            	findList(request,response, eduTrplanJobSchedPlanListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findList(HttpServletRequest request,HttpServletResponse response, EduTrplanJobSchedPlanListForm eduTrplanJobSchedPlanListForm, boolean excelExport) throws Exception
    {
        EduTrplanJobSchedPlanListService eduTrplanJobSchedPlanListService = (EduTrplanJobSchedPlanListService) getBean("eduTrplanJobSchedPlanListService");
        EduTrplanJobCommonDTO eduTrplanJobCommonDTO = eduTrplanJobSchedPlanListForm.getEduTrplanJobCommonDTO();
        EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO = eduTrplanJobSchedPlanListForm.getEduTrplanJobSchedListDTO();
        EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO = eduTrplanJobSchedPlanListForm.getEduTrplanJobSchedPlanListDTO();
        
        List resultList = eduTrplanJobSchedPlanListService.findList(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, eduTrplanJobSchedPlanListDTO, getUser(request));
        String totalCount = "";
        if(Integer.parseInt(eduTrplanJobSchedPlanListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrplanJobSchedPlanListService.findTotalCount(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, eduTrplanJobSchedPlanListDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrplanJobSchedPlanListForm.getListId(),eduTrplanJobSchedPlanListForm.getCurrentPageId(), eduTrplanJobSchedPlanListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);

    }

    private void deleteList(HttpServletRequest request, EduTrplanJobSchedPlanListForm eduTrplanJobSchedPlanListForm) throws Exception
    {
    	EduTrplanJobSchedPlanListService eduTrplanJobSchedPlanListService = (EduTrplanJobSchedPlanListService) getBean("eduTrplanJobSchedPlanListService");
    	String[] deleteRows = eduTrplanJobSchedPlanListForm.getDeleteRows();
    	eduTrplanJobSchedPlanListService.deleteList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}
