package dream.rcm.fmea.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.rcm.fmea.dto.RcmFmeaCommonDTO;
import dream.rcm.fmea.dto.RcmFmeaCdListDTO;
import dream.rcm.fmea.form.RcmFmeaCdListForm;
import dream.rcm.fmea.service.RcmFmeaCdListService;

/**
 * 목록
 * @author  kim21017
 * @version $Id: RcmFmeaCdListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/rcmFmeaCdList" name="rcmFmeaCdListForm"
 *                input="/dream/rcm/fmea/rcmFmeaCdList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/rcmPmtaskCdList" name="rcmFmeaCdListForm"
 *                input="/dream/rcm/pmtask/rcmPmtaskCdList.jsp" scope="request"
 *                validate="false"
 */

public class RcmFmeaCdListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int FMEA_CD_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int FMEA_CD_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        RcmFmeaCdListForm rcmFmeaCdListForm = (RcmFmeaCdListForm) form;
        
        switch (rcmFmeaCdListForm.getStrutsAction())
        {
            case RcmFmeaListAction.BASE_SET_HEADER:
                super.setHeader(request, response, rcmFmeaCdListForm.getListId(), rcmFmeaCdListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RcmFmeaCdListAction.FMEA_CD_LIST_FIND:
                findList(request, response, rcmFmeaCdListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case RcmFmeaCdListAction.FMEA_CD_LIST_DELETE:
            	deleteList(request,rcmFmeaCdListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case RcmFmeaCdListAction.BASE_GRID_EXPORT:
            	findList(request,response, rcmFmeaCdListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

	/**
     * grid find
     * @author  kim2107
     * @version $Id: RcmFmeaCdListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param rcmFmeaCdListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, RcmFmeaCdListForm rcmFmeaCdListForm) throws Exception
    {
        RcmFmeaCdListService rcmFmeaCdListService = (RcmFmeaCdListService) getBean("rcmFmeaCdListService");
        RcmFmeaCommonDTO rcmFmeaCommonDTO = rcmFmeaCdListForm.getRcmFmeaCommonDTO();
        rcmFmeaCommonDTO.setCompNo(getUser(request).getCompNo());
        RcmFmeaCdListDTO rcmFmeaCdListDTO = rcmFmeaCdListForm.getRcmFmeaCdListDTO();
        
        List resultList = rcmFmeaCdListService.findList(rcmFmeaCommonDTO, rcmFmeaCdListDTO);
        
        super.makeJsonResult(resultList, request, response, rcmFmeaCdListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: RcmFmeaCdListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param rcmFmeaCdListForm
     * @throws Exception
     */
    private void deleteList(HttpServletRequest request, RcmFmeaCdListForm rcmFmeaCdListForm) throws Exception
    {
    	RcmFmeaCdListService rcmFmeaCdListService = (RcmFmeaCdListService) getBean("rcmFmeaCdListService");
        
    	rcmFmeaCdListService.deleteList(rcmFmeaCdListForm.getDeleteRows());
    	
    	setAjaxStatus(request);
    }
}