package dream.pers.appstb.ready.dao;

import java.util.List;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.pers.appstb.ready.dto.AppReadyCommonDTO;

/**
 * 목록
 * @author  javaworker
 * @version $Id: maAppLineUsrPopupDetailListDAO.java,v 1.1 2013/08/30 09:12:11 javaworker Exp $
 * @since   1.0
 */
public interface AppReadyListDAO
{
    public List findList(AppReadyCommonDTO appReadyCommonDTO, User user);
    public String findTotalCount(AppReadyCommonDTO appReadyCommonDTO, User user);


    public int deleteLine(String id, String compNo);
    /**
     * 결재자 상태 및 액션 수정
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @param apprAction
     * @param apprStatus
     * @return
     */
    public int approveLine(String apprUsrId, String compNo, String apprAction, String apprStatus,
        AppReadyCommonDTO appReadyCommonDTO);

    /**
     * 다음결재자 선정
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param apprlistId
     * @param compNo
     * @return
     */
    public int updateLine(String apprlistId, String compNo);
    /**
     * 결재 요청 상태 변경
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param apprlistId
     * @param compNo
     * @param apprStatus
     */
    public int updateList(String apprlistId, String compNo, String apprStatus);
    
    /**
     * 결재처리상태 업데이트
     * @author  javaworker
     * @version $Id:$
     * @since   1.0
     * 
     * @param apprlistId
     * @param compNo
     * @param zapprProcStatus
     * @return
     */
    public int updateZapprProcStatus(AppReadyCommonDTO appReadyCommonDTO, User user);
    
    public AppReqDetailDTO findListDetail(String apprlistId, User loginUser);
    
}