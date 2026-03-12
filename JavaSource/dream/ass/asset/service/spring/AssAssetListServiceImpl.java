package dream.ass.asset.service.spring;

import java.util.List;

import common.bean.User;
import dream.ass.asset.dao.AssAssetListDAO;
import dream.ass.asset.dto.AssAssetCommonDTO;
import dream.ass.asset.service.AssAssetListService;

/**
 * AssAsset Page - List Service implements
 * @author youngjoo38
 * @version $Id: AssAssetListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="assAssetListServiceTarget"
 * @spring.txbn id="assAssetListService"
 * @spring.property name="assAssetListDAO" ref="assAssetListDAO"
 */
public class AssAssetListServiceImpl implements AssAssetListService
{
    private AssAssetListDAO assAssetListDAO = null;

    public List findList(AssAssetCommonDTO assAssetCommonDTO, User user) throws Exception
    {      
        return assAssetListDAO.findList(assAssetCommonDTO,user);
    }

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + assAssetListDAO.deleteList(id, user);
            }
        return result;
    }

    public AssAssetListDAO getAssAssetListDAO() {
        return assAssetListDAO;
    }

    public void setAssAssetListDAO(AssAssetListDAO assAssetListDAO) {
        this.assAssetListDAO = assAssetListDAO;
    }    
    
    public String findTotalCount(AssAssetCommonDTO assAssetCommonDTO,User user)  throws Exception
    {
        return assAssetListDAO.findTotalCount(assAssetCommonDTO, user);
    }
}
