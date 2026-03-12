package enhance.kac.fins.rslt.service.spring;

import common.bean.User;
import enhance.kac.fins.rslt.dao.KacFInsRsltInputDetailDAO;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputDetailDTO;
import enhance.kac.fins.rslt.service.KacFInsRsltInputDetailService;

/**
 * 비행검사결과입력 - 상세 serviceimpl
 * @author gnhan
 * @version $Id: KacFInsRsltInputDetailServiceImpl.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since 1.0
 * 
 * @spring.bean id="kacFInsRsltInputDetailServiceTarget"
 * @spring.txbn id="kacFInsRsltInputDetailService"
 * @spring.property name="kacFInsRsltInputDetailDAO" ref="kacFInsRsltInputDetailDAO"
 */
public class KacFInsRsltInputDetailServiceImpl implements KacFInsRsltInputDetailService
{
    private KacFInsRsltInputDetailDAO kacFInsRsltInputDetailDAO = null;
    
    public KacFInsRsltInputDetailDAO getKacFInsRsltInputDetailDAO()
    {
        return kacFInsRsltInputDetailDAO;
    }

    public void setKacFInsRsltInputDetailDAO(
            KacFInsRsltInputDetailDAO kacFInsRsltInputDetailDAO)
    {
        this.kacFInsRsltInputDetailDAO = kacFInsRsltInputDetailDAO;
    }

    public KacFInsRsltInputDetailDTO findDetail(KacFInsRsltCommonDTO kacFInsRsltCommonDTO,User user)throws Exception
    {
        return kacFInsRsltInputDetailDAO.findDetail(kacFInsRsltCommonDTO, user);
    }
    
    public int insertDetail(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user) throws Exception
    {
        int resultCnt = 0;
        
        resultCnt = kacFInsRsltInputDetailDAO.insertDetail(kacFInsRsltInputDetailDTO, user);
        
        kacFInsRsltInputDetailDAO.insertFlyinsType(kacFInsRsltInputDetailDTO, user);
        
        return resultCnt;
    }
    
    public int insertFlyinsType(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user) throws Exception
    {        
        return kacFInsRsltInputDetailDAO.insertFlyinsType(kacFInsRsltInputDetailDTO, user);
    }
    
    public int updateDetail(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user) throws Exception
    {        
        return kacFInsRsltInputDetailDAO.updateDetail(kacFInsRsltInputDetailDTO, user);
    }
}
