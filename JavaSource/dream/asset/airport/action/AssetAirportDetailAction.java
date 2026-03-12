package dream.asset.airport.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

import common.struts.AuthAction;
import dream.asset.airport.dto.AssetAirportDetailDTO;
import dream.asset.airport.form.AssetAirportDetailForm;
import dream.asset.airport.service.AssetAirportDetailService;

/**
 * 공항현황 - 상세
 * 
 * @author kim2107
 * @version $Id: AssetAirportDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/assetAirportDetail" name="assetAirportDetailForm"
 *                input="/dream/asset/airport/assetAirportDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetAirportDetail" path="/dream/asset/airport/assetAirportDetail.jsp"
 *                        redirect="false"
 */
public class AssetAirportDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int ASSET_AIRPORT_DETAIL_INIT 			= 1001;
    /** 저장 */
    public static final int ASSET_AIRPORT_DETAIL_INPUT 			= 1002;
    /** 수정 */
    public static final int ASSET_AIRPORT_DETAIL_UPDATE 		= 1003;
    /** Slide Image 조회  */
    public static final int ASSET_AIRPORT_DETAIL_PHOTO 			= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        AssetAirportDetailForm assetAirportDetailForm = (AssetAirportDetailForm) form;
        
        switch (assetAirportDetailForm.getStrutsAction())
        {
            case AssetAirportDetailAction.ASSET_AIRPORT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, assetAirportDetailForm);
                returnActionForward = mapping.findForward("assetAirportDetail");
                break;
            case AssetAirportDetailAction.ASSET_AIRPORT_DETAIL_INPUT:
            	insertDetail(assetAirportDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetAirportDetailAction.ASSET_AIRPORT_DETAIL_UPDATE:
            	updateDetail(assetAirportDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetAirportDetailAction.ASSET_AIRPORT_DETAIL_PHOTO:
                findSlideImage(assetAirportDetailForm, request, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("assetAirportDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void findSlideImage(AssetAirportDetailForm assetAirportDetailForm, HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        // Service 객체 생성
    	AssetAirportDetailService assetAirportDetailService = (AssetAirportDetailService)getBean("assetAirportDetailService");

        // 조회된 상세 부분
        List list = assetAirportDetailService.findSlideImage(assetAirportDetailForm.getAssetAirportCommonDTO(), getUser(request).getCompNo());

        Gson gson = new Gson();
        
        String jsonString = gson.toJson(list);

        response.getWriter().print(jsonString);
    }
    
    /**
     * 설비위치 상세 조회
     * @author kim2107
     * @version $Id: AssetAirportDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportDetailForm
     */
    private void findDetail(HttpServletRequest request, AssetAirportDetailForm assetAirportDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	AssetAirportDetailService assetAirportDetailService = (AssetAirportDetailService)getBean("assetAirportDetailService");

        // 조회된 상세 부분
        AssetAirportDetailForm resultForm = assetAirportDetailService.findDetail(assetAirportDetailForm, getUser(request));

        request.setAttribute("slideFileList", resultForm.getAssetAirportDetailDTO().getSlideFileList());
        
        // 조회된 상세  셋팅한다.
        assetAirportDetailForm = resultForm;
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: AssetAirportDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportDetailForm
     * @param request
     */
    private void insertDetail(AssetAirportDetailForm assetAirportDetailForm, HttpServletRequest request) throws Exception
    {
        AssetAirportDetailService assetAirportDetailService = (AssetAirportDetailService) getBean("assetAirportDetailService");
        
        AssetAirportDetailDTO assetAirportDetailDTO = assetAirportDetailForm.getAssetAirportDetailDTO();
        
        assetAirportDetailDTO.setEnterBy(getUser(request).getUserId());
        assetAirportDetailDTO.setCompNo(getUser(request).getCompNo());
        
        assetAirportDetailService.insertDetail(assetAirportDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: AssetAirportDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportDetailForm
     * @param request
     */
    private void updateDetail(AssetAirportDetailForm assetAirportDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetAirportDetailService assetAirportDetailService = (AssetAirportDetailService) getBean("assetAirportDetailService");
        
        AssetAirportDetailDTO assetAirportDetailDTO = assetAirportDetailForm.getAssetAirportDetailDTO();
        
        assetAirportDetailDTO.setEnterBy(getUser(request).getUserId());
        assetAirportDetailDTO.setCompNo(getUser(request).getCompNo());
        
        assetAirportDetailService.updateDetail(assetAirportDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
}