package enhance.kac.edu.course.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.course.dto.EduCourseCertiCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCertiDetailDTO;
import enhance.kac.edu.course.form.EduCourseCertiDetailForm;
import enhance.kac.edu.course.service.EduCourseCertiDetailService;


/**
 * 교육훈련과정 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduCourseCertiDetail" name="eduCourseCertiDetailForm"
 *                input="/enhance/kac/edu/course/eduCourseCertiDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseCertiDetail" path="/enhance/kac/edu/course/eduCourseCertiDetail.jsp"
 *                        redirect="false"
 */
public class EduCourseCertiDetailAction extends AuthAction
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
        EduCourseCertiDetailForm eduCourseCertiDetailForm = (EduCourseCertiDetailForm) form;
        
        switch (eduCourseCertiDetailForm.getStrutsAction())
        {
            case EduCourseCertiDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduCourseCertiDetailForm);
                returnActionForward = mapping.findForward("eduCourseCertiDetail");
                break;
            case EduCourseCertiDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduCourseCertiDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduCourseCertiDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduCourseCertiDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduCourseCertiDetail");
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
     * @param eduCourseCertiDetailForm
     */
    private void findDetail(HttpServletRequest request, EduCourseCertiDetailForm eduCourseCertiDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduCourseCertiDetailService eduCourseCertiDetailService = (EduCourseCertiDetailService)getBean("eduCourseCertiDetailService");
    	
    	EduCourseCertiCommonDTO eduCourseCertiCommonDTO = eduCourseCertiDetailForm.getEduCourseCertiCommonDTO();
    	
    	eduCourseCertiCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        EduCourseCertiDetailDTO eduCourseCertiDetailDTO = eduCourseCertiDetailService.findDetail(eduCourseCertiCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduCourseCertiDetailForm.setEduCourseCertiDetailDTO(eduCourseCertiDetailDTO);
    }
    /**
     * detail insert
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCertiDetailForm
     * @param request
     */
    private void insertDetail(EduCourseCertiDetailForm eduCourseCertiDetailForm, HttpServletRequest request) throws Exception
    {
        EduCourseCertiDetailService eduCourseCertiDetailService = (EduCourseCertiDetailService) getBean("eduCourseCertiDetailService");
        
        EduCourseCertiDetailDTO eduCourseCertiDetailDTO = eduCourseCertiDetailForm.getEduCourseCertiDetailDTO();
        eduCourseCertiDetailDTO.setEduCrsLstId(eduCourseCertiDetailForm.getEduCourseCommonDTO().getEduCrsLstId());
        eduCourseCertiDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseCertiDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseCertiDetailService.insertDetail(eduCourseCertiDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCertiDetailForm
     * @param request
     */
    private void updateDetail(EduCourseCertiDetailForm eduCourseCertiDetailForm, HttpServletRequest request) throws Exception
    {
    	EduCourseCertiDetailService eduCourseCertiDetailService = (EduCourseCertiDetailService) getBean("eduCourseCertiDetailService");
        
    	EduCourseCertiDetailDTO eduCourseCertiDetailDTO = eduCourseCertiDetailForm.getEduCourseCertiDetailDTO();
        
        eduCourseCertiDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseCertiDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseCertiDetailService.updateDetail(eduCourseCertiDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}