package dream.consult.program.uploaddata.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.ConsultAuthAction;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataDetailDTO;
import dream.consult.program.uploaddata.form.ConsultProgramUploadDataDetailForm;
import dream.consult.program.uploaddata.service.ConsultProgramUploadDataDetailService;

/**
 * 업로드데이타 - 상세 action
 * 
 * @author youngjoo38
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/consultProgramUploadDataDetail" name="consultProgramUploadDataDetailForm"
 *                input="/dream/consult/program/uploaddata/consultProgramUploadDataDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="consultProgramUploadDataDetail" path="/dream/consult/program/uploaddata/consultProgramUploadDataDetail.jsp"
 *                        redirect="false"
 */
public class ConsultProgramUploadDataDetailAction extends ConsultAuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int DETAIL_UPDATE 		= 1003;
    /** 테이블 존재여부 확인 */
    public static final int DETAIL_CHECK_TABLE_EXIST 	= 1004;
    /** 확정 (테이블생성) */
    public static final int DETAIL_COMPLETE 	= 1005;
    /** 취소 (테이블드랍) */
    public static final int DETAIL_DROP_TABLE 	= 1006;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        ConsultProgramUploadDataDetailForm consultProgramUploadDataDetailForm = (ConsultProgramUploadDataDetailForm) form;
        
        switch (consultProgramUploadDataDetailForm.getStrutsAction())
        {
            case ConsultProgramUploadDataDetailAction.DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, consultProgramUploadDataDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case ConsultProgramUploadDataDetailAction.DETAIL_INPUT:
            	insertDetail(consultProgramUploadDataDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case ConsultProgramUploadDataDetailAction.DETAIL_UPDATE:
            	updateDetail(consultProgramUploadDataDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case ConsultProgramUploadDataDetailAction.DETAIL_CHECK_TABLE_EXIST:
                this.checkTableExist(consultProgramUploadDataDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case ConsultProgramUploadDataDetailAction.DETAIL_COMPLETE:
                completeDetail(consultProgramUploadDataDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case ConsultProgramUploadDataDetailAction.DETAIL_DROP_TABLE:
                dropTable(consultProgramUploadDataDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 업로드데이타 상세 조회
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param consultProgramUploadDataDetailForm
     */
    private void findDetail(HttpServletRequest request, ConsultProgramUploadDataDetailForm consultProgramUploadDataDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	ConsultProgramUploadDataDetailService consultProgramUploadDataDetailService = (ConsultProgramUploadDataDetailService)getBean("consultProgramUploadDataDetailService");

        // 넘겨진 Id 구함
        String id = consultProgramUploadDataDetailForm.getConsultProgramUploadDataCommonDTO().getExcelTabId();
        
        // 조회된 상세 부분
        ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO = consultProgramUploadDataDetailService.findDetail(id,getUser(request));
        
        // 조회된 상세  셋팅한다.
        consultProgramUploadDataDetailForm.setConsultProgramUploadDataDetailDTO(consultProgramUploadDataDetailDTO);
    }
    /**
     * detail insert
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailForm
     * @param request
     */
    private void insertDetail(ConsultProgramUploadDataDetailForm consultProgramUploadDataDetailForm, HttpServletRequest request) throws Exception
    {
        ConsultProgramUploadDataDetailService consultProgramUploadDataDetailService = (ConsultProgramUploadDataDetailService) getBean("consultProgramUploadDataDetailService");
        
        ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO = consultProgramUploadDataDetailForm.getConsultProgramUploadDataDetailDTO();
        
        User user = getUser(request);
        
        consultProgramUploadDataDetailService.insertDetail(consultProgramUploadDataDetailDTO, user);
        
        setAjaxStatus(request);
    }
    /**
     * detail update
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailForm
     * @param request
     */
    private void updateDetail(ConsultProgramUploadDataDetailForm consultProgramUploadDataDetailForm, HttpServletRequest request) throws Exception
    {
    	ConsultProgramUploadDataDetailService consultProgramUploadDataDetailService = (ConsultProgramUploadDataDetailService) getBean("consultProgramUploadDataDetailService");
        
        ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO = consultProgramUploadDataDetailForm.getConsultProgramUploadDataDetailDTO();
        
        User user = getUser(request);
        
        consultProgramUploadDataDetailService.updateDetail(consultProgramUploadDataDetailDTO, user);
        
        setAjaxStatus(request);
    }
    
    /**
     * check table exist
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailForm
     * @param request
     */
    private void checkTableExist(ConsultProgramUploadDataDetailForm consultProgramUploadDataDetailForm, HttpServletRequest request) throws Exception
    {
        ConsultProgramUploadDataDetailService consultProgramUploadDataDetailService = (ConsultProgramUploadDataDetailService) getBean("consultProgramUploadDataDetailService",request);
        
        ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO = consultProgramUploadDataDetailForm.getConsultProgramUploadDataDetailDTO();
        
        consultProgramUploadDataDetailDTO.setEnterBy(getUser(request).getUserId());
        consultProgramUploadDataDetailDTO.setCompNo(getUser(request).getCompNo());
        
        User user = getUser(request);
        
        String isValid  = consultProgramUploadDataDetailService.checkTableExist(consultProgramUploadDataDetailDTO, user);
        
        setAjaxDesc(request, isValid);
    }
    /**
     * detail complete
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailForm
     * @param request
     */
    private void completeDetail(ConsultProgramUploadDataDetailForm consultProgramUploadDataDetailForm, HttpServletRequest request) throws Exception
    {
        ConsultProgramUploadDataDetailService consultProgramUploadDataDetailService = (ConsultProgramUploadDataDetailService) getBean("consultProgramUploadDataDetailService",request);
        
        ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO = consultProgramUploadDataDetailForm.getConsultProgramUploadDataDetailDTO();
        
        consultProgramUploadDataDetailDTO.setEnterBy(getUser(request).getUserId());
        consultProgramUploadDataDetailDTO.setCompNo(getUser(request).getCompNo());
        
        User user = getUser(request);
        
        consultProgramUploadDataDetailService.completeDetail(consultProgramUploadDataDetailDTO, user);
        
        setAjaxStatus(request);
    }
    /**
     * Drop Table
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailForm
     * @param request
     */
    private void dropTable(ConsultProgramUploadDataDetailForm consultProgramUploadDataDetailForm, HttpServletRequest request) throws Exception
    {
        ConsultProgramUploadDataDetailService consultProgramUploadDataDetailService = (ConsultProgramUploadDataDetailService) getBean("consultProgramUploadDataDetailService",request);
        
        ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO = consultProgramUploadDataDetailForm.getConsultProgramUploadDataDetailDTO();
        
        consultProgramUploadDataDetailDTO.setEnterBy(getUser(request).getUserId());
        consultProgramUploadDataDetailDTO.setCompNo(getUser(request).getCompNo());
        
        User user = getUser(request);
        
        consultProgramUploadDataDetailService.dropTable(consultProgramUploadDataDetailDTO, user);
        
        setAjaxStatus(request);
    }
}