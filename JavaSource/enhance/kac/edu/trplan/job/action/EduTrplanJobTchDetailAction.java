package enhance.kac.edu.trplan.job.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;
import enhance.kac.edu.trplan.job.form.EduTrplanJobTchDetailForm;
import enhance.kac.edu.trplan.job.service.EduTrplanJobTchDetailService;

/**
 * 직무교육훈련 교관
 * @author  kim21017
 * @version $Id: EduTrplanJobTchDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduTrplanJobTchDetail" name="eduTrplanJobTchDetailForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobTchDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrplanJobTchDetailAction extends AuthAction
{
    public static final int EDU_TRPLAN_JOB_TCH_DETAIL_INIT 	    = 1001;
    public static final int EDU_TRPLAN_JOB_TCH_DETAIL_UPDATE 	= 1002;
    public static final int EDU_TRPLAN_JOB_TCH_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanJobTchDetailForm eduTrplanJobTchDetailForm = (EduTrplanJobTchDetailForm) form;
        switch (eduTrplanJobTchDetailForm.getStrutsAction())
        {
            case EduTrplanJobTchDetailAction.EDU_TRPLAN_JOB_TCH_DETAIL_INIT:
                this.findDetail(request, eduTrplanJobTchDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduTrplanJobTchDetailAction.EDU_TRPLAN_JOB_TCH_DETAIL_UPDATE:
            	updateDetail(eduTrplanJobTchDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobTchDetailAction.EDU_TRPLAN_JOB_TCH_DETAIL_INPUT:
            	insertDetail(eduTrplanJobTchDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrplanJobTchDetailForm eduTrplanJobTchDetailForm)throws Exception 
    {   
    	EduTrplanJobTchDetailService eduTrplanJobTchDetailService = (EduTrplanJobTchDetailService)getBean("eduTrplanJobTchDetailService");

    	EduTrplanJobTchListDTO eduTrplanJobTchListDTO = eduTrplanJobTchDetailForm.getEduTrplanJobTchListDTO();
    	eduTrplanJobTchListDTO.setCompNo(getUser(request).getCompNo());
        
        EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO = eduTrplanJobTchDetailService.findDetail(eduTrplanJobTchListDTO, getUser(request));
        eduTrplanJobTchDetailForm.setEduTrplanJobTchDetailDTO(eduTrplanJobTchDetailDTO);
    }

    private void updateDetail(EduTrplanJobTchDetailForm eduTrplanJobTchDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanJobTchDetailService eduTrplanJobTchDetailService = (EduTrplanJobTchDetailService) getBean("eduTrplanJobTchDetailService");
        EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO = eduTrplanJobTchDetailForm.getEduTrplanJobTchDetailDTO();
        
        eduTrplanJobTchDetailService.updateDetail(eduTrplanJobTchDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void insertDetail(EduTrplanJobTchDetailForm eduTrplanJobTchDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanJobTchDetailService eduTrplanJobTchDetailService = (EduTrplanJobTchDetailService) getBean("eduTrplanJobTchDetailService");
        EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO = eduTrplanJobTchDetailForm.getEduTrplanJobTchDetailDTO();
        
        eduTrplanJobTchDetailService.insertDetail(eduTrplanJobTchDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
