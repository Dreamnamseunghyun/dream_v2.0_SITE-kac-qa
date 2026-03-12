package dream.part.rec.service;

import common.bean.User;
import dream.part.rec.dto.MaPtRecDetailDTO;

/**
 * 구매입고 - 상세 service
 * 
 * @author ssong
 * @version $Id:$
 * @since 1.0
 */
public interface MaPtRecDetailService
{    
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecListId
     * @param ptRecListId 
     * @return
     * @throws Exception
     */
    public MaPtRecDetailDTO findDetail(String compNo, String langId, String ptRecListId)throws Exception;
   
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception;
    
    /**
     * detail update
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception;
    
    /**
     * detail 상태 update
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     * @throws Exception
     */
    public int updatePtRecListStatus(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception;
    
    /**
     * valid No
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     * @throws Exception
     */
    public String validPrRecListNo(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception;
    
    /**
     * valid No
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecDetailDTO
     * @return
     * @throws Exception
     */
    public String validSerialCount(MaPtRecDetailDTO maPtRecDetailDTO) throws Exception;
}
