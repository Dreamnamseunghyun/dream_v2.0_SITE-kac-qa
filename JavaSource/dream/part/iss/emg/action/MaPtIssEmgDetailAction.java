package dream.part.iss.emg.action;

import java.rmi.RemoteException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.iss.emg.dto.MaPtIssEmgCommonDTO;
import dream.part.iss.emg.dto.MaPtIssEmgDetailDTO;
import dream.part.iss.emg.form.MaPtIssEmgDetailForm;
import dream.part.iss.emg.service.MaPtIssEmgDetailService;

/**
 * 긴급출고 - 상세 action
 * 
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/maPtIssEmgDetail" name="maPtIssEmgDetailForm"
 *                input="/dream/part/iss/emg/maPtIssEmgDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPtIssEmgDetail" path="/dream/part/iss/emg/maPtIssEmgDetail.jsp"
 *                        redirect="false"
 */
public class MaPtIssEmgDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int PTISSEMG_DETAIL_INIT         = 1001;
    /** 저장 */
    public static final int PTISSEMG_DETAIL_INPUT        = 1002;
    /** 수정 */
    public static final int PTISSEMG_DETAIL_UPDATE       = 1003;
    /** 출고 완료 */
    public static final int PTISSEMG_ISSUE               = 1004;


    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaPtIssEmgDetailForm maPtIssEmgDetailForm = (MaPtIssEmgDetailForm) form;
        
        switch (maPtIssEmgDetailForm.getStrutsAction())
        {
            case MaPtIssEmgDetailAction.PTISSEMG_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maPtIssEmgDetailForm);
                returnActionForward = mapping.findForward("maPtIssEmgDetail");
                break;
            case MaPtIssEmgDetailAction.PTISSEMG_DETAIL_INPUT:
            	insertDetail(maPtIssEmgDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPtIssEmgDetailAction.PTISSEMG_DETAIL_UPDATE:
            	updateDetail(maPtIssEmgDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPtIssEmgDetailAction.PTISSEMG_ISSUE:
                issuePart(maPtIssEmgDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.findForward("maPtIssEmgDetail");
                break;
        }

        return returnActionForward;
    }

    /**
     * 출고
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgDetailForm
     * @param request
     * @throws ServiceException 
     * @throws RemoteException 
     */
    private void issuePart(MaPtIssEmgDetailForm maPtIssEmgDetailForm, HttpServletRequest request) throws RemoteException, ServiceException
    {
        MaPtIssEmgDetailService maPtIssEmgDetailService = (MaPtIssEmgDetailService) getBean("maPtIssEmgDetailService");
        
        MaPtIssEmgDetailDTO maPtIssEmgDetailDTO = maPtIssEmgDetailForm.getMaPtIssEmgDetailDTO();
        
        maPtIssEmgDetailDTO.setEnterBy(getUser(request).getUserId());
        maPtIssEmgDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtIssEmgDetailService.issueComp(maPtIssEmgDetailDTO, getUser(request));
        
        setAjaxStatus(request);
//        setAjaxDesc(request, rtnValueArr);
    }

    /**
     * 자재재고 상세 조회
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maPtIssEmgDetailForm
     */
    private void findDetail(HttpServletRequest request, MaPtIssEmgDetailForm maPtIssEmgDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaPtIssEmgDetailService maPtIssEmgDetailService = (MaPtIssEmgDetailService)getBean("maPtIssEmgDetailService");
    	
    	MaPtIssEmgCommonDTO maPtIssEmgCommonDTO = maPtIssEmgDetailForm.getMaPtIssEmgCommonDTO();
    	
    	maPtIssEmgCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        MaPtIssEmgDetailDTO maPtIssEmgDetailDTO = maPtIssEmgDetailService.findDetail(maPtIssEmgCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maPtIssEmgDetailForm.setMaPtIssEmgDetailDTO(maPtIssEmgDetailDTO);
    }
    /**
     * detail insert
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgDetailForm
     * @param request
     */
    private void insertDetail(MaPtIssEmgDetailForm maPtIssEmgDetailForm, HttpServletRequest request) throws Exception
    {
        MaPtIssEmgDetailService maPtIssEmgDetailService = (MaPtIssEmgDetailService) getBean("maPtIssEmgDetailService");
        
        MaPtIssEmgDetailDTO maPtIssEmgDetailDTO = maPtIssEmgDetailForm.getMaPtIssEmgDetailDTO();
        
        maPtIssEmgDetailDTO.setEnterBy(getUser(request).getUserId());
        maPtIssEmgDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtIssEmgDetailService.insertDetail(maPtIssEmgDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssEmgDetailForm
     * @param request
     */
    private void updateDetail(MaPtIssEmgDetailForm maPtIssEmgDetailForm, HttpServletRequest request) throws Exception
    {
    	MaPtIssEmgDetailService maPtIssEmgDetailService = (MaPtIssEmgDetailService) getBean("maPtIssEmgDetailService");
        
        MaPtIssEmgDetailDTO maPtIssEmgDetailDTO = maPtIssEmgDetailForm.getMaPtIssEmgDetailDTO();
        
        maPtIssEmgDetailDTO.setEnterBy(getUser(request).getUserId());
        maPtIssEmgDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtIssEmgDetailService.updateDetail(maPtIssEmgDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}