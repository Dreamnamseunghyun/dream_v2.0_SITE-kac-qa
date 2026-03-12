package enhance.ottogi.mawo.woresult.dao;

import dream.work.list.dto.MaWoResultMstrCommonDTO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;

/**
 * 작업결과-고장내역 상세 dao
 * @author  kim21017
 * @version $Id: MaWoResultFailDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoResultFailDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoResultFailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param compNo
     * @return
     */
    public MaWoResultFailDetailDTO findDetail(String wkOrId, String compNo, String lang);

    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultFailDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultFailDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int updateDetail(MaWoResultFailDetailDTO maWoResultFailDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO);
}