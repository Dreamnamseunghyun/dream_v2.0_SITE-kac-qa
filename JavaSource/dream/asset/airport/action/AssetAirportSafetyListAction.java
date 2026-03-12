package dream.asset.airport.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;
import dream.asset.airport.form.AssetAirportSafetyListForm;
import dream.asset.airport.service.AssetAirportSafetyListService;

/**
 * 항공안전무선시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportSafetyListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetAirportSafetyList" name="assetAirportSafetyListForm"
 *                input="/dream/asset/airport/assetAirportSafetyList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetAirportSafetyList" path="/dream/asset/airport/assetAirportSafetyList.jsp"
 *                        redirect="false"
 */
public class AssetAirportSafetyListAction extends AuthAction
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
        AssetAirportSafetyListForm assetAirportSafetyListForm = (AssetAirportSafetyListForm) form;
        
        switch (assetAirportSafetyListForm.getStrutsAction())
        {
            case AssetAirportSafetyListAction.AIRPORT_LIST_FIND:
                findList(request,response, assetAirportSafetyListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetAirportSafetyListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, assetAirportSafetyListForm.getListId(), assetAirportSafetyListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetAirportSafetyListAction.AIRPORT_LIST_DELETE:
            	deleteSpecList(request,assetAirportSafetyListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case AssetAirportSafetyListAction.BASE_GRID_EXPORT:
                findList(request,response, assetAirportSafetyListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("assetAirportSafetyList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AssetAirportSafetyListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportSafetyListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, AssetAirportSafetyListForm assetAirportSafetyListForm) throws Exception
    {
        AssetAirportSafetyListService assetAirportSafetyListService = (AssetAirportSafetyListService) getBean("assetAirportSafetyListService");
        AssetAirportCommonDTO assetAirportCommonDTO = assetAirportSafetyListForm.getAssetAirportCommonDTO();
        AssetAirportSafetyListDTO assetAirportSafetyListDTO = assetAirportSafetyListForm.getAssetAirportSafetyListDTO();
        
        List resultList = assetAirportSafetyListService.findList(assetAirportCommonDTO, assetAirportSafetyListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, assetAirportSafetyListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: AssetAirportSafetyListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportSafetyListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, AssetAirportSafetyListForm assetAirportSafetyListForm) throws Exception
    {
    	AssetAirportSafetyListService assetAirportSafetyListService = (AssetAirportSafetyListService) getBean("assetAirportSafetyListService");
        
    	String[] deleteRows = assetAirportSafetyListForm.getDeleteRows();
    
    	assetAirportSafetyListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}