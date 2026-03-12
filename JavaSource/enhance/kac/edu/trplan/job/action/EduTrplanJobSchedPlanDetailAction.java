package enhance.kac.edu.trplan.job.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;
import enhance.kac.edu.trplan.job.form.EduTrplanJobSchedPlanDetailForm;
import enhance.kac.edu.trplan.job.service.EduTrplanJobSchedPlanDetailService;

/**
 * 직무교육훈련 교과목
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduTrplanJobSchedPlanDetail" name="eduTrplanJobSchedPlanDetailForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobSchedPlanDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrplanJobSchedPlanDetailAction extends AuthAction
{
    public static final int EDU_TRPLAN_JOB_SCHED_PLANDETAIL_INIT 	= 1001;
    public static final int EDU_TRPLAN_JOB_SCHED_PLANDETAIL_UPDATE 	= 1002;
    public static final int EDU_TRPLAN_JOB_SCHED_PLANDETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrplanJobSchedPlanDetailForm eduTrplanJobSchedPlanDetailForm = (EduTrplanJobSchedPlanDetailForm) form;
        switch (eduTrplanJobSchedPlanDetailForm.getStrutsAction())
        {
            case EduTrplanJobSchedPlanDetailAction.EDU_TRPLAN_JOB_SCHED_PLANDETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrplanJobSchedPlanDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduTrplanJobSchedPlanDetailAction.EDU_TRPLAN_JOB_SCHED_PLANDETAIL_UPDATE:
            	updateDetail(eduTrplanJobSchedPlanDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrplanJobSchedPlanDetailAction.EDU_TRPLAN_JOB_SCHED_PLANDETAIL_INPUT:
            	insertDetail(eduTrplanJobSchedPlanDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrplanJobSchedPlanDetailForm eduTrplanJobSchedPlanDetailForm)throws Exception 
    {   
    	EduTrplanJobSchedPlanDetailService eduTrplanJobSchedPlanDetailService = (EduTrplanJobSchedPlanDetailService)getBean("eduTrplanJobSchedPlanDetailService");
    	EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO = eduTrplanJobSchedPlanDetailForm.getEduTrplanJobSchedPlanListDTO();
        
        EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO = eduTrplanJobSchedPlanDetailService.findDetail(eduTrplanJobSchedPlanListDTO, getUser(request));
        eduTrplanJobSchedPlanDetailForm.setEduTrplanJobSchedPlanDetailDTO(eduTrplanJobSchedPlanDetailDTO);
    }

    private void updateDetail(EduTrplanJobSchedPlanDetailForm eduTrplanJobSchedPlanDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanJobSchedPlanDetailService eduTrplanJobSchedPlanDetailService = (EduTrplanJobSchedPlanDetailService) getBean("eduTrplanJobSchedPlanDetailService");
        EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO = eduTrplanJobSchedPlanDetailForm.getEduTrplanJobSchedPlanDetailDTO();
        
        eduTrplanJobSchedPlanDetailService.updateDetail(eduTrplanJobSchedPlanDetailDTO, getUser(request));
        setAjaxStatus(request);
    }

    private void insertDetail(EduTrplanJobSchedPlanDetailForm eduTrplanJobSchedPlanDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrplanJobSchedPlanDetailService eduTrplanJobSchedPlanDetailService = (EduTrplanJobSchedPlanDetailService) getBean("eduTrplanJobSchedPlanDetailService");
        EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO = eduTrplanJobSchedPlanDetailForm.getEduTrplanJobSchedPlanDetailDTO();
        
        eduTrplanJobSchedPlanDetailService.insertDetail(eduTrplanJobSchedPlanDetailDTO, getUser(request));
        setAjaxStatus(request);
    }
}
