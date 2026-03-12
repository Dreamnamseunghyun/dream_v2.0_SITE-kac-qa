package enhance.kac.edu.treval.job.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracDetailDTO;
import enhance.kac.edu.treval.job.form.EduTrevalJobPracDetailForm;
import enhance.kac.edu.treval.job.service.EduTrevalJobPracDetailService;

/**
 * 직무교육훈련실기 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduTrevalJobPracDetail" name="eduTrevalJobPracDetailForm"
 *                input="/enhance/kac/edu/treval/job/eduTrevalJobPracDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrevalJobPracDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrevalJobPracDetailForm eduTrevalJobPracDetailForm = (EduTrevalJobPracDetailForm) form;
        
        switch (eduTrevalJobPracDetailForm.getStrutsAction())
        {
            case EduTrevalJobPracDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrevalJobPracDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduTrevalJobPracDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduTrevalJobPracDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduTrevalJobPracDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduTrevalJobPracDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }

    private void findDetail(HttpServletRequest request, EduTrevalJobPracDetailForm eduTrevalJobPracDetailForm)throws Exception 
    {   
    	EduTrevalJobPracDetailService eduTrevalJobPracDetailService = (EduTrevalJobPracDetailService)getBean("eduTrevalJobPracDetailService");
    	EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO = eduTrevalJobPracDetailForm.getEduTrevalJobPracCommonDTO();
    	
        EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO = eduTrevalJobPracDetailService.findDetail(eduTrevalJobPracCommonDTO, getUser(request));
        
        eduTrevalJobPracDetailForm.setEduTrevalJobPracDetailDTO(eduTrevalJobPracDetailDTO);
    }

    private void insertDetail(EduTrevalJobPracDetailForm eduTrevalJobPracDetailForm, HttpServletRequest request) throws Exception
    {
        EduTrevalJobPracDetailService eduTrevalJobPracDetailService = (EduTrevalJobPracDetailService) getBean("eduTrevalJobPracDetailService");
        EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO = eduTrevalJobPracDetailForm.getEduTrevalJobPracDetailDTO();
        
        eduTrevalJobPracDetailService.insertDetail(eduTrevalJobPracDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduTrevalJobPracDetailForm eduTrevalJobPracDetailForm, HttpServletRequest request) throws Exception
    {
    	EduTrevalJobPracDetailService eduTrevalJobPracDetailService = (EduTrevalJobPracDetailService) getBean("eduTrevalJobPracDetailService");
    	EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO = eduTrevalJobPracDetailForm.getEduTrevalJobPracDetailDTO();
        
        eduTrevalJobPracDetailService.updateDetail(eduTrevalJobPracDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
