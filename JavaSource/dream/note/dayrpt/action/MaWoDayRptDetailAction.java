package dream.note.dayrpt.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.note.dayrpt.form.MaWoDayRptDetailForm;
import dream.note.dayrpt.service.MaWoDayRptDetailService;

/**
 * 업무일지 - 상세 action
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/maWoDayRptDetail" name="maWoDayRptDetailForm"
 *                input="/dream/note/dayrpt/maWoDayRptDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptFInsDetail" name="maWoDayRptDetailForm"
 *                input="/dream/note/dayrptfins/maWoDayRptFInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptFuncInsDetail" name="maWoDayRptDetailForm"
 *                input="/dream/note/dayrptfuncins/maWoDayRptFuncInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptRadioInsDetail" name="maWoDayRptDetailForm"
 *                input="/dream/note/dayrptradioins/maWoDayRptRadioInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptRInsDetail" name="maWoDayRptDetailForm"
 *                input="/dream/note/dayrptrins/maWoDayRptRInsDetail.jsp" scope="request"
 *                validate="false"
 */
public class MaWoDayRptDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT         = 1001;
    /** 수정 */
    public static final int DETAIL_UPDATE       = 1002;
    /** 생성 */
    public static final int DETAIL_INPUT        = 1003;
    /** PM List 확인 */
    public static final int CHECK_PM_LIST       = 1004;
    /** PM List 완료여부 확인 */
    public static final int CHECK_PM_LIST_COMPLETE       = 1005;

    public static final int IS_BD_CHECK         = 8001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoDayRptDetailForm maWoDayRptDetailForm = (MaWoDayRptDetailForm) form;
        
        switch (maWoDayRptDetailForm.getStrutsAction())
        {
            case MaWoDayRptDetailAction.DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maWoDayRptDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaWoDayRptDetailAction.DETAIL_UPDATE:
            	updateDetail(maWoDayRptDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDayRptDetailAction.DETAIL_INPUT:
            	insertDetail(maWoDayRptDetailForm, request);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDayRptDetailAction.CHECK_PM_LIST:
                checkPmList(maWoDayRptDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaWoDayRptDetailAction.IS_BD_CHECK:
                valCheckBd(maWoDayRptDetailForm, request, response);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaWoDayRptDetailAction.CHECK_PM_LIST_COMPLETE:
                checkPmListComplete(maWoDayRptDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;                
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    

    /**
     *  상세 조회
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDayRptDetailForm
     */
    private void findDetail(HttpServletRequest request, MaWoDayRptDetailForm maWoDayRptDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaWoDayRptDetailService maWoDayRptDetailService = (MaWoDayRptDetailService)getBean("maWoDayRptDetailService");
    	
    	MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptDetailForm.getMaWoDayRptCommonDTO();
    	
        // 조회된 상세 부분
        MaWoDayRptDetailDTO maWoDayRptDetailDTO = maWoDayRptDetailService.findDetail(maWoDayRptCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maWoDayRptDetailForm.setMaWoDayRptDetailDTO(maWoDayRptDetailDTO);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptDetailForm
     * @param request
     */
    private void updateDetail(MaWoDayRptDetailForm maWoDayRptDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoDayRptDetailService maWoDayRptDetailService = (MaWoDayRptDetailService) getBean("maWoDayRptDetailService");
        
        MaWoDayRptDetailDTO maWoDayRptDetailDTO = maWoDayRptDetailForm.getMaWoDayRptDetailDTO();
        
        maWoDayRptDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoDayRptDetailService.updateDetail(maWoDayRptDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptDetailForm
     * @param request
     */
    private void insertDetail(MaWoDayRptDetailForm maWoDayRptDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoDayRptDetailService maWoDayRptDetailService = (MaWoDayRptDetailService) getBean("maWoDayRptDetailService");
        
        MaWoDayRptDetailDTO maWoDayRptDetailDTO = maWoDayRptDetailForm.getMaWoDayRptDetailDTO();
        
        maWoDayRptDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoDayRptDetailService.insertDetail(maWoDayRptDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * check pm list count
     * @author  nhkim8548
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptDetailForm
     * @param request
     */
    private void checkPmList(MaWoDayRptDetailForm maWoDayRptDetailForm, HttpServletRequest request) throws Exception
    {
        MaWoDayRptDetailService maWoDayRptDetailService = (MaWoDayRptDetailService) getBean("maWoDayRptDetailService");
        
        MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptDetailForm.getMaWoDayRptCommonDTO();
        
        String pmListCnt = maWoDayRptDetailService.chkPmListCnt(maWoDayRptCommonDTO, getUser(request));
        
        setAjaxDesc(request, pmListCnt);
    }    
    /**
     * check pm list all complete
     * @author  imjeongjun
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptDetailForm
     * @param request
     */
    private void checkPmListComplete(MaWoDayRptDetailForm maWoDayRptDetailForm, HttpServletRequest request) throws Exception
    {
        MaWoDayRptDetailService maWoDayRptDetailService = (MaWoDayRptDetailService) getBean("maWoDayRptDetailService");
        
        MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptDetailForm.getMaWoDayRptCommonDTO();
        
        String pmListCnt = maWoDayRptDetailService.chkPmListComplete(maWoDayRptCommonDTO, getUser(request));
        
        setAjaxDesc(request, pmListCnt);
    }    

    private void valCheckBd(MaWoDayRptDetailForm maWoDayRptDetailForm,HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        MaWoDayRptDetailService maWoDayRptDetailService = (MaWoDayRptDetailService) getBean("maWoDayRptDetailService");
        
        MaWoDayRptCommonDTO maWoDayRptCommonDTO = maWoDayRptDetailForm.getMaWoDayRptCommonDTO();
        
        User user = getUser(request);
        
        String rtnMsg = maWoDayRptDetailService.valCheckBd(maWoDayRptCommonDTO, user);
        
        setAjaxDesc(request, rtnMsg);
        
    }
    
}