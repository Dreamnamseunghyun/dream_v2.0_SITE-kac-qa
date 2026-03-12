package dream.asset.categ.list.dao;

import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgPartDetailDTO;

/**
 * 설비종류별 부품 상세 dao
 * @author  kim21017
 * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqCtgPartDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param eqCtgPartId
     * @param compNo
     * @return
     */
    public MaEqCtgPartDetailDTO findDetail(String eqCtgId, String eqCtgPartId, String compNo);
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int updateDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int insertDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO);
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCtgPartDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgPartDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int updateEqAsmbDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO);
}