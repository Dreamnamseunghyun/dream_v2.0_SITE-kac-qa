package enhance.ottogi.madoccntr.maec.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

import common.struts.AuthAction;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcDetailDTO;
import enhance.ottogi.madoccntr.maec.form.MaDocCntrEcDetailForm;
import enhance.ottogi.madoccntr.maec.service.MaDocCntrEcDetailService;

/**
 * 동종기계정보 - 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maDocCntrEcDetail" name="maDocCntrEcDetailForm"
 *                input="/enhance/ottogi/madoccntr/maec/maDocCntrEcDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maDocCntrEcDetail" path="/enhance/ottogi/madoccntr/maec/maDocCntrEcDetail.jsp"
 *                        redirect="false"
 */
public class MaDocCntrEcDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DOCCNTR_EC_DETAIL_INIT 	    = 1001;
    /** 저장 */
    public static final int DOCCNTR_EC_DETAIL_INPUT     = 1002;
    /** 수정 */
    public static final int DOCCNTR_EC_DETAIL_UPDATE    = 1003;
    /** 중복 체크 */
    public static final int DOCCNTR_EC_DETAIL_CHECK     = 1004;
    
    public static final int DOCCNTR_EC_DETAIL_PHOTO     = 1005;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaDocCntrEcDetailForm maDocCntrEcDetailForm = (MaDocCntrEcDetailForm) form;
        
        switch (maDocCntrEcDetailForm.getStrutsAction())
        {
            case MaDocCntrEcDetailAction.DOCCNTR_EC_DETAIL_INIT:
                this.findDetail(request, maDocCntrEcDetailForm);
                returnActionForward = mapping.findForward("maDocCntrEcDetail");
                break;
            case MaDocCntrEcDetailAction.DOCCNTR_EC_DETAIL_INPUT:
            	insertDetail(maDocCntrEcDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaDocCntrEcDetailAction.DOCCNTR_EC_DETAIL_UPDATE:
            	updateDetail(maDocCntrEcDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaDocCntrEcDetailAction.DOCCNTR_EC_DETAIL_PHOTO:
                findSlideImage(maDocCntrEcDetailForm, request, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maDocCntrEcDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void findSlideImage(MaDocCntrEcDetailForm maDocCntrEcDetailForm, HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        MaDocCntrEcDetailService maDocCntrEcDetailService = (MaDocCntrEcDetailService)getBean("maDocCntrEcDetailService");
        // 조회된 상세 부분
        List  list = maDocCntrEcDetailService.findSlideImage(maDocCntrEcDetailForm.getMaDocCntrEcCommonDTO(), getUser(request));
 
        Gson gson = new Gson();
        
        String jsonString = gson.toJson(list);

        response.getWriter().print(jsonString);
    }

    /**
     * 동종기계정보 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maDocCntrEcDetailForm
     */
    private void findDetail(HttpServletRequest request, MaDocCntrEcDetailForm maDocCntrEcDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaDocCntrEcDetailService maDocCntrEcDetailService = (MaDocCntrEcDetailService)getBean("maDocCntrEcDetailService");
    	
    	maDocCntrEcDetailForm.getMaDocCntrEcCommonDTO().setCompNo(getUser(request).getCompNo());
        
    	// 조회된 상세 부분
        MaDocCntrEcDetailDTO maDocCntrEcDetailDTO = maDocCntrEcDetailService.findDetail(maDocCntrEcDetailForm.getMaDocCntrEcCommonDTO(), getUser(request));
        
        List photoList = maDocCntrEcDetailService.findSlideImage(maDocCntrEcDetailForm.getMaDocCntrEcCommonDTO(), getUser(request));
        
        request.setAttribute("slideFileList",photoList);
        
        // 조회된 상세  셋팅한다.
        maDocCntrEcDetailForm.setMaDocCntrEcDetailDTO(maDocCntrEcDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maDocCntrEcDetailForm
     * @param request
     */
    private void insertDetail(MaDocCntrEcDetailForm maDocCntrEcDetailForm, HttpServletRequest request) throws Exception
    {
        MaDocCntrEcDetailService maDocCntrEcDetailService = (MaDocCntrEcDetailService) getBean("maDocCntrEcDetailService");
        
        MaDocCntrEcDetailDTO maDocCntrEcDetailDTO = maDocCntrEcDetailForm.getMaDocCntrEcDetailDTO();
        MaDocCntrEcCommonDTO maDocCntrEcCommonDTO = maDocCntrEcDetailForm.getMaDocCntrEcCommonDTO();
        
        maDocCntrEcDetailDTO.setCompNo((getUser(request).getCompNo()));
        maDocCntrEcDetailDTO.setDocCntrType(maDocCntrEcCommonDTO.getDocCntrType());
        
        maDocCntrEcDetailService.insertDetail(maDocCntrEcDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcDetailForm
     * @param request
     */
    private void updateDetail(MaDocCntrEcDetailForm maDocCntrEcDetailForm, HttpServletRequest request) throws Exception
    {
    	MaDocCntrEcDetailService maDocCntrEcDetailService = (MaDocCntrEcDetailService) getBean("maDocCntrEcDetailService");
        
        MaDocCntrEcDetailDTO maDocCntrEcDetailDTO = maDocCntrEcDetailForm.getMaDocCntrEcDetailDTO();
        
        maDocCntrEcDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maDocCntrEcDetailService.updateDetail(maDocCntrEcDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
}