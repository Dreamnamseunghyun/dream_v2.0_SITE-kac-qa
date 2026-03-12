package dream.mgr.ptt.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.mgr.ptt.dao.MgrPttSubDetailDAO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubDetailDTO;

/**
 * 파티션관리 파티션테이블 상세 dao
 * @author  kim21017
 * @version $Id: MgrPttSubDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="mgrPttSubDetailDAOTarget"
 * @spring.txbn id="mgrPttSubDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrPttSubDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MgrPttSubDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MgrPttSubDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public MgrPttSubDetailDTO findDetail(String tablePttSubId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT												");
        query.append("      ,x.description 					tableName		");
        query.append("      ,x.ptt_type 					pttType			");
        query.append("      ,SFACODE_TO_DESC(x.ptt_type,'PTT_TYPE','SYS','','"+user.getLangId()+"')    pttTypeDesc    ");
        query.append("      ,x.ptt_num 						pttNum			");
        query.append("      ,x.ptt_date 					pttDate			");
        query.append("      ,x.is_use 						isUse			");
        query.append("      ,x.is_partitoned 				isPartitoned	");
        query.append("      ,x.remark 										");
        query.append("      ,x.tablepttsub_id 				tablePttSubId	");
        query.append("FROM  TATABLEPTTSUB x									");
        query.append("WHERE	 x.comp_no 			= '"+user.getCompNo()+"'	");
        query.append("  AND  x.eduusrcert_id	= '"+tablePttSubId+"'		");
    
        MgrPttSubDetailDTO mgrPttSubDetailDTO = 
        		(MgrPttSubDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MgrPttSubDetailDTO()));
        
        return mgrPttSubDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MgrPttSubDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailDTO
     * @param mgrPttCommonDTO
     * @return
     */
    public int updateDetail(MgrPttSubDetailDTO mgrPttSubDetailDTO, MgrPttCommonDTO mgrPttCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TATABLEPTTSUB SET		");
    	query.append("	description				= ?	");
    	query.append("	,ptt_type				= ?	");
    	query.append("	,ptt_num				= ?	");
    	query.append("	,ptt_Date				= ?	");
    	query.append("	,is_use					= ?	");
    	query.append("	,remark					= ?	");
    	query.append("WHERE tablepttsub_id		= ?	");
    	query.append("  AND comp_no			    = ?	");
    	
    	Object[] objects = new Object[] {
    			mgrPttSubDetailDTO.getDescription()
    			,mgrPttSubDetailDTO.getPttType()
    			,mgrPttSubDetailDTO.getPttNum()
    			,mgrPttSubDetailDTO.getPttDate()
    			,mgrPttSubDetailDTO.getIsUse()
    			,mgrPttSubDetailDTO.getRemark()
    			,mgrPttSubDetailDTO.getTablePttSubId()
    			,mgrPttCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MgrPttSubDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailDTO
     * @param mgrPttCommonDTO
     * @return
     */
    public int insertDetail(MgrPttSubDetailDTO mgrPttSubDetailDTO, MgrPttCommonDTO mgrPttCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TATABLEPTTSUB						");
    	query.append("	(comp_no,	tablepttsub_id,	tableptt_id,	");
    	query.append("	 ptt_type,	ptt_date,		ptt_num,		");
    	query.append("	 is_use,	is_partitoned,  description,	");
    	query.append("	 remark										");
    	query.append("	)VALUES										");
    	query.append("	(?,			?,				?,				");
    	query.append("	 ?,			?,				?,				");
    	query.append("	 ?,			?,				?,				");
    	query.append("	 ?											");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			mgrPttCommonDTO.getCompNo()
    			,mgrPttSubDetailDTO.getTablePttSubId()
    			,mgrPttCommonDTO.getTablePttId()
    			,mgrPttSubDetailDTO.getPttType()
    			,mgrPttSubDetailDTO.getPttDate()
    			,mgrPttSubDetailDTO.getPttNum()
    			,mgrPttSubDetailDTO.getIsUse()
    			,mgrPttSubDetailDTO.getIsPartitoned()
    			,mgrPttSubDetailDTO.getDescription()
    			,mgrPttSubDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}