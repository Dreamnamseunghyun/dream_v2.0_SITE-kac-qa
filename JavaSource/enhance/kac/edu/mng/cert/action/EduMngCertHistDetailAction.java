package enhance.kac.edu.mng.cert.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistDetailDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistListDTO;
import enhance.kac.edu.mng.cert.form.EduMngCertHistDetailForm;
import enhance.kac.edu.mng.cert.service.EduMngCertHistDetailService;

/**
 * 자격증관리 이력
 * @author  kim21017
 * @version $Id: EduMngCertHistDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduMngCertHistDetail" name="eduMngCertHistDetailForm"
 *                input="/enhance/kac/edu/mng/cert/eduMngCertHistDetail.jsp" scope="request"
 *                validate="false"
 */
public class EduMngCertHistDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_MNG_CERT_HIST_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int DETAIL_UPDATE                       = 6001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngCertHistDetailForm eduMngCertHistDetailForm = (EduMngCertHistDetailForm) form;
        switch (eduMngCertHistDetailForm.getStrutsAction())
        {
            case EduMngCertHistDetailAction.EDU_MNG_CERT_HIST_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduMngCertHistDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduMngCertHistDetailAction.DETAIL_UPDATE:
                updateDetail(request, response, eduMngCertHistDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, EduMngCertHistDetailForm eduMngCertHistDetailForm)throws Exception 
    {   
    	EduMngCertHistDetailService eduMngCertHistDetailService = (EduMngCertHistDetailService)getBean("eduMngCertHistDetailService");
    	EduMngCertHistListDTO eduMngCertHistListDTO = eduMngCertHistDetailForm.getEduMngCertHistListDTO();
        
        // 조회된 상세 부분
        EduMngCertHistDetailDTO eduMngCertHistDetailDTO = eduMngCertHistDetailService.findDetail(eduMngCertHistListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduMngCertHistDetailForm.setEduMngCertHistDetailDTO(eduMngCertHistDetailDTO);
    }
    
    /**
     * 수정
     * @author  jwchoi
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param eduMngCertHistDetailForm
     * @throws Exception
     */
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, EduMngCertHistDetailForm eduMngCertHistDetailForm) throws Exception
    {
        EduMngCertHistDetailService eduMngCertHistDetailService = (EduMngCertHistDetailService) getBean("eduMngCertHistDetailService");
        
        EduMngCertHistDetailDTO eduMngCertHistDetailDTO = eduMngCertHistDetailForm.getEduMngCertHistDetailDTO();
        
        eduMngCertHistDetailService.update(eduMngCertHistDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
}