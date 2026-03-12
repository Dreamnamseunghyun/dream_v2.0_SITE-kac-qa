package dream.work.rpt.mabdpoint.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.rpt.mabdpoint.dto.MaBdPointCommonDTO;
import dream.work.rpt.mabdpoint.dto.MaBdPointDetailDTO;
import dream.work.rpt.mabdpoint.form.MaBdPointDetailForm;
import dream.work.rpt.mabdpoint.service.MaBdPointDetailService;

/**
 * 이상점검조치 - 상세 action
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/maBdPointDetail" name="maBdPointDetailForm"
 *                input="/dream/work/rpt/bdpoint/maBdPointDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBdPointDetail" path="/dream/work/rpt/bdpoint/maBdPointDetail.jsp"
 *                        redirect="false"
 */
public class MaBdPointDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BD_DETAIL_INIT         = 1001;
    /** 수정 */
    public static final int BD_DETAIL_UPDATE       = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaBdPointDetailForm maBdPointDetailForm = (MaBdPointDetailForm) form;
        
        switch (maBdPointDetailForm.getStrutsAction())
        {
            case MaBdPointDetailAction.BD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maBdPointDetailForm);
                returnActionForward = mapping.findForward("maBdPointDetail");
                break;
            case MaBdPointDetailAction.BD_DETAIL_UPDATE:
            	updateDetail(maBdPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maBdPointDetail");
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
     * @param maBdPointDetailForm
     */
    private void findDetail(HttpServletRequest request, MaBdPointDetailForm maBdPointDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaBdPointDetailService maBdPointDetailService = (MaBdPointDetailService)getBean("maBdPointDetailService");
    	
    	MaBdPointCommonDTO maBdPointCommonDTO = maBdPointDetailForm.getMaBdPointCommonDTO();
    	
        // 조회된 상세 부분
        MaBdPointDetailDTO maBdPointDetailDTO = maBdPointDetailService.findDetail(maBdPointCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maBdPointDetailForm.setMaBdPointDetailDTO(maBdPointDetailDTO);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maBdPointDetailForm
     * @param request
     */
    private void updateDetail(MaBdPointDetailForm maBdPointDetailForm, HttpServletRequest request) throws Exception
    {
    	MaBdPointDetailService maBdPointDetailService = (MaBdPointDetailService) getBean("maBdPointDetailService");
        
        MaBdPointDetailDTO maBdPointDetailDTO = maBdPointDetailForm.getMaBdPointDetailDTO();
        
        maBdPointDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maBdPointDetailService.updateDetail(maBdPointDetailDTO);
        
        setAjaxStatus(request);
    }
    
    
}