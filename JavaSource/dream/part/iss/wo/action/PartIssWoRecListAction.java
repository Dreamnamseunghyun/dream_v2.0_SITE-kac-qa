package dream.part.iss.wo.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.iss.wo.dto.PartIssWoRecListDTO;
import dream.part.iss.wo.form.PartIssWoRecListForm;
import dream.part.iss.wo.service.PartIssWoRecListService;

/**
 * 자재출고확정 - 목록 action
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/partIssWoRecList" name="partIssWoRecListForm"
 *                input="/dream/part/iss/wo/partIssWoRecList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="partIssWoRecList" path="/dream/part/iss/wo/partIssWoRecList.jsp"
 *                        redirect="false"
 */
public class PartIssWoRecListAction extends AuthAction
{
    /** 조회 */
    public static final int PTISSWOREC_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int PTISSWOREC_LIST_DELETE = 1002;
    /** 입력 */
    public static final int PTISSWOREC_INSERT = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        PartIssWoRecListForm partIssWoRecListForm = (PartIssWoRecListForm) form;
        
        switch (partIssWoRecListForm.getStrutsAction())
        {
            case PartIssWoRecListAction.PTISSWOREC_LIST_FIND:
            	findPtIssList(request, partIssWoRecListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case PartIssWoRecListAction.BASE_SET_HEADER:
                setHeader(request, response, partIssWoRecListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case PartIssWoRecListAction.BASE_GRID_EXPORT:
            	findPtIssList(request, partIssWoRecListForm,response);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case PartIssWoRecListAction.PTISSWOREC_LIST_DELETE:
                deleteKey(request, partIssWoRecListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case PartIssWoRecListAction.PTISSWOREC_INSERT:
                insertList(request, partIssWoRecListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.findForward("partIssWoRecList");
                break;
        }

        return returnActionForward;
    }

    /**
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param partIssWoRecListForm
     */
    private void insertList(HttpServletRequest request, PartIssWoRecListForm partIssWoRecListForm) {
    	PartIssWoRecListService partIssWoRecListService = (PartIssWoRecListService) getBean("partIssWoRecListService");        

    	PartIssWoRecListDTO partIssWoRecListDTO = partIssWoRecListForm.getPartIssWoRecListDTO();
    	partIssWoRecListDTO.setPtisslistId(partIssWoRecListForm.getMaPtIssCommonDTO().getPtisslistId());
    	
    	partIssWoRecListService.insertList(partIssWoRecListDTO);
    	
    	setAjaxStatus(request);
	}

	private void setHeader(HttpServletRequest request, HttpServletResponse response, PartIssWoRecListForm partIssWoRecListForm) throws IOException
    {
        super.setHeader(request, response, partIssWoRecListForm.getListId(), partIssWoRecListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param partIssWoRecListAction
     * @throws ServiceException 
     * @throws Exception
     */
    private void findPtIssList(HttpServletRequest request, PartIssWoRecListForm partIssWoRecListForm, HttpServletResponse response) throws IOException, ServiceException
    {
    	PartIssWoRecListService partIssWoRecListService = (PartIssWoRecListService) getBean("partIssWoRecListService");        

    	PartIssWoRecListDTO partIssWoRecListDTO = partIssWoRecListForm.getPartIssWoRecListDTO();
    	partIssWoRecListDTO.setPtisslistId(partIssWoRecListForm.getMaPtIssCommonDTO().getPtisslistId());
    	
    	partIssWoRecListDTO.setCompNo(getUser(request).getCompNo());
    	
        //리스트를 조회한다.
        List resultList = partIssWoRecListService.findPtIssList(partIssWoRecListDTO,getUser(request));
        super.makeJsonResult(resultList, request, response, partIssWoRecListForm.getListId());
    }
    
    private void deleteKey(HttpServletRequest request, PartIssWoRecListForm partIssWoRecListForm) throws Exception
    {
        PartIssWoRecListService partIssWoRecListService = (PartIssWoRecListService) getBean("partIssWoRecListService");        
        
        String[] deleteRows = partIssWoRecListForm.getDeleteRows();
        
        
        partIssWoRecListService.deleteKey(deleteRows);
        
        setAjaxStatus(request);
    }
}
