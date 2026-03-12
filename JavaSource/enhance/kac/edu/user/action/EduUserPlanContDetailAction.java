package enhance.kac.edu.user.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.user.dto.EduUserPlanContCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanContDetailDTO;
import enhance.kac.edu.user.form.EduUserPlanContDetailForm;
import enhance.kac.edu.user.service.EduUserPlanContDetailService;

/**
 * 개인별훈련교과목 상세 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduUserPlanContDetail" name="eduUserPlanContDetailForm"
 *                input="/enhance/kac/edu/user/eduUserPlanContDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduUserPlanContDetail" path="/enhance/kac/edu/user/eduUserPlanContDetail.jsp"
 *                        redirect="false"
 */
public class EduUserPlanContDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduUserPlanContDetailForm eduUserPlanContDetailForm = (EduUserPlanContDetailForm) form;
        
        switch (eduUserPlanContDetailForm.getStrutsAction())
        {
            case EduUserPlanContDetailAction.EDU_DETAIL_INIT:
                this.findDetail(request, eduUserPlanContDetailForm);
                returnActionForward = mapping.findForward("eduUserPlanContDetail");
                break;
            case EduUserPlanContDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduUserPlanContDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduUserPlanContDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduUserPlanContDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduUserPlanContDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduUserPlanContDetailForm eduUserPlanContDetailForm)throws Exception 
    {   
    	EduUserPlanContDetailService eduUserPlanContDetailService = (EduUserPlanContDetailService)getBean("eduUserPlanContDetailService");
    	EduUserPlanContCommonDTO eduUserPlanContCommonDTO = eduUserPlanContDetailForm.getEduUserPlanContCommonDTO();
    	eduUserPlanContCommonDTO.setCompNo(getUser(request).getCompNo());

    	EduUserPlanContDetailDTO eduUserPlanContDetailDTO = eduUserPlanContDetailService.findDetail(eduUserPlanContCommonDTO, getUser(request));
        
        eduUserPlanContDetailForm.setEduUserPlanContDetailDTO(eduUserPlanContDetailDTO);
    }

    private void insertDetail(EduUserPlanContDetailForm eduUserPlanContDetailForm, HttpServletRequest request) throws Exception
    {
        EduUserPlanContDetailService eduUserPlanContDetailService = (EduUserPlanContDetailService) getBean("eduUserPlanContDetailService");
        EduUserPlanContDetailDTO eduUserPlanContDetailDTO = eduUserPlanContDetailForm.getEduUserPlanContDetailDTO();
        eduUserPlanContDetailDTO.setEduUserPlanId(eduUserPlanContDetailForm.getEduUserPlanCommonDTO().getEduUserPlanId());
        eduUserPlanContDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserPlanContDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserPlanContDetailService.insertDetail(eduUserPlanContDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduUserPlanContDetailForm eduUserPlanContDetailForm, HttpServletRequest request) throws Exception
    {
    	EduUserPlanContDetailService eduUserPlanContDetailService = (EduUserPlanContDetailService) getBean("eduUserPlanContDetailService");
    	EduUserPlanContDetailDTO eduUserPlanContDetailDTO = eduUserPlanContDetailForm.getEduUserPlanContDetailDTO();
        eduUserPlanContDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserPlanContDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserPlanContDetailService.updateDetail(eduUserPlanContDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
