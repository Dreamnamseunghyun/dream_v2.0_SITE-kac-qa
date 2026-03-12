package dream.part.iss.wo.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaPtIssListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtIssListDAO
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
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtIssCommonDTO.getCompNo();
        
        query.append("SELECT                                                	");
        query.append("        '' seqNo,                                     	");
        query.append("        '' isDelCheck,                                	");
        query.getDate("z.start_date", "startDate,");
        query.append("        z.description,                                	");
        query.append("        (SELECT TO_CHAR(wm_concat(b.description))     	");
        query.append("         FROM TAWOEQUIP a, TAEQUIPMENT b              	");
        query.append("         WHERE a.equip_id = b.equip_id                	");
        query.append("             AND a.wkor_id = y.wkor_id) equipDesc,        ");
        query.append("        (SELECT TO_CHAR(WM_CONCAT(c.full_desc))           ");
        query.append("         FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c       ");
        query.append("         WHERE a.comp_no = b.comp_no                      ");
        query.append("         AND b.comp_no = c.comp_no                     	");
        query.append("         AND a.equip_id = b.equip_id                   	");
        query.append("         AND b.eqloc_id = c.eqloc_id                   	");
        query.append("         AND a.wkor_id = y.wkor_id                     	");
        query.append("         AND a.comp_no = y.comp_no                     	");
        query.append("         GROUP BY a.comp_no, a.wkor_id    ) eqLocDesc,	");
        query.append("        (SELECT  a.part_no                            	");
        query.append("         FROM  TAPARTS a                              	");
        query.append("         WHERE a.part_id = y.part_id) partNo,         	");
        query.append("         (SELECT a.description                        	");
        query.append("          FROM TAPARTS a                              	");
        query.append("          WHERE a.part_id = y.part_id) partDesc,      	");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = y.comp_no                         ");
        query.append("         AND   pt.part_id = (SELECT a.p_part_id FROM TAPARTS a WHERE a.part_id = y.part_id)      ");
        query.append("       )              AS parentPart,                           ");
        query.append("        SFACODE_TO_DESC(z.part_grade,'PART_GRADE','SYS','','"+user.getLangId()+"') partGradeDesc,              ");
        query.append("        y.issue_qty useQty,                                                             ");
        query.append("       NVL((SELECT a.stock_qty                                     ");
        query.append("        FROM TAPTSTOCK a                                           ");
        query.append("        WHERE a.part_id = y.part_id                                ");
        query.append("        AND a.part_grade = y.part_grade and a.comp_no =y.comp_no and a.wcode_id = y.wcode_id and a.charg = y.charg),0) stockQty,               ");
        query.append("        SFACODE_TO_DESC(y.ptiss_status,'PTISS_STATUS','SYS','','"+user.getLangId()+"') ptissStatusDesc,        ");
        query.append("       SFACODE_TO_DESC(y.ptiss_type,'PTISS_TYPE','SYS','','"+user.getLangId()+"') ptissTypeDesc,               ");
        query.append("       y.erp_iss_no erpIssNo,                         ");
        query.append("       y.issue_date issueDate,                        ");
        query.append("       y.erp_yyyy erpYyyy,                            ");
        query.append("       z.wo_status woStatus,                          ");
        query.append("       SFACODE_TO_DESC(z.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"') woStatusDesc,      ");
        query.append("       y.ptisslist_id ptisslistId,                    ");
        query.append("       y.wopart_id wopartId                           ");
        query.append("FROM (SELECT * 										");
        query.append("		FROM   TAWORKORDER a,TAWOPARTS b				");
        query.append("		WHERE  a.wkor_id = b.wkor_id ) z               	");
        query.append("		, TAPTISSLIST y                                   ");
        query.append("WHERE  z.ptisslist_id(+) = y.ptisslist_id                ");
        query.append("AND EXISTS (select a.part_id from taparts a where a.part_categ = 'SPPT' and a.part_id = y.part_id)       ");
        query.append(this.getWhere(maPtIssCommonDTO,user));
        
        
        query.getOrderByQuery("y.ptisslist_id DESC", maPtIssCommonDTO.getOrderBy(), maPtIssCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPtIssCommonDTO.getIsLoadMaxCount(),maPtIssCommonDTO.getFirstRow()));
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
        QueryBuffer query = new QueryBuffer();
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
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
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
        QueryBuffer query = new QueryBuffer();
      
        if (!"".equals(maPtIssCommonDTO.getPtisslistId()))
        {
            query.getAndQuery("y.ptisslist_id", maPtIssCommonDTO.getPtisslistId());
            return query.toString();
        }
        
        //위치
        if(!"".equals(maPtIssCommonDTO.getEqlocId()) && maPtIssCommonDTO.getEqlocId() != null)
        {
        	query.append("AND y.wkor_id IN (SELECT 	a.wkor_id																		");
            query.append("                  FROM 	TAWOEQUIP a, TAEQUIPMENT b														");
            query.append("                  WHERE 	a.equip_id = b.equip_id															");
            query.append("                  AND 	a.wkor_id = y.wkor_id															");
            query.append("					AND 	b.eqloc_id IN (SELECT aa.eqloc_id                                  				");
            query.append("            		 					   FROM   TAEQLOC aa                        						");
            query.append("            		 					   WHERE  1=1                                						");
            query.append("            		 					   AND	  aa.comp_no = '"+user.getCompNo()+"'                       ");
            query.append("            		 					   START WITH eqloc_id = '" + maPtIssCommonDTO.getEqlocId() + "'	");
            query.append("            		 					   CONNECT BY PRIOR eqloc_id = p_eqloc_id)   						");
            query.append("           		)                                         												");
            
        }
        else if(!"".equals(maPtIssCommonDTO.getEqlocDesc()) && maPtIssCommonDTO.getEqlocDesc() != null)
        {
        	query.append("AND y.wkor_id IN (SELECT 	a.wkor_id																		");
            query.append("                  FROM 	TAWOEQUIP a, TAEQUIPMENT b														");
            query.append("                  WHERE 	a.equip_id = b.equip_id															");
            query.append("                  AND 	a.wkor_id = y.wkor_id															");
            query.append("					AND 	b.eqloc_id IN (SELECT aa.eqloc_id                                  				");
            query.append("            		 					   FROM   TAEQLOC aa                        						");
            query.append("            		 					   WHERE  1=1                                						");
            query.append("            		 					   AND	  aa.comp_no = '"+user.getCompNo()+"'                       ");
            query.append("            		 					   START WITH UPPER(full_desc) LIKE UPPER('%" + maPtIssCommonDTO.getEqlocDesc() + "%')  ");
            query.append("            		 					   CONNECT BY PRIOR eqloc_id = p_eqloc_id)   						");
            query.append("           		)                                         												");
        }
        
        query.getAndDateQuery("z.start_date", maPtIssCommonDTO.getStartDateFrom(), maPtIssCommonDTO.getStartDateTo());
        query.getCodeLikeQuery("z.dept_id", "(SELECT a.description FROM TADEPT a WHERE a.dpet_id = z.dept_id) ", maPtIssCommonDTO.getDeptId(), maPtIssCommonDTO.getDeptDesc());

        if(!"".equals(maPtIssCommonDTO.getEquipId()) || !"".equals(maPtIssCommonDTO.getEquipDesc()))
        {
            query.append("AND y.wkor_id IN (SELECT 	a.wkor_id					");
            query.append("                  FROM 	TAWOEQUIP a, TAEQUIPMENT b	");
            query.append("                  WHERE 	a.equip_id = b.equip_id		");
            query.append("                  AND 	a.wkor_id = y.wkor_id		");
            query.getCodeLikeQuery("b.equip_id", "b.description", maPtIssCommonDTO.getEquipId(), maPtIssCommonDTO.getEquipDesc());
            query.append("                  )        							");

        }
        
        query.getCodeLikeQuery("y.part_id", "(SELECT a.description FROM TAPARTS a WHERE a.part_id = y.part_id)", maPtIssCommonDTO.getPartId(), maPtIssCommonDTO.getPartDesc());
        query.getLikeQuery("z.wo_no", maPtIssCommonDTO.getWoNo());
        query.getLikeQuery("z.description", maPtIssCommonDTO.getWoDesc());
        query.getCodeLikeQuery("z.emp_id", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = z.emp_id)", maPtIssCommonDTO.getEmpId(), maPtIssCommonDTO.getEmpDesc());
        query.getAndDateQuery("y.issue_date", maPtIssCommonDTO.getIssDateFrom(), maPtIssCommonDTO.getIssDateTo());
        query.getCodeLikeQuery("y.ptiss_status", "SFACODE_TO_DESC(y.ptiss_status,'PTISS_STATUS','SYS','','"+user.getLangId()+"')", maPtIssCommonDTO.getIssStatus(), maPtIssCommonDTO.getIssStatusDesc());
        
        return query.toString();
    }

    public int deletePtIss(String ptisslistId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAPTISSLIST                 ");
        query.append("WHERE ptisslist_id = '"+ptisslistId+"'  ");
        
        return this.getJdbcTemplate().update(query.toString());
    }

    public int deleteWoParts(String wopartId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAWOPARTS             ");
        query.append("WHERE wopart_id = '"+wopartId+"'  ");
        
        return this.getJdbcTemplate().update(query.toString());
    }
}