package enhance.kac.edu.mng.course.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;
import enhance.kac.edu.mng.course.form.EduMngCourseListForm;
import enhance.kac.edu.mng.course.service.EduMngCourseListService;

/**
 * 교과목관리 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduMngCourseList" name="eduMngCourseListForm"
 *                input="/enhance/kac/edu/mng/course/eduMngCourseList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngCourseListAction extends AuthAction
{
    public static final int EDU_MNG_COURSE_LIST_FIND   = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngCourseListForm eduMngCourseListForm = (EduMngCourseListForm) form;
        
        switch (eduMngCourseListForm.getStrutsAction())
        {
            case EduMngCourseListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngCourseListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngCourseListAction.EDU_MNG_COURSE_LIST_FIND:
                findList(request, response, eduMngCourseListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case EduMngCourseListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduMngCourseListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngCourseListForm eduMngCourseListForm) throws IOException
    {
        super.setHeader(request, response, eduMngCourseListForm.getListId(), eduMngCourseListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, HttpServletResponse response, EduMngCourseListForm eduMngCourseListForm, boolean excelExport)  throws IOException
    {
    	EduMngCourseListService eduMngCourseListService = (EduMngCourseListService) getBean("eduMngCourseListService");        
    	EduMngCourseCommonDTO eduMngCourseCommonDTO = eduMngCourseListForm.getEduMngCourseCommonDTO();
    	eduMngCourseCommonDTO.setCompNo((getUser(request).getCompNo()));

        List resultList = eduMngCourseListService.findList(eduMngCourseCommonDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduMngCourseListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngCourseListService.findTotalCount(eduMngCourseCommonDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngCourseListForm.getListId(),eduMngCourseListForm.getCurrentPageId(), eduMngCourseListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
