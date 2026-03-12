package enhance.dymos.malayout.mamold.service.spring;

import java.io.IOException;

import enhance.dymos.malayout.mamold.dao.MaMoldLayoutDAO;
import enhance.dymos.malayout.mamold.dto.MaMoldLayoutCommonDTO;
import enhance.dymos.malayout.mamold.service.MaMoldLayoutService;

/**
 * 금형layout serviceimpl
 * 
 * @author kim21017
 * @version $Id: MaMoldLayoutServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017
 *          Exp $
 * @since 1.0
 * 
 * @spring.bean id="maMoldLayoutServiceTarget"
 * @spring.txbn id="maMoldLayoutService"
 * @spring.property name="maMoldLayoutDAO" ref="maMoldLayoutDAO"
 */
public class MaMoldLayoutServiceImpl implements MaMoldLayoutService {
	
	private MaMoldLayoutDAO maMoldLayoutDAO = null;
	
	public MaMoldLayoutDAO getMaMoldLayoutDAO() {
		return maMoldLayoutDAO;
	}
	public void setMaMoldLayoutDAO(MaMoldLayoutDAO maMoldLayoutDAO) {
		this.maMoldLayoutDAO = maMoldLayoutDAO;
	}

	public String[][] findEquip(MaMoldLayoutCommonDTO maMoldLayoutCommonDTO) throws IOException {
		return maMoldLayoutDAO.findEquip(maMoldLayoutCommonDTO);
	}

}
