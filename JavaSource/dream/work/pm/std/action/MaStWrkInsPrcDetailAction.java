package dream.work.pm.std.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pm.std.dto.MaStWrkInsPrcDetailDTO;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointDetailDTO;
import dream.work.pm.std.form.MaStWrkInsPrcDetailForm;
import dream.work.pm.std.service.MaStWrkInsPrcDetailService;

/**
 * 표준항목 리스트 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maStWrkInsPrcDetail" name="maStWrkInsPrcDetailForm"
 *                input="/dream/work/pm/std/maStWrkInsPrcDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maStWrkInsPrcDetail" path="/dream/work/pm/std/maStWrkInsPrcDetail.jsp"
 *                        redirect="false"
 */
public class MaStWrkInsPrcDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int STD_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int STD_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int STD_DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaStWrkInsPrcDetailForm maStWrkInsPrcDetailForm = (MaStWrkInsPrcDetailForm) form;
        
        switch (maStWrkInsPrcDetailForm.getStrutsAction())
        {
            case MaStWrkInsPrcDetailAction.STD_DETAIL_INIT:
                this.findDetail(request, maStWrkInsPrcDetailForm);
                returnActionForward = mapping.findForward("maStWrkInsPrcDetail");
                break;
            case MaStWrkInsPrcDetailAction.STD_DETAIL_INPUT:
            	insertDetail(maStWrkInsPrcDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaStWrkInsPrcDetailAction.STD_DETAIL_UPDATE:
            	updateDetail(maStWrkInsPrcDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maStWrkInsPrcDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 표준항목 리스트 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maStWrkInsPrcDetailForm
     */
    private void findDetail(HttpServletRequest request, MaStWrkInsPrcDetailForm maStWrkInsPrcDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaStWrkInsPrcDetailService maStWrkInsPrcDetailService = (MaStWrkInsPrcDetailService)getBean("maStWrkInsPrcDetailService");
    	// 넘겨진 표준항목번호 구함
    	MaStWrkInsPrcListDTO maStWrkInsPrcListDTO = maStWrkInsPrcDetailForm.getMaStWrkInsPrcListDTO();
        // 조회된 상세 부분
        MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO = maStWrkInsPrcDetailService.findDetail(maStWrkInsPrcListDTO, getUser(request));
        // 조회된 상세  셋팅한다.
        maStWrkInsPrcDetailForm.setMaStWrkInsPrcDetailDTO(maStWrkInsPrcDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maStWrkInsPrcDetailForm
     * @param request
     */
    private void insertDetail(MaStWrkInsPrcDetailForm maStWrkInsPrcDetailForm, HttpServletRequest request) throws Exception
    {
        MaStWrkInsPrcDetailService maStWrkInsPrcDetailService = (MaStWrkInsPrcDetailService) getBean("maStWrkInsPrcDetailService");
        
        MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO = maStWrkInsPrcDetailForm.getMaStWrkInsPrcDetailDTO();
    	MaStdPointCommonDTO maStdPointCommonDTO = maStWrkInsPrcDetailForm.getMaStdPointCommonDTO();
    	MaStdPointDetailDTO maStdPointDetailDTO=maStWrkInsPrcDetailForm.getMaStdPointDetailDTO();
    	
    	maStWrkInsPrcDetailDTO.setCompNo((getUser(request).getCompNo()));
        maStWrkInsPrcDetailDTO.setStWrkId(maStdPointCommonDTO.getStWrkId());
        maStWrkInsPrcDetailDTO.setStWrkPointId(maStdPointDetailDTO.getStWrkPointId());
        
        maStWrkInsPrcDetailService.insertDetail(maStWrkInsPrcDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStWrkInsPrcDetailForm
     * @param request
     */
    private void updateDetail(MaStWrkInsPrcDetailForm maStWrkInsPrcDetailForm, HttpServletRequest request) throws Exception
    {
    	MaStWrkInsPrcDetailService maStWrkInsPrcDetailService = (MaStWrkInsPrcDetailService) getBean("maStWrkInsPrcDetailService");
        
        MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO = maStWrkInsPrcDetailForm.getMaStWrkInsPrcDetailDTO();
    	MaStdPointCommonDTO maStdPointCommonDTO = maStWrkInsPrcDetailForm.getMaStdPointCommonDTO();
    	MaStdPointDetailDTO maStdPointDetailDTO=maStWrkInsPrcDetailForm.getMaStdPointDetailDTO();
    	
    	maStWrkInsPrcDetailDTO.setCompNo((getUser(request).getCompNo()));
        maStWrkInsPrcDetailDTO.setStWrkId(maStdPointCommonDTO.getStWrkId());
        maStWrkInsPrcDetailDTO.setStWrkPointId(maStdPointDetailDTO.getStWrkPointId());
        
        maStWrkInsPrcDetailService.updateDetail(maStWrkInsPrcDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

}