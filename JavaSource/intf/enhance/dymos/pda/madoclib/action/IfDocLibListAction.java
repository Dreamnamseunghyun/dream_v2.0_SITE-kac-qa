package intf.enhance.dymos.pda.madoclib.action;


import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;

import common.struts.IfAuthAction;
import intf.enhance.dymos.pda.madoclib.dto.IfDocLibCommonDTO;
import intf.enhance.dymos.pda.madoclib.form.IfDocLibListForm;
import intf.enhance.dymos.pda.madoclib.service.IfDocLibListService;

/**
 * 첨부문서 - 목록 action
 * @author  jung7126
 * @version $Id: IfDocLibListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/ifDocLibList" name="ifDocLibListForm"
 *                input="/enhance/dymos/pda/madoclib/ifDocLibList.jsp" scope="request"
 *                validate="false"
 */
public class IfDocLibListAction extends IfAuthAction
{
    /** 조회 */
    public static final String DOCLIB_LIST_FIND 		= "RECEIVE";
    /** 삭제 */
    public static final String DOCLIB_LIST_DELETE 	    = "DEL";
    /** 저장 */
    public static final String DOCLIB_LIST_UPLOAD       = "FILE_REC";
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        IfDocLibListForm ifDocLibListForm = (IfDocLibListForm) form;
        
        switch (ifDocLibListForm.getServiceName())
        {
            case IfDocLibListAction.DOCLIB_LIST_FIND:
                findMenuList(request, ifDocLibListForm,response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case IfDocLibListAction.DOCLIB_LIST_DELETE:
            	deleteMenu(request, ifDocLibListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case IfDocLibListAction.DOCLIB_LIST_UPLOAD:
                fileUpload(ifDocLibListForm, request, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("jsonPage");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: IfDocLibListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param ifDocLibListForm
     * @throws Exception
     */
    private void findMenuList(HttpServletRequest request, IfDocLibListForm ifDocLibListForm, HttpServletResponse response) throws IOException
    {
    	IfDocLibListService ifDocLibListService = (IfDocLibListService) getBean("ifDocLibListService");        

    	IfDocLibCommonDTO ifDocLibCommonDTO = ifDocLibListForm.getIfDocLibCommonDTO();
    	ifDocLibCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = ifDocLibListService.findList(ifDocLibCommonDTO,getUser(request));

        super.makeJsonResult(resultList, request, response);
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: IfDocLibListAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPgMngListForm
     * @param request
     */
    private void deleteMenu(HttpServletRequest request, IfDocLibListForm ifDocLibListForm) throws Exception
    {
    	IfDocLibListService ifDocLibListService = (IfDocLibListService) getBean("ifDocLibListService");        

    	String[] deleteRows = ifDocLibListForm.getDeleteRows();
    	IfDocLibCommonDTO ifDocLibCommonDTO = ifDocLibListForm.getIfDocLibCommonDTO();
        
        ifDocLibListService.deleteList(deleteRows, ifDocLibCommonDTO, getUser(request));

    }
    
    /**
     * Interface File Upload
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param ifDocLibListForm
     * @param request
     * @param response
     * @throws Exception
     */
    private void fileUpload(IfDocLibListForm ifDocLibListForm, HttpServletRequest request,HttpServletResponse response) throws Exception
    {
        IfDocLibListService ifDocLibListService = (IfDocLibListService) getBean("ifDocLibListService");        

        Map map = getMapData(request);
        
        IfDocLibCommonDTO ifDocLibCommonDTO = ifDocLibListForm.getIfDocLibCommonDTO();
        FormFile[] fileList = ifDocLibListForm.getFileList();
        
        ifDocLibListService.uploadFiles(map,fileList);

        setMessage(response, "", "OK");
    }
}
