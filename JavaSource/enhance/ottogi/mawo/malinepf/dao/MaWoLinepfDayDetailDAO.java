package enhance.ottogi.mawo.malinepf.dao;

import common.bean.User;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDayDetailDTO;

/**
 * 라인작동내역 일별 상세 dao
 * @author  kim21017
 * @version $Id: MaWoLinepfDayDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoLinepfDayDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoLinepfDayDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param woCraftId
     * @param compNo
     * @return
     */
	public MaWoLinepfDayDetailDTO findDetail(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User user);
    
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoLinepfDayDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfDayDetailDTO
     * @param maWoLinepfCommonDTO
     * @return
     */
    public int updateDetail(MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO, MaWoLinepfCommonDTO maWoLinepfCommonDTO);
}