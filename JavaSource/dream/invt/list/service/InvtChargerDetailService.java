package dream.invt.list.service;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.invt.list.dto.InvtChargerDetailDTO;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;

/**
 * 감독관 상세
 * @author  kim210117
 * @version $Id: InvtChargerDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface InvtChargerDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtChargerDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public InvtChargerDetailDTO findDetail(InvtCommonDTO invtCommonDTO, InvtChargerListDTO invtChargerListDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtChargerDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtChargerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(InvtChargerDetailDTO invtChargerDetailDTO,InvtCommonDTO invtCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtChargerDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtChargerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(InvtChargerDetailDTO invtChargerDetailDTO, InvtCommonDTO invtCommonDTO) throws Exception;
}
