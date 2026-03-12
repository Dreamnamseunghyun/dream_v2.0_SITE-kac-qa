package enhance.dymos.malayout.mamtlmold.dao;

import enhance.dymos.malayout.mamtlmold.dto.MaMtlMoldLayoutCommonDTO;

/**
 * 금형 layout DAO
 * @author  kim21017
 * @version $Id: MaMtlMoldLayoutDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaMtlMoldLayoutDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMtlMoldLayoutDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param loginId
     * @return maMtlMoldLayoutCommonDTO
     */
	public String[][] findEquip(MaMtlMoldLayoutCommonDTO maMtlMoldLayoutCommonDTO);
	
}