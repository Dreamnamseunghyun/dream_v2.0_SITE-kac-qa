package enhance.kac.bd.safety.service.spring;

import common.bean.User;
import enhance.kac.bd.safety.dao.KacBdSafetyUsrDetailDAO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrDetailDTO;
import enhance.kac.bd.safety.service.KacBdSafetyUsrDetailService;

/**
 * 안전컨설팅 - 상세 serviceimpl 
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="kacBdSafetyUsrDetailServiceTarget"
 * @spring.txbn id="kacBdSafetyUsrDetailService"
 * @spring.property name="kacBdSafetyUsrDetailDAO" ref="kacBdSafetyUsrDetailDAO"
 * 
 */
public class KacBdSafetyUsrDetailServiceImpl implements KacBdSafetyUsrDetailService
{
    
    private KacBdSafetyUsrDetailDAO kacBdSafetyUsrDetailDAO=null;
    

    public KacBdSafetyUsrDetailDAO getKacBdSafetyUsrDetailDAO()
    {
        return kacBdSafetyUsrDetailDAO;
    }

    public void setKacBdSafetyUsrDetailDAO(
            KacBdSafetyUsrDetailDAO kacBdSafetyUsrDetailDAO)
    {
        this.kacBdSafetyUsrDetailDAO = kacBdSafetyUsrDetailDAO;
    }


    public KacBdSafetyUsrDetailDTO findDetail(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user) throws Exception
    {
       
        return kacBdSafetyUsrDetailDAO.findDetail(kacBdSafetyUsrCommonDTO, user);
    }

    
    public int insertDetail(KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO, User loginUser)    throws Exception
    {
        
        return kacBdSafetyUsrDetailDAO.insertDetail(kacBdSafetyUsrDetailDTO, loginUser);
    }

    public int updateDetail(KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO, User loginUser)
            throws Exception
    {
        
        return kacBdSafetyUsrDetailDAO.updateDetail(kacBdSafetyUsrDetailDTO,loginUser);
    }

    
}
