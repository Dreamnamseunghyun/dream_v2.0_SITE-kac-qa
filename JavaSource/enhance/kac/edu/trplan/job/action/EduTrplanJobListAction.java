package enhance.kac.edu.trplan.job.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.form.EduTrplanJobListForm;
import enhance.kac.edu.trplan.job.service.EduTrplanJobListService;

/**
 * 직무교육훈련 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduTrplanJobList" name="eduTrplanJobListForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrplanJobListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_TRPLAN_JOB_LIST_FIND   = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanJobListForm eduTrplanJobListForm = (EduTrplanJobListForm) form;
        
        switch (eduTrplanJobListForm.getStrutsAction())
        {
            case EduTrplanJobListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrplanJobListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrplanJobListAction.EDU_TRPLAN_JOB_LIST_FIND:
                findList(request, response, eduTrplanJobListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case EduTrplanJobListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduTrplanJobListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrplanJobListForm eduTrplanJobListForm) throws IOException
    {
        super.setHeader(request, response, eduTrplanJobListForm.getListId(), eduTrplanJobListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduTrplanJobListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, EduTrplanJobListForm eduTrplanJobListForm, boolean excelExport)  throws IOException
    {
    	EduTrplanJobListService eduTrplanJobListService = (EduTrplanJobListService) getBean("eduTrplanJobListService");        

    	EduTrplanJobCommonDTO eduTrplanJobCommonDTO = eduTrplanJobListForm.getEduTrplanJobCommonDTO();

    	// 로긴 comp_no 를 셋팅한다.
    	eduTrplanJobCommonDTO.setCompNo((getUser(request).getCompNo()));

        //리스트를 조회한다.
        List resultList = eduTrplanJobListService.findList(eduTrplanJobCommonDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduTrplanJobListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrplanJobListService.findTotalCount(eduTrplanJobCommonDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrplanJobListForm.getListId(),eduTrplanJobListForm.getCurrentPageId(), eduTrplanJobListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
