package dream.work.pm.list.service;

import dream.work.pm.list.dto.WorkPmListShiftDetailDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 교대조 상세
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public interface WorkPmListShiftDetailService
{    
    /**
     * detail find
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param pmId
     * @param pmPartId
     * @param compNo
     * @return
     * @throws Exception
     */
    public WorkPmListShiftDetailDTO findDetail(String pmId, String pmWrkShiftId,String compNo)throws Exception;
    /**
     * detail update
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param workPmListShiftDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkPmListShiftDetailDTO workPmListShiftDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO) throws Exception;
    /**
     * detail insert
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param workPmListShiftDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkPmListShiftDetailDTO workPmListShiftDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO) throws Exception;
}
