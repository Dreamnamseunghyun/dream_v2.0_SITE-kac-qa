package enhance.kac.fins.rslt.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.fins.rslt.dao.KacFInsRsltInputListDAO;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputListDTO;
import enhance.kac.fins.rslt.service.KacFInsRsltInputListService;

/**
 * 비행검사결과입력 - 목록 serviceimpl
 * @author gnhan
 * @version $Id: KacFInsRsltInputListServiceImpl.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since 1.0
 * 
 * @spring.bean id="kacFInsRsltInputListServiceTarget"
 * @spring.txbn id="kacFInsRsltInputListService"
 * @spring.property name="kacFInsRsltInputListDAO" ref="kacFInsRsltInputListDAO"
 */
public class KacFInsRsltInputListServiceImpl implements KacFInsRsltInputListService
{
    private KacFInsRsltInputListDAO kacFInsRsltInputListDAO = null;

    public KacFInsRsltInputListDAO getKacFInsRsltInputListDAO()
    {
        return kacFInsRsltInputListDAO;
    }

    public void setKacFInsRsltInputListDAO(
            KacFInsRsltInputListDAO kacFInsRsltInputListDAO)
    {
        this.kacFInsRsltInputListDAO = kacFInsRsltInputListDAO;
    }

    @Override
    public List findList(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user)
    {
        return kacFInsRsltInputListDAO.findList(kacFInsRsltInputListDTO,user);
    }
    
    public String findTotalCount(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user)
    {
        return kacFInsRsltInputListDAO.findTotalCount(kacFInsRsltInputListDTO, user);
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + kacFInsRsltInputListDAO.deleteList(id, compNo);
                result = result + kacFInsRsltInputListDAO.deleteDtlList(id, compNo);
            }
        
        return result;
    }
}
