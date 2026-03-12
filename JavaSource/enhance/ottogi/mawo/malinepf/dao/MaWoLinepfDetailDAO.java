package enhance.ottogi.mawo.malinepf.dao;

import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDetailDTO;

/**
 * 라인작동내역 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaWoLinepfDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface MaWoLinepfDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoLinepfDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @return
     */
    public MaWoLinepfDetailDTO findDetail(MaWoLinepfCommonDTO maWoLinepfCommonDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoLinepfDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfDetailDTO
     * @return
     */
    public int updateDetail(MaWoLinepfDetailDTO maWoLinepfDetailDTO);
}