package enhance.ottogi.maeq.mamstr.service.spring;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dao.MaEqMstrVendorDetailDAO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorDetailDTO;
import enhance.ottogi.maeq.mamstr.service.MaEqMstrVendorDetailService;

/**
 * 설비거래처
 * @author kim2107
 * @version $Id: MaEqMstrVendorDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrVendorDetailServiceTarget"
 * @spring.txbn id="maEqMstrVendorDetailService"
 * @spring.property name="maEqMstrVendorDetailDAO" ref="maEqMstrVendorDetailDAO"
 */
public class MaEqMstrVendorDetailServiceImpl implements MaEqMstrVendorDetailService
{
    private MaEqMstrVendorDetailDAO maEqMstrVendorDetailDAO = null;
    
    public MaEqMstrVendorDetailDAO getMaEqMstrVendorDetailDAO() {
		return maEqMstrVendorDetailDAO;
	}

	public void setMaEqMstrVendorDetailDAO(MaEqMstrVendorDetailDAO maEqMstrVendorDetailDAO) {
		this.maEqMstrVendorDetailDAO = maEqMstrVendorDetailDAO;
	}

	public MaEqMstrVendorDetailDTO findDetail(String equipId, String eqVendorId, String compNo)throws Exception
    {
        return maEqMstrVendorDetailDAO.findDetail(equipId, eqVendorId, compNo);
    }
    
	public int updateDetail(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqMstrVendorDetailDAO.updateDetail(maEqMstrVendorDetailDTO, maEqMstrCommonDTO);
    }
	public int insertDetail(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqMstrVendorDetailDAO.insertDetail( maEqMstrVendorDetailDTO, maEqMstrCommonDTO);
    }
}
