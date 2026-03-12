package enhance.dymos.mawo.madaily.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mawo.madaily.dto.MaWoDailyActDetailDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.form.MaWoDailyActDetailForm;
import enhance.dymos.mawo.madaily.service.MaWoDailyActDetailService;

/**
 * 일일작업 - Main Activities
 * @author  kim21017
 * @version $Id: MaWoDailyActDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maWoDailyActDetail" name="maWoDailyActDetailForm"
 *                input="/enhance/dymos/mawo/madaily/maWoDailyActDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoDailyActDetail" path="/enhance/dymos/mawo/madaily/maWoDailyActDetail.jsp"
 *                        redirect="false"
 */
public class MaWoDailyActDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoDailyActDetailForm maWoDailyActDetailForm = (MaWoDailyActDetailForm) form;
        String strutsAction = request.getParameter("strutsAction");
        if(strutsAction!="") maWoDailyActDetailForm.setStrutsAction(Integer.parseInt(strutsAction));
        switch (maWoDailyActDetailForm.getStrutsAction())
        {
            case MaWoDailyActDetailAction.DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maWoDailyActDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaWoDailyActDetailAction.DETAIL_UPDATE:
            	updateDetail(maWoDailyActDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDailyActDetailAction.DETAIL_INPUT:
            	insertDetail(maWoDailyActDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 일일작업-Main Act 상세 조회
     * @author kim2107
     * @version $Id: MaWoDailyActDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoDailyActDetailForm
     */
    private void findDetail(HttpServletRequest request, MaWoDailyActDetailForm maWoDailyActDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaWoDailyActDetailService maWoDailyActDetailService = (MaWoDailyActDetailService)getBean("maWoDailyActDetailService");

    	// 일일작업Id 구함
        String woDayListId = maWoDailyActDetailForm.getMaWoDailyCommonDTO().getWodaylistId();
        // 넘겨진 actid 구함
        String woDayActId = maWoDailyActDetailForm.getMaWoDailyActListDTO().getWoDayActId();
        
        // 조회된 상세 부분
        MaWoDailyActDetailDTO maWoDailyActDetailDTO = maWoDailyActDetailService.findDetail(woDayListId, woDayActId, getUser(request).getCompNo());
        
        // 조회된 상세  셋팅한다.
        maWoDailyActDetailForm.setMaWoDailyActDetailDTO(maWoDailyActDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaWoDailyActDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoDailyActDetailForm
     * @param request
     */
    private void updateDetail(MaWoDailyActDetailForm maWoDailyActDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoDailyActDetailService maWoDailyActDetailService = (MaWoDailyActDetailService) getBean("maWoDailyActDetailService");
        
        MaWoDailyActDetailDTO maWoDailyActDetailDTO = maWoDailyActDetailForm.getMaWoDailyActDetailDTO();
        MaWoDailyCommonDTO maWoDailyCommonDTO = maWoDailyActDetailForm.getMaWoDailyCommonDTO();
        maWoDailyActDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoDailyCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maWoDailyActDetailService.updateDetail(maWoDailyActDetailDTO,maWoDailyCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaWoDailyActDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoDailyActDetailForm
     * @param request
     */
    private void insertDetail(MaWoDailyActDetailForm maWoDailyActDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoDailyActDetailService maWoDailyActDetailService = (MaWoDailyActDetailService) getBean("maWoDailyActDetailService");
        
        MaWoDailyActDetailDTO maWoDailyActDetailDTO = maWoDailyActDetailForm.getMaWoDailyActDetailDTO();
        
        MaWoDailyCommonDTO maWoDailyCommonDTO = maWoDailyActDetailForm.getMaWoDailyCommonDTO();
        maWoDailyActDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoDailyCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maWoDailyActDetailService.insertDetail(maWoDailyActDetailDTO, maWoDailyCommonDTO);
        
        setAjaxStatus(request);
    }
}