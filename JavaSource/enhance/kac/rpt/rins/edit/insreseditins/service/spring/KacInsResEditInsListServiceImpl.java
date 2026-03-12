package enhance.kac.rpt.rins.edit.insreseditins.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.rpt.rins.edit.insreseditins.dao.KacInsResEditInsListDAO;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;
import enhance.kac.rpt.rins.edit.insreseditins.service.KacInsResEditInsListService;

/**
 * 
 * @spring.bean id="kacInsResEditInsListServiceTarget"
 * @spring.txbn id="kacInsResEditInsListService"
 * @spring.property name="kacInsResEditInsListDAO" ref="kacInsResEditInsListDAO"
 */
public class KacInsResEditInsListServiceImpl implements KacInsResEditInsListService
{
    private KacInsResEditInsListDAO kacInsResEditInsListDAO = null;
    
	public KacInsResEditInsListDAO getKacInsResEditInsListDAO() {
		return kacInsResEditInsListDAO;
	}
	public void setKacInsResEditInsListDAO(KacInsResEditInsListDAO kacInsResEditInsListDAO) {
		this.kacInsResEditInsListDAO = kacInsResEditInsListDAO;
	}

	public List findList(InsResEditInsListDTO insResEditInsListDTO, User user)
    {      
        return kacInsResEditInsListDAO.findList(insResEditInsListDTO,user);
    }
	
	public String findTotalCount(InsResEditInsListDTO insResEditInsListDTO, User user)
    {
        return kacInsResEditInsListDAO.findTotalCount(insResEditInsListDTO, user);
    }
	
    @Override
    public InsResEditInsListDTO findDetail(InsResEditInsListDTO insResEditInsListDTO, User user)
    {
        return kacInsResEditInsListDAO.findDetail(insResEditInsListDTO, user);
    }

    @Override
    public int updateDetail(InsResEditInsListDTO insResEditInsListDTO, User user)
    {
        return kacInsResEditInsListDAO.updateDetail(insResEditInsListDTO, user);
    }

}

