package enhance.kac.bd.mng.dao;

import common.bean.User;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdEquipDetailDTO;

/**
 * 사용자재 상세 dao
 * @author  kim21017
 * @version $Id: KacBdEquipDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface KacBdEquipDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: KacBdEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public KacBdEquipDetailDTO findDetail(KacBdCommonDTO kacBdCommonDTO, User loginUser);

    /**
     * detail update
     * @author kim21017
     * @version $Id: KacBdEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdEquipDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int updateDetail(KacBdEquipDetailDTO kacBdEquipDetailDTO, KacBdCommonDTO kacBdCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: KacBdEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdEquipDetailDTO
     * @param kacBdCommonDTO
     * @return
     */
    public int insertDetail(KacBdEquipDetailDTO kacBdEquipDetailDTO, KacBdCommonDTO kacBdCommonDTO);
}