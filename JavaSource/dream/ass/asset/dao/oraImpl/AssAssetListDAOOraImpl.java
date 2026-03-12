package dream.ass.asset.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.ass.asset.dao.AssAssetListDAO;
import dream.ass.asset.dto.AssAssetCommonDTO;

/**
 * AssAsset Page - List DAO implements
 * @author youngjoo38
 * @version $Id: AssAssetListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assAssetListDAOTarget"
 * @spring.txbn id="assAssetListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssAssetListDAOOraImpl  extends BaseJdbcDaoSupportOra implements AssAssetListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: assAssetListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param assAssetCommonDTO
     * @return List
     */
    public List findList(AssAssetCommonDTO assAssetCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                    ");
        query.append("      ''                                  AS seqNo                        ");
        query.append("      ,''                                 AS isDelCheck                   ");
        query.append("      , x.eqasslist_id                    AS eqasslistId                  ");
        query.append("      , x.eqasslist_no                    AS eqasslistNo                  ");
        query.append("      , y.eqloc_id                        AS eqlocId                      ");
        query.append("      , (SELECT a.full_desc                                               ");
        query.append("         FROM TAEQLOC a                                                   ");
        query.append("         WHERE a.eqloc_id = y.eqloc_id)   AS eqLocDesc                    ");
        query.append("      , x.equip_id                        AS equipId                      ");
        query.append("      , y.description                     AS equipDesc                    ");
        query.append("      , x.eq_grade                        AS eqGradeId                    ");
        query.append("      , SFACODE_TO_DESC(x.eq_grade, 'EQ_GRADE', 'SYS', x.comp_no, '"+user.getLangId()+"') AS eqGradeDesc         ");
        query.append("      , (SELECT SUM(a.eval_value)                                         ");
        query.append("         FROM TAEQASSPVAL a                                               ");
        query.append("         WHERE a.comp_no = x.comp_no                                      ");
        query.append("             AND a.eqasslist_id = X.eqasslist_id                          ");
        query.append("         GROUP BY a.comp_no, a.eqasslist_id ) AS evalValue                ");
        query.append("      , x.ass_date                        AS assDate                      ");
        query.append("      , x.emp_id                          AS empId                        ");
        query.append("      , (SELECT a.emp_name                                                ");
        query.append("         FROM TAEMP a                                                     ");
        query.append("         WHERE x.emp_id = a.emp_id)       AS empName                      ");
        query.append("      , x.remark                          AS remark                       ");
        query.append("      , x.eqasslist_status                AS eqasslistStatusId            "); 
        query.append("      , SFACODE_TO_DESC(x.eqasslist_status, 'EQASSLIST_STATUS', 'SYS', x.comp_no, '"+user.getLangId()+"') AS eqasslistStatusDesc         ");
        query.append("      , x.assbaselist_id                   AS assBaseListId                     ");
        query.append("      ,(SELECT a.description                                                  ");
        query.append("        FROM TAASSBASELIST a                                                  ");
        query.append("        WHERE a.comp_no = x.comp_no                                           ");
        query.append("        AND a.assbaselist_id = x.assbaselist_id) AS assBaseListDesc      ");
        query.append("FROM TAEQASSLIST x JOIN TAEQUIPMENT y                                     ");
        query.append("ON X.COMP_NO = Y.COMP_NO                                                  ");
        query.append("    AND X.EQUIP_ID = Y.EQUIP_ID                                           ");
        query.append("WHERE  1=1                                                                ");
        
        query.append(this.getWhere(assAssetCommonDTO, user));
        query.getOrderByQuery("x.eqasslist_no", assAssetCommonDTO.getOrderBy(), assAssetCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(assAssetCommonDTO.getIsLoadMaxCount(), assAssetCommonDTO.getFirstRow()));
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param assAssetCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(AssAssetCommonDTO assAssetCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if(!"".equals(assAssetCommonDTO.getEqasslistId())){
            query.getAndQuery("x.eqasslist_id", assAssetCommonDTO.getEqasslistId());
            return query.toString();
        }
        
        // 평가일자
        query.getAndDateQuery("x.ass_date", assAssetCommonDTO.getFilterAssStartDate(), assAssetCommonDTO.getFilterAssEndDate());

        // 상태
        query.getSysCdQuery("x.eqasslist_status", assAssetCommonDTO.getFilterEqasslistStatusId(), assAssetCommonDTO.getFilterEqasslistStatusDesc(), "EQASSLIST_STATUS", user.getCompNo(),user.getLangId());
        
        // 설비 (ID/DESC)
        if(!"".equals(assAssetCommonDTO.getFilterEquipDesc()) && !"".equals(assAssetCommonDTO.getFilterEquipId()))
        {
            query.getAndQuery("x.equip_id", assAssetCommonDTO.getFilterEquipId());
        }
        else if(!"".equals(assAssetCommonDTO.getFilterEquipDesc()))
        {
            query.append("AND x.equip_id IN (SELECT a.equip_id       ");
            query.append("                      FROM TAEQUIPMENT a   ");
            query.append("                      WHERE 1=1            ");
            query.getLikeQuery("a.description", assAssetCommonDTO.getFilterEquipDesc());
            query.append("                   )                       ");
        }
        // 설비위치
        query.getEqLocLevelQuery("y.eqloc_id", assAssetCommonDTO.getFilterEqLocId(), assAssetCommonDTO.getFilterEqLocDesc(), user.getCompNo());
        
        // 평가등급
        query.getSysCdQuery("x.eq_grade", assAssetCommonDTO.getFilterEqGradeId(), assAssetCommonDTO.getFilterEqGradeDesc(), "EQ_GRADE", user.getCompNo(),user.getLangId());
        
        // 담당자 (ID/DESC)
        if(!"".equals(assAssetCommonDTO.getFilterEmpId()))
        {
            query.getAndQuery("x.emp_id", assAssetCommonDTO.getFilterEmpId());
        }
        else if(!"".equals(assAssetCommonDTO.getFilterEmpName()))
        {
            query.append("AND x.emp_id IN (SELECT a.emp_id           ");
            query.append("                      FROM TAEMP a         ");
            query.append("                      WHERE 1=1            ");
            query.getLikeQuery("a.emp_name", assAssetCommonDTO.getFilterEmpName());
            query.append("                   )                       ");
        }
        
        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: assAssetListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param assAssetCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAEQASSLIST   ");
        query.append("WHERE eqasslist_id = ?    ");
        query.append("  AND comp_no = ?         ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String findTotalCount(
            AssAssetCommonDTO assAssetCommonDTO, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TAEQASSLIST  x JOIN TAEQUIPMENT y                  ");
        query.append("ON X.COMP_NO = Y.COMP_NO                                  ");
        query.append("  AND X.EQUIP_ID = Y.EQUIP_ID                             ");
        query.append("WHERE  1=1                                                ");
        query.append(this.getWhere(assAssetCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }    
}
