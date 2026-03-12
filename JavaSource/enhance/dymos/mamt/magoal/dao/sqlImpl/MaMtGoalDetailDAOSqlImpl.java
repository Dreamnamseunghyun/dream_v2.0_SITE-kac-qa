package enhance.dymos.mamt.magoal.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.dymos.mamt.magoal.dao.MaMtGoalDetailDAO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalCommonDTO;
import enhance.dymos.mamt.magoal.dto.MaMtGoalDetailDTO;

/**
 * 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maMtGoalDetailDAOTarget"
 * @spring.txbn id="maMtGoalDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMtGoalDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMtGoalDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param deptNo
     * @return
     */
    public MaMtGoalDetailDTO findDetail(MaMtGoalCommonDTO maMtGoalCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                    ");
        query.append("       '' seqNo,                                                          ");
        query.append("       '' isDelCheck,                                                     ");
        query.append("       plant,                                                             ");
        query.append("       dbo.SFAPLANTTODESC(comp_no, plant) plantDesc,                          ");
        query.append("       yyyymm,                                                            ");
        query.append("       mtpoint,                                                           ");
        query.append("       dbo.SFACODE_TO_DESC(mtpoint,'MTPOINT','SYS','','"+loginUser.getLangId()+"') mtpointDesc,             ");
        query.append("       pvalue,                                                            ");
        query.append("       REMARK,                                                            ");
        query.append("       mtpoint_id mtpointId                                               ");
        query.append("FROM   TAMTPOINT                                                          ");
        query.append("WHERE  1=1                                ");
    	query.getAndQuery("mtpoint_id", maMtGoalCommonDTO.getMtpointId());
    
        MaMtGoalDetailDTO maMtGoalDetailDTO = 
        		(MaMtGoalDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaMtGoalDetailDTO()));
        
        return maMtGoalDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalDetailDTO
     * @return
     */
    public int insertDetail(MaMtGoalDetailDTO maMtGoalDetailDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAMTPOINT(                                               ");
    	query.append("   comp_no,      mtpoint_id,    yyyymm,     mtpoint,                 ");
    	query.append("   pvalue,       remark,        plant                                ");
    	query.append(")VALUES(                                                             ");
    	query.append("     ?,               ?,           ?,            ?,                  ");
    	query.append("     ?,               ?,           ?                                 ");
    	query.append(")                                                                    ");
    	
    	Object[] objects = new Object[] {
    	        loginUser.getCompNo(),
    	        maMtGoalDetailDTO.getMtpointId(),
    	        maMtGoalDetailDTO.getYyyymm(),
    	        maMtGoalDetailDTO.getMtpoint(),
    	        maMtGoalDetailDTO.getPvalue(),
    	        maMtGoalDetailDTO.getRemark(),
    	        maMtGoalDetailDTO.getPlant()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMtGoalDetailDTO
     * @return
     */
    public int updateDetail(MaMtGoalDetailDTO maMtGoalDetailDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAMTPOINT SET	                ");
    	query.append("	     yyyymm         = ?,	        ");
    	query.append("       plant          = ?,            ");
        query.append("       pvalue         = ?,            ");
        query.append("       mtpoint        = ?,            ");
        query.append("       remark         = ?             ");
    	query.append("WHERE  mtpoint_id     = ?	            ");
    	
    	Object[] objects = new Object[] {
    			maMtGoalDetailDTO.getYyyymm(),
    			maMtGoalDetailDTO.getPlant(),
    			maMtGoalDetailDTO.getPvalue(),
    			maMtGoalDetailDTO.getMtpoint(),
    			maMtGoalDetailDTO.getRemark(),
    			maMtGoalDetailDTO.getMtpointId()
    	
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}