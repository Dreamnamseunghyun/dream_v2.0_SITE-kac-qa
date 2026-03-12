package dream.asset.list.service;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoDetailDTO;

/**
 * 측정기기이력 상세
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoDetailService.java,v 1.0 2015/12/04 09:08:29 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqToolMstrWoDetailService
{    
    /**
     * detail find
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaEqToolMstrWoDetailDTO findDetail(String equipId, String compNo, String eqtoolhistId)throws Exception;
    /**
     * detail update
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrWoDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
    /**
     * detail insert
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrWoDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
}
