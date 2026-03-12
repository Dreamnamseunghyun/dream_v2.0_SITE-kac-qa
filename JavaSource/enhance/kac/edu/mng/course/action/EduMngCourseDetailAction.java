package enhance.kac.edu.mng.course.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.course.dto.EduMngCourseCommonDTO;
import enhance.kac.edu.mng.course.dto.EduMngCourseDetailDTO;
import enhance.kac.edu.mng.course.form.EduMngCourseDetailForm;
import enhance.kac.edu.mng.course.service.EduMngCourseDetailService;

/**
 * 교과목관리 상세 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduMngCourseDetail" name="eduMngCourseDetailForm"
 *                input="/enhance/kac/edu/mng/course/eduMngCourseDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduMngCourseDetailAction extends AuthAction
{
    public static final int EDU_MNG_COURSE_DETAIL_INIT            = 1001;
    public static final int EDU_MNG_COURSE_DETAIL_INPUT           = 1002;
    public static final int EDU_MNG_COURSE_DETAIL_UPDATE          = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngCourseDetailForm eduMngCourseDetailForm = (EduMngCourseDetailForm) form;
        
        switch (eduMngCourseDetailForm.getStrutsAction())
        {
            case EduMngCourseDetailAction.EDU_MNG_COURSE_DETAIL_INIT:
                this.findDetail(request, eduMngCourseDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduMngCourseDetailAction.EDU_MNG_COURSE_DETAIL_INPUT:
                insertDetail(eduMngCourseDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduMngCourseDetailAction.EDU_MNG_COURSE_DETAIL_UPDATE:
                updateDetail(eduMngCourseDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduMngCourseDetailForm eduMngCourseDetailForm)throws Exception 
    {   
    	EduMngCourseDetailService eduMngCourseDetailService = (EduMngCourseDetailService)getBean("eduMngCourseDetailService");
    	EduMngCourseCommonDTO eduMngCourseCommonDTO = eduMngCourseDetailForm.getEduMngCourseCommonDTO();
    	eduMngCourseCommonDTO.setCompNo(getUser(request).getCompNo());

    	EduMngCourseDetailDTO eduMngCourseDetailDTO = eduMngCourseDetailService.findDetail(eduMngCourseCommonDTO, getUser(request));
        
        eduMngCourseDetailForm.setEduMngCourseDetailDTO(eduMngCourseDetailDTO);
    }

    private void insertDetail(EduMngCourseDetailForm eduMngCourseDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngCourseDetailService eduMngCourseDetailService = (EduMngCourseDetailService) getBean("eduMngCourseDetailService");
        EduMngCourseCommonDTO eduMngCourseCommonDTO = eduMngCourseDetailForm.getEduMngCourseCommonDTO();
        EduMngCourseDetailDTO eduMngCourseDetailDTO = eduMngCourseDetailForm.getEduMngCourseDetailDTO();
        
        eduMngCourseDetailService.insertDetail(eduMngCourseCommonDTO, eduMngCourseDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void updateDetail(EduMngCourseDetailForm eduMngCourseDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngCourseDetailService eduMngCourseDetailService = (EduMngCourseDetailService) getBean("eduMngCourseDetailService");
        EduMngCourseCommonDTO eduMngCourseCommonDTO = eduMngCourseDetailForm.getEduMngCourseCommonDTO();
        EduMngCourseDetailDTO eduMngCourseDetailDTO = eduMngCourseDetailForm.getEduMngCourseDetailDTO();
        
        eduMngCourseDetailService.updateDetail(eduMngCourseCommonDTO, eduMngCourseDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
