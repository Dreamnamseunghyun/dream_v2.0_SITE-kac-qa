package enhance.kac.edu.course.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.course.dto.EduCourseContCommonDTO;
import enhance.kac.edu.course.dto.EduCourseContDetailDTO;
import enhance.kac.edu.course.form.EduCourseContDetailForm;
import enhance.kac.edu.course.service.EduCourseContDetailService;


/**
 * 교육훈련과정 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduCourseContDetail" name="eduCourseContDetailForm"
 *                input="/enhance/kac/edu/course/eduCourseContDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseContDetail" path="/enhance/kac/edu/course/eduCourseContDetail.jsp"
 *                        redirect="false"
 */
public class EduCourseContDetailAction extends AuthAction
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
        EduCourseContDetailForm eduCourseContDetailForm = (EduCourseContDetailForm) form;
        
        switch (eduCourseContDetailForm.getStrutsAction())
        {
            case EduCourseContDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduCourseContDetailForm);
                returnActionForward = mapping.findForward("eduCourseContDetail");
                break;
            case EduCourseContDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduCourseContDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduCourseContDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduCourseContDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduCourseContDetail");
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
     * @param eduCourseContDetailForm
     */
    private void findDetail(HttpServletRequest request, EduCourseContDetailForm eduCourseContDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduCourseContDetailService eduCourseContDetailService = (EduCourseContDetailService)getBean("eduCourseContDetailService");
    	
    	EduCourseContCommonDTO eduCourseContCommonDTO = eduCourseContDetailForm.getEduCourseContCommonDTO();
    	
    	eduCourseContCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        EduCourseContDetailDTO eduCourseContDetailDTO = eduCourseContDetailService.findDetail(eduCourseContCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduCourseContDetailForm.setEduCourseContDetailDTO(eduCourseContDetailDTO);
    }
    /**
     * detail insert
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContDetailForm
     * @param request
     */
    private void insertDetail(EduCourseContDetailForm eduCourseContDetailForm, HttpServletRequest request) throws Exception
    {
        EduCourseContDetailService eduCourseContDetailService = (EduCourseContDetailService) getBean("eduCourseContDetailService");
        
        EduCourseContDetailDTO eduCourseContDetailDTO = eduCourseContDetailForm.getEduCourseContDetailDTO();
        
        eduCourseContDetailDTO.setEduCrsLstId(eduCourseContDetailForm.getEduCourseCommonDTO().getEduCrsLstId());
        eduCourseContDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseContDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseContDetailService.insertDetail(eduCourseContDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseContDetailForm
     * @param request
     */
    private void updateDetail(EduCourseContDetailForm eduCourseContDetailForm, HttpServletRequest request) throws Exception
    {
    	EduCourseContDetailService eduCourseContDetailService = (EduCourseContDetailService) getBean("eduCourseContDetailService");
        
    	EduCourseContDetailDTO eduCourseContDetailDTO = eduCourseContDetailForm.getEduCourseContDetailDTO();
        
        eduCourseContDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseContDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseContDetailService.updateDetail(eduCourseContDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}