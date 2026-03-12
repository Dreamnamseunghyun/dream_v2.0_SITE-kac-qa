package enhance.kac.edu.mng.course.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.mng.course.dto.LovEduMngCourseListDTO;
import enhance.kac.edu.mng.course.form.LovEduMngCourseListForm;
import enhance.kac.edu.mng.course.service.LovEduMngCourseListService;

/**
 * 교관관리 팝업
 * @author  hyosung
 * @version $Id: LovEduMngCourseListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduMngCourseList" name="lovEduMngCourseListForm"
 *                input="/enhance/kac/edu/mng/course/lovEduMngCourseList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduMngCourseListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduMngCourseListForm lovEduMngCourseListForm = (LovEduMngCourseListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduMngCourseListForm.getStrutsAction())
        {
            case LovEduMngCourseListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.getInputForward();
                break;
            case LovEduMngCourseListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduMngCourseListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduMngCourseListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduMngCourseListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduMngCourseListForm lovEduMngCourseListForm) throws IOException
    {
        super.setHeader(request, response, lovEduMngCourseListForm.getListId(),lovEduMngCourseListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request,
            LovEduMngCourseListForm lovEduMngCourseListForm,HttpServletResponse response) throws IOException
    {
        LovEduMngCourseListService lovEduMngCourseListService = (LovEduMngCourseListService)getBean("lovEduMngCourseListService");
        LovEduMngCourseListDTO lovEduMngCourseListDTO = lovEduMngCourseListForm.getLovEduMngCourseListDTO();
        
        List resultList = lovEduMngCourseListService.findList(lovEduMngCourseListDTO,getUser(request),lovEduMngCourseListForm);
        
        super.makeJsonResult(resultList, request, response, lovEduMngCourseListForm.getListId());
    }
}
