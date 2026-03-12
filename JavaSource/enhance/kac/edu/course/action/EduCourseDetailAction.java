package enhance.kac.edu.course.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseDetailDTO;
import enhance.kac.edu.course.form.EduCourseDetailForm;
import enhance.kac.edu.course.service.EduCourseDetailService;


/**
 * 교육훈련과정 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduCourseDetail" name="eduCourseDetailForm"
 *                input="/enhance/kac/edu/course/eduCourseDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseDetail" path="/enhance/kac/edu/course/eduCourseDetail.jsp"
 *                        redirect="false"
 */
public class EduCourseDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_DETAIL_INIT         = 1001;
    /** 저장 */
    public static final int EDU_DETAIL_INPUT        = 1002;
    /** 수정 */
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduCourseDetailForm eduCourseDetailForm = (EduCourseDetailForm) form;
        
        switch (eduCourseDetailForm.getStrutsAction())
        {
            case EduCourseDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduCourseDetailForm);
                returnActionForward = mapping.findForward("eduCourseDetail");
                break;
            case EduCourseDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduCourseDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduCourseDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduCourseDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduCourseDetail");
                break;
        }

        return returnActionForward;
    }
    
    

    /**
     * 교육훈련과정 상세 조회
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduCourseDetailForm
     */
    private void findDetail(HttpServletRequest request, EduCourseDetailForm eduCourseDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduCourseDetailService eduCourseDetailService = (EduCourseDetailService)getBean("eduCourseDetailService");
    	
    	EduCourseCommonDTO eduCourseCommonDTO = eduCourseDetailForm.getEduCourseCommonDTO();
    	
    	eduCourseCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        EduCourseDetailDTO eduCourseDetailDTO = eduCourseDetailService.findDetail(eduCourseCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduCourseDetailForm.setEduCourseDetailDTO(eduCourseDetailDTO);
    }
    /**
     * detail insert
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseDetailForm
     * @param request
     */
    private void insertDetail(EduCourseDetailForm eduCourseDetailForm, HttpServletRequest request) throws Exception
    {
        EduCourseDetailService eduCourseDetailService = (EduCourseDetailService) getBean("eduCourseDetailService");
        
        EduCourseDetailDTO eduCourseDetailDTO = eduCourseDetailForm.getEduCourseDetailDTO();
        
        eduCourseDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseDetailService.insertDetail(eduCourseDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseDetailForm
     * @param request
     */
    private void updateDetail(EduCourseDetailForm eduCourseDetailForm, HttpServletRequest request) throws Exception
    {
    	EduCourseDetailService eduCourseDetailService = (EduCourseDetailService) getBean("eduCourseDetailService");
        
    	EduCourseDetailDTO eduCourseDetailDTO = eduCourseDetailForm.getEduCourseDetailDTO();
        
        eduCourseDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseDetailService.updateDetail(eduCourseDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}