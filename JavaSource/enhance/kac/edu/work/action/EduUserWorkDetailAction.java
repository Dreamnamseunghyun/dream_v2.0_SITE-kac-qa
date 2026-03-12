package enhance.kac.edu.work.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDetailDTO;
import enhance.kac.edu.work.form.EduUserWorkDetailForm;
import enhance.kac.edu.work.service.EduUserWorkDetailService;

/**
 * 개인별근무표 상세 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduUserWorkDetail" name="eduUserWorkDetailForm"
 *                input="/enhance/kac/edu/work/eduUserWorkDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduUserWorkDetail" path="/enhance/kac/edu/work/eduUserWorkDetail.jsp"
 *                        redirect="false"
 */
public class EduUserWorkDetailAction extends AuthAction
{
    public static final int EDU_DETAIL_INIT         = 1001;
    public static final int EDU_DETAIL_INPUT        = 1002;
    public static final int EDU_DETAIL_MOVE         = 1003;
    public static final int EDU_DETAIL_GROUP_CHANGE = 1004;
    public static final int EDU_DETAIL_UPDATE       = 1005;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduUserWorkDetailForm eduUserWorkDetailForm = (EduUserWorkDetailForm) form;
        
        switch (eduUserWorkDetailForm.getStrutsAction())
        {
            case EduUserWorkDetailAction.EDU_DETAIL_INIT:
                this.findDetail(request, eduUserWorkDetailForm);
                returnActionForward = mapping.findForward("eduUserWorkDetail");
                break;
            case EduUserWorkDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduUserWorkDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduUserWorkDetailAction.EDU_DETAIL_MOVE:
                moveDetail(eduUserWorkDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduUserWorkDetailAction.EDU_DETAIL_GROUP_CHANGE:
                changeDetail(eduUserWorkDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduUserWorkDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduUserWorkDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduUserWorkDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduUserWorkDetailForm eduUserWorkDetailForm)throws Exception 
    {   
    	EduUserWorkDetailService eduUserWorkDetailService = (EduUserWorkDetailService)getBean("eduUserWorkDetailService");
    	EduUserWorkCommonDTO eduUserWorkCommonDTO = eduUserWorkDetailForm.getEduUserWorkCommonDTO();
    	eduUserWorkCommonDTO.setCompNo(getUser(request).getCompNo());

    	EduUserWorkDetailDTO eduUserWorkDetailDTO = eduUserWorkDetailService.findDetail(eduUserWorkCommonDTO, getUser(request));
        
        eduUserWorkDetailForm.setEduUserWorkDetailDTO(eduUserWorkDetailDTO);
    }

    private void insertDetail(EduUserWorkDetailForm eduUserWorkDetailForm, HttpServletRequest request) throws Exception
    {
        EduUserWorkDetailService eduUserWorkDetailService = (EduUserWorkDetailService) getBean("eduUserWorkDetailService");
        EduUserWorkDetailDTO eduUserWorkDetailDTO = eduUserWorkDetailForm.getEduUserWorkDetailDTO();
        eduUserWorkDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserWorkDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserWorkDetailService.insertDetail(eduUserWorkDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    private void moveDetail(EduUserWorkDetailForm eduUserWorkDetailForm, HttpServletRequest request) throws Exception
    {
        EduUserWorkDetailService eduUserWorkDetailService = (EduUserWorkDetailService) getBean("eduUserWorkDetailService");
        EduUserWorkDetailDTO eduUserWorkDetailDTO = eduUserWorkDetailForm.getEduUserWorkDetailDTO();
        eduUserWorkDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserWorkDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserWorkDetailService.moveDetail(eduUserWorkDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void changeDetail(EduUserWorkDetailForm eduUserWorkDetailForm, HttpServletRequest request) throws Exception
    {
        EduUserWorkDetailService eduUserWorkDetailService = (EduUserWorkDetailService) getBean("eduUserWorkDetailService");
        EduUserWorkDetailDTO eduUserWorkDetailDTO = eduUserWorkDetailForm.getEduUserWorkDetailDTO();
        eduUserWorkDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserWorkDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserWorkDetailService.changeDetail(eduUserWorkDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void updateDetail(EduUserWorkDetailForm eduUserWorkDetailForm, HttpServletRequest request) throws Exception
    {
    	EduUserWorkDetailService eduUserWorkDetailService = (EduUserWorkDetailService) getBean("eduUserWorkDetailService");
    	EduUserWorkDetailDTO eduUserWorkDetailDTO = eduUserWorkDetailForm.getEduUserWorkDetailDTO();
        eduUserWorkDetailDTO.setEnterBy(getUser(request).getUserId());
        eduUserWorkDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduUserWorkDetailService.updateDetail(eduUserWorkDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
