package intf.dream.android.online.woreq.action;


import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;

import common.struts.IfOnlineAuthAction;
import intf.dream.android.online.woreq.form.AnOnWoReqListForm;
import intf.dream.android.online.woreq.service.AnOnWoReqListService;

/**
 * 온라인버전 작업요청/접수 
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/anOnWoReqList" name="anOnWoReqListForm"
 *                input="/android/online/woreq/anOnWoReqList.jsp" scope="request"
 *                validate="false"
 */
public class AnOnWoReqListAction extends IfOnlineAuthAction
{
    //WOREQ LIST
    public static final String WOREQ_LIST 					= "WOREQ_LIST";
    //WOREQ DELETE 
    public static final String WOREQ_DELETE 				= "WOREQ_DELETE";
    //WOREQ INSERT
    public static final String WOREQ_INSERT 				= "WOREQ_INSERT";
    //WOREQ UPDATE 
    public static final String WOREQ_UPDATE 				= "WOREQ_UPDATE";
    
    //WORES LIST
    public static final String WORES_LIST 					= "WORES_LIST";
    //WORES UPDATE
    public static final String WORES_UPDATE 				= "WORES_UPDATE";
    //WORES DELETE
    public static final String WORES_DELETE 				= "WORES_DELETE";

    //WOREQRES LIST
    public static final String WOREQRES_LIST 				= "WOREQRES_LIST";
    //WOREQRES INSERT 
    public static final String WOREQRES_INSERT 				= "WOREQRES_INSERT";
    //WOREQRES UPDATE
    public static final String WOREQRES_UPDATE 				= "WOREQRES_UPDATE";
    //WOREQRES DELETE
    public static final String WOREQRES_DELETE 				= "WOREQRES_DELETE";

    //PHOTO LIST
    public static final String PHOTO_LIST 					= "PHOTO_LIST";
    //PHOTO INSERT 
    public static final String PHOTO_INSERT 				= "PHOTO_INSERT";
    //PHOTO UPDATE 
    public static final String PHOTO_UPDATE 				= "PHOTO_UPDATE";
    //PHOTO DELETE
    public static final String PHOTO_DELETE 				= "PHOTO_DELETE";
    //TEMP PHOTO DELETE
    public static final String TEMP_PHOTO_DELETE 			= "TEMP_PHOTO_DELETE";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        AnOnWoReqListForm anOnWoReqListForm = (AnOnWoReqListForm) form;
        
        switch (anOnWoReqListForm.getServiceName())
        {
            case AnOnWoReqListAction.WOREQ_LIST:
            	findWoReqList(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            case AnOnWoReqListAction.WOREQ_DELETE:
            	deleteWoReq(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnWoReqListAction.WOREQ_INSERT:
            	insertWoReq(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnWoReqListAction.WOREQ_UPDATE:
            	updateWoReq(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 

            case AnOnWoReqListAction.WORES_LIST:
            	findWoResList(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            case AnOnWoReqListAction.WORES_UPDATE:
            	updateWoRes(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnWoReqListAction.WORES_DELETE:
            	deleteWoRes(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 

            case AnOnWoReqListAction.WOREQRES_LIST:
            	findWoReqResList(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            case AnOnWoReqListAction.WOREQRES_INSERT:
            	insertWoReqRes(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnWoReqListAction.WOREQRES_UPDATE:
            	updateWoReqRes(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnWoReqListAction.WOREQRES_DELETE:
            	deleteWoReqRes(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 

            case AnOnWoReqListAction.PHOTO_LIST:
            	findPhotoList(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break;
            case AnOnWoReqListAction.PHOTO_INSERT:
            	insertPhoto(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnWoReqListAction.PHOTO_UPDATE:
            	updatePhoto(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnWoReqListAction.PHOTO_DELETE:
            	deletePhoto(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnWoReqListAction.TEMP_PHOTO_DELETE:
            	deleteTempPhoto(request, response, anOnWoReqListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            	
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }

    private void findWoReqList(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnWoReqListService.findWoReqList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void deleteWoReq(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.deleteWoReq(list);
    	setMessage(response, "","OK");
    }
    private void insertWoReq(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.insertWoReq(list);
    	setMessage(response, "","OK"); 
    }
    private void updateWoReq(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.updateWoReq(list);
    	setMessage(response, "","OK");
    }
    
    
    private void findWoResList(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnWoReqListService.findWoResList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void updateWoRes(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.updateWoRes(list);
    	setMessage(response, "","OK");
    }
    private void deleteWoRes(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.deleteWoRes(list);
    	setMessage(response, "","OK");
    }

    private void findWoReqResList(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnWoReqListService.findWoReqResList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void insertWoReqRes(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.insertWoReqRes(list);
    	setMessage(response, "","OK");
    }
    private void updateWoReqRes(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.updateWoReqRes(list);
    	setMessage(response, "","OK");
    }
    private void deleteWoReqRes(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.deleteWoReqRes(list);
    	setMessage(response, "","OK");
    }

    private void findPhotoList(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnWoReqListService.findPhotoList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void insertPhoto(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	FormFile[] fileList = anOnWoReqListForm.getFileList();
        
    	anOnWoReqListService.insertPhoto(list, fileList);
    	setMessage(response, "","OK");
    }
    private void updatePhoto(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	FormFile[] fileList = anOnWoReqListForm.getFileList();
    	int qty = anOnWoReqListService.updatePhoto(list,fileList);
    	setMessage(response, "","OK");
    }
    private void deletePhoto(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.deletePhoto(list);
    	setMessage(response, "","OK");
    }
    private void deleteTempPhoto(HttpServletRequest request, HttpServletResponse response, AnOnWoReqListForm anOnWoReqListForm) throws Exception
    {
    	AnOnWoReqListService anOnWoReqListService = (AnOnWoReqListService) getBean("anOnWoReqListService");
    	List list = getListData(request);
    	int qty = anOnWoReqListService.deleteTempPhoto(list);
    	setMessage(response, "","OK");
    }
}
