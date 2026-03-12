package enhance.kac.edu.trainrecord.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkDetailDTO;
import enhance.kac.edu.trainrecord.form.EduTrainRecordWorkDetailForm;
import enhance.kac.edu.trainrecord.service.EduTrainRecordWorkDetailService;

/**
 * 교육훈련기록부 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduTrainRecordWorkDetail" name="eduTrainRecordWorkDetailForm"
 *                input="/enhance/kac/edu/trainrecord/eduTrainRecordWorkDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrainRecordWorkDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrainRecordWorkDetailForm eduTrainRecordWorkDetailForm = (EduTrainRecordWorkDetailForm) form;
        
        switch (eduTrainRecordWorkDetailForm.getStrutsAction())
        {
            case EduTrainRecordWorkDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrainRecordWorkDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrainRecordWorkDetailForm eduTrainRecordWorkDetailForm)throws Exception 
    {   
    	EduTrainRecordWorkDetailService eduTrainRecordWorkDetailService = (EduTrainRecordWorkDetailService)getBean("eduTrainRecordWorkDetailService");
    	
    	EduTrainRecordCommonDTO eduTrainRecordCommonDTO = eduTrainRecordWorkDetailForm.getEduTrainRecordCommonDTO();
    	EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO = eduTrainRecordWorkDetailForm.getEduTrainRecordWorkCommonDTO();
    	eduTrainRecordWorkCommonDTO.setCompNo(getUser(request).getCompNo());
        EduTrainRecordWorkDetailDTO eduTrainRecordWorkDetailDTO = eduTrainRecordWorkDetailService.findDetail(eduTrainRecordCommonDTO, eduTrainRecordWorkCommonDTO, getUser(request));
        
        eduTrainRecordWorkDetailForm.setEduTrainRecordWorkDetailDTO(eduTrainRecordWorkDetailDTO);
    }
}
