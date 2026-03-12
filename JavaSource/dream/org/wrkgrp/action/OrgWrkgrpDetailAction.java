package dream.org.wrkgrp.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.invt.list.dto.InvtDetailDTO;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;
import dream.org.wrkgrp.dto.OrgWrkgrpDetailDTO;
import dream.org.wrkgrp.form.OrgWrkgrpDetailForm;
import dream.org.wrkgrp.service.OrgWrkgrpDetailService;

/**
 * 작업그룹 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/orgWrkgrpDetail" name="orgWrkgrpDetailForm"
 *                input="/dream/org/wrkgrp/orgWrkgrpDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="orgWrkgrpDetail" path="/dream/org/wrkgrp/orgWrkgrpDetail.jsp"
 *                        redirect="false"
 */
public class OrgWrkgrpDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WKCTR_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int WKCTR_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int WKCTR_DETAIL_UPDATE 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        OrgWrkgrpDetailForm orgWrkgrpDetailForm = (OrgWrkgrpDetailForm) form;
        
        switch (orgWrkgrpDetailForm.getStrutsAction())
        {
            case OrgWrkgrpDetailAction.WKCTR_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, orgWrkgrpDetailForm);
                returnActionForward = mapping.findForward("orgWrkgrpDetail");
                break;
            case OrgWrkgrpDetailAction.WKCTR_DETAIL_INPUT:
            	insertDetail(orgWrkgrpDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case OrgWrkgrpDetailAction.WKCTR_DETAIL_UPDATE:
            	updateDetail(orgWrkgrpDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("orgWrkgrpDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 작업그룹 상세 조회
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param orgWrkgrpDetailForm
     */
    private void findDetail(HttpServletRequest request, OrgWrkgrpDetailForm orgWrkgrpDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	OrgWrkgrpDetailService orgWrkgrpDetailService = (OrgWrkgrpDetailService)getBean("orgWrkgrpDetailService");

    	OrgWrkgrpCommonDTO orgWrkgrpCommonDTO = orgWrkgrpDetailForm.getOrgWrkgrpCommonDTO();
    	// 넘겨진 작업그룹No 구함
    	orgWrkgrpCommonDTO.setCompNo(getUser(request).getCompNo());
    	
        // 조회된 상세 부분
        OrgWrkgrpDetailDTO orgWrkgrpDetailDTO = orgWrkgrpDetailService.findDetail(orgWrkgrpCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        orgWrkgrpDetailForm.setOrgWrkgrpDetailDTO(orgWrkgrpDetailDTO);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id:  $
     * @since   1.0
     * 
     * @param orgWrkgrpDetailForm
     * @param request
     */
    private void insertDetail(OrgWrkgrpDetailForm orgWrkgrpDetailForm, HttpServletRequest request) throws Exception
    {
        OrgWrkgrpDetailService orgWrkgrpDetailService = (OrgWrkgrpDetailService) getBean("orgWrkgrpDetailService");
        
        OrgWrkgrpDetailDTO orgWrkgrpDetailDTO = orgWrkgrpDetailForm.getOrgWrkgrpDetailDTO();
        
        orgWrkgrpDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        orgWrkgrpDetailService.insertDetail(orgWrkgrpDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpDetailForm
     * @param request
     */
    private void updateDetail(OrgWrkgrpDetailForm orgWrkgrpDetailForm, HttpServletRequest request) throws Exception
    {
    	OrgWrkgrpDetailService orgWrkgrpDetailService = (OrgWrkgrpDetailService) getBean("orgWrkgrpDetailService");
        
        OrgWrkgrpDetailDTO orgWrkgrpDetailDTO = orgWrkgrpDetailForm.getOrgWrkgrpDetailDTO();
        
        orgWrkgrpDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        orgWrkgrpDetailService.updateDetail(orgWrkgrpDetailDTO);
        
        setAjaxStatus(request);
    }
    
}