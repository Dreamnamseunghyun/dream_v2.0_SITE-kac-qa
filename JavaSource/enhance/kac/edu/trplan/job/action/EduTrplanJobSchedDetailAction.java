package enhance.kac.edu.trplan.job.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;
import enhance.kac.edu.trplan.job.form.EduTrplanJobSchedDetailForm;
import enhance.kac.edu.trplan.job.service.EduTrplanJobSchedDetailService;

/**
 * 직무교육훈련 교과목
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduTrplanJobSchedDetail" name="eduTrplanJobSchedDetailForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobSchedDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrplanJobSchedDetailAction extends AuthAction
{
    public static final int EDU_TRPLAN_JOB_SCHED_DETAIL_INIT 	    = 1001;
    public static final int EDU_TRPLAN_JOB_SCHED_DETAIL_UPDATE 	    = 1002;
    public static final int EDU_TRPLAN_JOB_SCHED_DETAIL_INPUT 	    = 1003;
    public static final int EDU_TRPLAN_JOB_SCHED_DETAIL_COMPLETED   = 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanJobSchedDetailForm eduTrplanJobSchedDetailForm = (EduTrplanJobSchedDetailForm) form;
        switch (eduTrplanJobSchedDetailForm.getStrutsAction())
        {
            case EduTrplanJobSchedDetailAction.EDU_TRPLAN_JOB_SCHED_DETAIL_INIT:
                this.findDetail(request, eduTrplanJobSchedDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduTrplanJobSchedDetailAction.EDU_TRPLAN_JOB_SCHED_DETAIL_UPDATE:
            	updateDetail(eduTrplanJobSchedDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobSchedDetailAction.EDU_TRPLAN_JOB_SCHED_DETAIL_INPUT:
            	insertDetail(eduTrplanJobSchedDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobSchedDetailAction.EDU_TRPLAN_JOB_SCHED_DETAIL_COMPLETED:
                completeDetail(eduTrplanJobSchedDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrplanJobSchedDetailForm eduTrplanJobSchedDetailForm)throws Exception 
    {   
    	EduTrplanJobSchedDetailService eduTrplanJobSchedDetailService = (EduTrplanJobSchedDetailService)getBean("eduTrplanJobSchedDetailService");

    	EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO = eduTrplanJobSchedDetailForm.getEduTrplanJobSchedListDTO();
    	eduTrplanJobSchedListDTO.setCompNo(getUser(request).getCompNo());
        
        // 조회된 상세 부분
        EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO = eduTrplanJobSchedDetailService.findDetail(eduTrplanJobSchedListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduTrplanJobSchedDetailForm.setEduTrplanJobSchedDetailDTO(eduTrplanJobSchedDetailDTO);
    }

    private void updateDetail(EduTrplanJobSchedDetailForm eduTrplanJobSchedDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanJobSchedDetailService eduTrplanJobSchedDetailService = (EduTrplanJobSchedDetailService) getBean("eduTrplanJobSchedDetailService");
        EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO = eduTrplanJobSchedDetailForm.getEduTrplanJobSchedDetailDTO();
        
        eduTrplanJobSchedDetailService.updateDetail(eduTrplanJobSchedDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void insertDetail(EduTrplanJobSchedDetailForm eduTrplanJobSchedDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanJobSchedDetailService eduTrplanJobSchedDetailService = (EduTrplanJobSchedDetailService) getBean("eduTrplanJobSchedDetailService");
        EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO = eduTrplanJobSchedDetailForm.getEduTrplanJobSchedDetailDTO();
        
        eduTrplanJobSchedDetailService.insertDetail(eduTrplanJobSchedDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void completeDetail(EduTrplanJobSchedDetailForm eduTrplanJobSchedDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrplanJobSchedDetailService eduTrplanJobSchedDetailService = (EduTrplanJobSchedDetailService) getBean("eduTrplanJobSchedDetailService");
        EduTrplanJobCommonDTO eduTrplanJobCommonDTO = eduTrplanJobSchedDetailForm.getEduTrplanJobCommonDTO();
        EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO = eduTrplanJobSchedDetailForm.getEduTrplanJobSchedDetailDTO();
        
        eduTrplanJobSchedDetailService.completeDetail(eduTrplanJobCommonDTO, eduTrplanJobSchedDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
