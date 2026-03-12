package enhance.kac.bd.mng.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.form.KacBdListForm;
import enhance.kac.bd.mng.service.KacBdListService;

/**
 * 장애보고 - 목록 action
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/kacBdList" name="kacBdListForm"
 *                input="/enhance/kac/bd/mng/kacBdList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacBdList" path="/enhance/kac/bd/mng/kacBdList.jsp"
 *                        redirect="false"
 */
public class KacBdListAction extends AuthAction
{
    /** 조회 */
    public static final int BD_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int BD_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacBdListForm kacBdListForm=(KacBdListForm) form;
        
        switch (kacBdListForm.getStrutsAction())
        {
            case KacBdListAction.BD_LIST_FIND:
            	findBdList(request, kacBdListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacBdListAction.BASE_SET_HEADER:
                setHeader(request, response, kacBdListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacBdListAction.BASE_GRID_EXPORT:
            	findBdList(request, kacBdListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacBdListAction.BD_LIST_DELETE:
                deleteKey(request, kacBdListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("kacBdList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacBdListForm kacBdListForm) throws IOException
    {
        super.setHeader(request, response, kacBdListForm.getListId(), kacBdListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param kacBdListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, KacBdListForm kacBdListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	KacBdListService kacBdListService = (KacBdListService) getBean("kacBdListService");        

    	KacBdCommonDTO kacBdCommonDTO = kacBdListForm.getKacBdCommonDTO();
    	kacBdCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	kacBdCommonDTO.setIsLoadMaxCount("Y".equals(kacBdListForm.getIsLoadMaxCount())?true:false);
    	kacBdCommonDTO.setFirstRow(kacBdListForm.getFirstRow());
    	kacBdCommonDTO.setOrderBy(kacBdListForm.getOrderBy());
    	kacBdCommonDTO.setDirection(kacBdListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = kacBdListService.findBdList(kacBdCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(kacBdListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacBdListService.findTotalCount(kacBdCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacBdListForm.getListId(),kacBdListForm.getCurrentPageId(), kacBdListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    

    private void deleteKey(HttpServletRequest request, KacBdListForm kacBdListForm) throws Exception
    {
        KacBdListService kacBdListService = (KacBdListService) getBean("kacBdListService");        
        
        String[] deleteRows = kacBdListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        kacBdListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
