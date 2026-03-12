package enhance.kac.bd.safety.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.form.KacBdSafetyListForm;
import enhance.kac.bd.safety.service.KacBdSafetyListService;

/**
 * 안전컨설팅 - 목록 action
 * @author  hyosung
 * @version KacBdSafetyListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/kacBdSafetyList" name="kacBdSafetyListForm"
 *                input="/enhance/kac/bd/safety/kacBdSafetyList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacBdSafetyList" path="/enhance/kac/bd/safety/kacBdSafetyList.jsp"
 *                        redirect="false"
 */
public class KacBdSafetyListAction extends AuthAction
{
    /** 조회 */
    public static final int BD_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int BD_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacBdSafetyListForm kacBdSafetyListForm=(KacBdSafetyListForm) form;
        
        switch (kacBdSafetyListForm.getStrutsAction())
        {
            case KacBdSafetyListAction.BD_LIST_FIND:
            	findBdList(request, kacBdSafetyListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacBdSafetyListAction.BASE_SET_HEADER:
                setHeader(request, response, kacBdSafetyListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacBdSafetyListAction.BASE_GRID_EXPORT:
            	findBdList(request, kacBdSafetyListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacBdSafetyListAction.BD_LIST_DELETE:
                deleteKey(request, kacBdSafetyListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("kacBdSafetyList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacBdSafetyListForm kacBdSafetyListForm) throws IOException
    {
        super.setHeader(request, response, kacBdSafetyListForm.getListId(), kacBdSafetyListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param kacBdSafetyListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, KacBdSafetyListForm kacBdSafetyListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	KacBdSafetyListService kacBdSafetyListService = (KacBdSafetyListService) getBean("kacBdSafetyListService");        

    	KacBdSafetyCommonDTO kacBdSafetyCommonDTO = kacBdSafetyListForm.getKacBdSafetyCommonDTO();
    	kacBdSafetyCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	kacBdSafetyCommonDTO.setIsLoadMaxCount("Y".equals(kacBdSafetyListForm.getIsLoadMaxCount())?true:false);
    	kacBdSafetyCommonDTO.setFirstRow(kacBdSafetyListForm.getFirstRow());
    	kacBdSafetyCommonDTO.setOrderBy(kacBdSafetyListForm.getOrderBy());
    	kacBdSafetyCommonDTO.setDirection(kacBdSafetyListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = kacBdSafetyListService.findSafetyList(kacBdSafetyCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(kacBdSafetyListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacBdSafetyListService.findTotalCount(kacBdSafetyCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacBdSafetyListForm.getListId(),kacBdSafetyListForm.getCurrentPageId(), kacBdSafetyListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    
    
    private void deleteKey(HttpServletRequest request, KacBdSafetyListForm kacBdSafetyListForm) throws Exception
    {
        KacBdSafetyListService kacBdSafetyListService = (KacBdSafetyListService) getBean("kacBdSafetyListService");        
        
        String[] deleteRows = kacBdSafetyListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        kacBdSafetyListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
