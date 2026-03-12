package enhance.kac.bd.mng.service;

import java.util.List;

import common.bean.User;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;

/**
 * 예방설비 목록
 * @author  kim21017
 * @version $Id: KacBdEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface KacBdEquipListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: KacBdEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdCommonDTO
     * @param loginUser
     * @throws Exception
     */
    public List findEqList(KacBdCommonDTO kacBdCommonDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: KacBdEquipListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteEqList(String[] deleteRows, String compNo) throws Exception;

}
