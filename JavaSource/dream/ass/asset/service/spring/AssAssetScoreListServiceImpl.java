package dream.ass.asset.service.spring;

import java.util.List;

import common.bean.User;
import dream.ass.asset.dao.AssAssetScoreListDAO;
import dream.ass.asset.dto.AssAssetCommonDTO;
import dream.ass.asset.dto.AssAssetScoreListDTO;
import dream.ass.asset.service.AssAssetScoreListService;

/**
 * AssAssetScore Page - List Service implements
 * @author youngjoo38
 * @version $Id: AssAssetScoreListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="assAssetScoreListServiceTarget"
 * @spring.txbn id="assAssetScoreListService"
 * @spring.property name="assAssetScoreListDAO" ref="assAssetScoreListDAO"
 */
public class AssAssetScoreListServiceImpl implements AssAssetScoreListService
{
    private AssAssetScoreListDAO assAssetScoreListDAO = null;

    public List findList(AssAssetCommonDTO assAssetCommonDTO, AssAssetScoreListDTO assAssetScoreListDTO, User user) throws Exception
    {      
        return assAssetScoreListDAO.findList(assAssetCommonDTO,assAssetScoreListDTO,user);
    }

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + assAssetScoreListDAO.deleteList(id, user);
            }
        return result;
    }

    public AssAssetScoreListDAO getAssAssetScoreListDAO() {
        return assAssetScoreListDAO;
    }

    public void setAssAssetScoreListDAO(AssAssetScoreListDAO assAssetScoreListDAO) {
        this.assAssetScoreListDAO = assAssetScoreListDAO;
    }    
    
    public String findTotalCount(AssAssetCommonDTO assAssetCommonDTO, AssAssetScoreListDTO assAssetScoreListDTO, User user)  throws Exception
    {
        return assAssetScoreListDAO.findTotalCount(assAssetCommonDTO, assAssetScoreListDTO, user);
    }
}
