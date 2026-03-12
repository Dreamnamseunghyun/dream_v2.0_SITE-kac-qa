package enhance.dymos.mawo.madaily.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyDetailDTO;

/**
 *  - 상세 dao
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 */
public interface MaWoDailyDetailDAO extends BaseJdbcDaoSupportIntf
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
    public MaWoDailyDetailDTO findDetail(MaWoDailyCommonDTO maWoDailyCommonDTO, User loginUser);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param IfFailureDetailDTO
     * @return
     */
    public int updateDetail(MaWoDailyDetailDTO maWoDailyDetailDTO);

    public int insertDetail(MaWoDailyCommonDTO maWoDailyCommonDTO, User loginUser);
    
    public int insertBmActivities(MaWoDailyCommonDTO maWoDailyCommonDTO, User loginUser);

    public String checkList(MaWoDailyCommonDTO maWoDailyCommonDTO);

    public int setStatus(AppReqDetailDTO appReqDetailDTO);
    
    public List findReportWoDetail(MaWoDailyDetailDTO maWoDailyDetailDTO);
    
    public List findReportWorkList(MaWoDailyDetailDTO maWoDailyDetailDTO);
    
    public List findReportSLPWorkList1(MaWoDailyDetailDTO maWoDailyDetailDTO, User user);
    
    public List getListSize(MaWoDailyDetailDTO maWoDailyDetailDTO, User user);

    public List findReportSLPWorkList2(MaWoDailyDetailDTO maWoDailyDetailDTO, User user);
}