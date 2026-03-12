package intf.dream.android.online.mroman.action;


import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.IfOnlineAuthAction;
import intf.dream.android.online.mroman.form.AnOnReqQnaMromanListForm;
import intf.dream.android.online.mroman.service.AnOnReqQnaMromanListService;

/**
 * count 
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/anOnReqQnaMromanList" name="anOnReqQnaMromanListForm"
 *                input="/android/online/req/qna/mroman/anOnReqQnaMromanList.jsp" scope="request"
 *                validate="false"
 */
public class AnOnReqQnaMromanListAction extends IfOnlineAuthAction
{
    //ReqQnaMroman List
    public static final String MROMAN_FIND 					= "MROMAN_LIST";
    //DOCUMENT LIST
    public static final String DOCUMENT_LIST 				= "MROMAN_DOC_LIST";
    //FILE_COPY
    public static final String FILE_COPY 					= "FILE_COPY";
    //WO_HIST
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        AnOnReqQnaMromanListForm anOnReqQnaMromanListForm = (AnOnReqQnaMromanListForm) form;
        
        switch (anOnReqQnaMromanListForm.getServiceName())
        {
            case AnOnReqQnaMromanListAction.MROMAN_FIND:
            	findReqQnaMromanList(request, response, anOnReqQnaMromanListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnReqQnaMromanListAction.DOCUMENT_LIST:
            	findDocumentList(request, response, anOnReqQnaMromanListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            case AnOnReqQnaMromanListAction.FILE_COPY:
            	fileCopyList(request, response, anOnReqQnaMromanListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }
    
    private void findReqQnaMromanList(HttpServletRequest request, HttpServletResponse response, AnOnReqQnaMromanListForm anOnReqQnaMromanListForm) throws Exception
    {
    	AnOnReqQnaMromanListService anOnReqQnaMromanListService = (AnOnReqQnaMromanListService) getBean("anOnReqQnaMromanListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnReqQnaMromanListService.findReqQnaMromanList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findDocumentList(HttpServletRequest request, HttpServletResponse response, AnOnReqQnaMromanListForm anOnReqQnaMromanListForm) throws Exception
    {
    	AnOnReqQnaMromanListService anOnReqQnaMromanListService = (AnOnReqQnaMromanListService) getBean("anOnReqQnaMromanListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnReqQnaMromanListService.findDocumentList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void fileCopyList(HttpServletRequest request, HttpServletResponse response, AnOnReqQnaMromanListForm anOnReqQnaMromanListForm) throws Exception
    {
    	AnOnReqQnaMromanListService anOnReqQnaMromanListService = (AnOnReqQnaMromanListService) getBean("anOnReqQnaMromanListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnReqQnaMromanListService.fileCopyList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
}
