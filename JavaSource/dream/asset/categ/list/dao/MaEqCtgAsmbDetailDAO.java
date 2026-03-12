package dream.asset.categ.list.dao;


import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgAsmbDetailDTO;

/**
 * 설비종류별 작업부위 상세 dao
 * @author  kim21017
 * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqCtgAsmbDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param eqCtgAsmbId
     * @param compNo
     * @return
     */
    public MaEqCtgAsmbDetailDTO findDetail(String eqCtgId, String eqCtgAsmbId, String compNo);
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgAsmbDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int updateDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO);
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgAsmbDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int updateEqAsmbDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCtgAsmbDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCtgAsmbDetailDTO
     * @param maEqCatalogCommonDTO
     * @return
     */
    public int insertDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO);
}