package enhance.ottogi.maeq.mamstr.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorListDTO;

/**
 * 설비거래처 목록
 * @author  kim21017
 * @version $Id: MaEqMstrVendorListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqMstrVendorListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaEqMstrVendorListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrVendorListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findVendorList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrVendorListDTO maEqMstrVendorListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: MaEqMstrVendorListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteVendorList(String[] deleteRows, String compNo) throws Exception;

}
