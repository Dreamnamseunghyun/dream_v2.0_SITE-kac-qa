package enhance.ottogi.maeq.mamstr.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dao.MaEqMstrVendorListDAO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorListDTO;
import enhance.ottogi.maeq.mamstr.service.MaEqMstrVendorListService;

/**
 * 설비거래처 목록
 * @author kim21017
 * @version $Id: MaEqMstrVendorListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrVendorListServiceTarget"
 * @spring.txbn id="maEqMstrVendorListService"
 * @spring.property name="maEqMstrVendorListDAO" ref="maEqMstrVendorListDAO"
 */
public class MaEqMstrVendorListServiceImpl implements MaEqMstrVendorListService
{
    private MaEqMstrVendorListDAO maEqMstrVendorListDAO = null;


	public List findVendorList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrVendorListDTO maEqMstrVendorListDTO, User loginUser)
    {      
        return maEqMstrVendorListDAO.findVendorList(maEqMstrCommonDTO, maEqMstrVendorListDTO, loginUser);
    }

	public MaEqMstrVendorListDAO getMaEqMstrVendorListDAO() {
		return maEqMstrVendorListDAO;
	}

	public void setMaEqMstrVendorListDAO(MaEqMstrVendorListDAO maEqMstrVendorListDAO) {
		this.maEqMstrVendorListDAO = maEqMstrVendorListDAO;
	}
	
	public int deleteVendorList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqMstrVendorListDAO.deleteVendorList(id, compNo);
            }
        
        return result;
    }
}

