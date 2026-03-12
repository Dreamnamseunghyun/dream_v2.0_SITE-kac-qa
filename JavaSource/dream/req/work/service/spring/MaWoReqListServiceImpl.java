package dream.req.work.service.spring;

import java.util.List;

import common.bean.User;
import dream.req.work.dao.MaWoReqListDAO;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.service.MaWoReqListService;

/**
 * 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoReqListServiceTarget"
 * @spring.txbn id="maWoReqListService"
 * @spring.property name="maWoReqListDAO" ref="maWoReqListDAO"
 */
public class MaWoReqListServiceImpl implements MaWoReqListService
{
    private MaWoReqListDAO maWoReqListDAO = null;

    public MaWoReqListDAO getMaWoReqListDAO() 
    {
        return maWoReqListDAO;
    }

    public void setMaWoReqListDAO(MaWoReqListDAO maWoReqListDAO) 
    {
        this.maWoReqListDAO = maWoReqListDAO;
    }
    public String findTotalCount(MaWoReqCommonDTO maWoReqCommonDTO, User user)
    {
        return maWoReqListDAO.findTotalCount(maWoReqCommonDTO, user);
    }
    public List findList(MaWoReqCommonDTO maWoReqCommonDTO, User user)
    {      
        return maWoReqListDAO.findList(maWoReqCommonDTO,user);
    }

    public int deleteList(String[] deleteRows, String compNo)
    {
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoReqListDAO.deleteList(id,compNo);
                result = result + maWoReqListDAO.deleteResList(id,compNo);
            }
        return result;
    }


}