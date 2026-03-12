package enhance.dymos.mamt.magoal.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.mamt.magoal.dao.MaMtGoalListDAO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;

/**
 * 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maMtGoalListDAOTarget"
 * @spring.txbn id="maMtGoalListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMtGoalListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMtGoalListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalCommonDTO
     * @return List
     */
    public List findList(MaMtGoalCommonDTO maMtGoalCommonDTO, User loginUser)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT                                                            ");
        query.append("       '' seqNo,                                                  ");
        query.append("       '' isDelCheck,                                             ");
        query.append("       dbo.SFAPLANTTODESC(comp_no, plant) plant,               ");
        query.append("       SUBSTRING(yyyymm, 1, 4)+'-'+SUBSTRING(yyyymm, 5, 2) yyyymm,    ");
        query.append("       dbo.SFACODE_TO_DESC(mtpoint,'MTPOINT','SYS','','"+loginUser.getLangId()+"') mtpoint,         ");
        query.append("       pvalue,                                                    ");
        query.append("       remark,                                                    ");
        query.append("       mtpoint_id mtpointId                                       ");
        query.append("FROM   TAMTPOINT                                                  ");
        query.append("WHERE  1=1                                                        ");
        query.append(this.getWhere(maMtGoalCommonDTO));
    	query.append("ORDER  BY mtpoint_id DESC                            				");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaMtGoalCommonDTO maMtGoalCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        if (!"".equals(maMtGoalCommonDTO.getMtpointId()))
        {
            query.getAndQuery("mtpoint_id", maMtGoalCommonDTO.getMtpointId());
            return query.toString();
        }
        
        query.getCodeLikeQuery("plant", "dbo.SFAPLANTTODESC(comp_no, plant)", maMtGoalCommonDTO.getPlant(), maMtGoalCommonDTO.getPlantDesc());
        
        query.getAndDateQuery("yyyymm", maMtGoalCommonDTO.getStartYyyymm(), maMtGoalCommonDTO.getEndYyyymm());
        
        return query.toString();
    }

    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param partId
     * @return
     */
    public int deleteHeader(String key, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAMTPOINT                                              ");
        query.append("WHERE  mtpoint_id  = ?                                       ");  
        
        Object[] objects = new Object[] {   
                key
                };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}