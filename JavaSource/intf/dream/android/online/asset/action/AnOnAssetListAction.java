package intf.dream.android.online.asset.action;


import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.IfOnlineAuthAction;
import intf.dream.android.online.asset.form.AnOnAssetListForm;
import intf.dream.android.online.asset.service.AnOnAssetListService;

/**
 * count 
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/anOnAssetList" name="anOnAssetListForm"
 *                input="/android/online/asset/anOnAssetList.jsp" scope="request"
 *                validate="false"
 */
public class AnOnAssetListAction extends IfOnlineAuthAction
{
    //Asset List
    public static final String ASSET_FIND 					= "ASSET";
    //Asset PART List
    public static final String ASSET_PART_FIND 				= "ASSET_PART";
    //Asset SPEC List
    public static final String ASSET_SPEC_FIND 				= "ASSET_SPEC";
    //DOCUMENT LIST
    public static final String DOCUMENT_LIST 				= "DOCUMENT_LIST";
    //FILE_COPY
    public static final String FILE_COPY 					= "FILE_COPY";
    //WO_HIST
    public static final String WO_HIST_LIST 				= "WO_HIST_LIST";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        AnOnAssetListForm anOnAssetListForm = (AnOnAssetListForm) form;
        
        switch (anOnAssetListForm.getServiceName())
        {
            case AnOnAssetListAction.ASSET_FIND:
            	findAssetList(request, response, anOnAssetListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnAssetListAction.ASSET_PART_FIND:
            	findAssetPartList(request, response, anOnAssetListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnAssetListAction.ASSET_SPEC_FIND:
            	findAssetSpecList(request, response, anOnAssetListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnAssetListAction.DOCUMENT_LIST:
            	findDocumentList(request, response, anOnAssetListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            case AnOnAssetListAction.FILE_COPY:
            	fileCopyList(request, response, anOnAssetListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            case AnOnAssetListAction.WO_HIST_LIST:
            	findWoHistList(request, response, anOnAssetListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }
    
    private void findAssetList(HttpServletRequest request, HttpServletResponse response, AnOnAssetListForm anOnAssetListForm) throws Exception
    {
    	AnOnAssetListService anOnAssetListService = (AnOnAssetListService) getBean("anOnAssetListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnAssetListService.findAssetList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findWoHistList(HttpServletRequest request, HttpServletResponse response, AnOnAssetListForm anOnAssetListForm) throws Exception
    {
    	AnOnAssetListService anOnAssetListService = (AnOnAssetListService) getBean("anOnAssetListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnAssetListService.findWoHistList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findAssetPartList(HttpServletRequest request, HttpServletResponse response, AnOnAssetListForm anOnAssetListForm) throws Exception
    {
    	AnOnAssetListService anOnAssetListService = (AnOnAssetListService) getBean("anOnAssetListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnAssetListService.findAssetPartList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findAssetSpecList(HttpServletRequest request, HttpServletResponse response, AnOnAssetListForm anOnAssetListForm) throws Exception
    {
    	AnOnAssetListService anOnAssetListService = (AnOnAssetListService) getBean("anOnAssetListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnAssetListService.findAssetSpecList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void findDocumentList(HttpServletRequest request, HttpServletResponse response, AnOnAssetListForm anOnAssetListForm) throws Exception
    {
    	AnOnAssetListService anOnAssetListService = (AnOnAssetListService) getBean("anOnAssetListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnAssetListService.findDocumentList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void fileCopyList(HttpServletRequest request, HttpServletResponse response, AnOnAssetListForm anOnAssetListForm) throws Exception
    {
    	AnOnAssetListService anOnAssetListService = (AnOnAssetListService) getBean("anOnAssetListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnAssetListService.fileCopyList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
}
