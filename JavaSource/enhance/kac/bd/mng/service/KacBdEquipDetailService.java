package enhance.kac.bd.mng.service;

import common.bean.User;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;
import enhance.kac.bd.mng.dto.KacBdEquipDetailDTO;

/**
 * 예방설비 상세
 * @author  kim21017
 * @version $Id: KacBdEquipDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface KacBdEquipDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: KacBdEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmPartId
     * @param compNo
     * @return
     * @throws Exception
     */
    public KacBdEquipDetailDTO findDetail(KacBdCommonDTO kacBdCommonDTO, KacBdDetailDTO kacBdDetailDTO, User loginUser) throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: KacBdEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdEquipDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(KacBdEquipDetailDTO kacBdEquipDetailDTO, KacBdCommonDTO kacBdCommonDTO, KacBdDetailDTO kacBdDetailDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: KacBdEquipDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdEquipDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(KacBdEquipDetailDTO kacBdEquipDetailDTO, KacBdCommonDTO kacBdCommonDTO, KacBdDetailDTO kacBdDetailDTO) throws Exception;
}
