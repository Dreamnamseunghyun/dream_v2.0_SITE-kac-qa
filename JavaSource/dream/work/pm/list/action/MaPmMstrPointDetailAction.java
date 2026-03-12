package dream.work.pm.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.comm.revision.form.CommRevForm;
import dream.comm.revision.service.CommRevService;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.dto.WorkPmListFinfoDetailDTO;
import dream.work.pm.list.form.MaPmMstrPointDetailForm;
import dream.work.pm.list.service.MaPmMstrPointDetailService;

/**
 * 작업결과 - 검사항목
 * @author  jung7126
 * @version $Id: MaPmMstrPointDetailAction.java,v 1.0 2015/12/04 09:09:30 jung7126 Exp $
 * @since   1.0
 * @struts:action path="/maPmMstrPointDetail" name="maPmMstrPointDetailForm"
 *                input="/dream/work/pm/list/maPmMstrPointDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmListPtrlRtPointDetail" name="maPmMstrPointDetailForm"
 *                input="/dream/work/pm/list/workPmListPtrlRtPointDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmListFInfoPointDetail" name="maPmMstrPointDetailForm"
 *                input="/dream/work/pm/list/workPmListFInfoPointDetail.jsp" scope="request"
 *                validate="false"
 */
public class MaPmMstrPointDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int PM_MSTR_POINT_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int PM_MSTR_POINT_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int PM_MSTR_POINT_DETAIL_INPUT 		= 1003;
    
    /** 기술성능기록부 조회를 하는경우 */
    public static final int PM_MSTR_FINFO_POINT_DETAIL_INIT 	= 1004;
    /** 기술성능기록부 수정 */
    public static final int PM_MSTR_FINFO_POINT_DETAIL_UPDATE 	= 1005;
    /** 기술성능기록부 입력 */
    public static final int PM_MSTR_FINFO_POINT_DETAIL_INPUT 	= 1006;
    
    /** 기술성능기록부 최소,최대 계산 */
    public static final int PM_MSTR_FINFO_POINT_DETAIL_VALID_ARITH 	= 2001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaPmMstrPointDetailForm maPmMstrPointDetailForm = (MaPmMstrPointDetailForm) form;
        switch (maPmMstrPointDetailForm.getStrutsAction())
        {
            case MaPmMstrPointDetailAction.PM_MSTR_POINT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maPmMstrPointDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaPmMstrPointDetailAction.PM_MSTR_POINT_DETAIL_UPDATE:
            	updateDetail(maPmMstrPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPmMstrPointDetailAction.PM_MSTR_POINT_DETAIL_INPUT:
            	insertDetail(maPmMstrPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPmMstrPointDetailAction.PM_MSTR_FINFO_POINT_DETAIL_INIT:
                // 페이지 조회
                this.findFinfoDetail(request, maPmMstrPointDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaPmMstrPointDetailAction.PM_MSTR_FINFO_POINT_DETAIL_UPDATE:
            	updateFinfoDetail(maPmMstrPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPmMstrPointDetailAction.PM_MSTR_FINFO_POINT_DETAIL_INPUT:
            	insertFinfoDetail(maPmMstrPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPmMstrPointDetailAction.PM_MSTR_FINFO_POINT_DETAIL_VALID_ARITH:
            	validArith(maPmMstrPointDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void insertFinfoDetail(MaPmMstrPointDetailForm maPmMstrPointDetailForm, HttpServletRequest request) throws Exception 
    {
    	MaPmMstrPointDetailService maPmMstrPointDetailService = (MaPmMstrPointDetailService) getBean("maPmMstrPointDetailService");
        
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailForm.getMaPmMstrPointDetailDTO();
        WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO = maPmMstrPointDetailForm.getWorkPmListFinfoDetailDTO();
        MaPmMstrCommonDTO maPmMstrMstrCommonDTO = maPmMstrPointDetailForm.getMaPmMstrCommonDTO();
        maPmMstrPointDetailDTO.setEnterBy(getUser(request).getUserId());
        maPmMstrMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maPmMstrPointDetailService.insertDetail(maPmMstrPointDetailDTO, maPmMstrMstrCommonDTO);
        
        maPmMstrPointDetailService.insertFinfoDetail(workPmListFinfoDetailDTO, maPmMstrMstrCommonDTO, maPmMstrPointDetailDTO, getUser(request));
        
        setAjaxStatus(request);
	}

	private void updateFinfoDetail(MaPmMstrPointDetailForm maPmMstrPointDetailForm, HttpServletRequest request) throws Exception 
	{
		MaPmMstrPointDetailService maPmMstrPointDetailService = (MaPmMstrPointDetailService) getBean("maPmMstrPointDetailService");
        
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailForm.getMaPmMstrPointDetailDTO();
        WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO = maPmMstrPointDetailForm.getWorkPmListFinfoDetailDTO();
        MaPmMstrCommonDTO maPmMstrMstrCommonDTO = maPmMstrPointDetailForm.getMaPmMstrCommonDTO();
        maPmMstrPointDetailDTO.setEnterBy(getUser(request).getUserId());
        maPmMstrMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        maPmMstrMstrCommonDTO.setEmpName(getUser(request).getUserName());
        workPmListFinfoDetailDTO.setPmPointNo(maPmMstrPointDetailDTO.getPmPointNo());
        maPmMstrPointDetailService.updateDetail(maPmMstrPointDetailDTO,maPmMstrMstrCommonDTO);
        maPmMstrPointDetailService.insertFinfoDetail(workPmListFinfoDetailDTO, maPmMstrMstrCommonDTO, maPmMstrPointDetailDTO, getUser(request));
        
        setAjaxStatus(request);
	}

	private void findFinfoDetail(HttpServletRequest request, MaPmMstrPointDetailForm maPmMstrPointDetailForm) throws Exception 
	{
		// Service 객체 생성
    	MaPmMstrPointDetailService maPmMstrPointDetailService = (MaPmMstrPointDetailService)getBean("maPmMstrPointDetailService");

    	// pmId 구함
        String pmId = maPmMstrPointDetailForm.getMaPmMstrCommonDTO().getPmId();
        // 넘겨진 점검항목id 구함
        String pmPointId = maPmMstrPointDetailForm.getMaPmMstrCommonDTO().getPmPointId();
        
        // 조회된 상세 부분
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailService.findDetail(pmId, pmPointId, getUser(request));
        
        WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO = maPmMstrPointDetailService.findFinfoDetail(pmId, pmPointId, getUser(request));
        
        
        // 조회된 상세  셋팅한다.
        maPmMstrPointDetailForm.setMaPmMstrPointDetailDTO(maPmMstrPointDetailDTO);
        maPmMstrPointDetailForm.setWorkPmListFinfoDetailDTO(workPmListFinfoDetailDTO);
	}

	/**
     * 작업결과-검사항목 상세 조회
     * @author kim2107
     * @version $Id: MaPmMstrPointDetailAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPmMstrPointDetailForm
     */
    private void findDetail(HttpServletRequest request, MaPmMstrPointDetailForm maPmMstrPointDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaPmMstrPointDetailService maPmMstrPointDetailService = (MaPmMstrPointDetailService)getBean("maPmMstrPointDetailService");

    	// 작업결과Id 구함
        String wkOrId = maPmMstrPointDetailForm.getMaPmMstrCommonDTO().getPmId();
        // 넘겨진 점검항목id 구함
        String pmPointId = maPmMstrPointDetailForm.getMaPmMstrCommonDTO().getPmPointId();
        
        // 조회된 상세 부분
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailService.findDetail(wkOrId, pmPointId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maPmMstrPointDetailForm.setMaPmMstrPointDetailDTO(maPmMstrPointDetailDTO);
    }
    /**
     * detail update
     * @author  jung7126
     * @version $Id: MaPmMstrPointDetailAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailForm
     * @param request
     */
    private void updateDetail(MaPmMstrPointDetailForm maPmMstrPointDetailForm, HttpServletRequest request) throws Exception
    {
    	MaPmMstrPointDetailService maPmMstrPointDetailService = (MaPmMstrPointDetailService) getBean("maPmMstrPointDetailService");
        
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailForm.getMaPmMstrPointDetailDTO();
        MaPmMstrCommonDTO maPmMstrMstrCommonDTO = maPmMstrPointDetailForm.getMaPmMstrCommonDTO();
        maPmMstrPointDetailDTO.setEnterBy(getUser(request).getUserId());
        maPmMstrMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        maPmMstrMstrCommonDTO.setEmpName(getUser(request).getUserName());
        maPmMstrPointDetailService.updateDetail(maPmMstrPointDetailDTO,maPmMstrMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  jung7126
     * @version $Id: MaPmMstrPointDetailAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailForm
     * @param request
     */
    private void insertDetail(MaPmMstrPointDetailForm maPmMstrPointDetailForm, HttpServletRequest request) throws Exception
    {
    	MaPmMstrPointDetailService maPmMstrPointDetailService = (MaPmMstrPointDetailService) getBean("maPmMstrPointDetailService");
        
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailForm.getMaPmMstrPointDetailDTO();
        
        MaPmMstrCommonDTO maPmMstrMstrCommonDTO = maPmMstrPointDetailForm.getMaPmMstrCommonDTO();
        maPmMstrPointDetailDTO.setEnterBy(getUser(request).getUserId());
        maPmMstrMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maPmMstrPointDetailService.insertDetail(maPmMstrPointDetailDTO, maPmMstrMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * Validation Arith Calculate
     * @author  jung7126
     * @version $Id: MaPmMstrPointDetailAction.java,v 1.2 2015/12/02 01:21:30 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailForm
     * @param request
     */
    private void validArith(MaPmMstrPointDetailForm maPmMstrPointDetailForm, HttpServletRequest request) throws Exception
    {
    	MaPmMstrPointDetailService maPmMstrPointDetailService = (MaPmMstrPointDetailService) getBean("maPmMstrPointDetailService");
        
    	String[][] isValid = maPmMstrPointDetailService.validArith(maPmMstrPointDetailForm, getUser(request));
    	setAjaxValues(request, isValid);
    }
}