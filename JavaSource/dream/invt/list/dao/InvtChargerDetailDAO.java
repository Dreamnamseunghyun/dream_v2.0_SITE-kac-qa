package dream.invt.list.dao;


import common.bean.User;
import dream.invt.list.dto.InvtChargerDetailDTO;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * 감독관 상세 dao
 * @author  kim21017
 * @version $Id: InvtChargerDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface InvtChargerDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtChargerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public InvtChargerDetailDTO findDetail(InvtCommonDTO invtCommonDTO, InvtChargerListDTO invtChargerListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtChargerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtChargerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(InvtChargerDetailDTO invtChargerDetailDTO, InvtCommonDTO invtCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtChargerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtChargerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(InvtChargerDetailDTO invtChargerDetailDTO, InvtCommonDTO invtCommonDTO);
}