package enhance.kac.edu.trplan.job.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobDetailDTO;
import enhance.kac.edu.trplan.job.form.EduTrplanJobDetailForm;
import enhance.kac.edu.trplan.job.service.EduTrplanJobDetailService;

/**
 * 직무교육훈련 - 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/eduTrplanJobDetail" name="eduTrplanJobDetailForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrplanJobDetailAction extends AuthAction
{
    public static final int EDU_TRPLAN_JOB_DETAIL_INIT 		    = 1001;
    public static final int EDU_TRPLAN_JOB_DETAIL_INPUT 		= 1002;
    public static final int EDU_TRPLAN_JOB_DETAIL_UPDATE 		= 1003;
    public static final int EDU_TRPLAN_JOB_DETAIL_COMP   		= 1004;
    public static final int EDU_TRPLAN_JOB_DETAIL_CONFIRM   	= 1005;
    public static final int EDU_TRPLAN_JOB_DETAIL_REJECT   		= 1006;
    public static final int EDU_TRPLAN_JOB_DETAIL_PRACREQ   	= 1007;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanJobDetailForm eduTrplanJobDetailForm = (EduTrplanJobDetailForm) form;
        
        switch (eduTrplanJobDetailForm.getStrutsAction())
        {
            case EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_INIT:
                this.findDetail(request, eduTrplanJobDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_INPUT:
            	insertDetail(eduTrplanJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_UPDATE:
            	updateDetail(eduTrplanJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_COMP:
                compDetail(eduTrplanJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_CONFIRM:
                confirmDetail(eduTrplanJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_REJECT:
                rejectDetail(eduTrplanJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_PRACREQ:
                pracReqDetail(eduTrplanJobDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrplanJobDetailForm eduTrplanJobDetailForm)throws Exception 
    {   
    	EduTrplanJobDetailService eduTrplanJobDetailService = (EduTrplanJobDetailService)getBean("eduTrplanJobDetailService");
    	EduTrplanJobCommonDTO eduTrplanJobCommonDTO = eduTrplanJobDetailForm.getEduTrplanJobCommonDTO();
    	eduTrplanJobCommonDTO.setCompNo(getUser(request).getCompNo());
        
    	EduTrplanJobDetailDTO eduTrplanJobDetailDTO = eduTrplanJobDetailService.findDetail(eduTrplanJobCommonDTO, getUser(request));
        
        eduTrplanJobDetailForm.setEduTrplanJobDetailDTO(eduTrplanJobDetailDTO);
    }

    private void insertDetail(EduTrplanJobDetailForm eduTrplanJobDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrplanJobDetailService eduTrplanJobDetailService = (EduTrplanJobDetailService) getBean("eduTrplanJobDetailService");
        EduTrplanJobDetailDTO eduTrplanJobDetailDTO = eduTrplanJobDetailForm.getEduTrplanJobDetailDTO();
        eduTrplanJobDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        eduTrplanJobDetailService.insertDetail(eduTrplanJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduTrplanJobDetailForm eduTrplanJobDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanJobDetailService eduTrplanJobDetailService = (EduTrplanJobDetailService) getBean("eduTrplanJobDetailService");
        EduTrplanJobDetailDTO eduTrplanJobDetailDTO = eduTrplanJobDetailForm.getEduTrplanJobDetailDTO();
        eduTrplanJobDetailDTO.setCompNo((getUser(request).getCompNo()));

        eduTrplanJobDetailService.updateDetail(eduTrplanJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void compDetail(EduTrplanJobDetailForm eduTrplanJobDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrplanJobDetailService eduTrplanJobDetailService = (EduTrplanJobDetailService) getBean("eduTrplanJobDetailService");
        EduTrplanJobDetailDTO eduTrplanJobDetailDTO = eduTrplanJobDetailForm.getEduTrplanJobDetailDTO();
        
        eduTrplanJobDetailService.compDetail(eduTrplanJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void confirmDetail(EduTrplanJobDetailForm eduTrplanJobDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrplanJobDetailService eduTrplanJobDetailService = (EduTrplanJobDetailService) getBean("eduTrplanJobDetailService");
        EduTrplanJobDetailDTO eduTrplanJobDetailDTO = eduTrplanJobDetailForm.getEduTrplanJobDetailDTO();
        
        eduTrplanJobDetailService.confirmDetail(eduTrplanJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void rejectDetail(EduTrplanJobDetailForm eduTrplanJobDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrplanJobDetailService eduTrplanJobDetailService = (EduTrplanJobDetailService) getBean("eduTrplanJobDetailService");
        EduTrplanJobDetailDTO eduTrplanJobDetailDTO = eduTrplanJobDetailForm.getEduTrplanJobDetailDTO();
        
        eduTrplanJobDetailService.rejectDetail(eduTrplanJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void pracReqDetail(EduTrplanJobDetailForm eduTrplanJobDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrplanJobDetailService eduTrplanJobDetailService = (EduTrplanJobDetailService) getBean("eduTrplanJobDetailService");
        EduTrplanJobDetailDTO eduTrplanJobDetailDTO = eduTrplanJobDetailForm.getEduTrplanJobDetailDTO();
        
        eduTrplanJobDetailService.pracReqDetail(eduTrplanJobDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
