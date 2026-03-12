package dream.asset.categ.list.service;

import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgAsmbDetailDTO;

/**
 * 설비종류별 작업부위 상세
 * @author  kim210117
 * @version $Id: MaEqCtgAsmbDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface MaEqCtgAsmbDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param eqCtgAsmbId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaEqCtgAsmbDetailDTO findDetail(String eqCtgId, String eqCtgAsmbId,String compNo)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgAsmbDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgAsmbDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO) throws Exception;
}
