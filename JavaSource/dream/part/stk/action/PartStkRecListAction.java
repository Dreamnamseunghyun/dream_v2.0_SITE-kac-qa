package dream.part.stk.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.PartStkRecListDTO;
import dream.part.stk.form.PartStkRecListForm;
import dream.part.stk.service.PartStkRecListService;

/**
 * 현재고 - 재활용 Action
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/partStkRecList" name="partStkRecListForm"
 *                input="/dream/part/stk/partStkRecList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="partStkRecList" path="/dream/part/stk/partStkRecList.jsp"
 *                        redirect="false"
 */
public class PartStkRecListAction extends AuthAction
{
    /** 조회 */
    public static final int PTStkRec_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        PartStkRecListForm partStkRecListForm = (PartStkRecListForm) form;
        
        switch (partStkRecListForm.getStrutsAction())
        {
            case PartStkRecListAction.PTStkRec_LIST_FIND:
            	findRecList(request, partStkRecListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case PartStkRecListAction.BASE_SET_HEADER:
                setHeader(request, response, partStkRecListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case PartStkRecListAction.BASE_GRID_EXPORT:
            	findRecList(request, partStkRecListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("partStkRecList");
                break;
        }

        return returnActionForward;
    }

   

	private void setHeader(HttpServletRequest request, HttpServletResponse response, PartStkRecListForm partStkRecListForm) throws IOException
    {
        super.setHeader(request, response, partStkRecListForm.getListId(), partStkRecListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param partStkRecListAction
     * @throws ServiceException 
     * @throws Exception
     */
    private void findRecList(HttpServletRequest request, PartStkRecListForm partStkRecListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	PartStkRecListService partStkRecListService = (PartStkRecListService) getBean("partStkRecListService");        

    	PartStkRecListDTO partStkRecListDTO = partStkRecListForm.getPartStkRecListDTO();
    	MaPtStckDetailDTO maPtStckDetailDTO=partStkRecListForm.getMaPtStckDetailDTO();
    	
    	partStkRecListDTO.setPartId(partStkRecListForm.getMaPtStckCommonDTO().getPartId());
    	partStkRecListDTO.setCompNo(getUser(request).getCompNo());
    	

    	partStkRecListDTO.setIsLoadMaxCount("Y".equals(partStkRecListForm.getIsLoadMaxCount())?true:false);
        partStkRecListDTO.setFirstRow(partStkRecListForm.getFirstRow());
        partStkRecListDTO.setOrderBy(partStkRecListForm.getOrderBy());
        partStkRecListDTO.setDirection(partStkRecListForm.getDirection());
        //List find
        List resultList = partStkRecListService.findRecList(partStkRecListDTO,maPtStckDetailDTO,getUser(request));
        String totalCount = "";
        if(Integer.parseInt(partStkRecListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = partStkRecListService.findTotalCount(partStkRecListDTO,maPtStckDetailDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,partStkRecListForm.getListId(),partStkRecListForm.getCurrentPageId(), partStkRecListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
}
