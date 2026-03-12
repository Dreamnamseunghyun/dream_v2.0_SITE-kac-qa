package enhance.ottogi.mawo.malinepf.service;

import common.bean.User;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDayDetailDTO;

/**
 * 라인작동내역 일별 상세
 * @author  kim210117
 * @version $Id: MaWoLinepfDayDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface MaWoLinepfDayDetailService
{    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoLinepfDayDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfDayDetailDTO
     * @param maWoLinepfCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO, MaWoLinepfCommonDTO maWoLinepfCommonDTO) throws Exception;
    
    
	/**
	 * Find Detail
	 * @param maWoLinepfCommonDTO
	 * @param user
	 * @return
	 */
	public MaWoLinepfDayDetailDTO findDetail(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User user);

}
