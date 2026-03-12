package enhance.kac.rpt.rins.edit.kacrptrinsedit.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.form.KacRptRinsEditListForm;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.service.KacRptRinsEditListService;

/**
 * @since   1.0
 * @struts:action path="/kacRptRinsEditList" name="kacRptRinsEditListForm"
 *                input="/enhance/kac/rpt/rins/edit/kacRptRinsEditList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacRptRinsEditDetail" name="kacRptRinsEditListForm"
 *                input="/enhance/kac/rpt/rins/edit/kacRptRinsEditDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacRptRinsEditRptSubDetail" name="kacRptRinsEditListForm"
 *                input="/enhance/kac/work/rpt/rinseditrptsub/kacRptRinsEditRptSubDetail.jsp" scope="request"
 *                validate="false"
 */
public class KacRptRinsEditListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 		        = 1001;
    /** 삭제 */
    public static final int LIST_DELETE 	        = 1002;
    /** 디테일 조회 */
    public static final int DETAIL_INIT             = 1004;
    /** 수정 */
    public static final int DETAIL_UPDATE           = 1006;
    /** 미입력한 점검항목 있는지 검사*/
    public static final int RPT_RINS_EDIT_DETAIL_CHECKPOINT           = 1007;
    /** 확정 */
    public static final int RPT_RINS_EDIT_DETAIL_COMFIRM           = 1008;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacRptRinsEditListForm kacRptRinsEditListForm = (KacRptRinsEditListForm) form;
        
        switch (kacRptRinsEditListForm.getStrutsAction())
        {
            case KacRptRinsEditListAction.LIST_FIND:
            	findList(request, kacRptRinsEditListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacRptRinsEditListAction.LIST_DELETE:
                deleteList(request, kacRptRinsEditListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacRptRinsEditListAction.DETAIL_INIT:
                findDetail(request, kacRptRinsEditListForm, response);
                returnActionForward = mapping.getInputForward();
                break;
            case KacRptRinsEditListAction.DETAIL_UPDATE:
                updateDetail(request, kacRptRinsEditListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacRptRinsEditListAction.RPT_RINS_EDIT_DETAIL_CHECKPOINT:
            	checkPoint(kacRptRinsEditListForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacRptRinsEditListAction.RPT_RINS_EDIT_DETAIL_COMFIRM:
            	confirmDetail(kacRptRinsEditListForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacRptRinsEditListAction.BASE_SET_HEADER:
                setHeader(request, response, kacRptRinsEditListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case KacRptRinsEditListAction.BASE_GRID_EXPORT:
            	findList(request, kacRptRinsEditListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    

    



    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditListForm kacRptRinsEditListForm) throws IOException
    {
        super.setHeader(request, response, kacRptRinsEditListForm.getListId(), kacRptRinsEditListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request, KacRptRinsEditListForm kacRptRinsEditListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	KacRptRinsEditListService kacRptRinsEditListService = (KacRptRinsEditListService) getBean("kacRptRinsEditListService", request);        

    	RptRinsEditDTO rptRinsEditDTO = kacRptRinsEditListForm.getRptRinsEditDTO();
    	rptRinsEditDTO.setCompNo(getUser(request).getCompNo());
    	
    	rptRinsEditDTO.setIsLoadMaxCount("Y".equals(kacRptRinsEditListForm.getIsLoadMaxCount())?true:false);
        rptRinsEditDTO.setFirstRow(kacRptRinsEditListForm.getFirstRow());
        rptRinsEditDTO.setOrderBy(kacRptRinsEditListForm.getOrderBy());
        rptRinsEditDTO.setDirection(kacRptRinsEditListForm.getDirection());
        System.out.println(rptRinsEditDTO);
    	
        //리스트를 조회한다.
        List resultList = kacRptRinsEditListService.findList(rptRinsEditDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(kacRptRinsEditListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacRptRinsEditListService.findTotalCount(rptRinsEditDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,kacRptRinsEditListForm.getListId(),kacRptRinsEditListForm.getCurrentPageId(), kacRptRinsEditListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }

    private void deleteList(HttpServletRequest request, KacRptRinsEditListForm kacRptRinsEditListForm) throws Exception
    {
    	KacRptRinsEditListService kacRptRinsEditListService = (KacRptRinsEditListService) getBean("kacRptRinsEditListService");
    	String[] deleteRows = kacRptRinsEditListForm.getDeleteRows();    // sheet 내역
        
        kacRptRinsEditListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }

    private void findDetail(HttpServletRequest request,KacRptRinsEditListForm kacRptRinsEditListForm,HttpServletResponse response)
    {
        KacRptRinsEditListService kacRptRinsEditListService = (KacRptRinsEditListService)getBean("kacRptRinsEditListService");
        
        RptRinsEditDTO rptRinsEditDTO = kacRptRinsEditListForm.getRptRinsEditDTO(); 

        User user = getUser(request);
        RptRinsEditDTO findDetailDTO = kacRptRinsEditListService.findDetail(rptRinsEditDTO, user);
        kacRptRinsEditListForm.getRptRinsEditDTO(findDetailDTO);
        
    }
    

    private void updateDetail(HttpServletRequest request,KacRptRinsEditListForm kacRptRinsEditListForm)
    {
        KacRptRinsEditListService kacRptRinsEditListService = (KacRptRinsEditListService)getBean("kacRptRinsEditListService");
        RptRinsEditDTO  findDetailDTO = kacRptRinsEditListForm.getRptRinsEditDTO();
        
        User user = getUser(request);
        kacRptRinsEditListService.updateDetail(findDetailDTO, user);
        setAjaxStatus(request);
        
    }
    
    private void checkPoint(KacRptRinsEditListForm kacRptRinsEditListForm, HttpServletRequest request) throws Exception
    {
    	KacRptRinsEditListService kacRptRinsEditListService = (KacRptRinsEditListService) getBean("kacRptRinsEditListService");
            	
    	RptRinsEditDTO rptRinsEditDTO = kacRptRinsEditListForm.getRptRinsEditDTO();
    	
    	String isValid = kacRptRinsEditListService.checkPoint(rptRinsEditDTO,getUser(request));
    	
    	setAjaxDesc(request, isValid);
    }
    
    private void confirmDetail(KacRptRinsEditListForm kacRptRinsEditListForm, HttpServletRequest request) throws Exception
    {
    	KacRptRinsEditListService kacRptRinsEditListService = (KacRptRinsEditListService) getBean("kacRptRinsEditListService");
        RptRinsEditDTO  rptRinsEditDTO = kacRptRinsEditListForm.getRptRinsEditDTO();
        User user = getUser(request);

        kacRptRinsEditListService.confirmDetail(rptRinsEditDTO, user);
        
        setAjaxStatus(request);
    }

}
