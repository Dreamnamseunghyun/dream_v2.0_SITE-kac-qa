package enhance.kac.edu.mng.tool.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;
import enhance.kac.edu.mng.tool.dto.EduMngToolDetailDTO;
import enhance.kac.edu.mng.tool.form.EduMngToolDetailForm;
import enhance.kac.edu.mng.tool.service.EduMngToolDetailService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts:action path="/eduMngToolDetail" name="eduMngToolDetailForm"
 *                input="/enhance/kac/edu/mng/tool/eduMngToolDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduMngToolDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngToolDetailForm eduMngToolDetailForm = (EduMngToolDetailForm) form;
        
        switch (eduMngToolDetailForm.getStrutsAction())
        {
            case EduMngToolDetailAction.EDU_DETAIL_INIT:
                this.findDetail(request, eduMngToolDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduMngToolDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduMngToolDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduMngToolDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduMngToolDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduMngToolDetailForm eduMngToolDetailForm)throws Exception 
    {   
    	EduMngToolDetailService eduMngToolDetailService = (EduMngToolDetailService)getBean("eduMngToolDetailService");
    	EduMngToolCommonDTO eduMngToolCommonDTO = eduMngToolDetailForm.getEduMngToolCommonDTO();
        EduMngToolDetailDTO eduMngToolDetailDTO = eduMngToolDetailService.findDetail(eduMngToolCommonDTO, getUser(request));
        
        eduMngToolDetailForm.setEduMngToolDetailDTO(eduMngToolDetailDTO);
    }

    private void insertDetail(EduMngToolDetailForm eduMngToolDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngToolDetailService eduMngToolDetailService = (EduMngToolDetailService) getBean("eduMngToolDetailService");
        EduMngToolDetailDTO eduMngToolDetailDTO = eduMngToolDetailForm.getEduMngToolDetailDTO();
        eduMngToolDetailService.insertDetail(eduMngToolDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduMngToolDetailForm eduMngToolDetailForm, HttpServletRequest request) throws Exception
    {
    	EduMngToolDetailService eduMngToolDetailService = (EduMngToolDetailService) getBean("eduMngToolDetailService");
    	EduMngToolDetailDTO eduMngToolDetailDTO = eduMngToolDetailForm.getEduMngToolDetailDTO();
        eduMngToolDetailService.updateDetail(eduMngToolDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
