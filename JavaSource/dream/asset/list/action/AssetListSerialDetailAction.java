package dream.asset.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialDetailDTO;
import dream.asset.list.form.AssetListSerialDetailForm;
import dream.asset.list.service.AssetListSerialDetailService;

/**
 * 교정주기 상세
 * @author  kim21017
 * @version $Id: AssetListSerialDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetListSerialDetail" name="assetListSerialDetailForm"
 *                input="/dream/asset/list/assetListSerialDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetListSerialDetail" path="/dream/asset/list/assetListSerialDetail.jsp"
 *                        redirect="false"
 */
public class AssetListSerialDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int ASSET_LIST_TCYCLE_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int ASSET_LIST_TCYCLE_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int ASSET_LIST_TCYCLE_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        AssetListSerialDetailForm assetListSerialDetailForm = (AssetListSerialDetailForm) form;
        switch (assetListSerialDetailForm.getStrutsAction())
        {
            case AssetListSerialDetailAction.ASSET_LIST_TCYCLE_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, assetListSerialDetailForm);
                returnActionForward = mapping.findForward("assetListSerialDetail");
                break;
            case AssetListSerialDetailAction.ASSET_LIST_TCYCLE_DETAIL_UPDATE:
            	updateDetail(assetListSerialDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetListSerialDetailAction.ASSET_LIST_TCYCLE_DETAIL_INPUT:
            	insertDetail(assetListSerialDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("assetListSerialDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 교정주기 조회 
     * @author kim2107
     * @version $Id: AssetListSerialDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetListSerialDetailForm
     */
    private void findDetail(HttpServletRequest request, AssetListSerialDetailForm assetListSerialDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	AssetListSerialDetailService assetListSerialDetailService = (AssetListSerialDetailService)getBean("assetListSerialDetailService");

    	// 설비Id 구함
        String pEquipId = assetListSerialDetailForm.getMaEqMstrCommonDTO().getEquipId();
        // pmCycleId 구함
        String equipId = assetListSerialDetailForm.getAssetListSerialListDTO().getEquipId();
        
        // 조회된 상세 부분
        AssetListSerialDetailDTO assetListSerialDetailDTO = assetListSerialDetailService.findDetail(equipId, pEquipId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        assetListSerialDetailForm.setAssetListSerialDetailDTO(assetListSerialDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: AssetListSerialDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListSerialDetailForm
     * @param request
     */
    private void updateDetail(AssetListSerialDetailForm assetListSerialDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetListSerialDetailService assetListSerialDetailService = (AssetListSerialDetailService) getBean("assetListSerialDetailService");
        
    	MaEqMstrCommonDTO maEqMstrCommonDTO = assetListSerialDetailForm.getMaEqMstrCommonDTO();
        AssetListSerialDetailDTO assetListSerialDetailDTO = assetListSerialDetailForm.getAssetListSerialDetailDTO();
        
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        assetListSerialDetailDTO.setEnterBy(getUser(request).getUserId());
        
        assetListSerialDetailService.updateDetail(assetListSerialDetailDTO, maEqMstrCommonDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: AssetListSerialDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListSerialDetailForm
     * @param request
     */
    private void insertDetail(AssetListSerialDetailForm assetListSerialDetailForm, HttpServletRequest request) throws Exception
    {
    	AssetListSerialDetailService assetListSerialDetailService = (AssetListSerialDetailService) getBean("assetListSerialDetailService");
        
        MaEqMstrCommonDTO maEqMstrCommonDTO = assetListSerialDetailForm.getMaEqMstrCommonDTO();
        AssetListSerialDetailDTO assetListSerialDetailDTO = assetListSerialDetailForm.getAssetListSerialDetailDTO();
        
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        assetListSerialDetailDTO.setEnterBy(getUser(request).getUserId());
        
        assetListSerialDetailService.insertDetail(assetListSerialDetailDTO, maEqMstrCommonDTO,getUser(request));
        
        setAjaxStatus(request);
    }
}