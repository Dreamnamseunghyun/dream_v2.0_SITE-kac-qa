package enhance.kac.edu.yearplan.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCourseCommonDTO;
import enhance.kac.edu.yearplan.form.EduYearPlanCourseListForm;
import enhance.kac.edu.yearplan.service.EduYearPlanCourseListService;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduYearPlanCourseList" name="eduYearPlanCourseListForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanCourseList.jsp" scope="request"
 *                validate="false"
 */
public class EduYearPlanCourseListAction extends AuthAction
{
    public static final int EDU_MNG_COURSE_LIST_FIND   = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduYearPlanCourseListForm EduYearPlanCourseListForm = (EduYearPlanCourseListForm) form;
        
        switch (EduYearPlanCourseListForm.getStrutsAction())
        {
            case EduYearPlanCourseListAction.BASE_SET_HEADER:
                setHeader(request, response, EduYearPlanCourseListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduYearPlanCourseListAction.EDU_MNG_COURSE_LIST_FIND:
                findList(request, response, EduYearPlanCourseListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case EduYearPlanCourseListAction.BASE_GRID_EXPORT:
            	findList(request, response, EduYearPlanCourseListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduYearPlanCourseListForm eduYearPlanCourseListForm) throws IOException
    {
        super.setHeader(request, response, eduYearPlanCourseListForm.getListId(), eduYearPlanCourseListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, HttpServletResponse response, EduYearPlanCourseListForm eduYearPlanCourseListForm, boolean excelExport)  throws IOException
    {
    	EduYearPlanCourseListService eduYearPlanCourseListService = (EduYearPlanCourseListService) getBean("eduYearPlanCourseListService");        
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanCourseListForm.getEduYearPlanCommonDTO();
    	eduYearPlanCommonDTO.setCompNo((getUser(request).getCompNo()));

    	EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO = eduYearPlanCourseListForm.getEduYearPlanCourseCommonDTO();
    	
        List resultList = eduYearPlanCourseListService.findList(eduYearPlanCommonDTO, eduYearPlanCourseCommonDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduYearPlanCourseListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduYearPlanCourseListService.findTotalCount(eduYearPlanCommonDTO, eduYearPlanCourseCommonDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduYearPlanCourseListForm.getListId(),eduYearPlanCourseListForm.getCurrentPageId(), eduYearPlanCourseListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
