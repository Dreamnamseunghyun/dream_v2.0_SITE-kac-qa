package dream.asset.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListTcycleListDTO;
import dream.asset.list.form.AssetListTcycleListForm;
import dream.asset.list.service.AssetListTcycleListService;

/**
 * 교정주기 목록
 * @author  kim21017
 * @version $Id: AssetListTcycleListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetListTcycleList" name="assetListTcycleListForm"
 *                input="/dream/asset/list/assetListTcycleList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetListTcycleList" path="/dream/asset/list/assetListTcycleList.jsp"
 *                        redirect="false"
 */
public class AssetListTcycleListAction extends AuthAction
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
        AssetListTcycleListForm assetListTcycleListForm = (AssetListTcycleListForm) form;
        
        switch (assetListTcycleListForm.getStrutsAction())
        {
            case AssetListTcycleListAction.ASSET_LIST_TCYCLE_LIST_FIND:
                findTcycleList(request,response, assetListTcycleListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetListTcycleListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, assetListTcycleListForm.getListId(), assetListTcycleListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetListTcycleListAction.ASSET_LIST_TCYCLE_LIST_DELETE:
            	deleteTcycleList(request,assetListTcycleListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetListTcycleListAction.BASE_GRID_EXPORT:
            	findTcycleList(request,response, assetListTcycleListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("assetListTcycleList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AssetListTcycleListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetListTcycleListForm
     * @throws Exception
     */
    private void findTcycleList(HttpServletRequest request,HttpServletResponse response, AssetListTcycleListForm assetListTcycleListForm) throws Exception
    {
        AssetListTcycleListService assetListTcycleListService = (AssetListTcycleListService) getBean("assetListTcycleListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = assetListTcycleListForm.getMaEqMstrCommonDTO();
        AssetListTcycleListDTO assetListTcycleListDTO = assetListTcycleListForm.getAssetListTcycleListDTO();
        
        List resultList = assetListTcycleListService.findTcycleList(maEqMstrCommonDTO, assetListTcycleListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, assetListTcycleListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: AssetListTcycleListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetListTcycleListForm
     * @throws Exception
     */
    private void deleteTcycleList(HttpServletRequest request, AssetListTcycleListForm assetListTcycleListForm) throws Exception
    {
    	AssetListTcycleListService assetListTcycleListService = (AssetListTcycleListService) getBean("assetListTcycleListService");
        
    	String[] deleteRows = assetListTcycleListForm.getDeleteRows();
    
    	assetListTcycleListService.deleteTcycleList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}