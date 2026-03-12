package enhance.kac.fins.dao;

import enhance.kac.fins.dto.WorkFinsEquipDetailDTO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.WorkListBmRplPartSerialDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 비행검사 item 상세 dao
 * @author  kim21017
 * @version $Id: WorkFinsEquipDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkFinsEquipDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipListDTO
     * @param workFinsCommonDTO
     * @return
     */
    public WorkFinsEquipDetailDTO findDetail(WorkFinsEquipListDTO workFinsEquipListDTO, WorkFinsCommonDTO workFinsCommonDTO);

    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipDetailDTO
     * @param workFinsCommonDTO
     * @return
     */
    public int updateDetail(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipDetailDTO
     * @param workFinsCommonDTO
     * @return
     */
    public int insertDetail(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO);

	/**
	 * Delete Garbage Serial
	 * @param workListBmRplPartSerialDetailDTO
	 * @param maWoResultMstrCommonDTO
	 */
	public void deleteGarbageLocation(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO);
}