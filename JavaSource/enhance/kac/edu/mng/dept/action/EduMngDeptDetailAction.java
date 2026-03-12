package enhance.kac.edu.mng.dept.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptDetailDTO;
import enhance.kac.edu.mng.dept.form.EduMngDeptDetailForm;
import enhance.kac.edu.mng.dept.service.EduMngDeptDetailService;

/**
 * 교육조직관리 - 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/eduMngDeptDetail" name="eduMngDeptDetailForm"
 *                input="/enhance/kac/edu/mng/dept/eduMngDeptDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduMngDeptDetail" path="/enhance/kac/edu/mng/dept/eduMngDeptDetail.jsp"
 *                        redirect="false"
 */
public class EduMngDeptDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DEPT_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int DEPT_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int DEPT_DETAIL_UPDATE 		= 1003;
    /** 중복 체크 */
    public static final int DEPT_DETAIL_CHECK 		= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngDeptDetailForm eduMngDeptDetailForm = (EduMngDeptDetailForm) form;
        
        switch (eduMngDeptDetailForm.getStrutsAction())
        {
            case EduMngDeptDetailAction.DEPT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduMngDeptDetailForm);
                returnActionForward = mapping.findForward("eduMngDeptDetail");
                break;
            case EduMngDeptDetailAction.DEPT_DETAIL_INPUT:
            	insertDetail(eduMngDeptDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduMngDeptDetailAction.DEPT_DETAIL_UPDATE:
            	updateDetail(eduMngDeptDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduMngDeptDetailAction.DEPT_DETAIL_CHECK:
            	validDeptNo(eduMngDeptDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("eduMngDeptDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 교육조직관리 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduMngDeptDetailForm
     */
    private void findDetail(HttpServletRequest request, EduMngDeptDetailForm eduMngDeptDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduMngDeptDetailService eduMngDeptDetailService = (EduMngDeptDetailService)getBean("eduMngDeptDetailService");

    	EduMngDeptCommonDTO eduMngDeptCommonDTO=eduMngDeptDetailForm.getEduMngDeptCommonDTO();
        // 넘겨진 조직코드 구함
        String compNo = eduMngDeptCommonDTO.getCompNo();
        
        // 조회된 상세 부분
        EduMngDeptDetailDTO eduMngDeptDetailDTO = eduMngDeptDetailService.findDetail(eduMngDeptCommonDTO,getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduMngDeptDetailForm.setEduMngDeptDetailDTO(eduMngDeptDetailDTO);
    }
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param eduMngDeptDetailForm
     * @param request
     */
    private void insertDetail(EduMngDeptDetailForm eduMngDeptDetailForm, HttpServletRequest request) throws Exception
    {
        EduMngDeptDetailService eduMngDeptDetailService = (EduMngDeptDetailService) getBean("eduMngDeptDetailService");
        
        EduMngDeptDetailDTO eduMngDeptDetailDTO = eduMngDeptDetailForm.getEduMngDeptDetailDTO();
        
        eduMngDeptDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        eduMngDeptDetailService.insertDetail(eduMngDeptDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptDetailForm
     * @param request
     */
    private void updateDetail(EduMngDeptDetailForm eduMngDeptDetailForm, HttpServletRequest request) throws Exception
    {
    	EduMngDeptDetailService eduMngDeptDetailService = (EduMngDeptDetailService) getBean("eduMngDeptDetailService");
        
        EduMngDeptDetailDTO eduMngDeptDetailDTO = eduMngDeptDetailForm.getEduMngDeptDetailDTO();
        
        eduMngDeptDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        eduMngDeptDetailService.updateDetail(eduMngDeptDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * valid dept no
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptDetailForm
     * @param request
     */
    private void validDeptNo(EduMngDeptDetailForm eduMngDeptDetailForm, HttpServletRequest request) throws Exception
    {
    	EduMngDeptDetailService eduMngDeptDetailService = (EduMngDeptDetailService) getBean("eduMngDeptDetailService");
        
        EduMngDeptDetailDTO eduMngDeptDetailDTO = eduMngDeptDetailForm.getEduMngDeptDetailDTO();
        
        eduMngDeptDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        String isValid = eduMngDeptDetailService.validDeptNo(eduMngDeptDetailDTO);
        
        setAjaxDesc(request, isValid);
    }
    
}