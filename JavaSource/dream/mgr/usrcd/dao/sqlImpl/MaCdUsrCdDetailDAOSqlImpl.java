package dream.mgr.usrcd.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.mgr.usrcd.dao.MaCdUsrCdDetailDAO;
import dream.mgr.usrcd.dto.MaCdUsrCdDetailDTO;

/**
 * 유형별 세부코드 dao
 * @author   
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maCdUsrCdDetailDAOTarget"
 * @spring.txbn id="maCdUsrCdDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaCdUsrCdDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaCdUsrCdDetailDAO
{
    /**
     * detail find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param cdUsrdId
     * @return
     */
    public MaCdUsrCdDetailDTO findDetail(User user, String cdUsrdId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        String compNo = user.getCompNo();
        
		query.append("SELECT												");
        query.append("       x.comp_no			          compNo,			");
        query.append("       x.cdusrd_id		          cdUsrdId,			");
        query.append("       x.cdusrm_id		          cdUsrmId,			");
        query.append("       x.cdusrd_no                  cdUsrdNo,		    ");
        query.append("       x.p_cdusrd_id	              pcdUsrdId,        ");
        query.append("      (SELECT description						        ");
        query.append("       FROM   TACDUSRD								");
        query.append("       WHERE  comp_no  = x.comp_no                    ");
        query.append("         AND  cdusrd_id = x.p_cdusrd_id) pcdUsrdDesc, ");
        query.append("       x.description                description,		");
        query.append("       x.remark			          remark,			");
        query.append("       x.ord_no			          ordNo,			");
        query.append("       x.is_use			          isUse, 			");
        query.append("       dbo.SFACODE_TO_DESC(x.is_use, 'IS_USE', 'SYS', x.comp_no,'"+user.getLangId()+"') isUseDesc ");
        query.append("FROM   TACDUSRD x										");
        query.append("WHERE  x.comp_no 		= '"+compNo+"'					");
        query.append("  AND  x.cdusrd_id 	= '"+cdUsrdId+"'				");
    
        MaCdUsrCdDetailDTO maCdUsrCdDetailDTO = 
        		(MaCdUsrCdDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaCdUsrCdDetailDTO()));
        
        return maCdUsrCdDetailDTO;
    }
    /**
     * detail insert
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maCdUsrCdDetailDTO
     * @return
     */
    public int insertDetail(MaCdUsrCdDetailDTO maCdUsrCdDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TACDUSRD(	                                    ");
    	query.append("	 comp_no,     cdusrd_id,   cdusrm_id, cdusrd_no,        ");
    	query.append("	 p_cdusrd_id, description, remark,    ord_no,    is_use ");
    	query.append(") VALUES (							                    ");
    	query.append("	 ?,			  ?, 	       ?,         ?,                ");
    	query.append("	 ISNULL(?, 0),   ?, 	       ?,         ?,      ?         ");
    	query.append(")                                                         ");
    	
    	Object[] objects = new Object[] {
    			maCdUsrCdDetailDTO.getCompNo(),
    			maCdUsrCdDetailDTO.getCdUsrdId(),
    			maCdUsrCdDetailDTO.getCdUsrmId(),
    			maCdUsrCdDetailDTO.getCdUsrdNo(),
    			maCdUsrCdDetailDTO.getPcdUsrdId(),
    			maCdUsrCdDetailDTO.getDescription(),
    			maCdUsrCdDetailDTO.getRemark(),
    			maCdUsrCdDetailDTO.getOrdNo(),
    			maCdUsrCdDetailDTO.getIsUse()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maCdUsrCdDetailDTO
     * @return
     */
    public int updateDetail(MaCdUsrCdDetailDTO maCdUsrCdDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TACDUSRD SET	        ");
    	query.append("	     p_cdusrd_id   	= ?,	");
    	query.append("	     cdusrd_no      = ?,	");
    	query.append("	     description	= ?,	");
    	query.append("	     remark	        = ?,	");
    	query.append("	     ord_no	        = ?,	");
    	query.append("	     is_use	        = ?		");
    	query.append("WHERE  comp_no        = ?	    ");
    	query.append("  AND  cdusrd_id      = ?	    ");
    	
    	Object[] objects = new Object[] {
    	        maCdUsrCdDetailDTO.getPcdUsrdId(),
    			maCdUsrCdDetailDTO.getCdUsrdNo(),
    			maCdUsrCdDetailDTO.getDescription(),
    			maCdUsrCdDetailDTO.getRemark(),
    			maCdUsrCdDetailDTO.getOrdNo(),
    			maCdUsrCdDetailDTO.getIsUse(),
    			maCdUsrCdDetailDTO.getCompNo(),
    			maCdUsrCdDetailDTO.getCdUsrdId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * valid code
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maCdUsrCdDetailDTO
     * @return
     */
    public String validCode(MaCdUsrCdDetailDTO maCdUsrCdDetailDTO)
    {
    	String compNo = maCdUsrCdDetailDTO.getCompNo();
    	String code = maCdUsrCdDetailDTO.getCdUsrdNo();
        
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*)                           ");
        query.append("FROM   TACDUSRD x                         ");
    	query.append("WHERE  comp_no    = '" + compNo + "'	    ");
    	query.append("  AND  cdusrd_no  = '" + code + "'	    ");
    	
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    
    }
}