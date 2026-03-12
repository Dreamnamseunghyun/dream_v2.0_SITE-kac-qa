package enhance.kac.fins.service;

import java.util.List;

import common.bean.User;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 비행검사item 목록
 * @author  kim21017
 * @version $Id: WorkFinsEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkFinsEquipListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkFinsEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @param workFinsEquipListDTO
     * @throws Exception
     */
    public List findItemList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO, User user);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: WorkFinsEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param strings
     * @param d_id 
     * @throws Exception
     */
    public int deleteItemList(String[] m_id, String[] d_id) throws Exception;
    
    /**
     *  input
     * @author  kim21017
     * @version $Id: RcmSysEqListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmSysCommonDTO
     * @param rcmSysEqListDTO 
     */
    public int inputList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO);

}
