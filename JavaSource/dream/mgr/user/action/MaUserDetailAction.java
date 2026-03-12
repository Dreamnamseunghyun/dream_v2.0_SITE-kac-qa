package dream.mgr.user.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.mgr.user.dto.MaUserCommonDTO;
import dream.mgr.user.dto.MaUserDetailDTO;
import dream.mgr.user.form.MaUserDetailForm;
import dream.mgr.user.service.MaUserDetailService;

/**
 * 사용자 - 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maUserDetail" name="maUserDetailForm"
 *                input="/dream/mgr/user/maUserDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maUserDetail" path="/dream/mgr/user/maUserDetail.jsp"
 *                        redirect="false"
 */
public class MaUserDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int USER_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int USER_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int USER_DETAIL_UPDATE 		= 1003;
    /** 중복 체크 */
    public static final int USER_DETAIL_CHECK 		= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaUserDetailForm maUserDetailForm = (MaUserDetailForm) form;
        
        switch (maUserDetailForm.getStrutsAction())
        {
            case MaUserDetailAction.USER_DETAIL_INIT:
                this.findDetail(request, maUserDetailForm);
                returnActionForward = mapping.findForward("maUserDetail");
                break;
            case MaUserDetailAction.USER_DETAIL_INPUT:
            	insertDetail(maUserDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaUserDetailAction.USER_DETAIL_UPDATE:
            	updateDetail(maUserDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaUserDetailAction.USER_DETAIL_CHECK:
            	validUserNo(maUserDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maUserDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 사용자 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maUserDetailForm
     */
    private void findDetail(HttpServletRequest request, MaUserDetailForm maUserDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaUserDetailService maUserDetailService = (MaUserDetailService)getBean("maUserDetailService");

        // 넘겨진 사용자번호 구함
    	MaUserCommonDTO maUserCommonDTO = maUserDetailForm.getMaUserCommonDTO();
        
        // 조회된 상세 부분
        MaUserDetailDTO maUserDetailDTO = maUserDetailService.findDetail(maUserCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maUserDetailForm.setMaUserDetailDTO(maUserDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maUserDetailForm
     * @param request
     */
    private void insertDetail(MaUserDetailForm maUserDetailForm, HttpServletRequest request) throws Exception
    {
        MaUserDetailService maUserDetailService = (MaUserDetailService) getBean("maUserDetailService");
        
        MaUserDetailDTO maUserDetailDTO = maUserDetailForm.getMaUserDetailDTO();
        
        maUserDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maUserDetailService.insertDetail(maUserDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUserDetailForm
     * @param request
     */
    private void updateDetail(MaUserDetailForm maUserDetailForm, HttpServletRequest request) throws Exception
    {
    	MaUserDetailService maUserDetailService = (MaUserDetailService) getBean("maUserDetailService");
        
        MaUserDetailDTO maUserDetailDTO = maUserDetailForm.getMaUserDetailDTO();
        
        maUserDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maUserDetailService.updateDetail(maUserDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * valid user id
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUserDetailForm
     * @param request
     */
    private void validUserNo(MaUserDetailForm maUserDetailForm, HttpServletRequest request) throws Exception
    {
    	MaUserDetailService maUserDetailService = (MaUserDetailService) getBean("maUserDetailService");
        
        MaUserDetailDTO maUserDetailDTO = maUserDetailForm.getMaUserDetailDTO();
        
        maUserDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        String isValid = maUserDetailService.validUserNo(maUserDetailDTO, getUser(request));
        
        setAjaxDesc(request, isValid);
    }

}