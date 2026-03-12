package enhance.dymos.mamolds.dao;

import common.bean.User;
import enhance.dymos.mamolds.dto.MaMoldsDetailDTO;

/**
 * 금형관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface MaMoldsDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param equipId
     * @return
     */
    public MaMoldsDetailDTO findDetail(User user, String equipId);

    /**
     * 히스토리에 남김 (설정된 위치로 자리를 옮김) 
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMoldsDetailDTO
     * @return
     */
    public int updateAfterHistory(MaMoldsDetailDTO  maMoldsDetailDTO);

    /**
     * 해당 설비를 moldsNo 자리로 저장
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMoldsDetailDTO
     * @return
     */
    public int updateAfterDetail(MaMoldsDetailDTO  maMoldsDetailDTO);

    public void SP_RESET_MOLDEQ_PMWRK(User user);
}