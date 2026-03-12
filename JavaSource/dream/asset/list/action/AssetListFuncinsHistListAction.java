package dream.asset.list.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.form.AssetListFuncinsHistListForm;
import dream.asset.list.service.AssetListFuncinsHistListService;

/**
 * 항행안전시설 - 성능확인점검이력 목록 action
 * @author  kim21017
 * @version $Id: AssetListFuncinsHistListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/assetListFuncinsHistList" name="assetListFuncinsHistListForm"
 *                input="/dream/asset/list/assetListFuncinsHistList.jsp" scope="request"
 *                validate="false"
 */
public class AssetListFuncinsHistListAction extends AuthAction
{
    /** 조회 */
    public static final int ASSET_FUNCINS_HIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        AssetListFuncinsHistListForm assetListFuncinsHistListForm = (AssetListFuncinsHistListForm) form;
        
        switch (assetListFuncinsHistListForm.getStrutsAction())
        {
            case AssetListFuncinsHistListAction.ASSET_FUNCINS_HIST_FIND:
                findFuncinsHistList(request, assetListFuncinsHistListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetListFuncinsHistListAction.BASE_SET_HEADER:
                setHeader(request, response, assetListFuncinsHistListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AssetListFuncinsHistListAction.BASE_GRID_EXPORT:
            	findFuncinsHistList(request, assetListFuncinsHistListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, AssetListFuncinsHistListForm assetListFuncinsHistListForm) throws IOException
    {
        super.setHeader(request, response, assetListFuncinsHistListForm.getListId(), assetListFuncinsHistListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AssetListFuncinsHistListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param assetListFuncinsHistListForm
     * @throws IOException 
     * @throws Exception
     */
    private void findFuncinsHistList(HttpServletRequest request, AssetListFuncinsHistListForm assetListFuncinsHistListForm, HttpServletResponse response, boolean excelExport) throws IOException 
    {
    	AssetListFuncinsHistListService assetListFuncinsHistListService = (AssetListFuncinsHistListService) getBean("assetListFuncinsHistListService");        

    	MaEqMstrCommonDTO maEqMstrCommonDTO = assetListFuncinsHistListForm.getMaEqMstrCommonDTO();
    	maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	maEqMstrCommonDTO.setIsLoadMaxCount("Y".equals(assetListFuncinsHistListForm.getIsLoadMaxCount())?true:false);
    	maEqMstrCommonDTO.setFirstRow(assetListFuncinsHistListForm.getFirstRow());
    	maEqMstrCommonDTO.setOrderBy(assetListFuncinsHistListForm.getOrderBy());
    	maEqMstrCommonDTO.setDirection(assetListFuncinsHistListForm.getDirection());
        
        //리스트를 조회한다.
        List resultList = assetListFuncinsHistListService.findFuncinsHistList(maEqMstrCommonDTO, getUser(request));
 
        String totalCount = "";
        if(Integer.parseInt(assetListFuncinsHistListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = assetListFuncinsHistListService.findTotalCount(maEqMstrCommonDTO, getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,assetListFuncinsHistListForm.getListId(),assetListFuncinsHistListForm.getCurrentPageId(), assetListFuncinsHistListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, assetListFuncinsHistListForm.getListId());
    }
}
