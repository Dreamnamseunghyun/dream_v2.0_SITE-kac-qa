package dream.asset.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialHistListDTO;
import dream.asset.list.form.AssetListSerialHistListForm;
import dream.asset.list.service.AssetListSerialHistListService;

/**
 * 장착품이력 목록
 * @author  kim21017
 * @version $Id: AssetListSerialHistListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetListSerialHistList" name="assetListSerialHistListForm"
 *                input="/dream/asset/list/assetListSerialHistList.jsp" scope="request"
 *                validate="false"
 */
public class AssetListSerialHistListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int ASSET_LIST_SERIAL_HIST_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int ASSET_LIST_SERIAL_HIST_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        AssetListSerialHistListForm assetListSerialHistListForm = (AssetListSerialHistListForm) form;
        
        switch (assetListSerialHistListForm.getStrutsAction())
        {
            case AssetListSerialHistListAction.ASSET_LIST_SERIAL_HIST_LIST_FIND:
                findSerialHistList(request,response, assetListSerialHistListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetListSerialHistListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, assetListSerialHistListForm.getListId(), assetListSerialHistListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetListSerialHistListAction.BASE_GRID_EXPORT:
            	findSerialHistList(request,response, assetListSerialHistListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AssetListSerialHistListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetListSerialHistListForm
     * @throws Exception
     */
    private void findSerialHistList(HttpServletRequest request,HttpServletResponse response, AssetListSerialHistListForm assetListSerialHistListForm) throws Exception
    {
        AssetListSerialHistListService assetListSerialHistListService = (AssetListSerialHistListService) getBean("assetListSerialHistListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = assetListSerialHistListForm.getMaEqMstrCommonDTO();
        AssetListSerialHistListDTO assetListSerialHistListDTO = assetListSerialHistListForm.getAssetListSerialHistListDTO();
        
        List resultList = assetListSerialHistListService.findSerialHistList(maEqMstrCommonDTO, assetListSerialHistListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, assetListSerialHistListForm.getListId());
    }
}