package enhance.kac.mngins.dao;

import enhance.kac.mngins.dto.WorkMnginsEquipDetailDTO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.WorkListBmRplPartSerialDetailDTO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;

/**
 * 관리검사 item 상세 dao
 * @author  kim21017
 * @version $Id: WorkMnginsEquipDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMnginsEquipDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipListDTO
     * @param workMnginsCommonDTO
     * @return
     */
    public WorkMnginsEquipDetailDTO findDetail(WorkMnginsEquipListDTO workMnginsEquipListDTO, WorkMnginsCommonDTO workMnginsCommonDTO);

    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipDetailDTO
     * @param workMnginsCommonDTO
     * @return
     */
    public int updateDetail(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipDetailDTO
     * @param workMnginsCommonDTO
     * @return
     */
    public int insertDetail(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO);

	/**
	 * Delete Garbage Serial
	 * @param workListBmRplPartSerialDetailDTO
	 * @param maWoResultMstrCommonDTO
	 */
	public void deleteGarbageLocation(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO);
}