package dream.part.iss.wo.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.part.iss.wo.dao.MaPtIssListDAO;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;

/**
 * 자재출고확정 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtIssListDAOTarget"
 * @spring.txbn id="maPtIssListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtIssListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtIssListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssCommonDTO
     * @return List
     */
    public List findPtIssList(MaPtIssCommonDTO maPtIssCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtIssCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("        '' seqNo,                                     ");
        query.append("        '' isDelCheck,                                ");
        query.getDate("z.start_date", "startDate,");
//        query.append("        z.start_date startDate,       ");
        query.append("        z.description,                                		");
        query.append("        STUFF((SELECT ',' + b.description    					");
        query.append("         		   FROM TAWOEQUIP a, TAEQUIPMENT b              ");
        query.append("         		  WHERE a.equip_id = b.equip_id                	");
        query.append("             		AND a.wkor_id = y.wkor_id            		");
        query.append("             	  FOR XML PATH('')), 1, 1, '') equipDesc,       ");
        query.append("        STUFF((SELECT ',' + c.full_desc               		");
        query.append("            	   FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c   ");
        query.append("            	  WHERE a.comp_no = b.comp_no                   ");
        query.append("                	AND b.comp_no = c.comp_no                   ");
        query.append("                	AND a.equip_id = b.equip_id                 ");
        query.append("                	AND b.eqloc_id = c.eqloc_id                 ");
        query.append("                	AND a.wkor_id = y.wkor_id                   ");
        query.append("                	AND a.comp_no = y.comp_no                   ");
        query.append("           		FOR XML PATH('')), 1, 1, '') eqLocDesc,     ");
        query.append("        (SELECT  a.part_no                            		");
        query.append("           FROM  TAPARTS a                              		");
        query.append("          WHERE a.part_id = y.part_id) partNo,         		");
        query.append("        (SELECT a.description                        			");
        query.append("           FROM TAPARTS a                              		");
        query.append("          WHERE a.part_id = y.part_id) partDesc,      		");
        query.append("        dbo.SFACODE_TO_DESC(x.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') partGradeDesc,			");
        query.append("        y.issue_qty useQty,                                   ");
        query.append("        ISNULL((SELECT a.stock_qty                            ");
        query.append("          		FROM TAPTSTOCK a                            ");
        query.append("        		   WHERE a.part_id = y.part_id                  ");
        query.append("        			 AND a.part_grade = y.part_grade            ");
        query.append("        			 AND a.comp_no =y.comp_no               	");
        query.append("        			 AND a.wcode_id = y.wcode_id               	");
        query.append("        		 ),0) stockQty,               					");
        query.append("        dbo.SFACODE_TO_DESC(y.ptiss_status,'PTISS_STATUS','SYS','','"+user.getLangId()+"') ptissStatusDesc,	");
        query.append("        dbo.SFACODE_TO_DESC(y.ptiss_type,'PTISS_TYPE','SYS','','"+user.getLangId()+"') ptissTypeDesc,         ");
        query.append("        y.erp_iss_no erpIssNo,                         		");
        query.append("        y.issue_date issueDate,                        		");
        query.append("        y.erp_yyyy erpYyyy,                            		");
        query.append("        z.wo_status woStatus,                          		");
        query.append("        dbo.SFACODE_TO_DESC(z.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"') woStatusDesc,      		");
        query.append("        y.ptisslist_id ptisslistId,                    		");
        query.append("        y.wopart_id wopartId                           		");
        query.append("FROM TAWORKORDER z, TAWOPARTS x RIGHT OUTER JOIN TAPTISSLIST y");
        query.append("     ON x.ptisslist_id = y.ptisslist_id                		");
        query.append("WHERE z.wkor_id = x.wkor_id               					");
        query.append("  AND EXISTS (SELECT a.part_id FROM TAPARTS a WHERE a.part_categ = 'SPPT' AND a.part_id = y.part_id)       	");
        query.append(this.getWhere(maPtIssCommonDTO,user));
        query.append("ORDER BY y.ptisslist_id DESC                          		");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    

    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(MaPtIssCommonDTO maPtIssCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtIssCommonDTO.getCompNo();
        
        query.append("SELECT                                                                    ");
        query.append("      count(1)                                                            ");
        query.append("FROM (select * from   TAWORKORDER z, TAWOPARTS x                          ");
        query.append("WHERE  z.wkor_id = x.wkor_id )  z, TAPTISSLIST y                          ");
        query.append("  where  z.ptisslist_id(+) = y.ptisslist_id                               ");
        query.append("  AND  exists (select a.part_id from taparts a where a.part_categ = 'SPPT' and a.part_id = y.part_id)       ");
        query.append(this.getWhere(maPtIssCommonDTO,user));
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * delete
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePtIss(String compNo, String wcodeId, String partId, String partGrade)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAPTSTOCK			              ");
    	query.append("WHERE  comp_no       = '"+compNo+"'		  ");
    	query.append("  AND  wcode_id      = '"+wcodeId+"'		  ");
    	query.append("  AND  part_id       = '"+partId+"'		  ");
    	query.append("  AND  part_grade    = '"+partGrade+"'	  ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtIssCommonDTO maPtIssCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
      
        if (!"".equals(maPtIssCommonDTO.getPtisslistId()))
        {
            query.getAndQuery("y.ptisslist_id", maPtIssCommonDTO.getPtisslistId());
            return query.toString();
        }
        
        query.getAndDateQuery("z.start_date", maPtIssCommonDTO.getStartDateFrom(), maPtIssCommonDTO.getStartDateTo());
        query.getCodeLikeQuery("z.dept_id", "(SELECT a.description FROM TADEPT a WHERE a.dpet_id = z.dept_id) ", maPtIssCommonDTO.getDeptId(), maPtIssCommonDTO.getDeptDesc());

        if(!"".equals(maPtIssCommonDTO.getEquipId()) || !"".equals(maPtIssCommonDTO.getEquipDesc()))
        {
            query.append("  AND y.wkor_id IN (SELECT a.wkor_id              ");
            query.append("                      FROM TAWOEQUIP a, TAEQUIPMENT b                      ");
            query.append("                     WHERE a.equip_id = b.equip_id                        ");
            query.append("                       AND a.wkor_id = y.wkor_id        ");
            query.getCodeLikeQuery("b.equip_id", "b.description", maPtIssCommonDTO.getEquipId(), maPtIssCommonDTO.getEquipDesc());
            query.append("                    )        ");

        }
        
        query.getCodeLikeQuery("y.part_id", "(SELECT a.description FROM TAPARTS a WHERE a.part_id = y.part_id)", maPtIssCommonDTO.getPartId(), maPtIssCommonDTO.getPartDesc());
        query.getLikeQuery("z.wo_no", maPtIssCommonDTO.getWoNo());
        query.getLikeQuery("z.description", maPtIssCommonDTO.getWoDesc());
        query.getCodeLikeQuery("z.emp_id", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = z.emp_id)", maPtIssCommonDTO.getEmpId(), maPtIssCommonDTO.getEmpDesc());
        query.getAndDateQuery("y.issue_date", maPtIssCommonDTO.getIssDateFrom(), maPtIssCommonDTO.getIssDateTo());
        query.getCodeLikeQuery("y.ptiss_status", "dbo.SFACODE_TO_DESC(y.ptiss_status,'PTISS_STATUS','SYS','','"+user.getLangId()+"')", maPtIssCommonDTO.getIssStatus(), maPtIssCommonDTO.getIssStatusDesc());
        
        return query.toString();
    }

    public int deletePtIss(String ptisslistId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAPTISSLIST                 ");
        query.append("WHERE ptisslist_id = '"+ptisslistId+"'  ");
        
        return this.getJdbcTemplate().update(query.toString());
    }

    public int deleteWoParts(String wopartId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAWOPARTS             ");
        query.append("WHERE wopart_id = '"+wopartId+"'  ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
}