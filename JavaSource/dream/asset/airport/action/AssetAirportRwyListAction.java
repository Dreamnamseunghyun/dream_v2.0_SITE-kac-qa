package dream.asset.airport.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;
import dream.asset.airport.form.AssetAirportRwyListForm;
import dream.asset.airport.service.AssetAirportRwyListService;

/**
 * 항공등화시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportRwyListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetAirportRwyList" name="assetAirportRwyListForm"
 *                input="/dream/asset/airport/assetAirportRwyList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetAirportRwyList" path="/dream/asset/airport/assetAirportRwyList.jsp"
 *                        redirect="false"
 */
public class AssetAirportRwyListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int AIRPORT_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int AIRPORT_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        AssetAirportRwyListForm assetAirportRwyListForm = (AssetAirportRwyListForm) form;
        
        switch (assetAirportRwyListForm.getStrutsAction())
        {
            case AssetAirportRwyListAction.AIRPORT_LIST_FIND:
                findList(request,response, assetAirportRwyListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetAirportRwyListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, assetAirportRwyListForm.getListId(), assetAirportRwyListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetAirportRwyListAction.AIRPORT_LIST_DELETE:
            	deleteSpecList(request,assetAirportRwyListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetAirportRwyListAction.BASE_GRID_EXPORT:
                findList(request,response, assetAirportRwyListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("assetAirportRwyList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AssetAirportRwyListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportRwyListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, AssetAirportRwyListForm assetAirportRwyListForm) throws Exception
    {
        AssetAirportRwyListService assetAirportRwyListService = (AssetAirportRwyListService) getBean("assetAirportRwyListService");
        AssetAirportCommonDTO assetAirportCommonDTO = assetAirportRwyListForm.getAssetAirportCommonDTO();
        AssetAirportRwyListDTO assetAirportRwyListDTO = assetAirportRwyListForm.getAssetAirportRwyListDTO();
        
        List resultList = assetAirportRwyListService.findList(assetAirportCommonDTO, assetAirportRwyListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, assetAirportRwyListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: AssetAirportRwyListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportRwyListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, AssetAirportRwyListForm assetAirportRwyListForm) throws Exception
    {
    	AssetAirportRwyListService assetAirportRwyListService = (AssetAirportRwyListService) getBean("assetAirportRwyListService");
        
    	String[] deleteRows = assetAirportRwyListForm.getDeleteRows();
    
    	assetAirportRwyListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}