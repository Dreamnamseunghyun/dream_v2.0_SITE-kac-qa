package intf.dream.android.online.pmi.daycomb.action;


import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.IfOnlineAuthAction;
import intf.dream.android.online.pmi.daycomb.form.AnOnPmiDayCombListForm;
import intf.dream.android.online.pmi.daycomb.service.AnOnPmiDayCombListService;

/**
 * 온라인버전 일상점검
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/anOnPmiDayCombList" name="anOnPmiDayCombListForm"
 *                input="/android/online/pmi/daycomb/anOnPmiDayCombList.jsp" scope="request"
 *                validate="false"
 */
public class AnOnPmiDayCombListAction extends IfOnlineAuthAction
{
    //PmiDayComb List
    public static final String PMI_LIST 					= "PMI_LIST";
    //Point List
    public static final String POINT_LIST					= "POINT_LIST";
    //이전 점검값
    public static final String PM_POINT_PREVIOUS_VALUE		= "PM_POINT_PREVIOUS_VALUE";
    //회차별 카운트
    public static final String PM_POINT_ROTATION_COUNT		= "PM_POINT_ROTATION_COUNT";
    //Point Hist List
    public static final String POINT_HIST_LIST				= "POINT_HIST_LIST";
    //Wopoint count
    public static final String POINT_COUNT					= "POINT_COUNT";
    //INSERT POINT
    public static final String POINT_INSERT					= "POINT_INSERT";
    //UPDATE POINT
    public static final String POINT_UPDATE					= "POINT_UPDATE";
    //UPDATE POINT
    public static final String POINTS_UPDATE				= "POINTS_UPDATE";
    //UPDATEISSTARTEDT
    public static final String UPDATEISSTARTED				= "UPDATEISSTARTED";
    //CHECK STATUS
    public static final String CHECK_STATUS					= "CHECK_STATUS";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        AnOnPmiDayCombListForm anOnPmiDayCombListForm = (AnOnPmiDayCombListForm) form;
        
        switch (anOnPmiDayCombListForm.getServiceName())
        {
            case AnOnPmiDayCombListAction.PMI_LIST:
            	findPmiDayCombList(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.POINT_HIST_LIST:
            	findPointHistList(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.POINT_LIST:
            	findPointList(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.PM_POINT_PREVIOUS_VALUE:
            	findPreviousPointList(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.PM_POINT_ROTATION_COUNT:
            	findRotationCount(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.POINT_COUNT:
            	findWoPointCount(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.POINT_INSERT:
            	insertPoint(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.UPDATEISSTARTED:
            	updateIsStarted(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.POINT_UPDATE:
            	updatePoint(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.POINTS_UPDATE:
            	updatePoints(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            case AnOnPmiDayCombListAction.CHECK_STATUS:
            	findStatus(request, response, anOnPmiDayCombListForm);
            	returnActionForward = mapping.findForward("jsonPage");
            	break; 
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }
    
    private void findPmiDayCombList(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnPmiDayCombListService.findPmiDayCombList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    
    private void findPointList(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnPmiDayCombListService.findPointList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void findPreviousPointList(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");
    	
    	Map map = getMapData(request);
    	
    	//리스트를 조회한다.
    	List resultList = anOnPmiDayCombListService.findPreviousPointList(map);
    	
    	// 조회한 List 를 form에 셋팅한다.
    	super.makeJsonResult(resultList, request, response);
    }
    private void findRotationCount(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");
    	
    	Map map = getMapData(request);
    	
    	//리스트를 조회한다.
    	List resultList = anOnPmiDayCombListService.findRotationCount(map);
    	
    	// 조회한 List 를 form에 셋팅한다.
    	super.makeJsonResult(resultList, request, response);
    }
    
    private void findPointHistList(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnPmiDayCombListService.findPointHistList(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void findWoPointCount(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnPmiDayCombListService.findWoPointCount(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void findStatus(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");

    	Map map = getMapData(request);

        //리스트를 조회한다.
        List resultList = anOnPmiDayCombListService.findStatus(map);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response);
    }
    private void insertPoint(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");
    	List list = getListData(request);
    	int qty = anOnPmiDayCombListService.insertPoint(list);
    	setMessage(response, "","OK");
    }
    private void updateIsStarted(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");
    	Map map = getMapData(request);
    	int qty = anOnPmiDayCombListService.updateIsStarted(map);
    	setMessage(response, "","OK");
    }
    private void updatePoint(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");
    	List list = getListData(request);
    	int qty = anOnPmiDayCombListService.updatePoint(list);
    	setMessage(response, "","OK");
    }
    private void updatePoints(HttpServletRequest request, HttpServletResponse response, AnOnPmiDayCombListForm anOnPmiDayCombListForm) throws Exception
    {
    	AnOnPmiDayCombListService anOnPmiDayCombListService = (AnOnPmiDayCombListService) getBean("anOnPmiDayCombListService");
    	List list = getListData(request);
    	int qty = anOnPmiDayCombListService.updatePoints(list); 
    	setMessage(response, "","OK");
    }
}
