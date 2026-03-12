package dream.asset.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialListDTO;
import dream.asset.list.form.AssetListSerialListForm;
import dream.asset.list.service.AssetListSerialListService;

/**
 * 교정주기 목록
 * @author  kim21017
 * @version $Id: AssetListSerialListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetListSerialList" name="assetListSerialListForm"
 *                input="/dream/asset/list/assetListSerialList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetListSerialList" path="/dream/asset/list/assetListSerialList.jsp"
 *                        redirect="false"
 */
public class AssetListSerialListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int ASSET_LIST_TCYCLE_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int ASSET_LIST_TCYCLE_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        AssetListSerialListForm assetListSerialListForm = (AssetListSerialListForm) form;
        
        switch (assetListSerialListForm.getStrutsAction())
        {
            case AssetListSerialListAction.ASSET_LIST_TCYCLE_LIST_FIND:
                findSerialList(request,response, assetListSerialListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetListSerialListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, assetListSerialListForm.getListId(), assetListSerialListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetListSerialListAction.ASSET_LIST_TCYCLE_LIST_DELETE:
            	deleteSerialList(request,assetListSerialListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetListSerialListAction.BASE_GRID_EXPORT:
            	findSerialList(request,response, assetListSerialListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("assetListSerialList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AssetListSerialListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetListSerialListForm
     * @throws Exception
     */
    private void findSerialList(HttpServletRequest request,HttpServletResponse response, AssetListSerialListForm assetListSerialListForm) throws Exception
    {
        AssetListSerialListService assetListSerialListService = (AssetListSerialListService) getBean("assetListSerialListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = assetListSerialListForm.getMaEqMstrCommonDTO();
        AssetListSerialListDTO assetListSerialListDTO = assetListSerialListForm.getAssetListSerialListDTO();
        
        List resultList = assetListSerialListService.findSerialList(maEqMstrCommonDTO, assetListSerialListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, assetListSerialListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: AssetListSerialListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetListSerialListForm
     * @throws Exception
     */
    private void deleteSerialList(HttpServletRequest request, AssetListSerialListForm assetListSerialListForm) throws Exception
    {
    	AssetListSerialListService assetListSerialListService = (AssetListSerialListService) getBean("assetListSerialListService");
        
    	String[] deleteRows = assetListSerialListForm.getDeleteRows();
    
    	assetListSerialListService.deleteSerialList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}