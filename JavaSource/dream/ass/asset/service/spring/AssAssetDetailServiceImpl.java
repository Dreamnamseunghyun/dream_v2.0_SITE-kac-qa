package dream.ass.asset.service.spring;

import common.bean.User;
import dream.ass.asset.dao.AssAssetDetailDAO;
import dream.ass.asset.dto.AssAssetCommonDTO;
import dream.ass.asset.dto.AssAssetDetailDTO;
import dream.ass.asset.service.AssAssetDetailService;

/**
 * AssAsset Page - Detail Service implements
 * @author youngjoo38
 * @version $Id: AssAssetDetailServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="assAssetDetailServiceTarget"
 * @spring.txbn id="assAssetDetailService"
 * @spring.property name="assAssetDetailDAO" ref="assAssetDetailDAO"
 */
public class AssAssetDetailServiceImpl implements AssAssetDetailService
{
    private AssAssetDetailDAO assAssetDetailDAO = null;
    
    public AssAssetDetailDTO findDetail(AssAssetCommonDTO assAssetCommonDTO, User user) throws Exception
    {
        return assAssetDetailDAO.findDetail(assAssetCommonDTO, user);
    }
    
    public int insertDetail(AssAssetDetailDTO assAssetDetailDTO, User user) throws Exception
    {
         assAssetDetailDAO.insertDetail(assAssetDetailDTO, user);
         return assAssetDetailDAO.insertPoint(assAssetDetailDTO, user);
    }
    
    public int updateDetail(AssAssetDetailDTO assAssetDetailDTO, User user) throws Exception
    {
         return assAssetDetailDAO.updateDetail(assAssetDetailDTO, user);
    }

    public int asscompletedDetail(AssAssetCommonDTO assAssetCommonDTO, AssAssetDetailDTO assAssetDetailDTO, User user) throws Exception
    {
         int check = assAssetDetailDAO.asscompletedDetail(assAssetDetailDTO, user);
         System.out.println(check);
         if(check != 0) {
             return assAssetDetailDAO.updateEqGrade(assAssetDetailDTO, user);
         }
         else {
             return 0;
         }
    }
    
    public String checkDetail(AssAssetDetailDTO assAssetDetailDTO, User user) throws Exception
    {
        return assAssetDetailDAO.checkDetail(assAssetDetailDTO, user);
    }
    
    public String updateGrade(AssAssetDetailDTO assAssetDetailDTO, User user) throws Exception
    {
        return assAssetDetailDAO.updateGrade(assAssetDetailDTO, user);
    }
    
    public String updateScore(AssAssetDetailDTO assAssetDetailDTO, User user) throws Exception
    {
        return assAssetDetailDAO.updateScore(assAssetDetailDTO, user);
    }
    
    public AssAssetDetailDAO getAssAssetDetailDAO() {
        return assAssetDetailDAO;
    }

    public void setAssAssetDetailDAO(AssAssetDetailDAO assAssetDetailDAO) {
        this.assAssetDetailDAO = assAssetDetailDAO;
    }
}
