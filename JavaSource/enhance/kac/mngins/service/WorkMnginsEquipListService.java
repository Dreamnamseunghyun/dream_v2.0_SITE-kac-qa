package enhance.kac.mngins.service;

import java.util.List;

import common.bean.User;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;

/**
 * 관리검사item 목록
 * @author  kim21017
 * @version $Id: WorkMnginsEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMnginsEquipListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkMnginsEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsCommonDTO
     * @param workMnginsEquipListDTO
     * @throws Exception
     */
    public List findItemList(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO, User user);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: WorkMnginsEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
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
    public int inputList(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO);

}
