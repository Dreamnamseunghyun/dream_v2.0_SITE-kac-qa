package dream.asset.airport.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;
import dream.asset.airport.form.AssetAirportSerListForm;
import dream.asset.airport.service.AssetAirportSerListService;

/**
 * 항공정보통신시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportSerListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetAirportSerList" name="assetAirportSerListForm"
 *                input="/dream/asset/airport/assetAirportSerList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetAirportSerList" path="/dream/asset/airport/assetAirportSerList.jsp"
 *                        redirect="false"
 */
public class AssetAirportSerListAction extends AuthAction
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
        AssetAirportSerListForm assetAirportSerListForm = (AssetAirportSerListForm) form;
        
        switch (assetAirportSerListForm.getStrutsAction())
        {
            case AssetAirportSerListAction.AIRPORT_LIST_FIND:
                findList(request,response, assetAirportSerListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetAirportSerListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, assetAirportSerListForm.getListId(), assetAirportSerListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetAirportSerListAction.AIRPORT_LIST_DELETE:
            	deleteSpecList(request,assetAirportSerListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetAirportSerListAction.BASE_GRID_EXPORT:
                findList(request,response, assetAirportSerListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("assetAirportSerList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AssetAirportSerListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportSerListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, AssetAirportSerListForm assetAirportSerListForm) throws Exception
    {
        AssetAirportSerListService assetAirportSerListService = (AssetAirportSerListService) getBean("assetAirportSerListService");
        AssetAirportCommonDTO assetAirportCommonDTO = assetAirportSerListForm.getAssetAirportCommonDTO();
        AssetAirportSerListDTO assetAirportSerListDTO = assetAirportSerListForm.getAssetAirportSerListDTO();
        
        List resultList = assetAirportSerListService.findList(assetAirportCommonDTO, assetAirportSerListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, assetAirportSerListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: AssetAirportSerListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportSerListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, AssetAirportSerListForm assetAirportSerListForm) throws Exception
    {
    	AssetAirportSerListService assetAirportSerListService = (AssetAirportSerListService) getBean("assetAirportSerListService");
        
    	String[] deleteRows = assetAirportSerListForm.getDeleteRows();
    
    	assetAirportSerListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}