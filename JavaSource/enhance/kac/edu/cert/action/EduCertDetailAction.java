package enhance.kac.edu.cert.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;
import enhance.kac.edu.cert.dto.EduCertDetailDTO;
import enhance.kac.edu.cert.form.EduCertDetailForm;
import enhance.kac.edu.cert.service.EduCertDetailService;

/**
 * 자격증마스터 상세 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduCertDetail" name="eduCertDetailForm"
 *                input="/enhance/kac/edu/cert/eduCertDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCertDetail" path="/enhance/kac/edu/cert/eduCertDetail.jsp"
 *                        redirect="false"
 */
public class EduCertDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduCertDetailForm eduCertDetailForm = (EduCertDetailForm) form;
        
        switch (eduCertDetailForm.getStrutsAction())
        {
            case EduCertDetailAction.EDU_DETAIL_INIT:
                this.findDetail(request, eduCertDetailForm);
                returnActionForward = mapping.findForward("eduCertDetail");
                break;
            case EduCertDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduCertDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduCertDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduCertDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduCertDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduCertDetailForm eduCertDetailForm)throws Exception 
    {   
    	EduCertDetailService eduCertDetailService = (EduCertDetailService)getBean("eduCertDetailService");
    	EduCertCommonDTO eduCertCommonDTO = eduCertDetailForm.getEduCertCommonDTO();
    	eduCertCommonDTO.setCompNo(getUser(request).getCompNo());

    	EduCertDetailDTO eduCertDetailDTO = eduCertDetailService.findDetail(eduCertCommonDTO, getUser(request));
        
        eduCertDetailForm.setEduCertDetailDTO(eduCertDetailDTO);
    }

    private void insertDetail(EduCertDetailForm eduCertDetailForm, HttpServletRequest request) throws Exception
    {
        EduCertDetailService eduCertDetailService = (EduCertDetailService) getBean("eduCertDetailService");
        EduCertDetailDTO eduCertDetailDTO = eduCertDetailForm.getEduCertDetailDTO();
        eduCertDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCertDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCertDetailService.insertDetail(eduCertDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduCertDetailForm eduCertDetailForm, HttpServletRequest request) throws Exception
    {
    	EduCertDetailService eduCertDetailService = (EduCertDetailService) getBean("eduCertDetailService");
    	EduCertDetailDTO eduCertDetailDTO = eduCertDetailForm.getEduCertDetailDTO();
        eduCertDetailDTO.setEnterBy(getUser(request).getUserId());
        eduCertDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduCertDetailService.updateDetail(eduCertDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
