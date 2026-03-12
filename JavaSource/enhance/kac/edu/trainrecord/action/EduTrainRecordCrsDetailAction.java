package enhance.kac.edu.trainrecord.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsDetailDTO;
import enhance.kac.edu.trainrecord.form.EduTrainRecordCrsDetailForm;
import enhance.kac.edu.trainrecord.service.EduTrainRecordCrsDetailService;

/**
 * 교육훈련기록부 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduTrainRecordCrsDetail" name="eduTrainRecordCrsDetailForm"
 *                input="/enhance/kac/edu/trainrecord/eduTrainRecordCrsDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrainRecordCrsDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrainRecordCrsDetailForm eduTrainRecordCrsDetailForm = (EduTrainRecordCrsDetailForm) form;
        
        switch (eduTrainRecordCrsDetailForm.getStrutsAction())
        {
            case EduTrainRecordCrsDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrainRecordCrsDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrainRecordCrsDetailForm eduTrainRecordCrsDetailForm)throws Exception 
    {   
    	EduTrainRecordCrsDetailService eduTrainRecordCrsDetailService = (EduTrainRecordCrsDetailService)getBean("eduTrainRecordCrsDetailService");
    	
    	EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO = eduTrainRecordCrsDetailForm.getEduTrainRecordCrsCommonDTO();
    	eduTrainRecordCrsCommonDTO.setCompNo(getUser(request).getCompNo());
        EduTrainRecordCrsDetailDTO eduTrainRecordCrsDetailDTO = eduTrainRecordCrsDetailService.findDetail(eduTrainRecordCrsCommonDTO, getUser(request));
        
        eduTrainRecordCrsDetailForm.setEduTrainRecordCrsDetailDTO(eduTrainRecordCrsDetailDTO);
    }
}
