package dream.asset.categ.list.service;

import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgPartDetailDTO;

/**
 * 설비종류별 부품 상세
 * @author  kim210117
 * @version $Id: MaEqCtgPartDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface MaEqCtgPartDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param eqCtgPartId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaEqCtgPartDetailDTO findDetail(String eqCtgId, String eqCtgPartId,String compNo)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO) throws Exception;
}
