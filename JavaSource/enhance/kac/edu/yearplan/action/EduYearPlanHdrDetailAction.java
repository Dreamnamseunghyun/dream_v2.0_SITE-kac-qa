package enhance.kac.edu.yearplan.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanHdrDetailDTO;
import enhance.kac.edu.yearplan.form.EduYearPlanHdrDetailForm;
import enhance.kac.edu.yearplan.service.EduYearPlanHdrDetailService;

/**
 * 교육훈련계획 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/eduYearPlanHdrDetail" name="eduYearPlanHdrDetailForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanHdrDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduYearPlanHdrDetail" path="/enhance/kac/edu/yearplan/eduYearPlanHdrDetail.jsp"
 *                        redirect="false"
 */
public class EduYearPlanHdrDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int STD_HDR_DETAIL_INIT			= 1001;
    /** 저장 */
    public static final int STD_HDR_DETAIL_INPUT		= 1002;
    /** 수정 */
    public static final int STD_HDR_DETAIL_UPDATE		= 1003;
    /** 적용 */
    public static final int STD_HDR_DETAIL_CONFIRM		= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduYearPlanHdrDetailForm eduYearPlanHdrDetailForm = (EduYearPlanHdrDetailForm) form;
        
        switch (eduYearPlanHdrDetailForm.getStrutsAction())
        {
            case EduYearPlanHdrDetailAction.STD_HDR_DETAIL_INIT:
                this.findDetail(request, eduYearPlanHdrDetailForm);
                returnActionForward = mapping.findForward("eduYearPlanHdrDetail");
                break;
            case EduYearPlanHdrDetailAction.STD_HDR_DETAIL_INPUT:
            	insertDetail(eduYearPlanHdrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduYearPlanHdrDetailAction.STD_HDR_DETAIL_UPDATE:
            	updateDetail(eduYearPlanHdrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduYearPlanHdrDetailAction.STD_HDR_DETAIL_CONFIRM:
            	confirmDetail(eduYearPlanHdrDetailForm, request);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduYearPlanHdrDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 교육훈련계획 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduYearPlanHdrDetailForm
     */
    private void findDetail(HttpServletRequest request, EduYearPlanHdrDetailForm eduYearPlanHdrDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduYearPlanHdrDetailService eduYearPlanHdrDetailService = (EduYearPlanHdrDetailService)getBean("eduYearPlanHdrDetailService");

        // 넘겨진 교육훈련계획번호 구함
    	EduYearPlanCommonDTO eduYearPlanCommonDTO = eduYearPlanHdrDetailForm.getEduYearPlanCommonDTO();
        
        // 조회된 상세 부분
        EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO = eduYearPlanHdrDetailService.findDetail(eduYearPlanCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduYearPlanHdrDetailForm.setEduYearPlanHdrDetailDTO(eduYearPlanHdrDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailForm
     * @param request
     */
    private void insertDetail(EduYearPlanHdrDetailForm eduYearPlanHdrDetailForm, HttpServletRequest request) throws Exception
    {
        EduYearPlanHdrDetailService eduYearPlanHdrDetailService = (EduYearPlanHdrDetailService) getBean("eduYearPlanHdrDetailService");
        
        EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO = eduYearPlanHdrDetailForm.getEduYearPlanHdrDetailDTO();
        
        eduYearPlanHdrDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        eduYearPlanHdrDetailService.insertDetail(eduYearPlanHdrDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailForm
     * @param request
     */
    private void updateDetail(EduYearPlanHdrDetailForm eduYearPlanHdrDetailForm, HttpServletRequest request) throws Exception
    {
    	EduYearPlanHdrDetailService eduYearPlanHdrDetailService = (EduYearPlanHdrDetailService) getBean("eduYearPlanHdrDetailService");
        
        EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO = eduYearPlanHdrDetailForm.getEduYearPlanHdrDetailDTO();
        
        eduYearPlanHdrDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        
        eduYearPlanHdrDetailService.updateDetail(eduYearPlanHdrDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailForm
     * @param request
     * @throws Exception 
     */
    private void confirmDetail(EduYearPlanHdrDetailForm eduYearPlanHdrDetailForm, HttpServletRequest request) throws Exception{
    	EduYearPlanHdrDetailService eduYearPlanHdrDetailService = (EduYearPlanHdrDetailService) getBean("eduYearPlanHdrDetailService");
        EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO = eduYearPlanHdrDetailForm.getEduYearPlanHdrDetailDTO();
        
        eduYearPlanHdrDetailDTO.setCompNo((getUser(request).getCompNo()));
        eduYearPlanHdrDetailService.confirmDetail(eduYearPlanHdrDetailDTO);
        
        setAjaxStatus(request);
    }
}