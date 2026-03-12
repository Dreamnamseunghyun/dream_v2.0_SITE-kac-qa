package dream.org.emp.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.org.emp.dto.MaEmpDetailDTO;
import dream.org.emp.form.MaEmpDetailForm;
import dream.org.emp.service.MaEmpDetailService;

/**
 * 사원 - 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maEmpDetail" name="maEmpDetailForm"
 *                input="/dream/org/emp/maEmpDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEmpDetail" path="/dream/org/emp/maEmpDetail.jsp"
 *                        redirect="false"
 */
public class MaEmpDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EMP_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int EMP_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int EMP_DETAIL_UPDATE 		= 1003;
    /** 중복 체크 */
    public static final int EMP_DETAIL_CHECK 		= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEmpDetailForm maEmpDetailForm = (MaEmpDetailForm) form;
        
        switch (maEmpDetailForm.getStrutsAction())
        {
            case MaEmpDetailAction.EMP_DETAIL_INIT:
                this.findDetail(request, maEmpDetailForm);
                returnActionForward = mapping.findForward("maEmpDetail");
                break;
            case MaEmpDetailAction.EMP_DETAIL_INPUT:
            	insertDetail(maEmpDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEmpDetailAction.EMP_DETAIL_UPDATE:
            	updateDetail(maEmpDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEmpDetailAction.EMP_DETAIL_CHECK:
            	validEmpNo(maEmpDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maEmpDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 사원 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maEmpDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEmpDetailForm maEmpDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEmpDetailService maEmpDetailService = (MaEmpDetailService)getBean("maEmpDetailService");

        // 넘겨진 사원번호 구함
        String compNo = maEmpDetailForm.getMaEmpCommonDTO().getCompNo();
        String empId  = maEmpDetailForm.getMaEmpCommonDTO().getEmpId();
        
        // 조회된 상세 부분
        MaEmpDetailDTO maEmpDetailDTO = maEmpDetailService.findDetail(getUser(request), empId);
        
        // 조회된 상세  셋팅한다.
        maEmpDetailForm.setMaEmpDetailDTO(maEmpDetailDTO);
    }
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maEmpDetailForm
     * @param request
     */
    private void insertDetail(MaEmpDetailForm maEmpDetailForm, HttpServletRequest request) throws Exception
    {
        MaEmpDetailService maEmpDetailService = (MaEmpDetailService) getBean("maEmpDetailService");
        
        MaEmpDetailDTO maEmpDetailDTO = maEmpDetailForm.getMaEmpDetailDTO();
        
        maEmpDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maEmpDetailService.insertDetail(maEmpDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpDetailForm
     * @param request
     */
    private void updateDetail(MaEmpDetailForm maEmpDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEmpDetailService maEmpDetailService = (MaEmpDetailService) getBean("maEmpDetailService");
        
        MaEmpDetailDTO maEmpDetailDTO = maEmpDetailForm.getMaEmpDetailDTO();
        
        maEmpDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maEmpDetailService.updateDetail(maEmpDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * valid emp id
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpDetailForm
     * @param request
     */
    private void validEmpNo(MaEmpDetailForm maEmpDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEmpDetailService maEmpDetailService = (MaEmpDetailService) getBean("maEmpDetailService");
        
        MaEmpDetailDTO maEmpDetailDTO = maEmpDetailForm.getMaEmpDetailDTO();
        maEmpDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        String isValid = maEmpDetailService.validEmpNo(maEmpDetailDTO);
        
        setAjaxDesc(request, isValid);
    }

}