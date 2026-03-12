package enhance.kac.edu.user.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanDetailDTO;
import enhance.kac.edu.user.form.EduUserPlanDetailForm;
import enhance.kac.edu.user.service.EduUserPlanDetailService;

/**
 * 개인별훈련계획 상세 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduUserPlanDetail" name="eduUserPlanDetailForm"
 *                input="/enhance/kac/edu/user/eduUserPlanDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduUserPlanDetail" path="/enhance/kac/edu/user/eduUserPlanDetail.jsp"
 *                        redirect="false"
 */
public class EduUserPlanDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduUserPlanDetailForm eduUserPlanDetailForm = (EduUserPlanDetailForm) form;
        
        switch (eduUserPlanDetailForm.getStrutsAction())
        {
            case EduUserPlanDetailAction.EDU_DETAIL_INIT:
                this.findDetail(request, eduUserPlanDetailForm);
                returnActionForward = mapping.findForward("eduUserPlanDetail");
                break;
            case EduUserPlanDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduUserPlanDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduUserPlanDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduUserPlanDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduUserPlanDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduUserPlanDetailForm eduUserPlanDetailForm)throws Exception 
    {   
    	EduUserPlanDetailService eduUserPlanDetailService = (EduUserPlanDetailService)getBean("eduUserPlanDetailService");
    	EduUserPlanCommonDTO eduUserPlanCommonDTO = eduUserPlanDetailForm.getEduUserPlanCommonDTO();
    	eduUserPlanCommonDTO.setCompNo(getUser(request).getCompNo());

    	EduUserPlanDetailDTO eduUserPlanDetailDTO = eduUserPlanDetailService.findDetail(eduUserPlanCommonDTO, getUser(request));
        
        eduUserPlanDetailForm.setEduUserPlanDetailDTO(eduUserPlanDetailDTO);
    }

    private void insertDetail(EduUserPlanDetailForm eduUserPlanDetailForm, HttpServletRequest request) throws Exception
    {
        EduUserPlanDetailService eduUserPlanDetailService = (EduUserPlanDetailService) getBean("eduUserPlanDetailService");
        EduUserPlanDetailDTO eduUserPlanDetailDTO = eduUserPlanDetailForm.getEduUserPlanDetailDTO();
        eduUserPlanDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserPlanDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserPlanDetailService.insertDetail(eduUserPlanDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduUserPlanDetailForm eduUserPlanDetailForm, HttpServletRequest request) throws Exception
    {
    	EduUserPlanDetailService eduUserPlanDetailService = (EduUserPlanDetailService) getBean("eduUserPlanDetailService");
    	EduUserPlanDetailDTO eduUserPlanDetailDTO = eduUserPlanDetailForm.getEduUserPlanDetailDTO();
        eduUserPlanDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserPlanDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserPlanDetailService.updateDetail(eduUserPlanDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
