package dream.radio.intr.ins.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dto.RadioIntrInsDetailDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;
import dream.radio.intr.ins.form.RadioIntrInsDetailForm;
import dream.radio.intr.ins.service.RadioIntrInsDetailService;

/**
 * 전파혼신관리-점검일자
 * @author  kim21017
 * @version $Id: RadioIntrInsDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/radioIntrInsDetail" name="radioIntrInsDetailForm"
 *                input="/dream/radio/intr/ins/radioIntrInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="radioIntrInsDetail" path="/dream/radio/intr/ins/radioIntrInsDetail.jsp"
 *                        redirect="false"
 */
public class RadioIntrInsDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int INS_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int INS_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int INS_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        RadioIntrInsDetailForm radioIntrInsDetailForm = (RadioIntrInsDetailForm) form;
        switch (radioIntrInsDetailForm.getStrutsAction())
        {
            case RadioIntrInsDetailAction.INS_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, radioIntrInsDetailForm);
                returnActionForward = mapping.findForward("radioIntrInsDetail");
                break;
            case RadioIntrInsDetailAction.INS_DETAIL_UPDATE:
            	updateDetail(radioIntrInsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case RadioIntrInsDetailAction.INS_DETAIL_INPUT:
            	insertDetail(radioIntrInsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("radioIntrInsDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: RadioIntrInsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param radioIntrInsDetailForm
     */
    private void findDetail(HttpServletRequest request, RadioIntrInsDetailForm radioIntrInsDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	RadioIntrInsDetailService radioIntrInsDetailService = (RadioIntrInsDetailService)getBean("radioIntrInsDetailService");

    	//  공항Id 구함
    	RadioIntrCommonDTO radioIntrCommonDTO = radioIntrInsDetailForm.getRadioIntrCommonDTO();
        // 전파혼신관리-점검일자id 구함
    	RadioIntrInsListDTO radioIntrInsListDTO = radioIntrInsDetailForm.getRadioIntrInsListDTO();
        
        // 조회된 상세 부분
        RadioIntrInsDetailDTO radioIntrInsDetailDTO = radioIntrInsDetailService.findDetail(radioIntrCommonDTO, radioIntrInsListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        radioIntrInsDetailForm.setRadioIntrInsDetailDTO(radioIntrInsDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: RadioIntrInsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrInsDetailForm
     * @param request
     */
    private void updateDetail(RadioIntrInsDetailForm radioIntrInsDetailForm, HttpServletRequest request) throws Exception
    {
    	RadioIntrInsDetailService radioIntrInsDetailService = (RadioIntrInsDetailService) getBean("radioIntrInsDetailService");
        
        RadioIntrInsDetailDTO radioIntrInsDetailDTO = radioIntrInsDetailForm.getRadioIntrInsDetailDTO();
        
        RadioIntrCommonDTO radioIntrCommonDTO=radioIntrInsDetailForm.getRadioIntrCommonDTO();
        radioIntrInsDetailDTO.setEnterBy(getUser(request).getUserId());
        radioIntrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        radioIntrInsDetailService.updateDetail(radioIntrInsDetailDTO,radioIntrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: RadioIntrInsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrInsDetailForm
     * @param request
     */
    private void insertDetail(RadioIntrInsDetailForm radioIntrInsDetailForm, HttpServletRequest request) throws Exception
    {
    	RadioIntrInsDetailService radioIntrInsDetailService = (RadioIntrInsDetailService) getBean("radioIntrInsDetailService");
        
        RadioIntrInsDetailDTO radioIntrInsDetailDTO = radioIntrInsDetailForm.getRadioIntrInsDetailDTO();
        
        RadioIntrCommonDTO radioIntrCommonDTO=radioIntrInsDetailForm.getRadioIntrCommonDTO();
        radioIntrInsDetailDTO.setEnterBy(getUser(request).getUserId());
        radioIntrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        radioIntrInsDetailService.insertDetail(radioIntrInsDetailDTO, radioIntrCommonDTO);
        
        setAjaxStatus(request);
    }
}