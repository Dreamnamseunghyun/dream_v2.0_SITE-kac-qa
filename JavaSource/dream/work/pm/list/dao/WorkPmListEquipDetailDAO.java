package dream.work.pm.list.dao;

import dream.work.pm.list.dto.WorkPmListEquipDetailDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 사용자재 상세 dao
 * @author  kim21017
 * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkPmListEquipDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public WorkPmListEquipDetailDTO findDetail(String pmId, String pmEquipId, String compNo);

    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmListEquipDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkPmListEquipDetailDTO workPmListEquipDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO);
    public int updateEqlocId(WorkPmListEquipDetailDTO workPmListEquipDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO);
    
    /**
     * InitWrkDate update
     * @author kim21017
     * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmListEquipDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int updateInitWrkDate(String initWrkDate, String compNo, String pmId);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmListEquipDetailDTO
     * @param maPmMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkPmListEquipDetailDTO workPmListEquipDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO);
}