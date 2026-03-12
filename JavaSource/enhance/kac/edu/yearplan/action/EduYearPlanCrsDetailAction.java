package enhance.kac.edu.yearplan.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;
import enhance.kac.edu.yearplan.form.EduYearPlanCrsDetailForm;
import enhance.kac.edu.yearplan.service.EduYearPlanCrsDetailService;

/**
 * 교육훈련계획 리스트 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/eduYearPlanCrsDetail" name="eduYearPlanCrsDetailForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanCrsDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduYearPlanCrsDetail" path="/enhance/kac/edu/yearplan/eduYearPlanCrsDetail.jsp"
 *                        redirect="false"
 */
public class EduYearPlanCrsDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int STD_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int STD_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int STD_DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduYearPlanCrsDetailForm eduYearPlanCrsDetailForm = (EduYearPlanCrsDetailForm) form;
        
        switch (eduYearPlanCrsDetailForm.getStrutsAction())
        {
            case EduYearPlanCrsDetailAction.STD_DETAIL_INIT:
                this.findDetail(request, eduYearPlanCrsDetailForm);
                returnActionForward = mapping.findForward("eduYearPlanCrsDetail");
                break;
            case EduYearPlanCrsDetailAction.STD_DETAIL_INPUT:
            	insertDetail(eduYearPlanCrsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduYearPlanCrsDetailAction.STD_DETAIL_UPDATE:
            	updateDetail(eduYearPlanCrsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduYearPlanCrsDetail");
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
     * @param eduYearPlanCrsDetailForm
     */
    private void findDetail(HttpServletRequest request, EduYearPlanCrsDetailForm eduYearPlanCrsDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduYearPlanCrsDetailService eduYearPlanCrsDetailService = (EduYearPlanCrsDetailService)getBean("eduYearPlanCrsDetailService");

        // 넘겨진 교육훈련계획번호 구함
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanCrsDetailForm.getEduYearPlanCommonDTO();
    	EduYearPlanCrsListDTO eduYearPlanCrsListDTO = eduYearPlanCrsDetailForm.getEduYearPlanCrsListDTO();
        
        // 조회된 상세 부분
        EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO = eduYearPlanCrsDetailService.findDetail(eduYearPlanCommonDTO, eduYearPlanCrsListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduYearPlanCrsDetailForm.setEduYearPlanCrsDetailDTO(eduYearPlanCrsDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param eduYearPlanCrsDetailForm
     * @param request
     */
    private void insertDetail(EduYearPlanCrsDetailForm eduYearPlanCrsDetailForm, HttpServletRequest request) throws Exception
    {
        EduYearPlanCrsDetailService eduYearPlanCrsDetailService = (EduYearPlanCrsDetailService) getBean("eduYearPlanCrsDetailService");
        
        EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO = eduYearPlanCrsDetailForm.getEduYearPlanCrsDetailDTO();
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanCrsDetailForm.getEduYearPlanCommonDTO();
        
        eduYearPlanCrsDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        eduYearPlanCrsDetailService.insertDetail(eduYearPlanCrsDetailDTO,eduYearPlanCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCrsDetailForm
     * @param request
     */
    private void updateDetail(EduYearPlanCrsDetailForm eduYearPlanCrsDetailForm, HttpServletRequest request) throws Exception
    {
    	EduYearPlanCrsDetailService eduYearPlanCrsDetailService = (EduYearPlanCrsDetailService) getBean("eduYearPlanCrsDetailService");
        
        EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO = eduYearPlanCrsDetailForm.getEduYearPlanCrsDetailDTO();
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanCrsDetailForm.getEduYearPlanCommonDTO();
        
        eduYearPlanCrsDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        eduYearPlanCrsDetailService.updateDetail(eduYearPlanCrsDetailDTO,eduYearPlanCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }

}