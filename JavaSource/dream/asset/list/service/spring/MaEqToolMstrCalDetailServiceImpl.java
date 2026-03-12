package dream.asset.list.service.spring;

import dream.asset.list.dao.MaEqToolMstrCalDetailDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalDetailDTO;
import dream.asset.list.service.MaEqToolMstrCalDetailService;

/**
 * 검교정 이력등록
 * @author euna0207
 * @version $Id: MaEqToolMstrCalDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 euna0207 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqToolMstrCalDetailServiceTarget"
 * @spring.txbn id="maEqToolMstrCalDetailService"
 * @spring.property name="maEqToolMstrCalDetailDAO" ref="maEqToolMstrCalDetailDAO"
 */
public class MaEqToolMstrCalDetailServiceImpl implements MaEqToolMstrCalDetailService
{
    private MaEqToolMstrCalDetailDAO maEqToolMstrCalDetailDAO = null;
    
    public MaEqToolMstrCalDetailDAO getMaEqToolMstrCalDetailDAO() {
		return maEqToolMstrCalDetailDAO;
	}

	public void setMaEqToolMstrCalDetailDAO(MaEqToolMstrCalDetailDAO maEqToolMstrCalDetailDAO) {
		this.maEqToolMstrCalDetailDAO = maEqToolMstrCalDetailDAO;
	}

	public MaEqToolMstrCalDetailDTO findDetail(String equipId, String compNo, String eqtoolhist_id)throws Exception
    {
        return maEqToolMstrCalDetailDAO.findDetail(equipId, compNo, eqtoolhist_id);
    }
    
	public int updateDetail(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqToolMstrCalDetailDAO.updateDetail(maEqToolMstrCalDetailDTO, maEqMstrCommonDTO);
    }
	public int insertDetail(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqToolMstrCalDetailDAO.insertDetail( maEqToolMstrCalDetailDTO, maEqMstrCommonDTO);
    }
}
