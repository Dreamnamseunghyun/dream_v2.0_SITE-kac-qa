package dream.main.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.main.dao.MaDbListDAO;
import dream.main.dto.MaDbListDTO;

/**
 * Dashboard - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maDbListDAOTarget"
 * @spring.txbn id="maDbListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDbListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaDbListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDbListDTO
     * @param resultMap 
     * @param user 
     * @param admin 
     * @return List
     */
    public List findDbList(MaDbListDTO maDbListDTO, Map resultMap, User user)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 
        boolean  flag = false;
        //미완료 작업 오늘
        if(resultMap.containsKey("NWD"))
        {
        	flag = true;
            query.append("SELECT                                            ");
            query.append("       'NWD' type,                                ");
            query.append("       '"+resultMap.get("NWD")+"' typeDesc,       ");
            query.append("       COUNT(1) count                             ");
            query.append("FROM   TAWORKORDER x                              ");
            query.append("WHERE  x.wkor_date = CONVERT(VARCHAR, GETDATE(), 112)  ");
            query.append("  AND  x.wo_status  <> 'C'                        ");
            query.append("  AND  x.pm_type NOT IN ( 'INS' )                 ");
            if(!(user.getFilterDeptId() == "" || "null".equals(user.getFilterDeptId())))
            {
                query.append("  AND  x.dept_id IN (   SELECT dept_id                                ");
                query.append("                        FROM dbo.SFADEPT_CALL('"+user.getCompNo()+"','"+user.getFilterDeptId()+"','') ");
                query.append("                    )                                                 ");
            }
            if(!(user.getEqLocId() == "" || "null".equals(user.getEqLocId())))
            {
                query.append("AND eqloc_id IN (    SELECT eqloc_id                                  ");
                query.append("                       FROM dbo.SFAEQLOC_CALL('"+user.getCompNo()+"','"+user.getEqLocId()+"','')  ");
                query.append("                 )                                                    ");
            }
            query.getWkCtrLevelQuery("x.wkctr_id", user.getWkctrId(), user.getWkctrDesc(), user.getCompNo());
            


        }
        
        //미완료 점검 오늘
        if(resultMap.containsKey("NCD"))
        {
            if(flag) query.append("UNION ALL        						");
            
            flag = true;
            query.append("SELECT                                            ");
            query.append("       'NCD' type,                                ");
            query.append("       '"+resultMap.get("NCD")+"' typeDesc,       ");
            query.append("       COUNT(1) count                             ");
            query.append("FROM   TAWORKORDER x                              ");
            query.append("WHERE  x.wkor_date = CONVERT(VARCHAR, GETDATE(), 112)  ");
            query.append("  AND  x.wo_status  <> 'C'                        ");
            query.append("  AND  x.pm_type IN ( 'INS' )                     ");
            if(!(user.getFilterDeptId() == "" || "null".equals(user.getFilterDeptId())))
            {
                query.append("  AND  x.dept_id IN (SELECT dept_id                                ");
                query.append("                       FROM dbo.SFADEPT_CALL('"+user.getCompNo()+"','"+user.getFilterDeptId()+"','')	");
                query.append("                    )                                                 ");
            }
            if(!(user.getEqLocId() == "" || "null".equals(user.getEqLocId())))
            {
                query.append("AND eqloc_id IN (SELECT eqloc_id                                  ");
                query.append("                   FROM dbo.SFAEQLOC_CALL('"+user.getCompNo()+"','"+user.getEqLocId()+"','')		");
                query.append("                 )                                                    ");
            }
            query.getWkCtrLevelQuery("x.wkctr_id", user.getWkctrId(), user.getWkctrDesc(), user.getCompNo());
        }
        
        //미완료 작업 금주
        if(resultMap.containsKey("NWW"))
        {
            if(flag) query.append("UNION ALL        						");
            
            flag = true;
            query.append("SELECT                                            ");
            query.append("       'NWW' type,                                ");
            query.append("       '"+resultMap.get("NWW")+"' typeDesc,       ");
            query.append("       COUNT(1) count                             ");
            query.append("FROM   TAWORKORDER x                              ");
            query.append("WHERE 1 = 1                                       ");
            query.append("  AND x.wo_status  <> 'C'                         ");
            query.append("  AND x.pm_type NOT IN ( 'INS' )                  ");
            query.append("  AND wkor_date >= CONVERT(VARCHAR, DATEADD(dd, DATEPART(WEEKDAY, GETDATE())*(-1)+2, GETDATE()), 112)        ");
            query.append("  AND wkor_date <= CONVERT(VARCHAR, GETDATE(), 112)         				");
            if(!(user.getFilterDeptId() == "" || "null".equals(user.getFilterDeptId())))
            {
                query.append("  AND  x.dept_id IN (   SELECT dept_id                                ");
                query.append("                        FROM dbo.SFADEPT_CALL('"+user.getCompNo()+"','"+user.getFilterDeptId()+"','')	");
                query.append("                    )                                                 ");
            }
            if(!(user.getEqLocId() == "" || "null".equals(user.getEqLocId())))
            {
                query.append("AND eqloc_id IN (    SELECT eqloc_id                                  ");
                query.append("                       FROM dbo.SFAEQLOC_CALL('"+user.getCompNo()+"','"+user.getEqLocId()+"','')		");
                query.append("                 )                                                    ");
            }
            query.getWkCtrLevelQuery("x.wkctr_id", user.getWkctrId(), user.getWkctrDesc(), user.getCompNo());

        }
        
        //미완료 점검 금주 
        if(resultMap.containsKey("NCW"))
        {
            if(flag) query.append("UNION ALL        						");
            
            flag = true;
            query.append("SELECT                                            ");
            query.append("       'NCW' type,                                ");
            query.append("       '"+resultMap.get("NCW")+"' typeDesc,       ");
            query.append("       COUNT(1) count                             ");
            query.append("FROM   TAWORKORDER x                              ");
            query.append("WHERE 1 = 1                                       ");
            query.append("  AND x.wo_status  <> 'C'                         ");
            query.append("  AND x.pm_type IN ( 'INS' )                      ");
            query.append("  AND wkor_date >= CONVERT(VARCHAR, DATEADD(dd, DATEPART(WEEKDAY, GETDATE())*(-1)+2, GETDATE()), 112)        ");
            query.append("  AND wkor_date <= CONVERT(VARCHAR, GETDATE(), 112)         				");
            if(!(user.getFilterDeptId() == "" || "null".equals(user.getFilterDeptId())))
            {
                query.append("  AND  x.dept_id IN (   SELECT dept_id                                ");
                query.append("                        FROM dbo.SFADEPT_CALL('"+user.getCompNo()+"','"+user.getFilterDeptId()+"','')	");
                query.append("                    )                                                 ");
            }
            if(!(user.getEqLocId() == "" || "null".equals(user.getEqLocId())))
            {
                query.append("AND eqloc_id IN (    SELECT eqloc_id                                  ");
                query.append("                       FROM dbo.SFAEQLOC_CALL('"+user.getCompNo()+"','"+user.getEqLocId()+"','')		");
                query.append("                 )                                                    ");
            }
            query.getWkCtrLevelQuery("x.wkctr_id", user.getWkctrId(), user.getWkctrDesc(), user.getCompNo());
        }
        
        if(resultMap.containsKey("USQ"))
        {
            if(flag) query.append("UNION ALL        						");
            
            flag = true;
            query.append("SELECT                                            ");
            query.append("       'USQ' type,                                ");
            query.append("       '"+resultMap.get("USQ")+"' typeDesc,       ");
            query.append("       COUNT(1) count                             ");
            query.append("FROM ( SELECT                                     ");
            query.append("           (SELECT safty_qty                                          ");
            query.append("           FROM TAPTSAFTYSTOCK aa                                     ");
            query.append("           WHERE aa.comp_no = a.comp_no                               ");
            query.append("           AND aa.wcode_id = a.wcode_id                               ");
            query.append("           AND aa.part_id = a.part_id) AS min_safty_qty               ");
            query.append("           ,SUM(a.stock_qty) AS tot_stock_qty                         ");
            query.append("           ,(SELECT SUM(aa.issue_qty)                                 ");
            query.append("           FROM TAPTISSLIST aa                                        ");
            query.append("           WHERE aa.comp_no =a.comp_no                                ");
            query.append("           AND aa.part_id = a.part_id                                 ");
            query.append("           AND aa.ptiss_status IN ('W','X')) AS current_using_qty     ");
            query.append("           ,(SELECT  SUM(aa.po_qty)                                   ");
            query.append("                FROM TAPTPOLIST aa                                    ");
            query.append("                WHERE aa.comp_no= a.comp_no                           ");
            query.append("                  AND UPPER(aa.polist_status) = UPPER('P')     		");
            query.append("                  AND aa.part_id = a.part_id) as ordered_qty          ");
            query.append("           ,(SELECT  SUM(aa.rec_qty)                                  ");
            query.append("                FROM TAPTPOLIST aa                                    ");
            query.append("                WHERE aa.comp_no= a.comp_no                           ");
            query.append("                  AND UPPER(aa.polist_status) = UPPER('P')            ");
            query.append("                  AND aa.part_id = a.part_id  ) as reced_qty          ");
            query.append("FROM TAPTSTOCK a, TAWAREHOUSE b, TAPARTS c                            ");
            query.append("WHERE 1=1                                                             ");
            query.append("  AND a.comp_no = b.comp_no                                           ");
            query.append("  AND a.wcode_id = b.wcode_id                                         ");
            query.append("  AND a.comp_no = c.comp_no                                           ");
            query.append("  AND a.part_id = c.part_id                                           ");
            query.append("  AND  b.wh_categ = 'PART'                                            ");
            query.append("  AND  c.part_categ = 'SPPT'                                          ");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.getAndQuery("a.wcode_id", user.getWcodeId());
            query.append("GROUP BY a.comp_no,a.wcode_id,b.wname,a.part_id,c.part_no,c.description+','+c.pt_size       ");
            query.append(") a                                                                   ");
            query.append("WHERE 1=1                                                             ");
//            query.append("  AND (ISNULL(a.min_safty_qty,0) - (ISNULL(a.tot_stock_qty,0) - ISNULL(a.current_using_qty,0))) > 0    ");
            query.append("  AND (ISNULL(a.min_safty_qty,0) - ((ISNULL(a.tot_stock_qty,0)+(ISNULL(a.ordered_qty,0)-ISNULL(a.reced_qty,0))) - ISNULL(a.current_using_qty,0))) > 0 		");

        }
        
        //New S/Parts in SAP(Today)
        if(resultMap.containsKey("SPMD"))
        {
            if(flag) query.append("UNION ALL        						");
            
            flag = true;
            
            query.append("SELECT 											 ");
            query.append("       'SPMD' type,                                ");
            query.append("       '"+resultMap.get("SPMD")+"' typeDesc,       ");
            query.append("        COUNT(1) count    						 ");
            query.append("FROM TXERPPARTS      								 ");
            query.append("WHERE REPLACE(SUBSTRING(received_date,1, 10),'-','') = CONVERT(VARCHAR, GETDATE(), 112)    ");

        }
        
        //New S/Parts in SAP(This Week)
        if(resultMap.containsKey("SPMW"))
        {
            if(flag) query.append("UNION ALL        						");
            
            flag = true;
            
            query.append("SELECT 											 ");
            query.append("       'SPMW' type,                                ");
            query.append("       '"+resultMap.get("SPMW")+"' typeDesc,       ");
            query.append("        COUNT(1) count     						 ");
            query.append("  FROM TXERPPARTS      							 ");
            query.append(" WHERE REPLACE(SUBSTRING(received_date,1, 10),'-','') > CONVERT(VARCHAR, DATEADD(dd, DATEPART(WEEKDAY, GETDATE())*(-1)+2, GETDATE()), 112)	");
            query.append("   AND REPLACE(SUBSTRING(received_date,1, 10),'-','') <= CONVERT(VARCHAR, DATEADD(dd, DATEPART(WEEKDAY, GETDATE())*(-1)+2+6, GETDATE()), 112)	");

        }
        
        //GR today
        if(resultMap.containsKey("SPRD"))
        {
            if(flag) query.append("UNION ALL        						");
            
            flag = true;
            
            query.append("SELECT 											 ");
            query.append("       'SPRD' type,                                ");
            query.append("       '"+resultMap.get("SPRD")+"' typeDesc,       ");
            query.append("        COUNT(1) count     						 ");
            query.append("FROM TXPTERPRECLIST      							 ");
            query.append("WHERE REPLACE(SUBSTRING(budat,1, 10),'-','') = CONVERT(VARCHAR, GETDATE(), 112)       ");

        }
        
        //GR this week
        if(resultMap.containsKey("SPRW"))
        {
            if(flag) query.append("UNION ALL        						");
            
            flag = true;
            
            query.append("SELECT 											 ");
            query.append("       'SPRW' type,                                ");
            query.append("       '"+resultMap.get("SPRW")+"' typeDesc,       ");
            query.append("        COUNT(1) count     						 ");
            query.append("  FROM TXPTERPRECLIST      					     ");
            query.append(" WHERE REPLACE(SUBSTRING(budat,1, 10),'-','') >= CONVERT(VARCHAR, DATEADD(dd, DATEPART(WEEKDAY, GETDATE())*(-1)+2, GETDATE()), 112)	");
            query.append("   AND REPLACE(SUBSTRING(budat,1, 10),'-','') <= CONVERT(VARCHAR, DATEADD(dd, DATEPART(WEEKDAY, GETDATE())*(-1)+2+6, GETDATE()), 112)	");

        }
        
        return getJdbcTemplate().queryForList(query.toString());
    }     
    
    
    public List findAlarmCode(User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                        ");
        query.append("       cdsysd_no code,                                        ");
        query.append("       ISNULL((select aa.key_name								");
        query.append("            from talang aa									");
        query.append("            where  lang = '"+loginUser.getLangId()+"'			");
        query.append("            and x.key_type = aa.key_type						");
        query.append("            and x.key_no = aa.key_no), x.description)			");
        query.append("       description											");
        query.append("FROM   TACDSYSD x                                             ");
        query.append("WHERE  cdsysm_id = (SELECT a.cdsysm_id                        ");
        query.append("                    FROM   TACDSYSM a                         ");
        query.append("                    WHERE  a.list_type = 'INIT_ALARM_LIST')   ");
        query.append("  AND is_use = 'Y'                                            ");
        query.append("ORDER BY ISNULL(ord_no, '99999999')                           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }


    /* (non-Javadoc)
     * @see dream.main.dao.MaDbListDAO#findDbList2(dream.main.dto.MaDbListDTO, java.util.Map, common.bean.User)
     */
    @Override
    public List findDbList2(MaDbListDTO maDbListDTO, Map resultMap, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }


    /* (non-Javadoc)
     * @see dream.main.dao.MaDbListDAO#findDbList3(dream.main.dto.MaDbListDTO, java.util.Map, common.bean.User)
     */
    @Override
    public List findDbList3(MaDbListDTO maDbListDTO, Map resultMap, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }


    /* (non-Javadoc)
     * @see dream.main.dao.MaDbListDAO#findDbList4(dream.main.dto.MaDbListDTO, java.util.Map, common.bean.User)
     */
    @Override
    public List findDbList4(MaDbListDTO maDbListDTO, Map resultMap, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }


    /* (non-Javadoc)
     * @see dream.main.dao.MaDbListDAO#findDbList5(dream.main.dto.MaDbListDTO, java.util.Map, common.bean.User)
     */
    @Override
    public List findDbList5(MaDbListDTO maDbListDTO, Map resultMap, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }


    /* (non-Javadoc)
     * @see dream.main.dao.MaDbListDAO#findDbList6(dream.main.dto.MaDbListDTO, java.util.Map, common.bean.User)
     */
    @Override
    public List findDbList6(MaDbListDTO maDbListDTO, Map resultMap, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }


    /* (non-Javadoc)
     * @see dream.main.dao.MaDbListDAO#findMainNoticeCode(common.bean.User, java.lang.String)
     */
    @Override
    public List findMainNoticeCode(User loginUser, String param1)
    {
        // TODO Auto-generated method stub
        return null;
    }


    /* (non-Javadoc)
     * @see dream.main.dao.MaDbListDAO#findChargeProf(common.bean.User)
     */
    @Override
    public String findChargeProf(User loginUser)
    {
        // TODO Auto-generated method stub
        return null;
    }

}