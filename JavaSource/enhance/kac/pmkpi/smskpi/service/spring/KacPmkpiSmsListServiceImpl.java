package enhance.kac.pmkpi.smskpi.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.pmkpi.smskpi.dao.KacPmkpiSmsListDAO;
import enhance.kac.pmkpi.smskpi.dto.KacPmkpiSmsCommonDTO;
import enhance.kac.pmkpi.smskpi.service.KacPmkpiSmsListService;

/**
 * SMSKPI - List serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="kacPmkpiSmsListServiceTarget"
 * @spring.txbn id="kacPmkpiSmsListService"
 * @spring.property name="kacPmkpiSmsListDAO" ref="kacPmkpiSmsListDAO"
 */
public class KacPmkpiSmsListServiceImpl implements KacPmkpiSmsListService
{
    private KacPmkpiSmsListDAO kacPmkpiSmsListDAO = null;
    //private KacPmkpiSmsDetailDAO maBdPointDetailDAO = null;

    public KacPmkpiSmsListDAO getKacPmkpiSmsListDAO() 
    {
        return kacPmkpiSmsListDAO;
    }

    public void setKacPmkpiSmsListDAO(KacPmkpiSmsListDAO kacPmkpiSmsListDAO) 
    {
        this.kacPmkpiSmsListDAO = kacPmkpiSmsListDAO;
    }

    public List findList(KacPmkpiSmsCommonDTO kacPmkpiSmsCommonDTO, User user)
    {      
        return kacPmkpiSmsListDAO.findList(kacPmkpiSmsCommonDTO, user);
    }


}