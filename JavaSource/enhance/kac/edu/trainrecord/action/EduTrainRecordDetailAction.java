package enhance.kac.edu.trainrecord.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.comm.revision.service.CommRevService;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordDetailDTO;
import enhance.kac.edu.trainrecord.form.EduTrainRecordDetailForm;
import enhance.kac.edu.trainrecord.service.EduTrainRecordDetailService;

/**
 * 교육훈련기록부 - 상세 action
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduTrainRecordDetail" name="eduTrainRecordDetailForm"
 *                input="/enhance/kac/edu/trainrecord/eduTrainRecordDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduTrainRecordDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    
    public static final int EDU_DETAIL_PHOTO        = 1002;
   
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrainRecordDetailForm eduTrainRecordDetailForm = (EduTrainRecordDetailForm) form;
        
        switch (eduTrainRecordDetailForm.getStrutsAction())
        {
            case EduTrainRecordDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduTrainRecordDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduTrainRecordDetailAction.EDU_DETAIL_PHOTO:
                // 페이지 조회
                this.imgFileCopy(request, eduTrainRecordDetailForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduTrainRecordDetailForm eduTrainRecordDetailForm) throws Exception 
    {   
    	EduTrainRecordDetailService eduTrainRecordDetailService = (EduTrainRecordDetailService)getBean("eduTrainRecordDetailService");
    	EduTrainRecordCommonDTO eduTrainRecordCommonDTO = eduTrainRecordDetailForm.getEduTrainRecordCommonDTO();
    	eduTrainRecordCommonDTO.setCompNo(getUser(request).getCompNo());
        EduTrainRecordDetailDTO eduTrainRecordDetailDTO = eduTrainRecordDetailService.findDetail(eduTrainRecordCommonDTO, getUser(request));
        
        eduTrainRecordDetailForm.setEduTrainRecordDetailDTO(eduTrainRecordDetailDTO);
    }
    
    private void imgFileCopy(HttpServletRequest request, EduTrainRecordDetailForm eduTrainRecordDetailForm) throws Exception 
    {   
    	EduTrainRecordDetailService eduTrainRecordDetailService = (EduTrainRecordDetailService)getBean("eduTrainRecordDetailService");
    	EduTrainRecordCommonDTO eduTrainRecordCommonDTO = eduTrainRecordDetailForm.getEduTrainRecordCommonDTO();
    	eduTrainRecordCommonDTO.setCompNo(getUser(request).getCompNo());
        
    	String isValid = eduTrainRecordDetailService.imgFileCopy(eduTrainRecordCommonDTO, getUser(request));
        setAjaxDesc(request, isValid);
    }
}
