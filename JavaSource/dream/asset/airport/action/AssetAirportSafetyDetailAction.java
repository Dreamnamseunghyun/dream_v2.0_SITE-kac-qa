package dream.asset.airport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyDetailDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;
import dream.asset.airport.form.AssetAirportSafetyDetailForm;
import dream.asset.airport.service.AssetAirportSafetyDetailService;

/**
 * 항공안전무선시설
 * @author  kim21017
 * @version $Id: AssetAirportSafetyDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetAirportSafetyDetail" name="assetAirportSafetyDetailForm"
 *                input="/dream/asset/airport/assetAirportSafetyDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetAirportSafetyDetail" path="/dream/asset/airport/assetAirportSafetyDetail.jsp"
 *                        redirect="false"
 */
public class AssetAirportSafetyDetailAction extends AuthAction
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
        AssetAirportSafetyDetailForm assetAirportSafetyDetailForm = (AssetAirportSafetyDetailForm) form;
        switch (assetAirportSafetyDetailForm.getStrutsAction())
        {
            case AssetAirportSafetyDetailAction.AIRPORT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, assetAirportSafetyDetailForm);
                returnActionForward = mapping.findForward("assetAirportSafetyDetail");
                break;
            case AssetAirportSafetyDetailAction.AIRPORT_DETAIL_UPDATE:
            	updateDetail(assetAirportSafetyDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetAirportSafetyDetailAction.AIRPORT_DETAIL_INPUT:
            	insertDetail(assetAirportSafetyDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("assetAirportSafetyDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: AssetAirportSafetyDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportSafetyDetailForm
     */
    private void findDetail(HttpServletRequest request, AssetAirportSafetyDetailForm assetAirportSafetyDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	AssetAirportSafetyDetailService assetAirportSafetyDetailService = (AssetAirportSafetyDetailService)getBean("assetAirportSafetyDetailService");

    	//  공항Id 구함
    	AssetAirportCommonDTO assetAirportCommonDTO = assetAirportSafetyDetailForm.getAssetAirportCommonDTO();
        // 항공안전무선시설id 구함
    	AssetAirportSafetyListDTO assetAirportSafetyListDTO = assetAirportSafetyDetailForm.getAssetAirportSafetyListDTO();
        
        // 조회된 상세 부분
        AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO = assetAirportSafetyDetailService.findDetail(assetAirportCommonDTO, assetAirportSafetyListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        assetAirportSafetyDetailForm.setAssetAirportSafetyDetailDTO(assetAirportSafetyDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: AssetAirportSafetyDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSafetyDetailForm
     * @param request
     */
    private void updateDetail(AssetAirportSafetyDetailForm assetAirportSafetyDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetAirportSafetyDetailService assetAirportSafetyDetailService = (AssetAirportSafetyDetailService) getBean("assetAirportSafetyDetailService");
        
        AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO = assetAirportSafetyDetailForm.getAssetAirportSafetyDetailDTO();
        
        AssetAirportCommonDTO assetAirportCommonDTO=assetAirportSafetyDetailForm.getAssetAirportCommonDTO();
        assetAirportSafetyDetailDTO.setEnterBy(getUser(request).getUserId());
        assetAirportCommonDTO.setCompNo(getUser(request).getCompNo());
        
        assetAirportSafetyDetailService.updateDetail(assetAirportSafetyDetailDTO,assetAirportCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: AssetAirportSafetyDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSafetyDetailForm
     * @param request
     */
    private void insertDetail(AssetAirportSafetyDetailForm assetAirportSafetyDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetAirportSafetyDetailService assetAirportSafetyDetailService = (AssetAirportSafetyDetailService) getBean("assetAirportSafetyDetailService");
        
        AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO = assetAirportSafetyDetailForm.getAssetAirportSafetyDetailDTO();
        
        AssetAirportCommonDTO assetAirportCommonDTO=assetAirportSafetyDetailForm.getAssetAirportCommonDTO();
        assetAirportSafetyDetailDTO.setEnterBy(getUser(request).getUserId());
        assetAirportCommonDTO.setCompNo(getUser(request).getCompNo());
        
        assetAirportSafetyDetailService.insertDetail(assetAirportSafetyDetailDTO, assetAirportCommonDTO);
        
        setAjaxStatus(request);
    }
}