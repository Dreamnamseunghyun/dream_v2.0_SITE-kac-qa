package dream.part.rpt.mawopthist.service.spring;

import java.util.List;

import common.bean.User;
import common.util.CommonUtil;
import dream.part.rpt.mawopthist.dao.MaWoPtHistListDAO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.form.MaWoPtHistListForm;
import dream.part.rpt.mawopthist.service.MaWoPtHistListService;

/**
 * 부품사용이력 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maWoPtHistListServiceTarget"
 * @spring.txbn id="maWoPtHistListService"
 * @spring.property name="maWoPtHistListDAO" ref="maWoPtHistListDAO"
 */
public class MaWoPtHistListServiceImpl implements MaWoPtHistListService
{
    private MaWoPtHistListDAO maWoPtHistListDAO = null;

    public MaWoPtHistListDAO getMaWoPtHistListDAO() 
    {
		return maWoPtHistListDAO;
	}

	public void setMaWoPtHistListDAO(MaWoPtHistListDAO maWoPtHistListDAO) 
	{
		this.maWoPtHistListDAO = maWoPtHistListDAO;
	}

	public List findList(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser)
    {      
        return maWoPtHistListDAO.findList(maWoPtHistCommonDTO, loginUser);
    }

    public String findTotalCount(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user)
    {
        return maWoPtHistListDAO.findTotalCount(maWoPtHistCommonDTO, user);
    }
	
	public int reqPtBuy(MaWoPtHistListForm maWoPtHistListForm, User loginUser) throws Exception
	{
        String[] partIds = maWoPtHistListForm.getDeleteRows();
        String[] issueQtys = maWoPtHistListForm.getDeleteRowsExt();
        //totalprice는 추후에 사용할지 결정해야함. 현재 구매요청은 단가가 들어가도록 되어 있음.
        //String[] totPrices = maWoPtHistListForm.getDeleteRowsExt1();
        
        String ptprlistId = maWoPtHistListDAO.getNextSequence("SQAPTPRLIST_ID");
        int result = 0;
        result += maWoPtHistListDAO.reqHdrPtBuy(ptprlistId, loginUser);
        for(int i = 0; partIds.length > i ; i++)
        {
            result = result + maWoPtHistListDAO.reqDtlPtBuy(ptprlistId, partIds[i], issueQtys[i], loginUser);
        }
        
        return result;
    }
}
