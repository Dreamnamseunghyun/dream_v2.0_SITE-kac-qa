package dream.pers.priv.info.service.spring;

import dream.pers.priv.info.dao.MaChangePwDAO;
import dream.pers.priv.info.dto.MaChangePwDTO;
import dream.pers.priv.info.service.MaChangePwService;

/**
 * 비밀번호변경
 * @author kim2107
 * @version $Id: MaChangePwServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maChangePwServiceTarget"
 * @spring.txbn id="maChangePwService"
 * @spring.property name="maChangePwDAO" ref="maChangePwDAO"
 */
public class MaChangePwServiceImpl implements MaChangePwService
{
    private MaChangePwDAO maChangePwDAO = null;
    
    public MaChangePwDAO getMaChangePwDAO() {
		return maChangePwDAO;
	}

	public void setMaChangePwDAO(MaChangePwDAO maChangePwDAO) {
		this.maChangePwDAO = maChangePwDAO;
	}

	public MaChangePwDTO findDetail(MaChangePwDTO maChangePwDTO)throws Exception
    {
        return maChangePwDAO.findDetail(maChangePwDTO);
    }
    
	public int updateDetail(MaChangePwDTO maChangePwDTO) throws Exception
    {        
        return maChangePwDAO.updateDetail(maChangePwDTO);
    }
}
