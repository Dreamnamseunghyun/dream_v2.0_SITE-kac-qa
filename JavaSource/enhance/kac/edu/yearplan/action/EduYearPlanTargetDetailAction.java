package enhance.kac.edu.yearplan.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;
import enhance.kac.edu.yearplan.form.EduYearPlanTargetDetailForm;
import enhance.kac.edu.yearplan.service.EduYearPlanTargetDetailService;

/**
 * 교육훈련계획 리스트 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/eduYearPlanTargetDetail" name="eduYearPlanTargetDetailForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanTargetDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduYearPlanTargetDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int TARGET_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int TARGET_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int TARGET_DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduYearPlanTargetDetailForm eduYearPlanTargetDetailForm = (EduYearPlanTargetDetailForm) form;
        
        switch (eduYearPlanTargetDetailForm.getStrutsAction())
        {
            case EduYearPlanTargetDetailAction.TARGET_DETAIL_INIT:
                this.findDetail(request, eduYearPlanTargetDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduYearPlanTargetDetailAction.TARGET_DETAIL_INPUT:
            	insertDetail(eduYearPlanTargetDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduYearPlanTargetDetailAction.TARGET_DETAIL_UPDATE:
            	updateDetail(eduYearPlanTargetDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 교육훈련계획 리스트 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduYearPlanTargetDetailForm
     */
    private void findDetail(HttpServletRequest request, EduYearPlanTargetDetailForm eduYearPlanTargetDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduYearPlanTargetDetailService eduYearPlanTargetDetailService = (EduYearPlanTargetDetailService)getBean("eduYearPlanTargetDetailService");

        // 넘겨진 교육훈련계획번호 구함
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanTargetDetailForm.getEduYearPlanCommonDTO();
    	EduYearPlanTargetListDTO eduYearPlanTargetListDTO = eduYearPlanTargetDetailForm.getEduYearPlanTargetListDTO();
        
        // 조회된 상세 부분
        EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO = eduYearPlanTargetDetailService.findDetail(eduYearPlanCommonDTO, eduYearPlanTargetListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduYearPlanTargetDetailForm.setEduYearPlanTargetDetailDTO(eduYearPlanTargetDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param eduYearPlanTargetDetailForm
     * @param request
     */
    private void insertDetail(EduYearPlanTargetDetailForm eduYearPlanTargetDetailForm, HttpServletRequest request) throws Exception
    {
        EduYearPlanTargetDetailService eduYearPlanTargetDetailService = (EduYearPlanTargetDetailService) getBean("eduYearPlanTargetDetailService");
        
        EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO = eduYearPlanTargetDetailForm.getEduYearPlanTargetDetailDTO();
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanTargetDetailForm.getEduYearPlanCommonDTO();
        
        eduYearPlanTargetDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        eduYearPlanTargetDetailService.insertDetail(eduYearPlanTargetDetailDTO,eduYearPlanCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanTargetDetailForm
     * @param request
     */
    private void updateDetail(EduYearPlanTargetDetailForm eduYearPlanTargetDetailForm, HttpServletRequest request) throws Exception
    {
    	EduYearPlanTargetDetailService eduYearPlanTargetDetailService = (EduYearPlanTargetDetailService) getBean("eduYearPlanTargetDetailService");
        
        EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO = eduYearPlanTargetDetailForm.getEduYearPlanTargetDetailDTO();
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanTargetDetailForm.getEduYearPlanCommonDTO();
        
        eduYearPlanTargetDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        eduYearPlanTargetDetailService.updateDetail(eduYearPlanTargetDetailDTO,eduYearPlanCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }

}