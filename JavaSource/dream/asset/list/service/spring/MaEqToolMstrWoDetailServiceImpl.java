package dream.asset.list.service.spring;

import dream.asset.list.dao.MaEqToolMstrWoDetailDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoDetailDTO;
import dream.asset.list.service.MaEqToolMstrWoDetailService;

/**
 * 측정기기이력
 * @author euna0207
 * @version $Id: MaEqToolMstrWoDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 euna0207 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqToolMstrWoDetailServiceTarget"
 * @spring.txbn id="maEqToolMstrWoDetailService"
 * @spring.property name="maEqToolMstrWoDetailDAO" ref="maEqToolMstrWoDetailDAO"
 */
public class MaEqToolMstrWoDetailServiceImpl implements MaEqToolMstrWoDetailService
{
    private MaEqToolMstrWoDetailDAO maEqToolMstrWoDetailDAO = null;
    
    public MaEqToolMstrWoDetailDAO getMaEqToolMstrWoDetailDAO() {
		return maEqToolMstrWoDetailDAO;
	}

	public void setMaEqToolMstrWoDetailDAO(MaEqToolMstrWoDetailDAO maEqToolMstrWoDetailDAO) {
		this.maEqToolMstrWoDetailDAO = maEqToolMstrWoDetailDAO;
	}

	public MaEqToolMstrWoDetailDTO findDetail(String equipId, String compNo, String eqtoolhistId)throws Exception
    {
        return maEqToolMstrWoDetailDAO.findDetail(equipId, compNo, eqtoolhistId);
    }
    
	public int updateDetail(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqToolMstrWoDetailDAO.updateDetail(maEqToolMstrWoDetailDTO, maEqMstrCommonDTO);
    }
	public int insertDetail(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqToolMstrWoDetailDAO.insertDetail( maEqToolMstrWoDetailDTO, maEqMstrCommonDTO);
    }
}
