package enhance.dymos.malayout.mamold.dao;


import enhance.dymos.malayout.mamold.dto.MaMoldLayoutCommonDTO;

/**
 * 금형 layout DAO
 * @author  kim21017
 * @version $Id: MaMoldLayoutDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaMoldLayoutDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMoldLayoutDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param loginId
     * @return maMoldLayoutCommonDTO
     */
	public String[][] findEquip(MaMoldLayoutCommonDTO maMoldLayoutCommonDTO);
	
}