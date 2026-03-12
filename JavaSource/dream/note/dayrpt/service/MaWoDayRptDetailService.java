package dream.note.dayrpt.service;

import common.bean.User;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.pers.appreq.dto.AppReqDetailDTO;

/**
 * 업무일지 - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface MaWoDayRptDetailService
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
    public MaWoDayRptDetailDTO findDetail(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User loginUser)throws Exception;
   
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaWoDayRptDetailDTO maWoDayRptDetailDTO, User user) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaWoDayRptDetailDTO maWoDayRptDetailDTO, User user) throws Exception;

    /** 
     * 결재
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param appReqDetailDTO
     * @return
     */
    public int appProcess(AppReqDetailDTO appReqDetailDTO, User user);
    public int withdrawProcess(AppReqDetailDTO appReqDetailDTO, User user);
    
    public void afterFlyinsAppComp(String objectId, User user);
    
    /** 
     * PM List Count
     * @author  nhkim8548
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptDetailDTO
     * @param user
     * @return
     */
    public String chkPmListCnt(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) throws Exception;
    
    /** 
     * PM List Complete
     * @author  imjeongjun
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptDetailDTO
     * @param user
     * @return
     */
    public String chkPmListComplete(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) throws Exception;

    public String valCheckBd(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) throws Exception;
}
