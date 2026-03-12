package enhance.kac.edu.mng.eqtype.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeDetailDTO;
import enhance.kac.edu.mng.eqtype.form.EduMngEqTypeDetailForm;
import enhance.kac.edu.mng.eqtype.service.EduMngEqTypeDetailService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts:action path="/eduMngEqTypeDetail" name="eduMngEqTypeDetailForm"
 *                input="/enhance/kac/edu/mng/eqtype/eduMngEqTypeDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduMngEqTypeDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngEqTypeDetailForm eduMngEqTypeDetailForm = (EduMngEqTypeDetailForm) form;
        
        switch (eduMngEqTypeDetailForm.getStrutsAction())
        {
            case EduMngEqTypeDetailAction.EDU_DETAIL_INIT:
                this.findDetail(request, eduMngEqTypeDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduMngEqTypeDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduMngEqTypeDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduMngEqTypeDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduMngEqTypeDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduMngEqTypeDetailForm eduMngEqTypeDetailForm)throws Exception 
    {   
    	EduMngEqTypeDetailService eduMngEqTypeDetailService = (EduMngEqTypeDetailService)getBean("eduMngEqTypeDetailService");
    	EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO = eduMngEqTypeDetailForm.getEduMngEqTypeCommonDTO();
        EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO = eduMngEqTypeDetailService.findDetail(eduMngEqTypeCommonDTO, getUser(request));
        
        eduMngEqTypeDetailForm.setEduMngEqTypeDetailDTO(eduMngEqTypeDetailDTO);
    }

    private void insertDetail(EduMngEqTypeDetailForm eduMngEqTypeDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngEqTypeDetailService eduMngEqTypeDetailService = (EduMngEqTypeDetailService) getBean("eduMngEqTypeDetailService");
        EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO = eduMngEqTypeDetailForm.getEduMngEqTypeDetailDTO();
        eduMngEqTypeDetailService.insertDetail(eduMngEqTypeDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduMngEqTypeDetailForm eduMngEqTypeDetailForm, HttpServletRequest request) throws Exception
    {
    	EduMngEqTypeDetailService eduMngEqTypeDetailService = (EduMngEqTypeDetailService) getBean("eduMngEqTypeDetailService");
    	EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO = eduMngEqTypeDetailForm.getEduMngEqTypeDetailDTO();
        eduMngEqTypeDetailService.updateDetail(eduMngEqTypeDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
