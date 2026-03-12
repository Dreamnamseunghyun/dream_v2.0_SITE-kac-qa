package enhance.kac.edu.trplan.job.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;
import enhance.kac.edu.trplan.job.form.EduTrplanJobTchListForm;
import enhance.kac.edu.trplan.job.service.EduTrplanJobTchListService;

/**
 * 직무교육훈련 교관 목록
 * @author  kim21017
 * @version $Id: EduTrplanJobTchListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduTrplanJobTchList" name="eduTrplanJobTchListForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobTchList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrplanJobTchListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_TRPLAN_JOB_TCH_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int EDU_TRPLAN_JOB_TCH_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanJobTchListForm eduTrplanJobTchListForm = (EduTrplanJobTchListForm) form;
        
        switch (eduTrplanJobTchListForm.getStrutsAction())
        {
        
            case EduTrplanJobTchListAction.EDU_TRPLAN_JOB_TCH_LIST_FIND:
                findList(request,response, eduTrplanJobTchListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanJobTchListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, eduTrplanJobTchListForm.getListId(), eduTrplanJobTchListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanJobTchListAction.EDU_TRPLAN_JOB_TCH_LIST_DELETE:
            	deleteList(request,eduTrplanJobTchListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobTchListAction.BASE_GRID_EXPORT:
            	findList(request,response, eduTrplanJobTchListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findList(HttpServletRequest request,HttpServletResponse response, EduTrplanJobTchListForm eduTrplanJobTchListForm, boolean excelExport) throws Exception
    {
        EduTrplanJobTchListService eduTrplanJobTchListService = (EduTrplanJobTchListService) getBean("eduTrplanJobTchListService");
        EduTrplanJobCommonDTO eduTrplanJobCommonDTO = eduTrplanJobTchListForm.getEduTrplanJobCommonDTO();
        EduTrplanJobTchListDTO eduTrplanJobTchListDTO = eduTrplanJobTchListForm.getEduTrplanJobTchListDTO();
        
        List resultList = eduTrplanJobTchListService.findList(eduTrplanJobCommonDTO, eduTrplanJobTchListDTO, getUser(request));
        String totalCount = "";
        if(Integer.parseInt(eduTrplanJobTchListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrplanJobTchListService.findTotalCount(eduTrplanJobCommonDTO, eduTrplanJobTchListDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrplanJobTchListForm.getListId(),eduTrplanJobTchListForm.getCurrentPageId(), eduTrplanJobTchListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }

    private void deleteList(HttpServletRequest request, EduTrplanJobTchListForm eduTrplanJobTchListForm) throws Exception
    {
    	EduTrplanJobTchListService eduTrplanJobTchListService = (EduTrplanJobTchListService) getBean("eduTrplanJobTchListService");
    	String[] deleteRows = eduTrplanJobTchListForm.getDeleteRows();
    	
    	eduTrplanJobTchListService.deleteList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}
