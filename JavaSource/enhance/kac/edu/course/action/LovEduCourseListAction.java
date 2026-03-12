package enhance.kac.edu.course.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.SuperAuthAction;
import enhance.kac.edu.course.dto.LovEduCourseListDTO;
import enhance.kac.edu.course.form.LovEduCourseListForm;
import enhance.kac.edu.course.service.LovEduCourseListService;


/**
 * 교육훈련과정 팝업
 * @author  hyosung
 * @version $Id: LovEduCourseListAction.java,v 1.0 2015/01/18 07:49:29 hyosung Exp $
 * @since   1.0
 * 
 * @struts:action path="/lovEduCourseList" name="lovEduCourseListForm"
 *                input="/enhance/kac/edu/course/lovEduCourseList.jsp" scope="request"
 *                validate="false"
 * 
 */
public class LovEduCourseListAction extends SuperAuthAction
{
    public static final int LOV_EDU_DEFAULT    = 1001;
    
    public static final int LOV_EDU_AC_FIND    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        LovEduCourseListForm lovEduCourseListForm = (LovEduCourseListForm)form;
        ActionForward returnActionForward = null;
        
        switch (lovEduCourseListForm.getStrutsAction())
        {
            case LovEduCourseListAction.LOV_EDU_DEFAULT :
                returnActionForward = mapping.findForward("lovEduCourseList");
                break;
            case LovEduCourseListAction.LOV_EDU_AC_FIND :
                findList(request, lovEduCourseListForm,response,true);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case LovEduCourseListAction.BASE_SET_HEADER:
                setHeader(request, response, lovEduCourseListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default :
                returnActionForward= mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, LovEduCourseListForm lovEduCourseListForm) throws IOException
    {
        super.setHeader(request, response, lovEduCourseListForm.getListId(),lovEduCourseListForm.getCurrentPageId()); 
    }

    /**
     * 교육훈련과정
     * @author  hyosung
     * @version $Id: LovEduCourseListAction.java,v 1.2 2014/01/28 07:49:29 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param lovEduCourseListForm
     */
    private void findList(HttpServletRequest request,
            LovEduCourseListForm lovEduCourseListForm,HttpServletResponse response,boolean excelExport) throws IOException
    {
        LovEduCourseListService lovEduCourseListService = (LovEduCourseListService)getBean("lovEduCourseListService");
        LovEduCourseListDTO lovEduCourseListDTO = lovEduCourseListForm.getLovEduCourseListDTO();
        
        lovEduCourseListDTO.setIsLoadMaxCount("Y".equals(lovEduCourseListForm.getIsLoadMaxCount())?true:false);
        lovEduCourseListDTO.setFirstRow(lovEduCourseListForm.getFirstRow());
        lovEduCourseListDTO.setOrderBy(lovEduCourseListForm.getOrderBy());
        lovEduCourseListDTO.setDirection(lovEduCourseListForm.getDirection());
        
        List resultList = lovEduCourseListService.findList(lovEduCourseListDTO,getUser(request),lovEduCourseListForm);

        super.makeJsonResult(resultList, request, response, lovEduCourseListForm.getListId());
    }
   

}
