package dream.part.rpt.mawopthist.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.rpt.mawopthist.dao.MaWoPtHistDateListDAO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.service.MaWoPtHistDateListService;

/**
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maWoPtHistDateListServiceTarget"
 * @spring.txbn id="maWoPtHistDateListService"
 * @spring.property name="maWoPtHistDateListDAO" ref="maWoPtHistDateListDAO"
 */
public class MaWoPtHistDateListServiceImpl implements MaWoPtHistDateListService
{
    private MaWoPtHistDateListDAO maWoPtHistDateListDAO = null;

    public MaWoPtHistDateListDAO getMaWoPtHistDateListDAO()
    {
        return maWoPtHistDateListDAO;
    }

    public void setMaWoPtHistDateListDAO(
            MaWoPtHistDateListDAO maWoPtHistDateListDAO)
    {
        this.maWoPtHistDateListDAO = maWoPtHistDateListDAO;
    }

	public List findList(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser)
    {      
        return maWoPtHistDateListDAO.findList(maWoPtHistCommonDTO, loginUser);
    }

    public String findTotalCount(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user)
    {
        return maWoPtHistDateListDAO.findTotalCount(maWoPtHistCommonDTO, user);
    }
}
