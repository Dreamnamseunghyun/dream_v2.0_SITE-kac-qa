package enhance.kac.fins.dao;

import enhance.kac.fins.dto.WorkFinsExDetailDTO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.WorkListBmRplPartSerialDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;

/**
 * 비행검사 item 상세 dao
 * @author  kim21017
 * @version $Id: WorkFinsExDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkFinsExDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsExDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExListDTO
     * @param workFinsCommonDTO
     * @return
     */
    public WorkFinsExDetailDTO findDetail(WorkFinsExListDTO workFinsExListDTO, WorkFinsCommonDTO workFinsCommonDTO);

    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsExDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExDetailDTO
     * @param workFinsCommonDTO
     * @return
     */
    public int updateDetail(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsExDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExDetailDTO
     * @param workFinsCommonDTO
     * @return
     */
    public int insertDetail(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO);

	/**
	 * Delete Garbage Serial
	 * @param workListBmRplPartSerialDetailDTO
	 * @param maWoResultMstrCommonDTO
	 */
	public void deleteGarbageLocation(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO);
}