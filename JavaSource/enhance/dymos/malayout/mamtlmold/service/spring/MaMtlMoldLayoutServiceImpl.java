package enhance.dymos.malayout.mamtlmold.service.spring;

import java.io.IOException;

import enhance.dymos.malayout.mamtlmold.dao.MaMtlMoldLayoutDAO;
import enhance.dymos.malayout.mamtlmold.dto.MaMtlMoldLayoutCommonDTO;
import enhance.dymos.malayout.mamtlmold.service.MaMtlMoldLayoutService;

/**
 * 금형layout serviceimpl
 * 
 * @author kim21017
 * @version $Id: MaMtlMoldLayoutServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017
 *          Exp $
 * @since 1.0
 * 
 * @spring.bean id="maMtlMoldLayoutServiceTarget"
 * @spring.txbn id="maMtlMoldLayoutService"
 * @spring.property name="maMtlMoldLayoutDAO" ref="maMtlMoldLayoutDAO"
 */
public class MaMtlMoldLayoutServiceImpl implements MaMtlMoldLayoutService {
	
	private MaMtlMoldLayoutDAO maMtlMoldLayoutDAO = null;
	
	public MaMtlMoldLayoutDAO getMaMtlMoldLayoutDAO() {
		return maMtlMoldLayoutDAO;
	}
	public void setMaMtlMoldLayoutDAO(MaMtlMoldLayoutDAO maMtlMoldLayoutDAO) {
		this.maMtlMoldLayoutDAO = maMtlMoldLayoutDAO;
	}

	public String[][] findEquip(MaMtlMoldLayoutCommonDTO maMtlMoldLayoutCommonDTO) throws IOException {
		return maMtlMoldLayoutDAO.findEquip(maMtlMoldLayoutCommonDTO);
	}

}
