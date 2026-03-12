package dream.consult.program.uploaddata.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.ConsultAuthAction;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColDetailDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;
import dream.consult.program.uploaddata.form.ConsultProgramUploadDataColDetailForm;
import dream.consult.program.uploaddata.service.ConsultProgramUploadDataColDetailService;

/**
 * 컬럼 - Detail Action
 * 
 * @author youngjoo38
 * @version $Id: ConsultProgramUploadDataColDetailAction.java,v 1.0 2017/08/28 12:37:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/consultProgramUploadDataColDetail" name="consultProgramUploadDataColDetailForm"
 *                input="/dream/consult/program/uploaddata/consultProgramUploadDataColDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="consultProgramUploadDataColDetail" path="/dream/consult/program/uploaddata/consultProgramUploadDataColDetail.jsp"
 *                        redirect="false"
 */
public class ConsultProgramUploadDataColDetailAction extends ConsultAuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        ConsultProgramUploadDataColDetailForm consultProgramUploadDataColDetailForm = (ConsultProgramUploadDataColDetailForm) form;
        
        switch (consultProgramUploadDataColDetailForm.getStrutsAction())
        {
            case ConsultProgramUploadDataColDetailAction.DETAIL_INIT:
                this.findDetail(request, response, consultProgramUploadDataColDetailForm);
                returnActionForward = mapping.findForward("consultProgramUploadDataColDetail");
                break;
            case ConsultProgramUploadDataColDetailAction.DETAIL_INPUT:
            	insertDetail(request, response, consultProgramUploadDataColDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case ConsultProgramUploadDataColDetailAction.DETAIL_UPDATE:
            	updateDetail(request, response, consultProgramUploadDataColDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("consultProgramUploadDataColDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * FIND DETAIL
     * @param request
     * @param response
     * @param consultProgramUploadDataColDetailForm
     * @throws Exception
     */
    private void findDetail(HttpServletRequest request, HttpServletResponse response, ConsultProgramUploadDataColDetailForm consultProgramUploadDataColDetailForm) throws Exception 
    {   
    	ConsultProgramUploadDataColDetailService consultProgramUploadDataColDetailService = (ConsultProgramUploadDataColDetailService)getBean("consultProgramUploadDataColDetailService");
    	
    	ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = consultProgramUploadDataColDetailForm.getConsultProgramUploadDataCommonDTO(); 
    	ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO = consultProgramUploadDataColDetailForm.getConsultProgramUploadDataColListDTO();
    	ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO = consultProgramUploadDataColDetailService.findDetail(consultProgramUploadDataCommonDTO,consultProgramUploadDataColListDTO, getUser(request));
    	consultProgramUploadDataColDetailForm.setConsultProgramUploadDataColDetailDTO(consultProgramUploadDataColDetailDTO);
    }

    /**
     * INSERT DETAIL
     * @param request
     * @param response
     * @param consultProgramUploadDataColDetailForm
     * @throws Exception
     */
    private void insertDetail(HttpServletRequest request, HttpServletResponse response, ConsultProgramUploadDataColDetailForm consultProgramUploadDataColDetailForm) throws Exception
    {
    	ConsultProgramUploadDataColDetailService consultProgramUploadDataColDetailService = (ConsultProgramUploadDataColDetailService)getBean("consultProgramUploadDataColDetailService");
    	ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = consultProgramUploadDataColDetailForm.getConsultProgramUploadDataCommonDTO(); 
    	ConsultProgramUploadDataColDetailDTO  consultProgramUploadDataColDetailDTO = consultProgramUploadDataColDetailForm.getConsultProgramUploadDataColDetailDTO(); 
    	consultProgramUploadDataColDetailService.insertDetail(consultProgramUploadDataCommonDTO,consultProgramUploadDataColDetailDTO, getUser(request));
        setAjaxStatus(request);
    }

    /**
     * UPDATE DETAIL
     * @param request
     * @param response
     * @param consultProgramUploadDataColDetailForm
     * @throws Exception
     */
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, ConsultProgramUploadDataColDetailForm consultProgramUploadDataColDetailForm) throws Exception
    {
    	ConsultProgramUploadDataColDetailService consultProgramUploadDataColDetailService = (ConsultProgramUploadDataColDetailService)getBean("consultProgramUploadDataColDetailService");
    	ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = consultProgramUploadDataColDetailForm.getConsultProgramUploadDataCommonDTO(); 
    	ConsultProgramUploadDataColDetailDTO  consultProgramUploadDataColDetailDTO = consultProgramUploadDataColDetailForm.getConsultProgramUploadDataColDetailDTO();
    	consultProgramUploadDataColDetailService.updateDetail(consultProgramUploadDataCommonDTO, consultProgramUploadDataColDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

}