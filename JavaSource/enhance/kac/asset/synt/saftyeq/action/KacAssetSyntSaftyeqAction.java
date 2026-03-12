package enhance.kac.asset.synt.saftyeq.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import enhance.kac.asset.synt.saftyeq.dto.KacAssetSyntSaftyeqDTO;
import enhance.kac.asset.synt.saftyeq.form.KacAssetSyntSaftyeqForm;
import enhance.kac.asset.synt.saftyeq.service.KacAssetSyntSaftyeqService;

/**
 * 항행안전시설관리  Action
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @struts:action path="/kacAssetSyntSaftyeqList" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/asset/synt/saftyeq/kacAssetSyntSaftyeqList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacAssetSyntSaftyeqFuncInfoList" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/asset/synt/saftyeq/kacAssetSyntSaftyeqFuncInfoList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacPmiPlanList" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/asset/synt/saftyeq/kacPmiPlanList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/locInfo" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/kpi/equip/locInfo.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/docDownload" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/kpi/equip/docDownload.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/pmiPlan" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/kpi/equip/pmiPlan.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/pmiTrend" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/kpi/equip/pmiTrend.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/safetyMng" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/kpi/equip/safetyMng.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/techNote" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/kpi/equip/techNote.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/techPmi" name="kacAssetSyntSaftyeqForm"
 *                input="/enhance/kac/kpi/equip/techPmi.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacAssetSyntSaftyeqList" path="/enhance/kac/asset/synt/saftyeq/kacAssetSyntSaftyeqList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="kacAssetSyntSaftyeqFuncInfoList" path="/enhance/kac/asset/synt/saftyeq/kacAssetSyntSaftyeqFuncInfoList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="kacPmiPlanList" path="/enhance/kac/asset/synt/saftyeq/kacPmiPlanList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="locInfo" path="/enhance/kac/kpi/equip/locInfo.jsp"
 *                        redirect="false"
 * @struts.action-forward name="docDownload" path="/enhance/kac/kpi/equip/docDownload.jsp"
 *                        redirect="false"
 * @struts.action-forward name="pmiPlan" path="/enhance/kac/kpi/equip/pmiPlan.jsp"
 *                        redirect="false"
 * @struts.action-forward name="pmiTrend" path="/enhance/kac/kpi/equip/pmiTrend.jsp"
 *                        redirect="false"
 * @struts.action-forward name="techNote" path="/enhance/kac/kpi/equip/techNote.jsp"
 *                        redirect="false"
 * @struts.action-forward name="techPmi" path="/enhance/kac/kpi/equip/techPmi.jsp"
 *                        redirect="false"
 */
public class KacAssetSyntSaftyeqAction extends AuthAction
{
    /** 조회 */
    public static final int FUNCINFO_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacAssetSyntSaftyeqForm kacAssetSyntSaftyeqForm = (KacAssetSyntSaftyeqForm) form;
        
        switch (kacAssetSyntSaftyeqForm.getStrutsAction())
        {
            case KacAssetSyntSaftyeqAction.FUNCINFO_FIND:
            	findFuncInfoList(request, kacAssetSyntSaftyeqForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacAssetSyntSaftyeqAction.BASE_SET_HEADER:
                setHeader(request, response, kacAssetSyntSaftyeqForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacAssetSyntSaftyeqAction.BASE_GRID_EXPORT:
            	findFuncInfoList(request, kacAssetSyntSaftyeqForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacAssetSyntSaftyeqForm kacAssetSyntSaftyeqForm) throws IOException
    {
        super.setHeader(request, response, kacAssetSyntSaftyeqForm.getListId(),kacAssetSyntSaftyeqForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param request
     * @param kacAssetSyntSaftyeqForm
     * @param response
     * @throws Exception
     */
    private void findFuncInfoList(HttpServletRequest request, KacAssetSyntSaftyeqForm kacAssetSyntSaftyeqForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacAssetSyntSaftyeqService kacAssetSyntSaftyeqService = (KacAssetSyntSaftyeqService) getBean("kacAssetSyntSaftyeqService");        

    	KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO = kacAssetSyntSaftyeqForm.getKacAssetSyntSaftyeqDTO();
    	
    	//Paging
        kacAssetSyntSaftyeqDTO.setIsLoadMaxCount("Y".equals(kacAssetSyntSaftyeqForm.getIsLoadMaxCount())?true:false);
        kacAssetSyntSaftyeqDTO.setFirstRow(kacAssetSyntSaftyeqForm.getFirstRow());
        kacAssetSyntSaftyeqDTO.setOrderBy(kacAssetSyntSaftyeqForm.getOrderBy());
        kacAssetSyntSaftyeqDTO.setDirection(kacAssetSyntSaftyeqForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacAssetSyntSaftyeqService.findFuncInfoList(kacAssetSyntSaftyeqDTO, user);

        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(kacAssetSyntSaftyeqForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacAssetSyntSaftyeqService.findFuncInfoTotalCount(kacAssetSyntSaftyeqDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacAssetSyntSaftyeqForm.getListId(),kacAssetSyntSaftyeqForm.getCurrentPageId(), kacAssetSyntSaftyeqForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}
}
