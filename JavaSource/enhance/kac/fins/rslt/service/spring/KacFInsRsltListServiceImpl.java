package enhance.kac.fins.rslt.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.fins.rslt.dao.KacFInsRsltListDAO;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltListDTO;
import enhance.kac.fins.rslt.service.KacFInsRsltListService;

/**
 * 비행검사결과 - 목록 serviceimpl
 * @author gnhan
 * @version $Id: KacFInsRsltListServiceImpl.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since 1.0
 * 
 * @spring.bean id="kacFInsRsltListServiceTarget"
 * @spring.txbn id="kacFInsRsltListService"
 * @spring.property name="kacFInsRsltListDAO" ref="kacFInsRsltListDAO"
 */
public class KacFInsRsltListServiceImpl implements KacFInsRsltListService
{
    private KacFInsRsltListDAO kacFInsRsltListDAO = null;

    public KacFInsRsltListDAO getKacFInsRsltListDAO()
    {
        return kacFInsRsltListDAO;
    }

    public void setKacFInsRsltListDAO(KacFInsRsltListDAO kacFInsRsltListDAO)
    {
        this.kacFInsRsltListDAO = kacFInsRsltListDAO;
    }

    @Override
    public List findList(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    {
        return kacFInsRsltListDAO.findList(kacFInsRsltCommonDTO,user);
    }
    
    public String findTotalCount(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    {
        return kacFInsRsltListDAO.findTotalCount(kacFInsRsltCommonDTO, user);
    }
    
    public int updateDetail(KacFInsRsltListDTO kacFInsRsltListDTO, User user) throws Exception
    {        
        return kacFInsRsltListDAO.updateDetail(kacFInsRsltListDTO, user);
    }

    @Override
    public void saveList(List<Map> gridList, User user) throws Exception
    {
        KacFInsRsltListDTO kacFInsRsltListDTO = null;
        
        for (Map map : gridList) {
            kacFInsRsltListDTO = (KacFInsRsltListDTO)CommonUtil.makeDTO(map, KacFInsRsltListDTO.class);
            
            switch (kacFInsRsltListDTO.getNativeeditor())
            {
                case "inserted":
                    break;
                case "updated" : updateDetail(kacFInsRsltListDTO, user);
                    break;
                case "deleted": 
                    break;
            }
        }
    }
}
