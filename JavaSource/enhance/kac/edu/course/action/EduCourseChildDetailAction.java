package enhance.kac.edu.course.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.course.dto.EduCourseChildCommonDTO;
import enhance.kac.edu.course.dto.EduCourseChildDetailDTO;
import enhance.kac.edu.course.form.EduCourseChildDetailForm;
import enhance.kac.edu.course.service.EduCourseChildDetailService;


/**
 * 교육훈련과정 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduCourseChildDetail" name="eduCourseChildDetailForm"
 *                input="/enhance/kac/edu/course/eduCourseChildDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseChildDetail" path="/enhance/kac/edu/course/eduCourseChildDetail.jsp"
 *                        redirect="false"
 */
public class EduCourseChildDetailAction extends AuthAction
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
        EduCourseChildDetailForm eduCourseChildDetailForm = (EduCourseChildDetailForm) form;
        
        switch (eduCourseChildDetailForm.getStrutsAction())
        {
            case EduCourseChildDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduCourseChildDetailForm);
                returnActionForward = mapping.findForward("eduCourseChildDetail");
                break;
            case EduCourseChildDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduCourseChildDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduCourseChildDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduCourseChildDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduCourseChildDetail");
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
     * @param eduCourseChildDetailForm
     */
    private void findDetail(HttpServletRequest request, EduCourseChildDetailForm eduCourseChildDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduCourseChildDetailService eduCourseChildDetailService = (EduCourseChildDetailService)getBean("eduCourseChildDetailService");
    	
    	EduCourseChildCommonDTO eduCourseChildCommonDTO = eduCourseChildDetailForm.getEduCourseChildCommonDTO();
    	
    	eduCourseChildCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        EduCourseChildDetailDTO eduCourseChildDetailDTO = eduCourseChildDetailService.findDetail(eduCourseChildCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduCourseChildDetailForm.setEduCourseChildDetailDTO(eduCourseChildDetailDTO);
    }
    /**
     * detail insert
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildDetailForm
     * @param request
     */
    private void insertDetail(EduCourseChildDetailForm eduCourseChildDetailForm, HttpServletRequest request) throws Exception
    {
        EduCourseChildDetailService eduCourseChildDetailService = (EduCourseChildDetailService) getBean("eduCourseChildDetailService");
        
        EduCourseChildDetailDTO eduCourseChildDetailDTO = eduCourseChildDetailForm.getEduCourseChildDetailDTO();
        
        eduCourseChildDetailDTO.setEduCrsLstId(eduCourseChildDetailForm.getEduCourseCommonDTO().getEduCrsLstId());
        eduCourseChildDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseChildDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseChildDetailService.insertDetail(eduCourseChildDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseChildDetailForm
     * @param request
     */
    private void updateDetail(EduCourseChildDetailForm eduCourseChildDetailForm, HttpServletRequest request) throws Exception
    {
    	EduCourseChildDetailService eduCourseChildDetailService = (EduCourseChildDetailService) getBean("eduCourseChildDetailService");
        
    	EduCourseChildDetailDTO eduCourseChildDetailDTO = eduCourseChildDetailForm.getEduCourseChildDetailDTO();
        
        eduCourseChildDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseChildDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseChildDetailService.updateDetail(eduCourseChildDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}