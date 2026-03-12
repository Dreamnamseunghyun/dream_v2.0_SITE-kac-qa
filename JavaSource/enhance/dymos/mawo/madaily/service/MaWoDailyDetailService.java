package enhance.dymos.mawo.madaily.service;

import java.util.List;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyDetailDTO;

/**
 *  - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface MaWoDailyDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecListId
     * @return
     * @throws Exception
     */
    public MaWoDailyDetailDTO findDetail(MaWoDailyCommonDTO maWoDailyCommonDTO, User loginUser)throws Exception;
   
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDailyDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaWoDailyDetailDTO maWoDailyDetailDTO) throws Exception;

    /** 
     * 결재
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param appReqDetailDTO
     * @return
     */
    public void appProcess(AppReqDetailDTO appReqDetailDTO);
    public void withdrawProcess(AppReqDetailDTO appReqDetailDTO);

    public List getReportView(MaWoDailyDetailDTO maWoDailyDetailDTO, User user);
    
    
}
