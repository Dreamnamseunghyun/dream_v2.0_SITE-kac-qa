package enhance.kac.report.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.report.dto.MaReportListDTO;
import enhance.kac.report.form.MaReportListForm;
import enhance.kac.report.service.MaReportListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts:action path="/maReportList" name="maReportListForm"
 *                input="/enhance/kac/report/maReportList.jsp" scope="request"
 *                validate="false"
 */
public class MaReportListAction extends AuthAction
{
    public static final int LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaReportListForm maReportListForm=(MaReportListForm) form;
        
        switch (maReportListForm.getStrutsAction())
        {
            case MaReportListAction.LIST_FIND:
            	findBdList(request, maReportListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaReportListAction.BASE_SET_HEADER:
                setHeader(request, response, maReportListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaReportListAction.BASE_GRID_EXPORT:
            	findBdList(request, maReportListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaReportListForm maReportListForm) throws IOException
    {
        super.setHeader(request, response, maReportListForm.getListId(), maReportListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, MaReportListForm maReportListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	MaReportListService maReportListService = (MaReportListService) getBean("maReportListService");        

    	MaReportListDTO maReportListDTO = maReportListForm.getMaReportListDTO();
    	maReportListDTO.setCompNo(getUser(request).getCompNo());
    	
    	maReportListDTO.setIsLoadMaxCount("Y".equals(maReportListForm.getIsLoadMaxCount())?true:false);
    	maReportListDTO.setFirstRow(maReportListForm.getFirstRow());
    	maReportListDTO.setOrderBy(maReportListForm.getOrderBy());
    	maReportListDTO.setDirection(maReportListForm.getDirection());
    	
        List resultList = maReportListService.findList(maReportListDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(maReportListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maReportListService.findTotalCount(maReportListDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,maReportListForm.getListId(),maReportListForm.getCurrentPageId(), maReportListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
