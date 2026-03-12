package enhance.kac.edu.course.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.course.dto.EduCourseEqCommonDTO;
import enhance.kac.edu.course.dto.EduCourseEqDetailDTO;
import enhance.kac.edu.course.form.EduCourseEqDetailForm;
import enhance.kac.edu.course.service.EduCourseEqDetailService;


/**
 * 교육훈련과정 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduCourseEqDetail" name="eduCourseEqDetailForm"
 *                input="/enhance/kac/edu/course/eduCourseEqDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseEqDetail" path="/enhance/kac/edu/course/eduCourseEqDetail.jsp"
 *                        redirect="false"
 */
public class EduCourseEqDetailAction extends AuthAction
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
        EduCourseEqDetailForm eduCourseEqDetailForm = (EduCourseEqDetailForm) form;
        
        switch (eduCourseEqDetailForm.getStrutsAction())
        {
            case EduCourseEqDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduCourseEqDetailForm);
                returnActionForward = mapping.findForward("eduCourseEqDetail");
                break;
            case EduCourseEqDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduCourseEqDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduCourseEqDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduCourseEqDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduCourseEqDetail");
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
     * @param eduCourseEqDetailForm
     */
    private void findDetail(HttpServletRequest request, EduCourseEqDetailForm eduCourseEqDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduCourseEqDetailService eduCourseEqDetailService = (EduCourseEqDetailService)getBean("eduCourseEqDetailService");
    	
    	EduCourseEqCommonDTO eduCourseEqCommonDTO = eduCourseEqDetailForm.getEduCourseEqCommonDTO();
    	
    	eduCourseEqCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        EduCourseEqDetailDTO eduCourseEqDetailDTO = eduCourseEqDetailService.findDetail(eduCourseEqCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduCourseEqDetailForm.setEduCourseEqDetailDTO(eduCourseEqDetailDTO);
    }
    /**
     * detail insert
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseEqDetailForm
     * @param request
     */
    private void insertDetail(EduCourseEqDetailForm eduCourseEqDetailForm, HttpServletRequest request) throws Exception
    {
        EduCourseEqDetailService eduCourseEqDetailService = (EduCourseEqDetailService) getBean("eduCourseEqDetailService");
        
        EduCourseEqDetailDTO eduCourseEqDetailDTO = eduCourseEqDetailForm.getEduCourseEqDetailDTO();
        eduCourseEqDetailDTO.setEduCrsLstId(eduCourseEqDetailForm.getEduCourseCommonDTO().getEduCrsLstId());
        eduCourseEqDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseEqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseEqDetailService.insertDetail(eduCourseEqDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseEqDetailForm
     * @param request
     */
    private void updateDetail(EduCourseEqDetailForm eduCourseEqDetailForm, HttpServletRequest request) throws Exception
    {
    	EduCourseEqDetailService eduCourseEqDetailService = (EduCourseEqDetailService) getBean("eduCourseEqDetailService");
        
    	EduCourseEqDetailDTO eduCourseEqDetailDTO = eduCourseEqDetailForm.getEduCourseEqDetailDTO();
        
        eduCourseEqDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCourseEqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCourseEqDetailService.updateDetail(eduCourseEqDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}