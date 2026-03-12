package dream.org.emp.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.org.emp.dto.OrgEmpWrkspcDetailDTO;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;
import dream.org.emp.form.OrgEmpWrkspcDetailForm;
import dream.org.emp.service.OrgEmpWrkspcDetailService;

/**
 * 사원별전문분야 item 상세
 * @author  hyosung
 * @version $Id: OrgEmpWrkspcDetailAction.java,v 1.0 2015/12/04 09:09:30 hyosung Exp $
 * @since   1.0
 * @struts:action path="/orgEmpWrkspcDetail" name="orgEmpWrkspcDetailForm"
 *                input="/dream/org/emp/orgEmpWrkspcDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="orgEmpWrkspcDetail" path="/dream/org/emp/orgEmpWrkspcDetail.jsp"
 *                        redirect="false"
 */
public class OrgEmpWrkspcDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WRKSPC_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int WRKSPC_DETAIL_UPDATE 		= 1002;
  
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        OrgEmpWrkspcDetailForm orgEmpWrkspcDetailForm = (OrgEmpWrkspcDetailForm) form;
        switch (orgEmpWrkspcDetailForm.getStrutsAction())
        {
            case OrgEmpWrkspcDetailAction.WRKSPC_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, orgEmpWrkspcDetailForm);
                returnActionForward = mapping.findForward("orgEmpWrkspcDetail");
                break;
            case OrgEmpWrkspcDetailAction.WRKSPC_DETAIL_UPDATE:
            	updateDetail(orgEmpWrkspcDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("orgEmpWrkspcDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 사원별전문분야 item 조회
     * @author kim2107
     * @version $Id: OrgEmpWrkspcDetailAction.java,v 1.2 2015/12/02 01:21:30 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param orgEmpWrkspcDetailForm
     */
    private void findDetail(HttpServletRequest request, OrgEmpWrkspcDetailForm orgEmpWrkspcDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	OrgEmpWrkspcDetailService orgEmpWrkspcDetailService = (OrgEmpWrkspcDetailService)getBean("orgEmpWrkspcDetailService");
    	MaEmpCommonDTO maEmpCommonDTO = orgEmpWrkspcDetailForm.getMaEmpCommonDTO();
    	OrgEmpWrkspcListDTO orgEmpWrkspcListDTO = orgEmpWrkspcDetailForm.getOrgEmpWrkspcListDTO();
    	maEmpCommonDTO.setCompNo(getUser(request).getCompNo());
    	maEmpCommonDTO.setUserLang(getUser(request).getLangId());
        // 조회된 상세 부분
        OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO = orgEmpWrkspcDetailService.findDetail(orgEmpWrkspcListDTO,maEmpCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        orgEmpWrkspcDetailForm.setOrgEmpWrkspcDetailDTO(orgEmpWrkspcDetailDTO);
    }
    /**
     * detail update
     * @author  hyosung
     * @version $Id: OrgEmpWrkspcDetailAction.java,v 1.2 2015/12/02 01:21:30 hyosung Exp $
     * @since   1.0
     * 
     * @param orgEmpWrkspcDetailForm
     * @param request
     */
    private void updateDetail(OrgEmpWrkspcDetailForm orgEmpWrkspcDetailForm, HttpServletRequest request) throws Exception
    {
    	OrgEmpWrkspcDetailService orgEmpWrkspcDetailService = (OrgEmpWrkspcDetailService) getBean("orgEmpWrkspcDetailService");
        
        OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO = orgEmpWrkspcDetailForm.getOrgEmpWrkspcDetailDTO();
        MaEmpCommonDTO maEmpCommonDTO = orgEmpWrkspcDetailForm.getMaEmpCommonDTO();
    	maEmpCommonDTO.setCompNo(getUser(request).getCompNo());
        
        orgEmpWrkspcDetailService.updateDetail(orgEmpWrkspcDetailDTO,maEmpCommonDTO);
        
        setAjaxStatus(request);
    }
    
}