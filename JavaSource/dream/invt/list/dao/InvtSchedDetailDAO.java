package dream.invt.list.dao;


import common.bean.User;
import dream.invt.list.dto.InvtSchedDetailDTO;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * 일정 상세 dao
 * @author  kim21017
 * @version $Id: InvtSchedDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface InvtSchedDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtSchedDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     */
    public InvtSchedDetailDTO findDetail(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtSchedDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtSchedDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(InvtSchedDetailDTO invtSchedDetailDTO, InvtCommonDTO invtCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtSchedDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtSchedDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(InvtSchedDetailDTO invtSchedDetailDTO, InvtCommonDTO invtCommonDTO);
}