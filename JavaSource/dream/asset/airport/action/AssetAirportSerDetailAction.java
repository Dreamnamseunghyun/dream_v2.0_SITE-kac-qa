package dream.asset.airport.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerDetailDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;
import dream.asset.airport.form.AssetAirportSerDetailForm;
import dream.asset.airport.service.AssetAirportSerDetailService;

/**
 * 항공정보통신시설
 * @author  kim21017
 * @version $Id: AssetAirportSerDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetAirportSerDetail" name="assetAirportSerDetailForm"
 *                input="/dream/asset/airport/assetAirportSerDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetAirportSerDetail" path="/dream/asset/airport/assetAirportSerDetail.jsp"
 *                        redirect="false"
 */
public class AssetAirportSerDetailAction extends AuthAction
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
        AssetAirportSerDetailForm assetAirportSerDetailForm = (AssetAirportSerDetailForm) form;
        switch (assetAirportSerDetailForm.getStrutsAction())
        {
            case AssetAirportSerDetailAction.AIRPORT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, assetAirportSerDetailForm);
                returnActionForward = mapping.findForward("assetAirportSerDetail");
                break;
            case AssetAirportSerDetailAction.AIRPORT_DETAIL_UPDATE:
            	updateDetail(assetAirportSerDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetAirportSerDetailAction.AIRPORT_DETAIL_INPUT:
            	insertDetail(assetAirportSerDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("assetAirportSerDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: AssetAirportSerDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportSerDetailForm
     */
    private void findDetail(HttpServletRequest request, AssetAirportSerDetailForm assetAirportSerDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	AssetAirportSerDetailService assetAirportSerDetailService = (AssetAirportSerDetailService)getBean("assetAirportSerDetailService");

    	//  공항Id 구함
    	AssetAirportCommonDTO assetAirportCommonDTO = assetAirportSerDetailForm.getAssetAirportCommonDTO();
        // 항공정보통신시설id 구함
    	AssetAirportSerListDTO assetAirportSerListDTO = assetAirportSerDetailForm.getAssetAirportSerListDTO();
        
        // 조회된 상세 부분
        AssetAirportSerDetailDTO assetAirportSerDetailDTO = assetAirportSerDetailService.findDetail(assetAirportCommonDTO, assetAirportSerListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        assetAirportSerDetailForm.setAssetAirportSerDetailDTO(assetAirportSerDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: AssetAirportSerDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSerDetailForm
     * @param request
     */
    private void updateDetail(AssetAirportSerDetailForm assetAirportSerDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetAirportSerDetailService assetAirportSerDetailService = (AssetAirportSerDetailService) getBean("assetAirportSerDetailService");
        
        AssetAirportSerDetailDTO assetAirportSerDetailDTO = assetAirportSerDetailForm.getAssetAirportSerDetailDTO();
        
        AssetAirportCommonDTO assetAirportCommonDTO=assetAirportSerDetailForm.getAssetAirportCommonDTO();
        assetAirportSerDetailDTO.setEnterBy(getUser(request).getUserId());
        assetAirportCommonDTO.setCompNo(getUser(request).getCompNo());
        
        assetAirportSerDetailService.updateDetail(assetAirportSerDetailDTO,assetAirportCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: AssetAirportSerDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSerDetailForm
     * @param request
     */
    private void insertDetail(AssetAirportSerDetailForm assetAirportSerDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetAirportSerDetailService assetAirportSerDetailService = (AssetAirportSerDetailService) getBean("assetAirportSerDetailService");
        
        AssetAirportSerDetailDTO assetAirportSerDetailDTO = assetAirportSerDetailForm.getAssetAirportSerDetailDTO();
        
        AssetAirportCommonDTO assetAirportCommonDTO=assetAirportSerDetailForm.getAssetAirportCommonDTO();
        assetAirportSerDetailDTO.setEnterBy(getUser(request).getUserId());
        assetAirportCommonDTO.setCompNo(getUser(request).getCompNo());
        
        assetAirportSerDetailService.insertDetail(assetAirportSerDetailDTO, assetAirportCommonDTO);
        
        setAjaxStatus(request);
    }
}