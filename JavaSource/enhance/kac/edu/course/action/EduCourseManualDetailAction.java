package enhance.kac.edu.course.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.course.dto.EduCourseManualCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualDetailDTO;
import enhance.kac.edu.course.form.EduCourseManualDetailForm;
import enhance.kac.edu.course.service.EduCourseManualDetailService;


/**
 * 교육훈련과정 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduCourseManualDetail" name="eduCourseManualDetailForm"
 *                input="/enhance/kac/edu/course/eduCourseManualDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseManualDetail" path="/enhance/kac/edu/course/eduCourseManualDetail.jsp"
 *                        redirect="false"
 */
public class EduCourseManualDetailAction extends AuthAction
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
        EduCourseManualDetailForm eduCourseManualDetailForm = (EduCourseManualDetailForm) form;
        
        switch (eduCourseManualDetailForm.getStrutsAction())
        {
            case EduCourseManualDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduCourseManualDetailForm);
                returnActionForward = mapping.findForward("eduCourseManualDetail");
                break;
            case EduCourseManualDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduCourseManualDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduCourseManualDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduCourseManualDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduCourseManualDetail");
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
     * @param eduCourseManualDetailForm
     */
    private void findDetail(HttpServletRequest request, EduCourseManualDetailForm eduCourseManualDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduCourseManualDetailService eduCourseManualDetailService = (EduCourseManualDetailService)getBean("eduCourseManualDetailService");
    	
    	EduCourseManualCommonDTO eduCourseManualCommonDTO = eduCourseManualDetailForm.getEduCourseManualCommonDTO();
    	
    	eduCourseManualCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        EduCourseManualDetailDTO eduCourseManualDetailDTO = eduCourseManualDetailService.findDetail(eduCourseManualCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduCourseManualDetailForm.setEduCourseManualDetailDTO(eduCourseManualDetailDTO);
    }
    /**
     * detail insert
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseManualDetailForm
     * @param request
     */
    private void insertDetail(EduCourseManualDetailForm eduCourseManualDetailForm, HttpServletRequest request) throws Exception
    {
        EduCourseManualDetailService eduCourseManualDetailService = (EduCourseManualDetailService) getBean("eduCourseManualDetailService");
        
        EduCourseManualDetailDTO eduCourseManualDetailDTO = eduCourseManualDetailForm.getEduCourseManualDetailDTO();
        eduCourseManualDetailDTO.setEduCrsLstId(eduCourseManualDetailForm.getEduCourseCommonDTO().getEduCrsLstId());
        eduCourseManualDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseManualDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseManualDetailService.insertDetail(eduCourseManualDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseManualDetailForm
     * @param request
     */
    private void updateDetail(EduCourseManualDetailForm eduCourseManualDetailForm, HttpServletRequest request) throws Exception
    {
    	EduCourseManualDetailService eduCourseManualDetailService = (EduCourseManualDetailService) getBean("eduCourseManualDetailService");
        
    	EduCourseManualDetailDTO eduCourseManualDetailDTO = eduCourseManualDetailForm.getEduCourseManualDetailDTO();
        
        eduCourseManualDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseManualDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseManualDetailService.updateDetail(eduCourseManualDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}