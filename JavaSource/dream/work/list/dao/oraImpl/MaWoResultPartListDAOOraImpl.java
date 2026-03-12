package dream.work.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.list.dao.MaWoResultPartListDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultPartListDTO;

/**
 * 작업결과 투입자재 목록 dao
 * @author  kim21017
 * @version $Id: MaWoResultPartListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoResultPartListDAOTarget"
 * @spring.txbn id="maWoResultPartListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoResultPartListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoResultPartListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoResultPartListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @param maWoResultPartListDTO
     * @param loginUser
     * @return List
     */
    public List findPartList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultPartListDTO maWoResultPartListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("WITH subT AS (																	");
        query.append("        SELECT 																	");
        query.append("                    a.equip_id		                                            ");
        query.append("                    ,a.part_id		                                            ");
        query.append("                    ,a.comp_no		                                            ");
        query.append("                    ,MAX(wkor_date) 						AS maxDate				");
        query.append("                    ,CASE WHEN (MAX(wkor_date)-MIN(wkor_date)) = 0				");
        query.append("                     	 	THEN NULL												");
        query.append("                          ELSE TO_NUMBER(MAX(wkor_date)-MIN(wkor_date)-1) 		");
        query.append("                     END AS changePeriod											");
        query.append("        FROM (SELECT x.wkor_id		                                            ");
        query.append("                    ,x.wkor_date		                                            ");
        query.append("                    ,y.equip_id		                                            ");
        query.append("                    ,z.part_id		                                            ");
        query.append("                    ,x.comp_no		                                            ");
        query.append("        FROM TAWORKORDER x 														");
        query.append("        LEFT OUTER JOIN TAWOEQUIP y												");
        query.append("        ON x.wkor_id = y.wkor_id AND x.comp_no = y.comp_no						");
        query.append("        LEFT OUTER JOIN TAWOPARTS z												");
        query.append("        ON x.wkor_id = z.wkor_id AND x.comp_no = z.comp_no						");
        query.append("        ) a																		");
        query.append("        GROUP BY a.equip_id, a.part_id, a.comp_no									");
        query.append(")																					");
        query.append("SELECT                                                				");
        query.append("       ''                             		seqNo,            		");
        query.append("       ''                             		isDelCheck,        		");
        query.append("       x.wkor_id                         		wkOrId,            		");
        query.append("       x.wopart_id                     		woPartId,        		");
	    query.append("       (SELECT wname                                    		        ");
	    query.append("          FROM TAWAREHOUSE                            		        ");
	    query.append("         WHERE comp_no = x.comp_no                    		        ");
	    query.append("           AND wcode_id = x.wcode_id) 		wcodeDesc,        		");
	    query.append("       (SELECT part_no                                		        ");
	    query.append("          FROM TAPARTS                                		        ");
	    query.append("         WHERE comp_no = x.comp_no                    		        ");
        query.append("           AND part_id = x.part_id)     		partNo,            		");
        query.append("       (SELECT description||', '||pt_size                				");
        query.append("          FROM TAPARTS                                				");
        query.append("         WHERE comp_no = x.comp_no                    				");
        query.append("           AND part_id = x.part_id)     		partDesc,        		");
        query.append("       (SELECT                                               			");
        query.append("               pt.description                                 		");
        query.append("         FROM  TAPARTS pt                                     		");
        query.append("         WHERE 1=1                                            		");
        query.append("         AND   pt.comp_no = x.comp_no                         		");
        query.append("         AND   pt.part_id = (SELECT aa.p_part_id FROM TAPARTS aa WHERE aa.part_id = x.part_id)");
        query.append("       )              						AS parentPart,          ");
        query.append("       x.use_qty                         		useQty,            		");
        query.append("        SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','ko')    partGrade,");
        query.append("       x.REMARK                         		REMARK,					");
        query.append("       (SELECT  changePeriod FROM subT a								");
        query.append("       WHERE a.part_id = x.part_id AND a.equip_id = y.equip_id AND a.comp_no = x.comp_no)        changePeriod		");
        query.append("FROM   TAWOPARTS x               LEFT OUTER JOIN     TAWOEQUIP y		");
        query.append("ON X.WKOR_ID = y.wkor_id AND x.comp_no = y.comp_no                 	");
        query.append("WHERE  1=1                                            				");
        query.append(this.getWhere(maWoResultMstrCommonDTO,maWoResultPartListDTO,loginUser));
        query.append("ORDER BY x.part_id													");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoResultPartListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePartList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	String woPartId=id;
    	
    	query.append("DELETE FROM TAWOPARTS							");
    	query.append("WHERE  wopart_id 		= '"+woPartId+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultPartListDTO maWoResultPartListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.wkor_id", maWoResultMstrCommonDTO.getWkOrId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maWoResultPartListDTO.getWoPartId()))
        {
            query.getAndQuery("x.wopart_id", maWoResultPartListDTO.getWoPartId());
            return query.toString();
        }
    	
    	return query.toString();
    }

	public int updateEmgPart(String woPartId, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAPTEMGISSLIST SET            			");
		query.append("       ptemg_task_status      = ?,         	");
		query.append("       wkor_id          		= ?     		");
		query.append("WHERE  comp_no      			= ?         	");
		query.append("  AND  wopart_id       		= ?         	");

    	
    	Object[] objects = new Object[] {
    			"W",
    			"",
    			compNo,
    			woPartId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}
}