package enhance.ottogi.mawo.woresult.service.spring;

import dream.work.list.dto.MaWoResultMstrCommonDTO;
import enhance.ottogi.mawo.woresult.dao.MaWoResultFailDetailDAO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;
import enhance.ottogi.mawo.woresult.service.MaWoResultFailDetailService;

/**
 * 작업결과 고장내역
 * @author kim2107
 * @version $Id: MaWoResultFailDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoResultFailDetailServiceTarget"
 * @spring.txbn id="maWoResultFailDetailService"
 * @spring.property name="maWoResultFailDetailDAO" ref="maWoResultFailDetailDAO"
 */
public class MaWoResultFailDetailServiceImpl implements MaWoResultFailDetailService
{
    private MaWoResultFailDetailDAO maWoResultFailDetailDAO = null;
    
    public MaWoResultFailDetailDAO getMaWoResultFailDetailDAO() {
		return maWoResultFailDetailDAO;
	}

	public void setMaWoResultFailDetailDAO(MaWoResultFailDetailDAO maWoResultFailDetailDAO) {
		this.maWoResultFailDetailDAO = maWoResultFailDetailDAO;
	}

	public MaWoResultFailDetailDTO findDetail(String wkOrId, String compNo, String lang)throws Exception
    {
        return maWoResultFailDetailDAO.findDetail(wkOrId, compNo, lang);
    }
    
	public int updateDetail(MaWoResultFailDetailDTO maWoResultFailDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) throws Exception
    {        
        return maWoResultFailDetailDAO.updateDetail(maWoResultFailDetailDTO, maWoResultMstrCommonDTO);
    }
}
