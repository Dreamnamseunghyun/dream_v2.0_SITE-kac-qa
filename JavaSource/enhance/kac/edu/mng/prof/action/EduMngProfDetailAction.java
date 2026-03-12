package enhance.kac.edu.mng.prof.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;
import enhance.kac.edu.mng.prof.dto.EduMngProfDetailDTO;
import enhance.kac.edu.mng.prof.form.EduMngProfDetailForm;
import enhance.kac.edu.mng.prof.service.EduMngProfDetailService;


/**
 * 교수목록 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/eduMngProfDetail" name="eduMngProfDetailForm"
 *                input="/enhance/kac/edu/mng/prof/eduMngProfDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduMngProfDetail" path="/enhance/kac/edu/mng/prof/eduMngProfDetail.jsp"
 *                        redirect="false"
 */
public class EduMngProfDetailAction extends AuthAction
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
        EduMngProfDetailForm eduMngProfDetailForm = (EduMngProfDetailForm) form;
        
        switch (eduMngProfDetailForm.getStrutsAction())
        {
            case EduMngProfDetailAction.EDU_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduMngProfDetailForm);
                returnActionForward = mapping.findForward("eduMngProfDetail");
                break;
            case EduMngProfDetailAction.EDU_DETAIL_INPUT:
            	insertDetail(eduMngProfDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduMngProfDetailAction.EDU_DETAIL_UPDATE:
            	updateDetail(eduMngProfDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduMngProfDetail");
                break;
        }

        return returnActionForward;
    }
    
    

    /**
     * 교수목록 상세 조회
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduMngProfDetailForm
     */
    private void findDetail(HttpServletRequest request, EduMngProfDetailForm eduMngProfDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduMngProfDetailService eduMngProfDetailService = (EduMngProfDetailService)getBean("eduMngProfDetailService");
    	
    	EduMngProfCommonDTO eduMngProfCommonDTO = eduMngProfDetailForm.getEduMngProfCommonDTO();
    	
    	eduMngProfCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        EduMngProfDetailDTO eduMngProfDetailDTO = eduMngProfDetailService.findDetail(eduMngProfCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduMngProfDetailForm.setEduMngProfDetailDTO(eduMngProfDetailDTO);
    }
    /**
     * detail insert
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngProfDetailForm
     * @param request
     */
    private void insertDetail(EduMngProfDetailForm eduMngProfDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngProfDetailService eduMngProfDetailService = (EduMngProfDetailService) getBean("eduMngProfDetailService");
        
        EduMngProfDetailDTO eduMngProfDetailDTO = eduMngProfDetailForm.getEduMngProfDetailDTO();
        
        eduMngProfDetailDTO.setEnterBy(getUser(request).getUserId());
        eduMngProfDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngProfDetailService.insertDetail(eduMngProfDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngProfDetailForm
     * @param request
     */
    private void updateDetail(EduMngProfDetailForm eduMngProfDetailForm, HttpServletRequest request) throws Exception
    {
    	EduMngProfDetailService eduMngProfDetailService = (EduMngProfDetailService) getBean("eduMngProfDetailService");
        
    	EduMngProfDetailDTO eduMngProfDetailDTO = eduMngProfDetailForm.getEduMngProfDetailDTO();
        
        eduMngProfDetailDTO.setEnterBy(getUser(request).getUserId());
        eduMngProfDetailDTO.setCompNo(getUser(request).getCompNo());
        
        eduMngProfDetailService.updateDetail(eduMngProfDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}