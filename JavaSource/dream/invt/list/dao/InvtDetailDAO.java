package dream.invt.list.dao;

import common.bean.User;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.dto.InvtDetailDTO;

/**
 * 상세 dao
 * 
 * @author kim21017
 * @version $Id: InvtDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface InvtDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @return
     */
    public InvtDetailDTO findDetail(InvtCommonDTO invtCommonDTO, User use);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtDetailDTO
     * @return
     */
    public int insertDetail(InvtDetailDTO invtDetailDTO);

    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtDetailDTO
     * @return
     */
    public int updateDetail(InvtDetailDTO invtDetailDTO);

	/**
	 * Insert Phase
	 * @param invtDetailDTO
	 * @param user 
	 */
	public void insertPhase(InvtDetailDTO invtDetailDTO, User user);

	/**
	 * Delete Process
	 * @param invtDetailDTO
	 * @param user
	 */
	public void deletePhase(InvtDetailDTO invtDetailDTO, User user);
}