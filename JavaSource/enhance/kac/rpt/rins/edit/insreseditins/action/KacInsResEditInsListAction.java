package enhance.kac.rpt.rins.edit.insreseditins.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;
import enhance.kac.rpt.rins.edit.insreseditins.form.KacInsResEditInsListForm;
import enhance.kac.rpt.rins.edit.insreseditins.service.KacInsResEditInsListService;

/**
 * @since   1.0
 * @struts:action path="/kacInsResEditInsList" name="kacInsResEditInsListForm"
 *                input="/enhance/kac/rpt/rins/edit/kacInsResEditInsList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacInsResEditInsDetail" name="kacInsResEditInsListForm"
 *                input="/enhance/kac/rpt/rins/edit/kacInsResEditInsDetail.jsp" scope="request"
 *                validate="false"
 */
public class KacInsResEditInsListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 		        = 1001;
    /** 디테일 조회 */
    public static final int DETAIL_INIT             = 1004;
    /** 수정 */
    public static final int DETAIL_UPDATE           = 1006;
    
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacInsResEditInsListForm kacInsResEditInsListForm = (KacInsResEditInsListForm) form;
        
        switch (kacInsResEditInsListForm.getStrutsAction())
        {
            case KacInsResEditInsListAction.LIST_FIND:
            	findList(request, kacInsResEditInsListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacInsResEditInsListAction.DETAIL_INIT:
                findDetail(request, kacInsResEditInsListForm, response);
                returnActionForward = mapping.getInputForward();
                break;
            case KacInsResEditInsListAction.DETAIL_UPDATE:
                updateDetail(request, kacInsResEditInsListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacInsResEditInsListAction.BASE_SET_HEADER:
                setHeader(request, response, kacInsResEditInsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case KacInsResEditInsListAction.BASE_GRID_EXPORT:
            	findList(request, kacInsResEditInsListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacInsResEditInsListForm kacInsResEditInsListForm) throws IOException
    {
        super.setHeader(request, response, kacInsResEditInsListForm.getListId(), kacInsResEditInsListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request, KacInsResEditInsListForm kacInsResEditInsListForm, HttpServletResponse response, boolean excelExport) throws IOException
    {
    	KacInsResEditInsListService kacInsResEditInsListService = (KacInsResEditInsListService) getBean("kacInsResEditInsListService", request);        

    	InsResEditInsListDTO insResEditInsListDTO = kacInsResEditInsListForm.getInsResEditInsListDTO();
    	insResEditInsListDTO.setCompNo(getUser(request).getCompNo());
    	
    	insResEditInsListDTO.setIsLoadMaxCount("Y".equals(kacInsResEditInsListForm.getIsLoadMaxCount())?true:false);
        insResEditInsListDTO.setFirstRow(kacInsResEditInsListForm.getFirstRow());
        insResEditInsListDTO.setOrderBy(kacInsResEditInsListForm.getOrderBy());
        insResEditInsListDTO.setDirection(kacInsResEditInsListForm.getDirection());
        System.out.println(insResEditInsListDTO);
    	
        //리스트를 조회한다.
        List resultList = kacInsResEditInsListService.findList(insResEditInsListDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(kacInsResEditInsListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacInsResEditInsListService.findTotalCount(insResEditInsListDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,kacInsResEditInsListForm.getListId(),kacInsResEditInsListForm.getCurrentPageId(), kacInsResEditInsListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }

    private void findDetail(HttpServletRequest request,KacInsResEditInsListForm kacInsResEditInsListForm,HttpServletResponse response)
    {
        KacInsResEditInsListService kacInsResEditInsListService = (KacInsResEditInsListService)getBean("kacInsResEditInsListService");
        
        InsResEditInsListDTO insResEditInsListDTO = kacInsResEditInsListForm.getInsResEditInsListDTO(); 

        User user = getUser(request);
        InsResEditInsListDTO findDetailDTO = kacInsResEditInsListService.findDetail(insResEditInsListDTO, user);
        kacInsResEditInsListForm.getInsResEditInsListDTO(findDetailDTO);
        
    }
    
    private void updateDetail(HttpServletRequest request,KacInsResEditInsListForm kacInsResEditInsListForm)
    {
        KacInsResEditInsListService kacInsResEditInsListService = (KacInsResEditInsListService)getBean("kacInsResEditInsListService");
        InsResEditInsListDTO  findDetailDTO = kacInsResEditInsListForm.getInsResEditInsListDTO();
        
        User user = getUser(request);
        kacInsResEditInsListService.updateDetail(findDetailDTO, user);
        setAjaxStatus(request);
        
    }

}
