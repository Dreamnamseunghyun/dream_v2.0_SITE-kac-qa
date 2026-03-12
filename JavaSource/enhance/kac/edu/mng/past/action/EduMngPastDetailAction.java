package enhance.kac.edu.mng.past.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;
import enhance.kac.edu.mng.past.dto.EduMngPastDetailDTO;
import enhance.kac.edu.mng.past.form.EduMngPastDetailForm;
import enhance.kac.edu.mng.past.service.EduMngPastDetailService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts:action path="/eduMngPastDetail" name="eduMngPastDetailForm"
 *                input="/enhance/kac/edu/mng/past/eduMngPastDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduMngPastDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngPastDetailForm eduMngPastDetailForm = (EduMngPastDetailForm) form;
        
        switch (eduMngPastDetailForm.getStrutsAction())
        {
            case EduMngPastDetailAction.EDU_DETAIL_INIT:
                this.findDetail(request, eduMngPastDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduMngPastDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduMngPastDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduMngPastDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduMngPastDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduMngPastDetailForm eduMngPastDetailForm)throws Exception 
    {   
    	EduMngPastDetailService eduMngPastDetailService = (EduMngPastDetailService)getBean("eduMngPastDetailService");
    	EduMngPastCommonDTO eduMngPastCommonDTO = eduMngPastDetailForm.getEduMngPastCommonDTO();
        EduMngPastDetailDTO eduMngPastDetailDTO = eduMngPastDetailService.findDetail(eduMngPastCommonDTO, getUser(request));
        
        eduMngPastDetailForm.setEduMngPastDetailDTO(eduMngPastDetailDTO);
    }

    private void insertDetail(EduMngPastDetailForm eduMngPastDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngPastDetailService eduMngPastDetailService = (EduMngPastDetailService) getBean("eduMngPastDetailService");
        EduMngPastDetailDTO eduMngPastDetailDTO = eduMngPastDetailForm.getEduMngPastDetailDTO();
        eduMngPastDetailService.insertDetail(eduMngPastDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduMngPastDetailForm eduMngPastDetailForm, HttpServletRequest request) throws Exception
    {
    	EduMngPastDetailService eduMngPastDetailService = (EduMngPastDetailService) getBean("eduMngPastDetailService");
    	EduMngPastDetailDTO eduMngPastDetailDTO = eduMngPastDetailForm.getEduMngPastDetailDTO();
        eduMngPastDetailService.updateDetail(eduMngPastDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
