package enhance.ottogi.maeq.mamstr.dao;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorDetailDTO;

/**
 * 설비거래처 상세 dao
 * @author  kim21017
 * @version $Id: MaEqMstrVendorDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqMstrVendorDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqVendorId
     * @param compNo
     * @return
     */
    public MaEqMstrVendorDetailDTO findDetail(String equipId, String eqVendorId, String compNo);
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrVendorDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrVendorDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
}