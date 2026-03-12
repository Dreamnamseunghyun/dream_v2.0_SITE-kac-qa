package enhance.kac.bd.safety.service.spring;

import common.bean.User;
import enhance.kac.bd.safety.dao.KacBdSafetyDetailDAO;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyDetailDTO;
import enhance.kac.bd.safety.service.KacBdSafetyDetailService;

/**
 * 안전컨설팅 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="kacBdSafetyDetailServiceTarget"
 * @spring.txbn id="kacBdSafetyDetailService"
 * @spring.property name="kacBdSafetyDetailDAO" ref="kacBdSafetyDetailDAO"
 * 
 */
public class KacBdSafetyDetailServiceImpl implements KacBdSafetyDetailService
{
    
    private KacBdSafetyDetailDAO kacBdSafetyDetailDAO = null;
    
    public KacBdSafetyDetailDAO getKacBdSafetyDetailDAO()
    {
        return kacBdSafetyDetailDAO;
    }

    public void setKacBdSafetyDetailDAO(KacBdSafetyDetailDAO kacBdSafetyDetailDAO)
    {
        this.kacBdSafetyDetailDAO = kacBdSafetyDetailDAO;
    }

    @Override
    public KacBdSafetyDetailDTO findDetail(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user) throws Exception
    {
       
        return kacBdSafetyDetailDAO.findDetail(kacBdSafetyCommonDTO, user);
    }

    @Override
    public int insertDetail(KacBdSafetyDetailDTO kacBdSafetyDetailDTO, User loginUser)
            throws Exception
    {
        
        return kacBdSafetyDetailDAO.insertDetail(kacBdSafetyDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(KacBdSafetyDetailDTO kacBdSafetyDetailDTO, User loginUser)
            throws Exception
    {
        
        return kacBdSafetyDetailDAO.updateDetail(kacBdSafetyDetailDTO,loginUser);
    }

}
