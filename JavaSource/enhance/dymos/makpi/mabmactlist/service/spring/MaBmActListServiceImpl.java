package enhance.dymos.makpi.mabmactlist.service.spring;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mabmactlist.dao.MaBmActListDAO;
import enhance.dymos.makpi.mabmactlist.dto.MaBmActListDTO;
import enhance.dymos.makpi.mabmactlist.service.MaBmActListService;

/**
 * 고장조치작업serviceimpl
 * @author kim21017
 * @version $Id: MaBmActListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maBmActListServiceTarget"
 * @spring.txbn id="maBmActListService"
 * @spring.property name="maBmActListDAO" ref="maBmActListDAO"
 */
public class MaBmActListServiceImpl implements MaBmActListService
{
    private MaBmActListDAO maBmActListDAO = null;

    public MaBmActListDAO getMaBmActListDAO() {
		return maBmActListDAO;
	}

	public void setMaBmActListDAO(MaBmActListDAO maBmActListDAO) {
		this.maBmActListDAO = maBmActListDAO;
	}
	
	public List findBmActList(MaBmActListDTO maBmActListDTO, User user)
    {      
        return maBmActListDAO.findBmActList(maBmActListDTO, user);
    }
}