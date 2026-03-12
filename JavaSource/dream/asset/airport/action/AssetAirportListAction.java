package dream.asset.airport.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.form.AssetAirportListForm;
import dream.asset.airport.service.AssetAirportListService;

/**
 * 공항현황 - 목록 
 * @author  kim21017
 * @version $Id: AssetAirportListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetAirportList" name="assetAirportListForm"
 *                input="/dream/asset/airport/assetAirportList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="assetAirportList" path="/dream/asset/airport/assetAirportList.jsp"
 *                        redirect="false"
 */
public class AssetAirportListAction extends AuthAction
{
    /** 조회 */
    public static final int ASSET_AIRPORT_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int ASSET_AIRPORT_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        AssetAirportListForm assetAirportListForm = (AssetAirportListForm) form;
        
        switch (assetAirportListForm.getStrutsAction())
        {
            case AssetAirportListAction.ASSET_AIRPORT_LIST_FIND:
                findList(request, assetAirportListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetAirportListAction.BASE_SET_HEADER:
                setHeader(request, response, assetAirportListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetAirportListAction.ASSET_AIRPORT_LIST_DELETE:
            	deleteList(request, assetAirportListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case AssetAirportListAction.BASE_GRID_EXPORT:
            	findList(request, assetAirportListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("assetAirportList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, AssetAirportListForm assetAirportListForm) throws IOException
    {
        super.setHeader(request, response, assetAirportListForm.getListId(),assetAirportListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AssetAirportListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportListForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, AssetAirportListForm assetAirportListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	AssetAirportListService assetAirportListService = (AssetAirportListService) getBean("assetAirportListService");        

    	AssetAirportCommonDTO assetAirportCommonDTO = assetAirportListForm.getAssetAirportCommonDTO();
    	assetAirportCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	assetAirportCommonDTO.setIsLoadMaxCount("Y".equals(assetAirportListForm.getIsLoadMaxCount())?true:false);
    	assetAirportCommonDTO.setFirstRow(assetAirportListForm.getFirstRow());
    	assetAirportCommonDTO.setOrderBy(assetAirportListForm.getOrderBy());
    	assetAirportCommonDTO.setDirection(assetAirportListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = assetAirportListService.findList(assetAirportCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(assetAirportListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = assetAirportListService.findTotalCount(assetAirportCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,assetAirportListForm.getListId(),assetAirportListForm.getCurrentPageId(), assetAirportListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: AssetAirportListAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetAirportListForm
     */
    private void deleteList(HttpServletRequest request, AssetAirportListForm assetAirportListForm) throws Exception
    {
    	AssetAirportListService assetAirportListService = (AssetAirportListService) getBean("assetAirportListService");        

    	String[] deleteRows = assetAirportListForm.getDeleteRows();
    	AssetAirportCommonDTO assetAirportCommonDTO = assetAirportListForm.getAssetAirportCommonDTO();
    	assetAirportCommonDTO.setCompNo(getUser(request).getCompNo());
    	assetAirportListService.deleteList(deleteRows,assetAirportCommonDTO);
        
        setAjaxStatus(request);
    }
}
