package dream.ass.asset.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.ass.asset.dao.AssAssetDetailDAO;
import dream.ass.asset.dto.AssAssetCommonDTO;
import dream.ass.asset.dto.AssAssetDetailDTO;

/**
 * AssAsset Page - Detail DAO implements
 * @author youngjoo38
 * @version $Id: AssAssetDetailDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assAssetDetailDAOTarget"
 * @spring.txbn id="assAssetDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssAssetDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements AssAssetDetailDAO
{

    public AssAssetDetailDTO findDetail(AssAssetCommonDTO assAssetCommonDTO, User user) 
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                ");
        query.append("       x.eqasslist_id                     AS eqasslistId              ");
        query.append("     , x.eqasslist_no                     AS eqasslistNo              ");
        query.append("     , x.equip_id                         AS equipId                  ");
        query.append("     , SFACODE_TO_DESC(x.eqasslist_status, 'EQASSLIST_STATUS', 'SYS', x.comp_no, ?) AS eqasslistStatusDesc          ");
        query.append("     , x.eqasslist_status                 AS eqasslistStatusId        ");
        query.append("     , x.assbaselist_id                   AS assBaseListId            ");
        query.append("     , (SELECT a.description                                          ");
        query.append("        FROM TAASSBASELIST a                                          ");
        query.append("        WHERE a.comp_no = x.comp_no                                   ");
        query.append("          AND a.assbaselist_id = x.assbaselist_id) AS assBaseListDesc ");
        query.append("     , x.ass_date                         AS assDate                  ");
        query.append("     , x.emp_id                           AS empId                    ");
        query.append("     , x.eq_grade                         AS eqGradeDesc              ");
        query.append("     , y.eqloc_id                         AS eqLocId                  ");
        query.append("     , (SELECT a.full_desc                                            ");
        query.append("        FROM TAEQLOC a                                                ");
        query.append("        WHERE a.eqloc_id = y.eqloc_id)    AS eqLocDesc                ");
        query.append("     , y.description                      AS equipDesc                ");
        query.append("     , (SELECT a.emp_name                                             ");
        query.append("        FROM TAEMP a                                                  ");
        query.append("        WHERE x.emp_id = a.emp_id)        AS empName                  ");
        query.append("     , x.eq_grade                         AS eqGradeId                ");
        query.append("     , (SELECT SUM(a.eval_value)                                      ");
        query.append("        FROM TAEQASSPVAL a                                            ");
        query.append("        WHERE a.comp_no = x.comp_no                                   ");
        query.append("            AND a.eqasslist_id = X.eqasslist_id                       ");
        query.append("            GROUP BY a.comp_no, a.eqasslist_id ) AS evalValue         ");
        query.append("     , y.REMARK AS remark                                             ");
        query.append("FROM TAEQASSLIST x JOIN TAEQUIPMENT y                                 ");
        query.append("ON x.comp_no = y.comp_no                                              ");
        query.append("AND x.equip_id = y.equip_id                                           ");

        query.append("WHERE  1=1                                                            ");
        query.append("AND    x.comp_no    = ?                                               ");
        query.append("AND    x.eqasslist_id    = ?                                          ");
        
        Object[] objects = new Object[] {
                user.getLangId()
                ,user.getCompNo()
                ,assAssetCommonDTO.getEqasslistId()
        };
    
        AssAssetDetailDTO assAssetDetailDTO = 
                (AssAssetDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new AssAssetDetailDTO()));
        
        return assAssetDetailDTO;
        
    }
    

    public int insertDetail(AssAssetDetailDTO assAssetDetailDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;

        query.append("INSERT INTO TAEQASSLIST(  ");
        query.append("  comp_no                 ");
        query.append(", eqasslist_id            ");
        query.append(", eqasslist_no            ");
        query.append(", equip_id                ");
        query.append(", eqasslist_status        ");
        query.append(", assbaselist_id          ");
        query.append(", ass_date                ");
        query.append(", dept_id                 ");
        query.append(", emp_id                  ");
        query.append(", eq_grade                ");
        query.append(")VALUES(                  ");
        query.append("   ?                      ");
        query.append(" , ?                      ");
        query.append(" , ?                      ");
        query.append(" , ?                      ");
        query.append(" , ?                      ");
        query.append(" , ?                      ");
        query.append(" , ?                      ");
        query.append(" , ?                      ");
        query.append(" , ?                      ");
        query.append(" , ?                      ");
        query.append(" )                        ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,assAssetDetailDTO.getEqasslistId()
                ,assAssetDetailDTO.getEqasslistNo()
                ,assAssetDetailDTO.getEquipId()
                ,assAssetDetailDTO.getEqasslistStatusDesc()
                ,assAssetDetailDTO.getAssBaseListId()
                ,assAssetDetailDTO.getAssDate()
                ,user.getDeptId()
                ,assAssetDetailDTO.getEmpId()
                ,assAssetDetailDTO.getEqGradeDesc()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public int insertPoint(AssAssetDetailDTO assAssetDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;

        query.append("INSERT INTO TAEQASSPVAL (     ");
        query.append("    eqasspval_id              ");
        query.append("  , eqasslist_id              ");
        query.append("  , comp_no                   ");
        query.append("  , assbasepoint_id           ");
        query.append("  , ass_point_type            ");
        query.append("  , ass_point                 ");
        query.append("  ) SELECT                    ");
        query.append("  SQAEQASSPVAL_ID.NEXTVAL     ");
        query.append(", ?                           ");
        query.append(", ?                           ");
        query.append(", assbasepoint_id             ");
        query.append(", ass_point_type              ");
        query.append(", ass_point                   ");
        query.append("FROM TAASSBASEPOINT           ");
        query.append("WHERE assbaselist_id = ?      ");

        Object[] objects = new Object[] {
                  assAssetDetailDTO.getEqasslistId()
                , user.getCompNo()
                , assAssetDetailDTO.getAssBaseListId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public int updateDetail(AssAssetDetailDTO assAssetDetailDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        int rtnValue  = 0;

        query.append("UPDATE TAEQASSLIST SET                ");
        query.append("  comp_no                 = ?         ");
        query.append("  ,eqasslist_id           = ?         ");
        query.append("  ,eqasslist_no           = ?         ");
        query.append("  ,equip_id               = ?         ");
        query.append("  ,eqasslist_status       = ?         ");
        query.append("  ,assbaselist_id         = ?         ");
        query.append("  ,ass_date               = ?         ");
        query.append("  ,dept_id                = ?         ");
        query.append("  ,emp_id                 = ?         ");
        query.append("  ,eq_grade               = ?         ");
        query.append("  ,REMARK                 = ?         ");
        query.append("WHERE  comp_no            = ?         ");
        query.append("  AND  eqasslist_id       = ?         ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,assAssetDetailDTO.getEqasslistId()
                ,assAssetDetailDTO.getEqasslistNo()
                ,assAssetDetailDTO.getEquipId()
                ,assAssetDetailDTO.getEqasslistStatusId()
                ,assAssetDetailDTO.getAssBaseListId()
                ,assAssetDetailDTO.getAssDate()
                ,user.getDeptId()
                ,assAssetDetailDTO.getEmpId()
                ,assAssetDetailDTO.getEqGradeId()
                ,assAssetDetailDTO.getRemark()
                ,user.getCompNo()
                ,assAssetDetailDTO.getEqasslistId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public int asscompletedDetail(AssAssetDetailDTO assAssetDetailDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        int rtnValue  = 0;

        query.append("UPDATE TAEQASSLIST SET                                                ");
        query.append("   eqasslist_status    = 'C'                                          ");
        query.append("  , eq_grade = (                                                      ");
        query.append("                 SELECT a.eq_grade                                    ");
        query.append("                 FROM TAASSBASEGRADE a                                ");
        query.append("                 INNER JOIN                                           ");
        query.append("                   (  SELECT SUM(a.eval_value) eval_value             ");
        query.append("                           , MAX(a.comp_no) comp_no                   ");
        query.append("                           , MAX(b.assbaselist_id) assbaselist_id     ");
        query.append("                      FROM TAEQASSPVAL a, TAEQASSLIST b               ");
        query.append("                      WHERE a.comp_no = b.comp_no                     ");
        query.append("                          AND a.eqasslist_id = b.eqasslist_id         ");
        query.append("                          AND a.eqasslist_id = ?                      ");
        query.append("                          AND b.assbaselist_id = ?                    ");
        query.append("                          AND a.comp_no = ?                           ");
        query.append("                    ) b                                               ");
        query.append("                  ON a.comp_no = b.comp_no                            ");
        query.append("                      AND a.assbaselist_id = b.assbaselist_id         ");
        query.append("                  WHERE a.assbaselist_id =  ?                         ");
        query.append("                      AND b.eval_value >= a.grade_from                ");
        query.append("                      AND b.eval_value <= a.grade_to                  ");
        query.append("                      AND ROWNUM = 1)                                 ");
        query.append("WHERE comp_no = ?                                                     ");
        query.append("AND eqasslist_id = ?                                                  ");
        
        Object[] objects = new Object[] {
                assAssetDetailDTO.getEqasslistId()
              , assAssetDetailDTO.getAssBaseListId()
              , user.getCompNo()
              , assAssetDetailDTO.getAssBaseListId()
              , user.getCompNo()
              , assAssetDetailDTO.getEqasslistId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public int updateEqGrade(AssAssetDetailDTO assAssetDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        int rtnValue  = 0;
        
        query.append("UPDATE TAEQUIPMENT a SET a.eq_grade = (SELECT aa.eq_grade           ");
        query.append("                                                            FROM TAEQASSLIST aa       ");
        query.append("                                                            WHERE aa.comp_no = ?       ");
        query.append("                                                            AND aa.eqasslist_id = ?)      ");
        query.append("WHERE a.comp_no = ?                                                                     ");
        query.append("AND a.equip_id = ?                                                                          ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
              , assAssetDetailDTO.getEqasslistId()
              , user.getCompNo()
              , assAssetDetailDTO.getEquipId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public String checkDetail(AssAssetDetailDTO assAssetDetailDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT CASE                                       ");
        query.append("       WHEN (                                     ");
        query.append("              (SELECT COUNT(*)                    ");
        query.append("               FROM TAEQASSPVAL                   ");
        query.append("               WHERE eqasslist_id = ?      )      ");
        query.append("             =                                    ");
        query.append("               (SELECT COUNT(*)                   ");
        query.append("               FROM TAEQASSPVAL                   ");
        query.append("               WHERE eqasslist_id = ?             ");
        query.append("                   AND ass_eval IS NOT NULL )     ");
        query.append("             )                                    ");
        query.append("        THEN 1                                    ");
        query.append("        ELSE 0                                    ");
        query.append("        END           AS isComplete               ");
        query.append("FROM dual                                         ");
        
        Object[] objects = new Object[] {
                assAssetDetailDTO.getEqasslistId()
              , assAssetDetailDTO.getEqasslistId()
        };
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));
    }
    
    
    public String updateGrade(AssAssetDetailDTO assAssetDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT a.eq_grade                                    ");
        query.append("FROM TAASSBASEGRADE a                                ");
        query.append("INNER JOIN                                           ");
        query.append("  (  SELECT SUM(a.eval_value) eval_value             ");
        query.append("          , MAX(a.comp_no) comp_no                   ");
        query.append("          , MAX(b.assbaselist_id) assbaselist_id     ");
        query.append("     FROM TAEQASSPVAL a, TAEQASSLIST b               ");
        query.append("     WHERE a.comp_no = b.comp_no                     ");
        query.append("         AND a.eqasslist_id = b.eqasslist_id         ");
        query.append("         AND a.eqasslist_id = ?                      ");
        query.append("         AND b.assbaselist_id = ?                    ");
        query.append("         AND a.comp_no = ?                           ");
        query.append("   ) b                                               ");
        query.append(" ON a.comp_no = b.comp_no                            ");
        query.append("     AND a.assbaselist_id = b.assbaselist_id         ");
        query.append(" WHERE a.assbaselist_id =  ?                         ");
        query.append("     AND b.eval_value >= a.grade_from                ");
        query.append("     AND b.eval_value <= a.grade_to                  ");
        query.append("     AND ROWNUM = 1                                  ");
        
        Object[] objects = new Object[] {
                assAssetDetailDTO.getEqasslistId()
              , assAssetDetailDTO.getAssBaseListId()
              , user.getCompNo()
              , assAssetDetailDTO.getAssBaseListId()
        };
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));
    }
    
    
    
    public String updateScore(AssAssetDetailDTO assAssetDetailDTO, User user) 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                           ");
        query.append("       (SELECT SUM(a.eval_value)                                 ");
        query.append("        FROM TAEQASSPVAL a                                       ");
        query.append("        WHERE a.comp_no = x.comp_no                              ");
        query.append("            AND a.eqasslist_id = X.eqasslist_id                  ");
        query.append("            GROUP BY a.comp_no, a.eqasslist_id ) AS evalValue    ");
        query.append("FROM TAEQASSLIST x JOIN TAEQUIPMENT y                            ");
        query.append("ON x.comp_no = y.comp_no                                         ");
        query.append("AND x.equip_id = y.equip_id                                      ");
        query.append("WHERE  1=1                                                       ");
        query.append("AND    x.comp_no    = ?                                          ");
        query.append("AND    x.eqasslist_id    = ?                                     ");

        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,assAssetDetailDTO.getEqasslistId()
        };
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));
    }

}
