package dream.asset.list.service.spring;

import dream.asset.list.dao.MaEqMstrAsmbDetailDAO;
import dream.asset.list.dto.MaEqMstrAsmbDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.service.MaEqMstrAsmbDetailService;

/**
 * 설비부위
 * @author kim2107
 * @version $Id: MaEqMstrAsmbDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrAsmbDetailServiceTarget"
 * @spring.txbn id="maEqMstrAsmbDetailService"
 * @spring.property name="maEqMstrAsmbDetailDAO" ref="maEqMstrAsmbDetailDAO"
 */
public class MaEqMstrAsmbDetailServiceImpl implements MaEqMstrAsmbDetailService
{
    private MaEqMstrAsmbDetailDAO maEqMstrAsmbDetailDAO = null;
    
    public MaEqMstrAsmbDetailDAO getMaEqMstrAsmbDetailDAO() {
		return maEqMstrAsmbDetailDAO;
	}

	public void setMaEqMstrAsmbDetailDAO(MaEqMstrAsmbDetailDAO maEqMstrAsmbDetailDAO) {
		this.maEqMstrAsmbDetailDAO = maEqMstrAsmbDetailDAO;
	}

	public MaEqMstrAsmbDetailDTO findDetail(String equipId, String eqAsmbId, String compNo)throws Exception
    {
        return maEqMstrAsmbDetailDAO.findDetail(equipId, eqAsmbId, compNo);
    }
    
	public int updateDetail(MaEqMstrAsmbDetailDTO maEqMstrAsmbDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqMstrAsmbDetailDAO.updateDetail(maEqMstrAsmbDetailDTO, maEqMstrCommonDTO);
    }
	public int insertDetail(MaEqMstrAsmbDetailDTO maEqMstrAsmbDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqMstrAsmbDetailDAO.insertDetail( maEqMstrAsmbDetailDTO, maEqMstrCommonDTO);
    }
}
