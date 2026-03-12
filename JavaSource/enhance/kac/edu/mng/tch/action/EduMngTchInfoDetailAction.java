package enhance.kac.edu.mng.tch.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoDetailDTO;
import enhance.kac.edu.mng.tch.form.EduMngTchInfoDetailForm;
import enhance.kac.edu.mng.tch.service.EduMngTchInfoDetailService;


/**
 * 교관관리 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduMngTchInfoDetail" name="eduMngTchInfoDetailForm"
 *                input="/enhance/kac/edu/mng/tch/eduMngTchInfoDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduMngTchInfoDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_DETAIL_INIT         = 1001;
    /** 저장 */
    public static final int EDU_DETAIL_INPUT        = 1002;
    /** 수정 */
    public static final int EDU_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngTchInfoDetailForm eduMngTchInfoDetailForm = (EduMngTchInfoDetailForm) form;
        
        switch (eduMngTchInfoDetailForm.getStrutsAction())
        {
            case EduMngTchInfoDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduMngTchInfoDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduMngTchInfoDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduMngTchInfoDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduMngTchInfoDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduMngTchInfoDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduMngTchInfoDetailForm eduMngTchInfoDetailForm)throws Exception 
    {   
    	EduMngTchInfoDetailService eduMngTchInfoDetailService = (EduMngTchInfoDetailService)getBean("eduMngTchInfoDetailService");
    	
    	EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO = eduMngTchInfoDetailForm.getEduMngTchInfoCommonDTO();
    	eduMngTchInfoCommonDTO.setCompNo(getUser(request).getCompNo());
        EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO = eduMngTchInfoDetailService.findDetail(eduMngTchInfoCommonDTO, getUser(request));
        
        eduMngTchInfoDetailForm.setEduMngTchInfoDetailDTO(eduMngTchInfoDetailDTO);
    }

    private void insertDetail(EduMngTchInfoDetailForm eduMngTchInfoDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngTchInfoDetailService eduMngTchInfoDetailService = (EduMngTchInfoDetailService) getBean("eduMngTchInfoDetailService");
        
        EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO = eduMngTchInfoDetailForm.getEduMngTchInfoDetailDTO();
        
        eduMngTchInfoDetailDTO.setEnterBy(getUser(request).getUserId());
        eduMngTchInfoDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngTchInfoDetailService.insertDetail(eduMngTchInfoDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduMngTchInfoDetailForm eduMngTchInfoDetailForm, HttpServletRequest request) throws Exception
    {
    	EduMngTchInfoDetailService eduMngTchInfoDetailService = (EduMngTchInfoDetailService) getBean("eduMngTchInfoDetailService");
        
    	EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO = eduMngTchInfoDetailForm.getEduMngTchInfoDetailDTO();
        
        eduMngTchInfoDetailDTO.setEnterBy(getUser(request).getUserId());
        eduMngTchInfoDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngTchInfoDetailService.updateDetail(eduMngTchInfoDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}