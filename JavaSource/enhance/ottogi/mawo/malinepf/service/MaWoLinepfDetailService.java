package enhance.ottogi.mawo.malinepf.service;

import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDetailDTO;

/**
 * 라인작동내역 - 상세 service
 * 
 * @author kim21017
 * @version $Id: MaWoLinepfDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface MaWoLinepfDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoLinepfDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @return
     * @throws Exception
     */
    public MaWoLinepfDetailDTO findDetail(MaWoLinepfCommonDTO maWoLinepfCommonDTO)throws Exception;
   
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoLinepfDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaWoLinepfDetailDTO maWoLinepfDetailDTO) throws Exception;

}
