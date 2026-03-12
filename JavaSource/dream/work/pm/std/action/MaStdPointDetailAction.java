package dream.work.pm.std.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointDetailDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;
import dream.work.pm.std.form.MaStdPointDetailForm;
import dream.work.pm.std.service.MaStdPointDetailService;

/**
 * 표준항목 리스트 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maStdPointDetail" name="maStdPointDetailForm"
 *                input="/dream/work/pm/std/maStdPointDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maStdPointDetail" path="/dream/work/pm/std/maStdPointDetail.jsp"
 *                        redirect="false"
 */
public class MaStdPointDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int STD_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int STD_DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int STD_DETAIL_UPDATE 		= 1003;
    
    /** Validation Arith */
    public static final int STD_VALID_ARITH 		= 2001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaStdPointDetailForm maStdPointDetailForm = (MaStdPointDetailForm) form;
        
        switch (maStdPointDetailForm.getStrutsAction())
        {
            case MaStdPointDetailAction.STD_DETAIL_INIT:
                this.findDetail(request, maStdPointDetailForm);
                returnActionForward = mapping.findForward("maStdPointDetail");
                break;
            case MaStdPointDetailAction.STD_DETAIL_INPUT:
            	insertDetail(maStdPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaStdPointDetailAction.STD_DETAIL_UPDATE:
            	updateDetail(maStdPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaStdPointDetailAction.STD_VALID_ARITH:
            	validArith(maStdPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maStdPointDetail");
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
     * @param maStdPointDetailForm
     */
    private void findDetail(HttpServletRequest request, MaStdPointDetailForm maStdPointDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaStdPointDetailService maStdPointDetailService = (MaStdPointDetailService)getBean("maStdPointDetailService");

        // 넘겨진 표준항목번호 구함
    	MaStdPointCommonDTO maStdPointCommonDTO = maStdPointDetailForm.getMaStdPointCommonDTO();
    	MaStdPointListDTO maStdPointListDTO = maStdPointDetailForm.getMaStdPointListDTO();
        
        // 조회된 상세 부분
        MaStdPointDetailDTO maStdPointDetailDTO = maStdPointDetailService.findDetail(maStdPointCommonDTO, maStdPointListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maStdPointDetailForm.setMaStdPointDetailDTO(maStdPointDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maStdPointDetailForm
     * @param request
     */
    private void insertDetail(MaStdPointDetailForm maStdPointDetailForm, HttpServletRequest request) throws Exception
    {
        MaStdPointDetailService maStdPointDetailService = (MaStdPointDetailService) getBean("maStdPointDetailService");
        
        MaStdPointDetailDTO maStdPointDetailDTO = maStdPointDetailForm.getMaStdPointDetailDTO();
    	MaStdPointCommonDTO maStdPointCommonDTO = maStdPointDetailForm.getMaStdPointCommonDTO();
        
        maStdPointDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maStdPointDetailService.insertDetail(maStdPointDetailDTO,maStdPointCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointDetailForm
     * @param request
     */
    private void updateDetail(MaStdPointDetailForm maStdPointDetailForm, HttpServletRequest request) throws Exception
    {
    	MaStdPointDetailService maStdPointDetailService = (MaStdPointDetailService) getBean("maStdPointDetailService");
        
        MaStdPointDetailDTO maStdPointDetailDTO = maStdPointDetailForm.getMaStdPointDetailDTO();
    	MaStdPointCommonDTO maStdPointCommonDTO = maStdPointDetailForm.getMaStdPointCommonDTO();
        
        maStdPointDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maStdPointDetailService.updateDetail(maStdPointDetailDTO,maStdPointCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointDetailForm
     * @param request
     */
    private void validArith(MaStdPointDetailForm maStdPointDetailForm, HttpServletRequest request) throws Exception
    {
    	MaStdPointDetailService maStdPointDetailService = (MaStdPointDetailService) getBean("maStdPointDetailService");
        
        MaStdPointDetailDTO maStdPointDetailDTO = maStdPointDetailForm.getMaStdPointDetailDTO();
        MaStdPointCommonDTO maStdPointCommonDTO = maStdPointDetailForm.getMaStdPointCommonDTO();
        
        String[][] isValid = maStdPointDetailService.validArith(maStdPointDetailDTO, maStdPointCommonDTO, getUser(request));
        
        setAjaxValues(request, isValid);
    }

}