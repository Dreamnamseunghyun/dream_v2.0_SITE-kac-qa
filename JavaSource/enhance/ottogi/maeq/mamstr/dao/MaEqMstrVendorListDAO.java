package enhance.ottogi.maeq.mamstr.dao;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorListDTO;

/**
 * 설비거래처 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrVendorListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqMstrVendorListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrVendorListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrVendorListDTO
     * @param loginUser
     * @return List
     */
    public List findVendorList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrVendorListDTO maEqMstrVendorListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrVendorListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteVendorList(String id, String compNo);
    
}