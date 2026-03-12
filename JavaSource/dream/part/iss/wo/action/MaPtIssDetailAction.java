package dream.part.iss.wo.action;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.fins.org.json.JSONObject;
import com.sap.conn.jco.JCoException;

import common.struts.AuthAction;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import dream.part.iss.wo.form.MaPtIssDetailForm;
import dream.part.iss.wo.service.MaPtIssDetailService;
import dream.part.rec.action.MaPtRecDetailAction;

/**
 * 자재출고확정 - 상세 action
 * 
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/maPtIssDetail" name="maPtIssDetailForm"
 *                input="/dream/part/iss/wo/maPtIssDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPtIssDetail" path="/dream/part/iss/wo/maPtIssDetail.jsp"
 *                        redirect="false"
 */
public class MaPtIssDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int PTISS_DETAIL_INIT         = 1001;
    /** 저장 */
    public static final int PTISS_DETAIL_INPUT        = 1002;
    /** 수정 */
    public static final int PTISS_DETAIL_UPDATE       = 1003;
    /** 출고 */
    public static final int PTISS_ISSUE               = 1004;
    /** 출고취소 */
    public static final int PTISS_CANCEL_ISSUE        = 1005;
    /** 시리얼 확인 */
    public static final int SERIAL_COUNT              = 1006;
    
    public static final int PTISS_STOCK             	= 1007;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaPtIssDetailForm maPtIssDetailForm = (MaPtIssDetailForm) form;
        
        switch (maPtIssDetailForm.getStrutsAction())
        {
            case MaPtIssDetailAction.PTISS_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maPtIssDetailForm);
                returnActionForward = mapping.findForward("maPtIssDetail");
                break;
            case MaPtIssDetailAction.PTISS_DETAIL_INPUT:
            	insertDetail(maPtIssDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPtIssDetailAction.PTISS_DETAIL_UPDATE:
            	updateDetail(maPtIssDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPtIssDetailAction.PTISS_ISSUE:
                issuePart(maPtIssDetailForm, request, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtIssDetailAction.PTISS_CANCEL_ISSUE:
                cancelIssueParts(maPtIssDetailForm, request , response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtIssDetailAction.SERIAL_COUNT:
                validSerialCount(maPtIssDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaPtIssDetailAction.PTISS_STOCK:
                getStockQty(maPtIssDetailForm, request, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maPtIssDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void getStockQty(MaPtIssDetailForm maPtIssDetailForm, HttpServletRequest request,HttpServletResponse response) throws IOException 
    {
    	 MaPtIssDetailService maPtIssDetailService = (MaPtIssDetailService) getBean("maPtIssDetailService");
         
         MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailForm.getMaPtIssDetailDTO();
         
		
         String sotckQty = maPtIssDetailService.getStockQty(maPtIssDetailDTO, getUser(request));
         
         JSONObject jsonObj = new JSONObject();
         jsonObj.put("STOCKQTY", sotckQty);

         response.getWriter().print(jsonObj.toString());
	}

	/**
     * 출고취소
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailForm
     * @param request
     * @throws ServiceException 
     * @throws JCoException 
     * @throws IOException 
     */
    private void cancelIssueParts(MaPtIssDetailForm maPtIssDetailForm, HttpServletRequest request, HttpServletResponse response) throws ServiceException, JCoException, IOException
    {
        MaPtIssDetailService maPtIssDetailService = (MaPtIssDetailService) getBean("maPtIssDetailService");
        
        MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailForm.getMaPtIssDetailDTO();
        
        maPtIssDetailDTO.setEnterBy(getUser(request).getUserId());
        maPtIssDetailDTO.setCompNo(getUser(request).getCompNo());
        
        List<Map> rtnValue = maPtIssDetailService.cancelIssuePart(maPtIssDetailDTO, getUser(request));

        makeJsonResult(rtnValue, request, response, "");

    }

    /**
     * 출고
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailForm
     * @param request
     * @throws ServiceException 
     * @throws JCoException 
     * @throws IOException 
     */
    private void issuePart(MaPtIssDetailForm maPtIssDetailForm, HttpServletRequest request,HttpServletResponse response) throws ServiceException, JCoException, IOException
    {
        MaPtIssDetailService maPtIssDetailService = (MaPtIssDetailService) getBean("maPtIssDetailService");
        
        MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailForm.getMaPtIssDetailDTO();
        
        maPtIssDetailDTO.setEnterBy(getUser(request).getUserId());
        maPtIssDetailDTO.setCompNo(getUser(request).getCompNo());
        
        List<Map> rtnValueArr = maPtIssDetailService.issuePart(maPtIssDetailDTO, getUser(request));

        makeJsonResult(rtnValueArr, request, response, "");
    }

    /**
     * 자재재고 상세 조회
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maPtIssDetailForm
     */
    private void findDetail(HttpServletRequest request, MaPtIssDetailForm maPtIssDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaPtIssDetailService maPtIssDetailService = (MaPtIssDetailService)getBean("maPtIssDetailService");
    	
    	MaPtIssCommonDTO maPtIssCommonDTO = maPtIssDetailForm.getMaPtIssCommonDTO();
    	
    	maPtIssCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailService.findDetail(maPtIssCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maPtIssDetailForm.setMaPtIssDetailDTO(maPtIssDetailDTO);
    }
    /**
     * detail insert
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailForm
     * @param request
     */
    private void insertDetail(MaPtIssDetailForm maPtIssDetailForm, HttpServletRequest request) throws Exception
    {
        MaPtIssDetailService maPtIssDetailService = (MaPtIssDetailService) getBean("maPtIssDetailService");
        
        MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailForm.getMaPtIssDetailDTO();
        
        maPtIssDetailDTO.setEnterBy(getUser(request).getUserId());
        maPtIssDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtIssDetailService.insertDetail(maPtIssDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    /**
     * detail update
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailForm
     * @param request
     */
    private void updateDetail(MaPtIssDetailForm maPtIssDetailForm, HttpServletRequest request) throws Exception
    {
    	MaPtIssDetailService maPtIssDetailService = (MaPtIssDetailService) getBean("maPtIssDetailService");
        
    	MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailForm.getMaPtIssDetailDTO();
        
        maPtIssDetailDTO.setEnterBy(getUser(request).getUserId());
        maPtIssDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maPtIssDetailService.updateDetail(maPtIssDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * valid No
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maPtIssDetailForm
     * @param request
     */
    private void validSerialCount(MaPtIssDetailForm maPtIssDetailForm, HttpServletRequest request) throws Exception
    {
        MaPtIssDetailService maPtIssDetailService = (MaPtIssDetailService) getBean("maPtIssDetailService");
        
        MaPtIssDetailDTO maPtIssDetailDTO = maPtIssDetailForm.getMaPtIssDetailDTO();
        
        maPtIssDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        String isValid = maPtIssDetailService.validSerialCount(maPtIssDetailDTO);
        
        setAjaxDesc(request, isValid);
    }
    
   
    
    
}