package enhance.ottogi.maeq.mamstr.service.spring;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dao.MaEqNotesAppDetailDAO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppDetailDTO;
import enhance.ottogi.maeq.mamstr.service.MaEqNotesAppDetailService;

/**
 * 설비기안
 * @author kim2107
 * @version $Id: MaEqNotesAppDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqNotesAppDetailServiceTarget"
 * @spring.txbn id="maEqNotesAppDetailService"
 * @spring.property name="maEqNotesAppDetailDAO" ref="maEqNotesAppDetailDAO"
 */
public class MaEqNotesAppDetailServiceImpl implements MaEqNotesAppDetailService
{
    private MaEqNotesAppDetailDAO maEqNotesAppDetailDAO = null;
    
    public MaEqNotesAppDetailDAO getMaEqNotesAppDetailDAO() {
		return maEqNotesAppDetailDAO;
	}

	public void setMaEqNotesAppDetailDAO(MaEqNotesAppDetailDAO maEqNotesAppDetailDAO) {
		this.maEqNotesAppDetailDAO = maEqNotesAppDetailDAO;
	}

	public MaEqNotesAppDetailDTO findDetail(String equipId, String eqAppListId, String compNo)throws Exception
    {
        return maEqNotesAppDetailDAO.findDetail(equipId, eqAppListId, compNo);
    }
    
	public int updateDetail(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqNotesAppDetailDAO.updateDetail(maEqNotesAppDetailDTO, maEqMstrCommonDTO);
    }
	public int insertDetail(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception
    {        
        return maEqNotesAppDetailDAO.insertDetail( maEqNotesAppDetailDTO, maEqMstrCommonDTO);
    }
}
