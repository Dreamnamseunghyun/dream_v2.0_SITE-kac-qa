package dream.req.work.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqDetailDTO;
import dream.req.work.form.MaWoReqDetailForm;
import dream.req.work.service.MaWoReqDetailService;

/**
 * 작업요청서 - 상세 action
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/maWoReqDetail" name="maWoReqDetailForm"
 *                input="/dream/req/work/maWoReqDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoReqDetail" path="/dream/req/work/maWoReqDetail.jsp"
 *                        redirect="false"
 */
public class MaWoReqDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT         = 1001;
    /** 수정 */
    public static final int DETAIL_UPDATE       = 1002;
    /** 입력 */
    public static final int DETAIL_INSERT       = 1003;
    /** 접수 */
    public static final int REC_STATUS_UPDATE = 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoReqDetailForm maWoReqDetailForm = (MaWoReqDetailForm) form;
        
        switch (maWoReqDetailForm.getStrutsAction())
        {
            case MaWoReqDetailAction.DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maWoReqDetailForm);
                returnActionForward = mapping.findForward("maWoReqDetail");
                break;
            case MaWoReqDetailAction.DETAIL_UPDATE:
            	updateDetail(maWoReqDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoReqDetailAction.DETAIL_INSERT:
            	insertDetail(maWoReqDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoReqDetailAction.REC_STATUS_UPDATE:
                updateStatus(maWoReqDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.findForward("maWoReqDetail");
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
     * @param maWoReqDetailForm
     */
    private void findDetail(HttpServletRequest request, MaWoReqDetailForm maWoReqDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaWoReqDetailService maWoReqDetailService = (MaWoReqDetailService)getBean("maWoReqDetailService");
    	
    	MaWoReqCommonDTO maWoReqCommonDTO = maWoReqDetailForm.getMaWoReqCommonDTO();
    	
        // 조회된 상세 부분
        MaWoReqDetailDTO maWoReqDetailDTO = maWoReqDetailService.findDetail(maWoReqCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maWoReqDetailForm.setMaWoReqDetailDTO(maWoReqDetailDTO);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqDetailForm
     * @param request
     */
    private void updateDetail(MaWoReqDetailForm maWoReqDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoReqDetailService maWoReqDetailService = (MaWoReqDetailService) getBean("maWoReqDetailService");
        
        MaWoReqDetailDTO maWoReqDetailDTO = maWoReqDetailForm.getMaWoReqDetailDTO();
        
        maWoReqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoReqDetailService.updateDetail(maWoReqDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqDetailForm
     * @param request
     */
    private void insertDetail(MaWoReqDetailForm maWoReqDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoReqDetailService maWoReqDetailService = (MaWoReqDetailService) getBean("maWoReqDetailService");
        
        MaWoReqDetailDTO maWoReqDetailDTO = maWoReqDetailForm.getMaWoReqDetailDTO();
        
        maWoReqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoReqDetailService.insertDetail(maWoReqDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * update status
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqDetailForm
     * @param request
     */
    private void updateStatus(MaWoReqDetailForm maWoReqDetailForm, HttpServletRequest request) throws Exception
    {
        MaWoReqDetailService maWoReqDetailService = (MaWoReqDetailService) getBean("maWoReqDetailService");
        
        MaWoReqDetailDTO maWoReqDetailDTO = maWoReqDetailForm.getMaWoReqDetailDTO();
        
        maWoReqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoReqDetailService.updateStatus(maWoReqDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
}