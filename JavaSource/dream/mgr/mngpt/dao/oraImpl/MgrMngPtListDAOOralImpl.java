package dream.mgr.mngpt.dao.oraImpl;

import java.util.List;
import java.util.Map;

import com.ubidcs.jdf.util.StringTokenizer;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.mgr.mngpt.dao.MgrMngPtListDAO;
import dream.mgr.mngpt.dto.MgrMngPtCommonDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="mgrMngPtListDAOTarget"
 * @spring.txbn id="mgrMngPtListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrMngPtListDAOOralImpl extends BaseJdbcDaoSupportOra implements MgrMngPtListDAO
{
    public List findOriList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        boolean flag = false;
        
        query.append("SELECT                                            ");
        query.append("      ''                        AS isDelCheck     ");
        query.append("      ,''                       AS seqNo          ");
        query.append("      ,SFACODE_TO_DESC(x.oriTableType, 'TABLE_TYPE','SYS','" + compNo + "','" + user.getLang() + "') AS oriTableTypeDesc  ");
        query.append("      ,x.yyyy                   AS yyyy           ");
        query.append("      ,x.dataCnt                AS dataCnt        ");
        query.append("      ,x.oriTableName           AS oriTableName   ");
        query.append("      ,x.oriTableDesc           AS oriTableDesc   ");
        query.append("      ,x.oriTableType           AS oriTableType   ");
        query.append("      ,x.oriTableId             AS oriTableId     ");
        query.append("FROM  (                                           ");

        List resultList = this.findA01(mgrMngPtCommonDTO, user);
        for(Object resultMap : resultList)
        {
            Map resultM = (Map)resultMap;
            
            String dataCnt  = String.valueOf(resultM.get("DATACNT"));
            String yyyy = String.valueOf(resultM.get("YYYY"));
            
            if(flag)
            {
                query.append("       UNION ALL");
            }
            flag = true;
            query.append("       SELECT                                     ");
            query.append("             a.description      AS oriTableDesc   ");
            query.append("             ,'" + yyyy + "'    AS yyyy           ");
            query.append("             ,'" + dataCnt + "' AS dataCnt        ");
            query.append("             ,a.oritable_name   AS oriTableName   ");
            query.append("             ,a.oritable_type   AS oriTableType   ");
            query.append("             ,a.oritable_id     AS oriTableId     ");
            query.append("       FROM  TAMNGPTORI a                         ");
            query.append("       WHERE 1=1                                  ");
            query.getAndQuery("a.comp_no", compNo);
        }
        
        query.append("      ) x                                         ");
        query.append("ORDER BY x.oriTableType, x.yyyy                   ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findCopyList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                    ");
        query.append("      ''                AS isDelCheck                                     ");
        query.append("      ,''               AS seqNo                                          ");
        query.append("      ,SFACODE_TO_DESC(a.copytable_type, 'TABLE_TYPE','SYS','" + compNo + "','" + user.getLang() + "') AS copyTableTypeDesc   ");
        query.append("      ,CASE                                                               ");

        List resultList = this.findCopyGroupList(mgrMngPtCommonDTO, user);
        for(Object resultMap : resultList)
        {
            Map resultM = (Map)resultMap;
            
            String copyType  = String.valueOf(resultM.get("COPYTYPE"));
            String copyVersion = String.valueOf(resultM.get("COPYVERSION"));
            String copyTable = String.valueOf(resultM.get("COPYTABLE"));
            
            if(copyTable.indexOf(",") > -1)
            {
                StringTokenizer st = new StringTokenizer(copyTable, ",");
                query.append("            WHEN a.copytable_type = '" + copyType + "' AND a.copytable_version = '" + copyVersion + "'   ");
                query.append("            THEN (     ");
                while(st.hasMoreTokens()) 
                {
                    query.append("                  (SELECT             ");
                    query.append("                         COUNT(*)     ");
                    query.append("                   FROM  " + st.nextToken().trim() + "      ");
                    query.append("                   WHERE 1=1          ");
                    query.append("                  )                   ");
                    query.append("                  +                   ");
                }
                query.append("                  0                   ");
                query.append("                 )                    ");
            }
            else
            {
                query.append("            WHEN a.copytable_type = '" + copyType + "' AND a.copytable_version = '" + copyVersion + "'    ");
                query.append("            THEN ((SELECT                     ");
                query.append("                         COUNT(*)             ");
                query.append("                   FROM  " + copyTable + "    ");
                query.append("                   WHERE 1=1                  ");
                query.append("                  )                           ");
                query.append("                 )                            ");
                
            }
        }
        
        query.append("            ELSE 0                                ");
        query.append("       END                  AS dataCnt            ");
        query.append("      ,a.REMARK             AS REMARK             ");
        query.append("      ,a.copytable_name     AS copyTableName      ");
        query.append("      ,a.copytable_type     AS copyTableType      ");
        query.append("      ,a.copytable_version  AS copyTableVersion   ");
        query.append("      ,a.copytable_id       AS copyTableId        ");
        query.append("FROM  TAMNGPTCOPY a                               ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("a.comp_no", compNo);
        
        return getJdbcTemplate().queryForList(query.toString(mgrMngPtCommonDTO.getIsLoadMaxCount(),mgrMngPtCommonDTO.getFirstRow()));
    }
    
    private List findA01(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      SUM(datacnt) AS datacnt                     ");
        query.append("      ,yyyy AS yyyy                               ");
        query.append("FROM  (SELECT                                     ");
        query.append("             COUNT(*) AS datacnt                  ");
        query.append("             ,SUBSTR(a.plan_date, 0, 4) AS yyyy   ");
        query.append("       FROM  TAPMINSDSCHED a                      ");
        query.append("       WHERE 1=1                                  ");
        query.getStringEqualQuery("a.comp_no", compNo);
        query.append("       GROUP BY SUBSTR(a.plan_date, 0, 4)         ");
        query.append("       UNION ALL                                  ");
        query.append("       SELECT                                     ");
        query.append("             COUNT(*) AS datacnt                  ");
        query.append("             ,SUBSTR(a.wkor_date, 0, 4) AS yyyy   ");
        query.append("       FROM  TAPMINSDLIST a                       ");
        query.append("       WHERE 1=1                                  ");
        query.getStringEqualQuery("a.comp_no", compNo);
        query.append("       GROUP BY SUBSTR(a.wkor_date, 0, 4)         ");
        query.append("       UNION ALL                                  ");
        query.append("       SELECT                                     ");
        query.append("             COUNT(*) AS dataCnt                  ");
        query.append("             ,SUBSTR(a.wkor_date, 0, 4) AS yyyy   ");
        query.append("       FROM  TAPMINSDLIST a                       ");
        query.append("             ,TAPMINSDPOINT b                     ");
        query.append("       WHERE 1=1                                  ");
        query.getStringEqualQuery("a.comp_no", compNo);
        query.append("       AND   a.comp_no = b.comp_no                ");
        query.append("       AND   a.pminsdlist_id = b.pminsdlist_id    ");
        query.append("       GROUP BY SUBSTR(a.wkor_date, 0, 4)         ");
        query.append(")                                                 ");
        query.append("GROUP BY yyyy                                     ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    private List findCopyGroupList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                        ");
        query.append("      copytable_type        AS copyType                       ");
        query.append("      ,copytable_version    AS copyVersion                    ");
        query.append("      ,copytable_name       AS copyTable                      ");
        query.append("FROM  TAMNGPTCOPY                                             ");
        query.append("WHERE 1=1                                                     ");
        query.getStringEqualQuery("comp_no", compNo);
        query.getStringEqualQuery("copytable_type", mgrMngPtCommonDTO.getSelectOriTableType());
        query.append("GROUP BY copytable_type, copytable_version, copytable_name    ");
        query.append("ORDER BY copytable_type, copytable_version, copytable_name    ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public int moveDataList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser)
    {
        QueryBuffer query = null;
        QueryBuffer query2 = null;
        int returnValue = 0;
        
        String oriTableType = mgrMngPtCommonDTO.getCheckOriTableType();
        String oriYyyy = mgrMngPtCommonDTO.getCheckOriYyyy();
        String copyTableVersion = mgrMngPtCommonDTO.getCheckCopyTableVersion();
        
        List targetTableList = this.findMoveTargetList(mgrMngPtCommonDTO, loginUser);
        
        for(Object resultMap : targetTableList)
        {
            Map resultM = (Map)resultMap;
            
            String targetTableName = String.valueOf(resultM.get("TARGETTABLENAME"));
            
            if("A01".equals(oriTableType))
            {
                if(targetTableName.indexOf(",") > -1)
                {
                    StringTokenizer st = new StringTokenizer(targetTableName, ",");
                    StringTokenizer st2 = new StringTokenizer(targetTableName, ",");
                    String oriTableName = "";
                    String copyTableName = "";
                    
                    while(st.hasMoreTokens()) 
                    {
                        query = new QueryBuffer();
                        oriTableName = st.nextToken().trim();
                        copyTableName = oriTableName + "_" + copyTableVersion;
                    
                        query.append("INSERT INTO " + copyTableName + "     ");
                        query.append("SELECT                                ");
                        query.append("      *                               ");
                        query.append("FROM  " + oriTableName + "            ");
                        query.append("WHERE 1=1                             ");
                        if("TAPMINSDSCHED".equals(oriTableName))
                        {
                            query.append("AND   SUBSTR(plan_date, 0 ,4) = '" + oriYyyy + "' ");
                        }
                        else if("TAPMINSDLIST".equals(oriTableName))
                        {
                            query.append("AND   SUBSTR(wkor_date, 0, 4) = '" + oriYyyy + "' ");
                        }
                        else if("TAPMINSDPOINT".equals(oriTableName))
                        {
                            query.append("AND   (pminsdlist_id, pm_id) IN (SELECT               ");
                            query.append("                                       pminsdlist_id  ");
                            query.append("                                       ,pm_id         ");
                            query.append("                                 FROM  TAPMINSDLIST   ");
                            query.append("                                 WHERE 1=1            ");
                            query.append("                                 AND   SUBSTR(wkor_date, 0, 4) = '" + oriYyyy + "'    ");
                            query.append("                                )                     ");
                        }
                        
                        returnValue += this.getJdbcTemplate().update(query.toString());
                    }

                    while(st2.hasMoreTokens()) 
                    {
                        query2 = new QueryBuffer();
                        oriTableName = st2.nextToken().trim();
                        copyTableName = oriTableName + "_" + copyTableVersion;
                        
                        query2.append("DELETE " + oriTableName + "     ");
                        query2.append("WHERE 1=1                             ");
                        if("TAPMINSDSCHED".equals(oriTableName))
                        {
                            query2.append("AND   SUBSTR(plan_date, 0 ,4) = '" + oriYyyy + "' ");
                        }
                        else if("TAPMINSDLIST".equals(oriTableName))
                        {
                            query2.append("AND   SUBSTR(wkor_date, 0, 4) = '" + oriYyyy + "' ");
                        }
                        else if("TAPMINSDPOINT".equals(oriTableName))
                        {
                            query2.append("AND   (pminsdlist_id, pm_id) IN (SELECT               ");
                            query2.append("                                       pminsdlist_id  ");
                            query2.append("                                       ,pm_id         ");
                            query2.append("                                 FROM  TAPMINSDLIST   ");
                            query2.append("                                 WHERE 1=1            ");
                            query2.append("                                 AND   SUBSTR(wkor_date, 0, 4) = '" + oriYyyy + "'    ");
                            query2.append("                                )                     ");
                        }

                        returnValue += this.getJdbcTemplate().update(query2.toString());
                    }
                }
            }
        }
        
        return returnValue;
    }
    
    private List findMoveTargetList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = loginUser.getCompNo();
        
        query.append("SELECT                                        ");
        query.append("      oritable_name       AS targetTableName  ");
        query.append("FROM  TAMNGPTORI                              ");
        query.append("WHERE 1=1                                     ");
        query.getStringEqualQuery("comp_no", compNo);
        query.getStringEqualQuery("oritable_type", mgrMngPtCommonDTO.getCheckOriTableType());
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    public int deleteDataList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        int returnValue  = 0;
        
        String copyTableType = mgrMngPtCommonDTO.getCheckCopyTableType();
        String copyTableVersion = mgrMngPtCommonDTO.getCheckCopyTableVersion();
        
        List targetTableList = this.findDeleteTargetList(mgrMngPtCommonDTO, loginUser);
        
        for(Object resultMap : targetTableList)
        {
            Map resultM = (Map)resultMap;
            
            String targetTableName = String.valueOf(resultM.get("TARGETTABLENAME"));
            
            if("A01".equals(copyTableType))
            {
                if(targetTableName.indexOf(",") > -1)
                {
                    StringTokenizer st = new StringTokenizer(targetTableName, ",");
                    String copyTableName = "";
                    
                    while(st.hasMoreTokens()) 
                    {
                        query = new QueryBuffer();
                        copyTableName = st.nextToken().trim();
                        
                        query.append("DELETE " + copyTableName + "  ");
                        query.append("WHERE 1=1                     ");

                        returnValue += this.getJdbcTemplate().update(query.toString());
                    }
                }
            }
        }
        
        return returnValue;
    }
    
    private List findDeleteTargetList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = loginUser.getCompNo();
        
        query.append("SELECT                                        ");
        query.append("      copytable_name      AS targetTableName  ");
        query.append("FROM  TAMNGPTCOPY                             ");
        query.append("WHERE 1=1                                     ");
        query.getStringEqualQuery("comp_no", compNo);
        query.getStringEqualQuery("copytable_type", mgrMngPtCommonDTO.getCheckCopyTableType());
        query.getStringEqualQuery("copytable_version", mgrMngPtCommonDTO.getCheckCopyTableVersion());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public void dropTableList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        this.getJdbcTemplate().execute(query.toString());
    }
}
