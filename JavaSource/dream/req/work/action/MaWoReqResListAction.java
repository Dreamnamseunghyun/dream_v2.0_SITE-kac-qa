package dream.req.work.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqResListDTO;
import dream.req.work.form.MaWoReqResListForm;
import dream.req.work.service.MaWoReqResListService;

/**
 * 작업요청서-처리사항 목록 action
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/maWoReqResList" name="maWoReqResListForm"
 *                input="/dream/req/work/maWoReqResList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoReqResList" path="/dream/req/work/maWoReqResList.jsp"
 *                        redirect="false"
 */
public class MaWoReqResListAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND         = 1001;
    /** 삭제 */
    public static final int LIST_DELETE       = 1002;
    /** 기존 W/O 연결 */
    public static final int LIST_WO_LINK       = 1003;
    /** event ADD*/
    public static final int EVENT_INS_ADD		=	1004;
 
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoReqResListForm maWoReqResListForm = (MaWoReqResListForm) form;
        
        switch (maWoReqResListForm.getStrutsAction())
        {
            case MaWoReqResListAction.LIST_FIND:
            	findList(request, maWoReqResListForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoReqResListAction.LIST_DELETE:
            	deleteList(request, maWoReqResListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaWoReqResListAction.LIST_WO_LINK:
            	linkList(request, maWoReqResListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaWoReqResListAction.BASE_SET_HEADER:
                setHeader(request, response, maWoReqResListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWoReqResListAction.EVENT_INS_ADD:
            	insertDetail(maWoReqResListForm,request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;    
            default:
                returnActionForward = mapping.findForward("maWoReqResList");
                break;
        }

        return returnActionForward;
    }

    private void linkList(HttpServletRequest request, MaWoReqResListForm maWoReqResListForm) throws Exception {
    	// Service 객체 생성
        MaWoReqResListService maWoReqResListService = (MaWoReqResListService) getBean("maWoReqResListService");        

        maWoReqResListService.linkWo(maWoReqResListForm.getMaWoReqCommonDTO(), getUser(request));
        
        setAjaxStatus(request);
	}

	private void deleteList(HttpServletRequest request, MaWoReqResListForm maWoReqResListForm)
    {
        MaWoReqResListService maWoReqResListService = (MaWoReqResListService) getBean("maWoReqResListService");        

        String[] deleteRows = maWoReqResListForm.getDeleteRows();    // sheet 내역
        
        maWoReqResListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaWoReqResListForm maWoReqResListForm) throws IOException
    {
        super.setHeader(request, response, maWoReqResListForm.getListId(), maWoReqResListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoReqResListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWoReqResListForm maWoReqResListForm, HttpServletResponse response) throws IOException
    {
    	MaWoReqResListService maWoReqResListService = (MaWoReqResListService) getBean("maWoReqResListService");        

    	MaWoReqCommonDTO maWoReqCommonDTO = maWoReqResListForm.getMaWoReqCommonDTO();
    	maWoReqCommonDTO.setCompNo(getUser(request).getCompNo());
    	MaWoReqResListDTO maWoReqResListDTO = maWoReqResListForm.getMaWoReqResListDTO();
        //리스트를 조회한다.
        List resultList = maWoReqResListService.findList(maWoReqCommonDTO,maWoReqResListDTO,getUser(request));
        super.makeJsonResult(resultList, request, response, maWoReqResListForm.getListId());
    }
   
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaWoReqResDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoReqResDetailForm
     * @param request
     */
    private void insertDetail(MaWoReqResListForm maWoReqResListForm, HttpServletRequest request) throws Exception
    {
    	MaWoReqResListService maWoReqResListService = (MaWoReqResListService) getBean("maWoReqResListService");
        MaWoReqCommonDTO maWoReqCommonDTOr=maWoReqResListForm.getMaWoReqCommonDTO();
        MaWoReqResListDTO maWoReqResListDTO = maWoReqResListForm.getMaWoReqResListDTO();
        
        maWoReqResListDTO.setEnterBy(getUser(request).getUserId());
        maWoReqResListDTO.setCompNo(getUser(request).getCompNo());
        maWoReqResListDTO.setEventWoreqId(maWoReqCommonDTOr.getWoReqId());
        
        maWoReqResListService.insertEvent(maWoReqResListDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
}
