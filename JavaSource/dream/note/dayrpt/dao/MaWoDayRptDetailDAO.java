package dream.note.dayrpt.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.pers.appreq.dto.AppReqDetailDTO;

/**
 *  - 상세 dao
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 */
public interface MaWoDayRptDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param IfFailureCommonDTO
     * @param loginUser
     * @return
     */
    public MaWoDayRptDetailDTO findDetail(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User loginUser);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param IfFailureDetailDTO
     * @return
     */
    public int updateDetail(MaWoDayRptDetailDTO maWoDayRptDetailDTO, User loginUser);

    public int insertDetail(MaWoDayRptDetailDTO maWoDayRptDetailDTO, User loginUser);
    
    public int appProcess(AppReqDetailDTO appReqDetailDTO, User user);
    public int withdrawProcess(AppReqDetailDTO appReqDetailDTO);
    
    public List findRptInfo(String objectId, String compNo);
    public List findDailyRptInfo(String objectId, String compNo);
}