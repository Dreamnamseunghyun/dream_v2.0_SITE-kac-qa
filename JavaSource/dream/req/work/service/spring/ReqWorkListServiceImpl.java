package dream.req.work.service.spring;

import java.util.List;

import common.bean.User;
import dream.req.work.dao.ReqWorkListDAO;
import dream.req.work.dto.ReqWorkCommonDTO;
import dream.req.work.service.ReqWorkListService;

/**
 * 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 *
 * @spring.bean id="reqWorkListServiceTarget"
 * @spring.txbn id="reqWorkListService"
 * @spring.property name="reqWorkListDAO" ref="reqWorkListDAO"
 */
public class ReqWorkListServiceImpl implements ReqWorkListService
{
    private ReqWorkListDAO reqWorkListDAO = null;

    public ReqWorkListDAO getReqWorkListDAO()
    {
        return reqWorkListDAO;
    }

    public void setReqWorkListDAO(ReqWorkListDAO reqWorkListDAO)
    {
        this.reqWorkListDAO = reqWorkListDAO;
    }

    public List findList(ReqWorkCommonDTO reqWorkCommonDTO, User user)
    {
        return reqWorkListDAO.findList(reqWorkCommonDTO,user);
    }
    public String findTotalCount(ReqWorkCommonDTO reqWorkCommonDTO, User user)
    {
        return reqWorkListDAO.findTotalCount(reqWorkCommonDTO, user);
    }
    public int deleteList(String[] deleteRows, String compNo)
    {
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + reqWorkListDAO.deleteList(id,compNo);
                result = result + reqWorkListDAO.deleteResList(id,compNo);
            }
        return result;
    }


}