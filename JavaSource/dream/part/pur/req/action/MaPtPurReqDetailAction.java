package dream.part.pur.req.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.pur.req.dto.MaPtPurReqDetailDTO;
import dream.part.pur.req.dto.MaPtReqCommonDTO;
import dream.part.pur.req.form.MaPtPurReqDetailForm;
import dream.part.pur.req.service.MaPtPurReqDetailService;

/**
 * 부품수리 - 상세 action
 * 
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/maPtPurReqDetail" name="maPtPurReqDetailForm"
 *                input="/dream/part/pur/req/maPtPurReqDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPtPurReqDetail" path="/dream/part/pur/req/maPtPurReqDetail.jsp"
 *                        redirect="false"
 */
public class MaPtPurReqDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int PTREQ_DETAIL_INIT           = 1001;
    /** 저장 */
    public static final int PTREQ_DETAIL_INPUT          = 1002;
    /** 수정 */
    public static final int PTREQ_DETAIL_UPDATE         = 1003;
    /** 확정 */
    public static final int PTREQ_DETAIL_STATUS_UPDATE  = 1004;
    /** 접수완료  */
    public static final int PTREQ_DETAIL_STATUS_REC     = 1005;

    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaPtPurReqDetailForm maPtPurReqDetailForm = (MaPtPurReqDetailForm) form;
        
        switch (maPtPurReqDetailForm.getStrutsAction())
        {
            case MaPtPurReqDetailAction.PTREQ_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maPtPurReqDetailForm);
                returnActionForward = mapping.findForward("maPtPurReqDetail");
                break;
            case MaPtPurReqDetailAction.PTREQ_DETAIL_INPUT:
            	insertDetail(maPtPurReqDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPtPurReqDetailAction.PTREQ_DETAIL_UPDATE:
            	updateDetail(maPtPurReqDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPtPurReqDetailAction.PTREQ_DETAIL_STATUS_UPDATE:
                updateStatus(maPtPurReqDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaPtPurReqDetailAction.PTREQ_DETAIL_STATUS_REC:
            	recStatus(maPtPurReqDetailForm, request);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maPtPurReqDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 부품수리 상세 조회
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maPtPurReqDetailForm
     */
    private void findDetail(HttpServletRequest request, MaPtPurReqDetailForm maPtPurReqDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaPtPurReqDetailService maPtPurReqDetailService = (MaPtPurReqDetailService)getBean("maPtPurReqDetailService");
    	
    	MaPtReqCommonDTO maPtReqCommonDTO = maPtPurReqDetailForm.getMaPtReqCommonDTO();
    	
        // 조회된 상세 부분
        MaPtPurReqDetailDTO maPtPurReqDetailDTO = maPtPurReqDetailService.findDetail(maPtReqCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maPtPurReqDetailForm.setMaPtPurReqDetailDTO(maPtPurReqDetailDTO);
    }
    
    /**
     * detail insert
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqDetailForm
     * @param request
     */
    private void insertDetail(MaPtPurReqDetailForm maPtPurReqDetailForm, HttpServletRequest request) throws Exception
    {
        MaPtPurReqDetailService maPtPurReqDetailService = (MaPtPurReqDetailService) getBean("maPtPurReqDetailService");
        
        MaPtPurReqDetailDTO maPtPurReqDetailDTO = maPtPurReqDetailForm.getMaPtPurReqDetailDTO();
        
        maPtPurReqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtPurReqDetailService.insertDetail(maPtPurReqDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqDetailForm
     * @param request
     */
    private void updateDetail(MaPtPurReqDetailForm maPtPurReqDetailForm, HttpServletRequest request) throws Exception
    {
    	MaPtPurReqDetailService maPtPurReqDetailService = (MaPtPurReqDetailService) getBean("maPtPurReqDetailService");
        
        MaPtPurReqDetailDTO maPtPurReqDetailDTO = maPtPurReqDetailForm.getMaPtPurReqDetailDTO();
        
        maPtPurReqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtPurReqDetailService.updateDetail(maPtPurReqDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail 상태 update
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqDetailForm
     * @param request
     */
    private void updateStatus(MaPtPurReqDetailForm maPtPurReqDetailForm, HttpServletRequest request) throws Exception
    {
        MaPtPurReqDetailService maPtPurReqDetailService = (MaPtPurReqDetailService) getBean("maPtPurReqDetailService");
        
        MaPtPurReqDetailDTO maPtPurReqDetailDTO = maPtPurReqDetailForm.getMaPtPurReqDetailDTO();
        
        maPtPurReqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtPurReqDetailService.updateStatus(maPtPurReqDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail 상태 update접수완료
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtPurReqDetailForm
     * @param request
     */
    private void recStatus(MaPtPurReqDetailForm maPtPurReqDetailForm, HttpServletRequest request) throws Exception
    {
        MaPtPurReqDetailService maPtPurReqDetailService = (MaPtPurReqDetailService) getBean("maPtPurReqDetailService");
        
        MaPtPurReqDetailDTO maPtPurReqDetailDTO = maPtPurReqDetailForm.getMaPtPurReqDetailDTO();
        
        maPtPurReqDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtPurReqDetailService.recStatus(maPtPurReqDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    

}