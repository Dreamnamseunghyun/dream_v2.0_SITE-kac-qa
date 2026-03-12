package enhance.kac.edu.treval.job.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobDetailDTO;
import enhance.kac.edu.treval.job.form.EduTrevalJobDetailForm;
import enhance.kac.edu.treval.job.service.EduTrevalJobDetailService;

/**
 * 직무교육훈련실기 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduTrevalJobDetail" name="eduTrevalJobDetailForm"
 *                input="/enhance/kac/edu/treval/job/eduTrevalJobDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrevalJobDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;
    public static final int EDU_DETAIL_REEXAM       = 1004;
    public static final int EDU_DETAIL_CERTCONFIRM  = 1005;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrevalJobDetailForm eduTrevalJobDetailForm = (EduTrevalJobDetailForm) form;
        
        switch (eduTrevalJobDetailForm.getStrutsAction())
        {
            case EduTrevalJobDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrevalJobDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduTrevalJobDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduTrevalJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrevalJobDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduTrevalJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrevalJobDetailAction.EDU_DETAIL_REEXAM:
                reExamDetail(eduTrevalJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduTrevalJobDetailAction.EDU_DETAIL_CERTCONFIRM:
                certConfirmDetail(eduTrevalJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrevalJobDetailForm eduTrevalJobDetailForm)throws Exception 
    {   
    	EduTrevalJobDetailService eduTrevalJobDetailService = (EduTrevalJobDetailService)getBean("eduTrevalJobDetailService");
    	EduTrevalJobCommonDTO eduTrevalJobCommonDTO = eduTrevalJobDetailForm.getEduTrevalJobCommonDTO();
    	
        EduTrevalJobDetailDTO eduTrevalJobDetailDTO = eduTrevalJobDetailService.findDetail(eduTrevalJobCommonDTO, getUser(request));

        eduTrevalJobDetailForm.setEduTrevalJobDetailDTO(eduTrevalJobDetailDTO);
    }

    private void insertDetail(EduTrevalJobDetailForm eduTrevalJobDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrevalJobDetailService eduTrevalJobDetailService = (EduTrevalJobDetailService) getBean("eduTrevalJobDetailService");
        EduTrevalJobDetailDTO eduTrevalJobDetailDTO = eduTrevalJobDetailForm.getEduTrevalJobDetailDTO();
        
        eduTrevalJobDetailService.insertDetail(eduTrevalJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduTrevalJobDetailForm eduTrevalJobDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrevalJobDetailService eduTrevalJobDetailService = (EduTrevalJobDetailService) getBean("eduTrevalJobDetailService");
    	EduTrevalJobDetailDTO eduTrevalJobDetailDTO = eduTrevalJobDetailForm.getEduTrevalJobDetailDTO();
        
        eduTrevalJobDetailService.updateDetail(eduTrevalJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void reExamDetail(EduTrevalJobDetailForm eduTrevalJobDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrevalJobDetailService eduTrevalJobDetailService = (EduTrevalJobDetailService) getBean("eduTrevalJobDetailService");
        EduTrevalJobDetailDTO eduTrevalJobDetailDTO = eduTrevalJobDetailForm.getEduTrevalJobDetailDTO();
        
        eduTrevalJobDetailService.reExamDetail(eduTrevalJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void certConfirmDetail(EduTrevalJobDetailForm eduTrevalJobDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrevalJobDetailService eduTrevalJobDetailService = (EduTrevalJobDetailService) getBean("eduTrevalJobDetailService");
        EduTrevalJobDetailDTO eduTrevalJobDetailDTO = eduTrevalJobDetailForm.getEduTrevalJobDetailDTO();
        
        eduTrevalJobDetailService.certConfirmDetail(eduTrevalJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
