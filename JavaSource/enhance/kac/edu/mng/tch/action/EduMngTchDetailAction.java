package enhance.kac.edu.mng.tch.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchDetailDTO;
import enhance.kac.edu.mng.tch.form.EduMngTchDetailForm;
import enhance.kac.edu.mng.tch.service.EduMngTchDetailService;

/**
 * 교관관리 - 상세 action
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduMngTchDetail" name="eduMngTchDetailForm"
 *                input="/enhance/kac/edu/mng/tch/eduMngTchDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduMngTchDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_UPDATE       = 1003;
   
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngTchDetailForm eduMngTchDetailForm = (EduMngTchDetailForm) form;
        
        switch (eduMngTchDetailForm.getStrutsAction())
        {
            case EduMngTchDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduMngTchDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduMngTchDetailAction.EDU_DETAIL_INPUT:
                // 페이지 조회
                this.insertDetail(request, eduMngTchDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduMngTchDetailAction.EDU_DETAIL_UPDATE:
                // 페이지 조회
                this.updateDetail(request, eduMngTchDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduMngTchDetailForm eduMngTchDetailForm) throws Exception 
    {   
    	EduMngTchDetailService eduMngTchDetailService = (EduMngTchDetailService)getBean("eduMngTchDetailService");
    	EduMngTchCommonDTO eduMngTchCommonDTO = eduMngTchDetailForm.getEduMngTchCommonDTO();
    	eduMngTchCommonDTO.setCompNo(getUser(request).getCompNo());
        EduMngTchDetailDTO eduMngTchDetailDTO = eduMngTchDetailService.findDetail(eduMngTchCommonDTO, getUser(request));
        
        eduMngTchDetailForm.setEduMngTchDetailDTO(eduMngTchDetailDTO);
    }
    
    private void insertDetail(HttpServletRequest request, EduMngTchDetailForm eduMngTchDetailForm) throws Exception 
    {
        EduMngTchDetailService eduMngTchDetailService = (EduMngTchDetailService)getBean("eduMngTchDetailService");
        EduMngTchDetailDTO eduMngTchDetailDTO = eduMngTchDetailForm.getEduMngTchDetailDTO();
        
        eduMngTchDetailDTO.setEnterBy(getUser(request).getUserId());
        eduMngTchDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngTchDetailService.insertDetail(eduMngTchDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(HttpServletRequest request, EduMngTchDetailForm eduMngTchDetailForm) throws Exception 
    {
        EduMngTchDetailService eduMngTchDetailService = (EduMngTchDetailService)getBean("eduMngTchDetailService");
        EduMngTchDetailDTO eduMngTchDetailDTO = eduMngTchDetailForm.getEduMngTchDetailDTO();
        
        eduMngTchDetailDTO.setEnterBy(getUser(request).getUserId());
        eduMngTchDetailDTO.setCompNo(getUser(request).getCompNo());

        eduMngTchDetailService.updateDetail(eduMngTchDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }    
}
