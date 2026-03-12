package dream.asset.loc.time.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;
import dream.asset.loc.time.dto.MaLineTimeDowDetailDTO;
import dream.asset.loc.time.form.MaLineTimeDowDetailForm;
import dream.asset.loc.time.service.MaLineTimeDowDetailService;

/**
 * 요일별 설정
 * @author  kim21017
 * @version $Id: MaLineTimeDowDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maLineTimeDowDetail" name="maLineTimeDowDetailForm"
 *                input="/dream/asset/loc/time/maLineTimeDowDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maLineTimeDowDetail" path="/dream/asset/loc/time/maLineTimeDowDetail.jsp"
 *                        redirect="false"
 */
public class MaLineTimeDowDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int LINE_DOW_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int LINE_DOW_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int LINE_DOW_DETAIL_INPUT 	= 1003;
    /** 입력 */
    public static final int LINE_DOW_DAY_CHECK	 	= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaLineTimeDowDetailForm maLineTimeDowDetailForm = (MaLineTimeDowDetailForm) form;
        switch (maLineTimeDowDetailForm.getStrutsAction())
        {
            case MaLineTimeDowDetailAction.LINE_DOW_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maLineTimeDowDetailForm);
                returnActionForward = mapping.findForward("maLineTimeDowDetail");
                break;
            case MaLineTimeDowDetailAction.LINE_DOW_DETAIL_UPDATE:
            	updateDetail(maLineTimeDowDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaLineTimeDowDetailAction.LINE_DOW_DETAIL_INPUT:
            	insertDetail(maLineTimeDowDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaLineTimeDowDetailAction.LINE_DOW_DAY_CHECK:
            	validDay(maLineTimeDowDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maLineTimeDowDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 요일별 설정 상세 조회
     * @author kim2107
     * @version $Id: MaLineTimeDowDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maLineTimeDowDetailForm
     */
    private void findDetail(HttpServletRequest request, MaLineTimeDowDetailForm maLineTimeDowDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaLineTimeDowDetailService maLineTimeDowDetailService = (MaLineTimeDowDetailService)getBean("maLineTimeDowDetailService");

    	// 라인 구함
        String eqLocId = maLineTimeDowDetailForm.getMaLineTimeCommonDTO().getEqLocId();
        // 요일가동시간id 구함
        String eqLocDowRunId = maLineTimeDowDetailForm.getMaLineTimeDowListDTO().getEqLocDowRunId();
        
        // 조회된 상세 부분
        MaLineTimeDowDetailDTO maLineTimeDowDetailDTO = maLineTimeDowDetailService.findDetail(eqLocId, eqLocDowRunId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maLineTimeDowDetailForm.setMaLineTimeDowDetailDTO(maLineTimeDowDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaLineTimeDowDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDowDetailForm
     * @param request
     */
    private void updateDetail(MaLineTimeDowDetailForm maLineTimeDowDetailForm, HttpServletRequest request) throws Exception
    {
    	MaLineTimeDowDetailService maLineTimeDowDetailService = (MaLineTimeDowDetailService) getBean("maLineTimeDowDetailService");
        
        MaLineTimeDowDetailDTO maLineTimeDowDetailDTO = maLineTimeDowDetailForm.getMaLineTimeDowDetailDTO();
        MaLineTimeCommonDTO maLineTimeCommonDTO = maLineTimeDowDetailForm.getMaLineTimeCommonDTO();
        maLineTimeDowDetailDTO.setEnterBy(getUser(request).getUserId());
        maLineTimeCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maLineTimeDowDetailService.updateDetail(maLineTimeDowDetailDTO,maLineTimeCommonDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaLineTimeDowDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDowDetailForm
     * @param request
     */
    private void insertDetail(MaLineTimeDowDetailForm maLineTimeDowDetailForm, HttpServletRequest request) throws Exception
    {
    	MaLineTimeDowDetailService maLineTimeDowDetailService = (MaLineTimeDowDetailService) getBean("maLineTimeDowDetailService");
        
        MaLineTimeDowDetailDTO maLineTimeDowDetailDTO = maLineTimeDowDetailForm.getMaLineTimeDowDetailDTO();
        
        MaLineTimeCommonDTO maLineTimeCommonDTO = maLineTimeDowDetailForm.getMaLineTimeCommonDTO();
        maLineTimeDowDetailDTO.setEnterBy(getUser(request).getUserId());
        maLineTimeCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maLineTimeDowDetailService.insertDetail(maLineTimeDowDetailDTO, maLineTimeCommonDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * 요일 중복 데이터 검사
     */
    private void validDay(MaLineTimeDowDetailForm maLineTimeDowDetailForm, HttpServletRequest request) throws Exception
    {
    	MaLineTimeDowDetailService maLineTimeDowDetailService = (MaLineTimeDowDetailService) getBean("maLineTimeDowDetailService");
        
    	MaLineTimeCommonDTO maLineTimeCommonDTO = maLineTimeDowDetailForm.getMaLineTimeCommonDTO();
    	MaLineTimeDowDetailDTO maLineTimeDowDetailDTO = maLineTimeDowDetailForm.getMaLineTimeDowDetailDTO();
        
        String isValid = maLineTimeDowDetailService.validDay(maLineTimeCommonDTO, maLineTimeDowDetailDTO, getUser(request));
        setAjaxDesc(request,isValid);
    }
    
}