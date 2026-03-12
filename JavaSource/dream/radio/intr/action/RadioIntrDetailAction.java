package dream.radio.intr.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.dto.RadioIntrDetailDTO;
import dream.radio.intr.form.RadioIntrDetailForm;
import dream.radio.intr.service.RadioIntrDetailService;

/**
 * 상세 action
 * 
 * @author kim2107
 * @version $Id: RadioIntrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/radioIntrDetail" name="radioIntrDetailForm"
 *                input="/dream/radio/intr/radioIntrDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="radioIntrDetail" path="/dream/radio/intr/radioIntrDetail.jsp"
 *                        redirect="false"
 */
public class RadioIntrDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int DETAIL_INPUT 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        RadioIntrDetailForm radioIntrDetailForm = (RadioIntrDetailForm) form;
        
        switch (radioIntrDetailForm.getStrutsAction())
        {
            case RadioIntrDetailAction.DETAIL_INIT:
                this.findDetail(request, radioIntrDetailForm);
                returnActionForward = mapping.findForward("radioIntrDetail");
                break;
            case RadioIntrDetailAction.DETAIL_UPDATE:
            	updateDetail(radioIntrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case RadioIntrDetailAction.DETAIL_INPUT:
            	insertDetail(radioIntrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("radioIntrDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 질의 상세 조회
     * @author kim2107
     * @version $Id: RadioIntrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param radioIntrDetailForm
     */
    private void findDetail(HttpServletRequest request, RadioIntrDetailForm radioIntrDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	RadioIntrDetailService radioIntrDetailService = (RadioIntrDetailService)getBean("radioIntrDetailService");
    	RadioIntrCommonDTO radioIntrCommonDTO = radioIntrDetailForm.getRadioIntrCommonDTO();
    	radioIntrCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        RadioIntrDetailDTO radioIntrDetailDTO = radioIntrDetailService.findDetail(radioIntrCommonDTO, getUser(request));

        // 조회된 상세  셋팅한다.
        radioIntrDetailForm.setRadioIntrDetailDTO(radioIntrDetailDTO);
    }
    
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: RadioIntrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrDetailForm
     * @param request
     */
    private void insertDetail(RadioIntrDetailForm radioIntrDetailForm, HttpServletRequest request) throws Exception
    {
    	RadioIntrDetailService radioIntrDetailService = (RadioIntrDetailService) getBean("radioIntrDetailService");
        RadioIntrDetailDTO radioIntrDetailDTO = radioIntrDetailForm.getRadioIntrDetailDTO();
        radioIntrDetailDTO.setCompNo(getUser(request).getCompNo());
        radioIntrDetailService.insertDetail(radioIntrDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id: RadioIntrDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrDetailForm
     * @param request
     */
    private void updateDetail(RadioIntrDetailForm radioIntrDetailForm, HttpServletRequest request) throws Exception
    {
    	RadioIntrDetailService radioIntrDetailService = (RadioIntrDetailService) getBean("radioIntrDetailService");
        RadioIntrDetailDTO radioIntrDetailDTO = radioIntrDetailForm.getRadioIntrDetailDTO();
        radioIntrDetailDTO.setCompNo(getUser(request).getCompNo());
        radioIntrDetailService.updateDetail(radioIntrDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}