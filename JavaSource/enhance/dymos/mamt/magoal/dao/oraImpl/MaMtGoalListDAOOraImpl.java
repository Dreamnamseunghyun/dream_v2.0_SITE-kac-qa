package enhance.dymos.mamt.magoal.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaMtGoalListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaMtGoalListDAO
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
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT                                                            ");
        query.append("       '' seqNo,                                                  ");
        query.append("       '' isDelCheck,                                             ");
        query.append("       SFAPLANTTODESC(comp_no, plant) plant,               ");
        query.append("       SUBSTR(yyyymm, 0, 4)||'-'||SUBSTR(yyyymm, 5, 2) yyyymm,    ");
        query.append("       SFACODE_TO_DESC(mtpoint,'MTPOINT','SYS','','"+loginUser.getLangId()+"') mtpoint,         ");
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
        QueryBuffer query = new QueryBuffer();
        if (!"".equals(maMtGoalCommonDTO.getMtpointId()))
        {
            query.getAndQuery("mtpoint_id", maMtGoalCommonDTO.getMtpointId());
            return query.toString();
        }
        
        query.getCodeLikeQuery("plant", "SFAPLANTTODESC(comp_no, plant)", maMtGoalCommonDTO.getPlant(), maMtGoalCommonDTO.getPlantDesc());
        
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
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAMTPOINT                                              ");
        query.append("WHERE  mtpoint_id  = ?                                       ");  
        
        Object[] objects = new Object[] {   
                key
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}