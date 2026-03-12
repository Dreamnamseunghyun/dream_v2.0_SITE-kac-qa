package enhance.kac.edu.trainrecord.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertDetailDTO;
import enhance.kac.edu.trainrecord.form.EduTrainRecordCertDetailForm;
import enhance.kac.edu.trainrecord.service.EduTrainRecordCertDetailService;

/**
 * 교육훈련기록부 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduTrainRecordCertDetail" name="eduTrainRecordCertDetailForm"
 *                input="/enhance/kac/edu/trainrecord/eduTrainRecordCertDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrainRecordCertDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrainRecordCertDetailForm eduTrainRecordCertDetailForm = (EduTrainRecordCertDetailForm) form;
        
        switch (eduTrainRecordCertDetailForm.getStrutsAction())
        {
            case EduTrainRecordCertDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrainRecordCertDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrainRecordCertDetailForm eduTrainRecordCertDetailForm)throws Exception 
    {   
    	EduTrainRecordCertDetailService eduTrainRecordCertDetailService = (EduTrainRecordCertDetailService)getBean("eduTrainRecordCertDetailService");
    	
    	EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO = eduTrainRecordCertDetailForm.getEduTrainRecordCertCommonDTO();
    	eduTrainRecordCertCommonDTO.setCompNo(getUser(request).getCompNo());
        EduTrainRecordCertDetailDTO eduTrainRecordCertDetailDTO = eduTrainRecordCertDetailService.findDetail(eduTrainRecordCertCommonDTO, getUser(request));
        
        eduTrainRecordCertDetailForm.setEduTrainRecordCertDetailDTO(eduTrainRecordCertDetailDTO);
    }
}
