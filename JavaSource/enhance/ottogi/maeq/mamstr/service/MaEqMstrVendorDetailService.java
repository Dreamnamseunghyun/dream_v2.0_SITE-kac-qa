package enhance.ottogi.maeq.mamstr.service;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorDetailDTO;

/**
 * 설비거래처 상세
 * @author  kim210117
 * @version $Id: MaEqMstrVendorDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface MaEqMstrVendorDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqVendorId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaEqMstrVendorDetailDTO findDetail(String equipId, String eqVendorId,String compNo)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrVendorDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrVendorDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrVendorDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
}
