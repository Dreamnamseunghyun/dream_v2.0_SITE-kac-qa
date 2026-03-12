package enhance.kac.edu.work.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.work.dto.EduUserWorkDailyCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDailyDetailDTO;
import enhance.kac.edu.work.form.EduUserWorkDailyDetailForm;
import enhance.kac.edu.work.service.EduUserWorkDailyDetailService;

/**
 * 개인별근무표일정 상세 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduUserWorkDailyDetail" name="eduUserWorkDailyDetailForm"
 *                input="/enhance/kac/edu/work/eduUserWorkDailyDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduUserWorkDailyDetail" path="/enhance/kac/edu/work/eduUserWorkDailyDetail.jsp"
 *                        redirect="false"
 */
public class EduUserWorkDailyDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduUserWorkDailyDetailForm eduUserWorkDailyDetailForm = (EduUserWorkDailyDetailForm) form;
        
        switch (eduUserWorkDailyDetailForm.getStrutsAction())
        {
            case EduUserWorkDailyDetailAction.EDU_DETAIL_INIT:
                this.findDetail(request, eduUserWorkDailyDetailForm);
                returnActionForward = mapping.findForward("eduUserWorkDailyDetail");
                break;
            case EduUserWorkDailyDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduUserWorkDailyDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduUserWorkDailyDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduUserWorkDailyDetailForm eduUserWorkDailyDetailForm)throws Exception 
    {   
    	EduUserWorkDailyDetailService eduUserWorkDailyDetailService = (EduUserWorkDailyDetailService)getBean("eduUserWorkDailyDetailService");
    	EduUserWorkDailyCommonDTO eduUserWorkDailyCommonDTO = eduUserWorkDailyDetailForm.getEduUserWorkDailyCommonDTO();
    	eduUserWorkDailyCommonDTO.setCompNo(getUser(request).getCompNo());

    	EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO = eduUserWorkDailyDetailService.findDetail(eduUserWorkDailyCommonDTO, getUser(request));
        
        eduUserWorkDailyDetailForm.setEduUserWorkDailyDetailDTO(eduUserWorkDailyDetailDTO);
    }

    private void updateDetail(EduUserWorkDailyDetailForm eduUserWorkDailyDetailForm, HttpServletRequest request) throws Exception
    {
    	EduUserWorkDailyDetailService eduUserWorkDailyDetailService = (EduUserWorkDailyDetailService) getBean("eduUserWorkDailyDetailService");
    	EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO = eduUserWorkDailyDetailForm.getEduUserWorkDailyDetailDTO();
        eduUserWorkDailyDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserWorkDailyDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserWorkDailyDetailService.updateDetail(eduUserWorkDailyDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
