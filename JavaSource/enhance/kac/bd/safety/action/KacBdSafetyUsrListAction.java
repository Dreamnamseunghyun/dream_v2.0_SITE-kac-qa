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
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;
import enhance.kac.bd.safety.form.KacBdSafetyUsrListForm;
import enhance.kac.bd.safety.service.KacBdSafetyUsrListService;

/**
 * 안전컨설팅-수행자 - 목록 action
 * @author  hyosung
 * @version KacBdSafetyUsrListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/kacBdSafetyUsrList" name="kacBdSafetyUsrListForm"
 *                input="/enhance/kac/bd/safety/kacBdSafetyUsrList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacBdSafetyUsrList" path="/enhance/kac/bd/safety/kacBdSafetyUsrList.jsp"
 *                        redirect="false"
 */
public class KacBdSafetyUsrListAction extends AuthAction
{
    /** 조회 */
    public static final int BD_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int BD_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacBdSafetyUsrListForm kacBdSafetyUsrListForm=(KacBdSafetyUsrListForm) form;
        
        switch (kacBdSafetyUsrListForm.getStrutsAction())
        {
            case KacBdSafetyUsrListAction.BD_LIST_FIND:
            	findBdList(request, kacBdSafetyUsrListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacBdSafetyUsrListAction.BASE_SET_HEADER:
                setHeader(request, response, kacBdSafetyUsrListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacBdSafetyUsrListAction.BASE_GRID_EXPORT:
            	findBdList(request, kacBdSafetyUsrListForm,response,false);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacBdSafetyUsrListAction.BD_LIST_DELETE:
                deleteKey(request, kacBdSafetyUsrListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("kacBdSafetyUsrList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacBdSafetyUsrListForm kacBdSafetyUsrListForm) throws IOException
    {
        super.setHeader(request, response, kacBdSafetyUsrListForm.getListId(), kacBdSafetyUsrListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param kacBdSafetyUsrListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, KacBdSafetyUsrListForm kacBdSafetyUsrListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	KacBdSafetyUsrListService kacBdSafetyUsrListService = (KacBdSafetyUsrListService) getBean("kacBdSafetyUsrListService");        

    	KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO = kacBdSafetyUsrListForm.getKacBdSafetyUsrCommonDTO();
    	kacBdSafetyUsrCommonDTO.setSafeConsltId(kacBdSafetyUsrListForm.getKacBdSafetyCommonDTO().getSafeConsltId());
    	kacBdSafetyUsrCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	kacBdSafetyUsrCommonDTO.setIsLoadMaxCount("Y".equals(kacBdSafetyUsrListForm.getIsLoadMaxCount())?true:false);
    	kacBdSafetyUsrCommonDTO.setFirstRow(kacBdSafetyUsrListForm.getFirstRow());
    	kacBdSafetyUsrCommonDTO.setOrderBy(kacBdSafetyUsrListForm.getOrderBy());
    	kacBdSafetyUsrCommonDTO.setDirection(kacBdSafetyUsrListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = kacBdSafetyUsrListService.findSafetyList(kacBdSafetyUsrCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(kacBdSafetyUsrListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacBdSafetyUsrListService.findTotalCount(kacBdSafetyUsrCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacBdSafetyUsrListForm.getListId(),kacBdSafetyUsrListForm.getCurrentPageId(), kacBdSafetyUsrListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    
    private void deleteKey(HttpServletRequest request, KacBdSafetyUsrListForm kacBdSafetyUsrListForm) throws Exception
    {
        KacBdSafetyUsrListService kacBdSafetyUsrListService = (KacBdSafetyUsrListService) getBean("kacBdSafetyUsrListService");        
        
        String[] deleteRows = kacBdSafetyUsrListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        kacBdSafetyUsrListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
