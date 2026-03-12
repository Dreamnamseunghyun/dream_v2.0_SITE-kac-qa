package dream.part.rpt.mawopthist.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.form.MaWoPtHistDateListForm;
import dream.part.rpt.mawopthist.service.MaWoPtHistDateListService;

/**
 * @author  ssong
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maWoPtHistDateList" name="maWoPtHistDateListForm"
 *                input="/dream/part/rpt/mawopthist/maWoPtHistDateList.jsp" scope="request"
 *                validate="false"
 */
public class MaWoPtHistDateListAction extends AuthAction
{
    /** 조회 */
    public static final int WOPTHIST_LIST_FIND = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoPtHistDateListForm maWoPtHistDateListForm = (MaWoPtHistDateListForm) form;
        
        switch (maWoPtHistDateListForm.getStrutsAction())
        {
            case MaWoPtHistDateListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoPtHistDateListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoPtHistDateListAction.WOPTHIST_LIST_FIND:
                findList(request, response, maWoPtHistDateListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaWoPtHistDateListAction.BASE_GRID_EXPORT:
            	findList(request, response, maWoPtHistDateListForm,false);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoPtHistDateListForm maWoPtHistDateListForm) throws IOException
    {
        super.setHeader(request, response, maWoPtHistDateListForm.getListId(), maWoPtHistDateListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, HttpServletResponse response, MaWoPtHistDateListForm maWoPtHistDateListForm,boolean excelExport) throws IOException
    {
    	MaWoPtHistDateListService maWoPtHistDateListService = (MaWoPtHistDateListService) getBean("maWoPtHistDateListService");        

    	MaWoPtHistCommonDTO maWoPtHistCommonDTO = maWoPtHistDateListForm.getMaWoPtHistCommonDTO();

        maWoPtHistCommonDTO.setIsLoadMaxCount("Y".equals(maWoPtHistDateListForm.getIsLoadMaxCount())?true:false);
        maWoPtHistCommonDTO.setFirstRow(maWoPtHistDateListForm.getFirstRow());
        maWoPtHistCommonDTO.setOrderBy(maWoPtHistDateListForm.getOrderBy());
        maWoPtHistCommonDTO.setDirection(maWoPtHistDateListForm.getDirection());
    	
        List resultList = maWoPtHistDateListService.findList(maWoPtHistCommonDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(maWoPtHistDateListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maWoPtHistDateListService.findTotalCount(maWoPtHistCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,maWoPtHistDateListForm.getListId(),maWoPtHistDateListForm.getCurrentPageId(), maWoPtHistDateListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
