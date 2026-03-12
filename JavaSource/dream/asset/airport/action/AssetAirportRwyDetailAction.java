package dream.asset.airport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyDetailDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;
import dream.asset.airport.form.AssetAirportRwyDetailForm;
import dream.asset.airport.service.AssetAirportRwyDetailService;

/**
 * 항공등화시설
 * @author  kim21017
 * @version $Id: AssetAirportRwyDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetAirportRwyDetail" name="assetAirportRwyDetailForm"
 *                input="/dream/asset/airport/assetAirportRwyDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetAirportRwyDetail" path="/dream/asset/airport/assetAirportRwyDetail.jsp"
 *                        redirect="false"
 */
public class AssetAirportRwyDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int AIRPORT_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int AIRPORT_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int AIRPORT_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        AssetAirportRwyDetailForm assetAirportRwyDetailForm = (AssetAirportRwyDetailForm) form;
        switch (assetAirportRwyDetailForm.getStrutsAction())
        {
            case AssetAirportRwyDetailAction.AIRPORT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, assetAirportRwyDetailForm);
                returnActionForward = mapping.findForward("assetAirportRwyDetail");
                break;
            case AssetAirportRwyDetailAction.AIRPORT_DETAIL_UPDATE:
            	updateDetail(assetAirportRwyDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetAirportRwyDetailAction.AIRPORT_DETAIL_INPUT:
            	insertDetail(assetAirportRwyDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("assetAirportRwyDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: AssetAirportRwyDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportRwyDetailForm
     */
    private void findDetail(HttpServletRequest request, AssetAirportRwyDetailForm assetAirportRwyDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	AssetAirportRwyDetailService assetAirportRwyDetailService = (AssetAirportRwyDetailService)getBean("assetAirportRwyDetailService");

    	//  공항Id 구함
    	AssetAirportCommonDTO assetAirportCommonDTO = assetAirportRwyDetailForm.getAssetAirportCommonDTO();
        // 항공등화시설id 구함
    	AssetAirportRwyListDTO assetAirportRwyListDTO = assetAirportRwyDetailForm.getAssetAirportRwyListDTO();
        
        // 조회된 상세 부분
        AssetAirportRwyDetailDTO assetAirportRwyDetailDTO = assetAirportRwyDetailService.findDetail(assetAirportCommonDTO, assetAirportRwyListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        assetAirportRwyDetailForm.setAssetAirportRwyDetailDTO(assetAirportRwyDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: AssetAirportRwyDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportRwyDetailForm
     * @param request
     */
    private void updateDetail(AssetAirportRwyDetailForm assetAirportRwyDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetAirportRwyDetailService assetAirportRwyDetailService = (AssetAirportRwyDetailService) getBean("assetAirportRwyDetailService");
        
        AssetAirportRwyDetailDTO assetAirportRwyDetailDTO = assetAirportRwyDetailForm.getAssetAirportRwyDetailDTO();
        
        AssetAirportCommonDTO assetAirportCommonDTO=assetAirportRwyDetailForm.getAssetAirportCommonDTO();
        assetAirportRwyDetailDTO.setEnterBy(getUser(request).getUserId());
        assetAirportCommonDTO.setCompNo(getUser(request).getCompNo());
        
        assetAirportRwyDetailService.updateDetail(assetAirportRwyDetailDTO,assetAirportCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: AssetAirportRwyDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportRwyDetailForm
     * @param request
     */
    private void insertDetail(AssetAirportRwyDetailForm assetAirportRwyDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetAirportRwyDetailService assetAirportRwyDetailService = (AssetAirportRwyDetailService) getBean("assetAirportRwyDetailService");
        
        AssetAirportRwyDetailDTO assetAirportRwyDetailDTO = assetAirportRwyDetailForm.getAssetAirportRwyDetailDTO();
        
        AssetAirportCommonDTO assetAirportCommonDTO=assetAirportRwyDetailForm.getAssetAirportCommonDTO();
        assetAirportRwyDetailDTO.setEnterBy(getUser(request).getUserId());
        assetAirportCommonDTO.setCompNo(getUser(request).getCompNo());
        
        assetAirportRwyDetailService.insertDetail(assetAirportRwyDetailDTO, assetAirportCommonDTO);
        
        setAjaxStatus(request);
    }
}