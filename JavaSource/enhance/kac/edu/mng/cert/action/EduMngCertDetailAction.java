package enhance.kac.edu.mng.cert.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO;
import enhance.kac.edu.mng.cert.form.EduMngCertDetailForm;
import enhance.kac.edu.mng.cert.service.EduMngCertDetailService;

/**
 * 자격증관리 상세 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduMngCertDetail" name="eduMngCertDetailForm"
 *                input="/enhance/kac/edu/mng/cert/eduMngCertDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduMngCertDetailAction extends AuthAction
{
    public static final int EDU_MNG_CERT_DETAIL_INIT            = 1001;
    public static final int EDU_MNG_CERT_DETAIL_INPUT           = 1002;
    public static final int EDU_MNG_CERT_DETAIL_UPDATE          = 1003;
    /** 발급 저장 */
    public static final int EDU_MNG_CERT_HIST_ISSUE_INPUT       = 3001;
    /** 취소 저장 */
    public static final int EDU_MNG_CERT_HIST_STOP_INPUT        = 3002;
    /** 정지 저장 */
    public static final int EDU_MNG_CERT_HIST_CANCEL_INPUT      = 3003;
    /** 유효 저장 */
    public static final int EDU_MNG_CERT_HIST_EXPIRY_INPUT      = 3004;
    

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngCertDetailForm eduMngCertDetailForm = (EduMngCertDetailForm) form;
        
        switch (eduMngCertDetailForm.getStrutsAction())
        {
            case EduMngCertDetailAction.EDU_MNG_CERT_DETAIL_INIT:
                this.findDetail(request, eduMngCertDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduMngCertDetailAction.EDU_MNG_CERT_DETAIL_INPUT:
                insertDetail(eduMngCertDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduMngCertDetailAction.EDU_MNG_CERT_DETAIL_UPDATE:
                updateDetail(eduMngCertDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduMngCertDetailAction.EDU_MNG_CERT_HIST_ISSUE_INPUT:
            	issueInput(eduMngCertDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduMngCertDetailAction.EDU_MNG_CERT_HIST_STOP_INPUT:
                stopInput(eduMngCertDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduMngCertDetailAction.EDU_MNG_CERT_HIST_CANCEL_INPUT:
                cancelInput(eduMngCertDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduMngCertDetailAction.EDU_MNG_CERT_HIST_EXPIRY_INPUT:
            	expiryInput(eduMngCertDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduMngCertDetailForm eduMngCertDetailForm)throws Exception 
    {   
    	EduMngCertDetailService eduMngCertDetailService = (EduMngCertDetailService)getBean("eduMngCertDetailService");
    	EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertDetailForm.getEduMngCertCommonDTO();
    	eduMngCertCommonDTO.setCompNo(getUser(request).getCompNo());

    	EduMngCertDetailDTO eduMngCertDetailDTO = eduMngCertDetailService.findDetail(eduMngCertCommonDTO, getUser(request));
        
        eduMngCertDetailForm.setEduMngCertDetailDTO(eduMngCertDetailDTO);
    }

    private void insertDetail(EduMngCertDetailForm eduMngCertDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngCertDetailService eduMngCertDetailService = (EduMngCertDetailService) getBean("eduMngCertDetailService");
        EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertDetailForm.getEduMngCertCommonDTO();
        EduMngCertDetailDTO eduMngCertDetailDTO = eduMngCertDetailForm.getEduMngCertDetailDTO();
        
        eduMngCertDetailService.insertDetail(eduMngCertCommonDTO, eduMngCertDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void updateDetail(EduMngCertDetailForm eduMngCertDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngCertDetailService eduMngCertDetailService = (EduMngCertDetailService) getBean("eduMngCertDetailService");
        EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertDetailForm.getEduMngCertCommonDTO();
        EduMngCertDetailDTO eduMngCertDetailDTO = eduMngCertDetailForm.getEduMngCertDetailDTO();
        
        eduMngCertDetailService.updateDetail(eduMngCertCommonDTO, eduMngCertDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void issueInput(EduMngCertDetailForm eduMngCertDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngCertDetailService eduMngCertDetailService = (EduMngCertDetailService) getBean("eduMngCertDetailService");
        EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertDetailForm.getEduMngCertCommonDTO();
        EduMngCertDetailDTO eduMngCertDetailDTO = eduMngCertDetailForm.getEduMngCertDetailDTO();
        eduMngCertDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngCertDetailService.issueInput(eduMngCertCommonDTO, eduMngCertDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void stopInput(EduMngCertDetailForm eduMngCertDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngCertDetailService eduMngCertDetailService = (EduMngCertDetailService) getBean("eduMngCertDetailService");
        EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertDetailForm.getEduMngCertCommonDTO();
        EduMngCertDetailDTO eduMngCertDetailDTO = eduMngCertDetailForm.getEduMngCertDetailDTO();
        eduMngCertDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngCertDetailService.stopInput(eduMngCertCommonDTO, eduMngCertDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void cancelInput(EduMngCertDetailForm eduMngCertDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngCertDetailService eduMngCertDetailService = (EduMngCertDetailService) getBean("eduMngCertDetailService");
        EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertDetailForm.getEduMngCertCommonDTO();
        EduMngCertDetailDTO eduMngCertDetailDTO = eduMngCertDetailForm.getEduMngCertDetailDTO();
        eduMngCertDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngCertDetailService.cancelInput(eduMngCertCommonDTO, eduMngCertDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void expiryInput(EduMngCertDetailForm eduMngCertDetailForm, HttpServletRequest request) throws Exception
    {
    	EduMngCertDetailService eduMngCertDetailService = (EduMngCertDetailService) getBean("eduMngCertDetailService");
    	EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertDetailForm.getEduMngCertCommonDTO();
    	EduMngCertDetailDTO eduMngCertDetailDTO = eduMngCertDetailForm.getEduMngCertDetailDTO();
        eduMngCertDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngCertDetailService.expiryInput(eduMngCertCommonDTO, eduMngCertDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
