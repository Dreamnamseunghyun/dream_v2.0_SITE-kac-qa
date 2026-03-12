package enhance.ottogi.mawo.woresult.service;

import dream.work.list.dto.MaWoResultMstrCommonDTO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;

/**
 * 작업결과 고장내역 상세
 * @author  kim210117
 * @version $Id: MaWoResultFailDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface MaWoResultFailDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoResultFailDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaWoResultFailDetailDTO findDetail(String wkOrId,String compNo, String lang)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultFailDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultFailDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaWoResultFailDetailDTO maWoResultFailDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) throws Exception;
}
