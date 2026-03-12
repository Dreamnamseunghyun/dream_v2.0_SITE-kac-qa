package enhance.kac.edu.trainrecord.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trainrecord.dao.LovEduTrainRecordListDAO;
import enhance.kac.edu.trainrecord.dto.LovEduTrainRecordListDTO;

/**
 * LOV 개인자격증 및 근무이력 dao
 * @author  hyosung
 * @version LovEduTrainRecordListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovEduTrainRecordListDAOTarget"
 * @spring.txbn id="lovEduTrainRecordListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovEduTrainRecordListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovEduTrainRecordListDAO
{
    public List findList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("      ''                AS seqNo              ");
        query.append("      ,y.description    AS deptDesc           ");
        query.append("      ,x.emp_name       AS empName            ");
        query.append("      ,x.emp_id         AS empId              ");
        query.append("      ,x.dept_id        AS deptId             ");
        query.append("        ,(SELECT a.eqloc_id                                   ");
        query.append("        FROM   TAEDUWORKTABLE a                               ");
        query.append("        WHERE  1=1                                            ");
        query.append("        AND    a.emp_id = x.emp_id        ");
        query.append("        AND    a.worktable_id = (SELECT b.worktable_id FROM TADAILYWORKTABLE b        ");
        query.append("                                 WHERE 1=1        ");
        query.append("                                 AND   b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')     ");
        query.append("                                 AND   b.emp_id = x.emp_id        ");
        query.append("                                 AND   b.comp_no = x.comp_no      ");
        query.append("                                 )        ");
        query.append("        ) AS eqlocId              ");
        query.append("      ,(SELECT b.full_desc                                    ");
        query.append("        FROM   TAEDUWORKTABLE a INNER JOIN TAEQLOC b          ");
        query.append("          ON a.comp_no = b.comp_no                            ");
        query.append("          AND a.eqloc_id = b.eqloc_id                         ");
        query.append("        WHERE 1=1                                             ");
        query.append("        AND   a.emp_id = x.emp_id     ");
        query.append("        AND    a.worktable_id = (SELECT b.worktable_id FROM TADAILYWORKTABLE b        ");
        query.append("                                 WHERE 1=1        ");
        query.append("                                 AND   b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')     ");
        query.append("                                 AND   b.emp_id = x.emp_id        ");
        query.append("                                 AND   b.comp_no = x.comp_no      ");
        query.append("                                 )        ");
        query.append("        )  AS eqlocDesc               ");
        query.append("FROM  TAEMP x                                 ");
        query.append("      ,TADEPT y                               ");
        query.append("WHERE 1=1                                     ");
        query.append("AND   x.comp_no = y.comp_no                   ");
        query.append("AND   x.dept_id = y.dept_id                   ");
        query.append("AND   x.is_join = 'Y'         ");
        query.append(this.getWhere(lovEduTrainRecordListDTO,user,conditionMap));
        
        /*query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.dept_id", lovEduTrainRecordListDTO.getDeptId());
        query.getLikeQuery("y.description", lovEduTrainRecordListDTO.getDeptDesc());
        query.getAndQuery("x.emp_id", lovEduTrainRecordListDTO.getEmpId());
        query.getLikeQuery("x.emp_name", lovEduTrainRecordListDTO.getEmpName());
        if(!"".equals(lovEduTrainRecordListDTO.getEduCertId()) && lovEduTrainRecordListDTO.getEduCertId() != null)
        {
            query.append("AND   x.emp_id IN (SELECT                             ");
            query.append("                         a.emp_id                     ");
            query.append("                   FROM  TAEDUUSRCERT a               ");
            query.append("                   WHERE 1=1                          ");
            query.append("                   AND   a.eduusrcert_status = 'I'    ");
            query.getAndQuery("a.comp_no", conditionMap);
            query.getAndQuery("a.educert_id", lovEduTrainRecordListDTO.getEduCertId());
            query.append("                  )                                   ");
        }
        if(!"".equals(lovEduTrainRecordListDTO.getEduCertDesc()) && lovEduTrainRecordListDTO.getEduCertDesc() != null)
        {
            query.append("AND   x.emp_id IN (SELECT                             ");
            query.append("                         a.emp_id                     ");
            query.append("                   FROM  TAEDUUSRCERT a               ");
            query.append("                         ,TAEDUCERT b                 ");
            query.append("                   WHERE 1=1                          ");
            query.append("                   AND   a.comp_no = b.comp_no        ");
            query.append("                   AND   a.educert_id = b.educert_id  ");
            query.append("                   AND   a.eduusrcert_status = 'I'    ");
            query.getAndQuery("a.comp_no", conditionMap);
            query.getLikeQuery("b.description", lovEduTrainRecordListDTO.getEduCertDesc());
            query.append("                  )                                   ");
        }
        if(!"".equals(lovEduTrainRecordListDTO.getEqCtgId()) && lovEduTrainRecordListDTO.getEqCtgId() != null)
        {
            query.append("AND emp_id IN (SELECT");
            query.append("                     z.emp_id");
            query.append("               FROM  TAEDUWORKTABLE z                                     ");
            query.append("             ,(SELECT                                             ");
            query.append("                     a.comp_no                                    ");
            query.append("                     ,a.worktable_id                              ");
            query.append("                     ,a.eqctg_id                                  ");
            query.append("                     ,a.emp_id                                    ");
            query.append("               FROM  TADAILYEQTYPETABLE a                         ");
            query.append("               WHERE 1=1                                          ");
            query.getAndQuery("a.eqctg_id", lovEduTrainRecordListDTO.getEqCtgId());
            query.append("               GROUP BY a.comp_no, a.worktable_id, a.eqctg_id, a.emp_id   ");
            query.append("             ) zz                                                 ");
            query.append("       WHERE 1=1                                                  ");
            query.append("       AND   z.comp_no = zz.comp_no                               ");
            query.append("       AND   z.worktable_id = zz.worktable_id                     ");
            query.append("       AND   z.emp_id = zz.emp_id                                 ");
            query.getAndQuery("z.comp_no", user.getCompNo());
            query.append("              )                                                   ");
        }
        if(!"".equals(lovEduTrainRecordListDTO.getEqCtgDesc()) && lovEduTrainRecordListDTO.getEqCtgDesc() != null)
        {
            query.append("AND emp_id IN (SELECT                                                     ");
            query.append("                     z.emp_id                                             ");
            query.append("               FROM  TAEDUWORKTABLE z                                     ");
            query.append("                     ,(SELECT                                             ");
            query.append("                             a.comp_no                                    ");
            query.append("                             ,a.worktable_id                              ");
            query.append("                             ,a.eqctg_id                                  ");
            query.append("                             ,a.emp_id                                    ");
            query.append("                       FROM  TADAILYEQTYPETABLE a                         ");
            query.append("                       WHERE 1=1                                          ");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("                       AND   a.eqctg_id IN (SELECT                        ");
            query.append("                                                  aa.eqctg_id             ");
            query.append("                                            FROM  TAEQCTG aa              ");
            query.append("                                            WHERE 1=1                     ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.getAndQuery("aa.description", lovEduTrainRecordListDTO.getEqCtgDesc());
            query.append("                                           )                              ");
            query.append("                       GROUP BY a.comp_no, a.worktable_id, a.eqctg_id, a.emp_id   ");
            query.append("                      ) zz                                                ");
            query.append("               WHERE 1=1                                                  ");
            query.append("               AND   z.comp_no = zz.comp_no                               ");
            query.append("               AND   z.worktable_id = zz.worktable_id                     ");
            query.append("               AND   z.emp_id = zz.emp_id                                 ");
            query.getAndQuery("z.comp_no", user.getCompNo());
            query.append("              )                                                           ");
        }*/
        
        query.append("ORDER BY x.emp_id                     ");
        
        return getJdbcTemplate().queryForList(query.toString(lovEduTrainRecordListDTO.getIsLoadMaxCount(), lovEduTrainRecordListDTO.getFirstRow()));

//        return getJdbcTemplate().queryForList(query.toString());
    }

    public String getWhere(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user, Map<String, String> conditionMap)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.dept_id", lovEduTrainRecordListDTO.getDeptId());
        query.getLikeQuery("y.description", lovEduTrainRecordListDTO.getDeptDesc());
        query.getAndQuery("x.emp_id", lovEduTrainRecordListDTO.getEmpId());
        query.getLikeQuery("x.emp_name", lovEduTrainRecordListDTO.getEmpName());
        if(!"".equals(lovEduTrainRecordListDTO.getEduCertId()) && lovEduTrainRecordListDTO.getEduCertId() != null)
        {
            query.append("AND   x.emp_id IN (SELECT                             ");
            query.append("                         a.emp_id                     ");
            query.append("                   FROM  TAEDUUSRCERT a               ");
            query.append("                   WHERE 1=1                          ");
            query.append("                   AND   a.eduusrcert_status = 'I'    ");
            query.getAndQuery("a.comp_no", conditionMap);
            query.getAndQuery("a.educert_id", lovEduTrainRecordListDTO.getEduCertId());
            query.append("                  )                                   ");
        }
        if(!"".equals(lovEduTrainRecordListDTO.getEduCertDesc()) && lovEduTrainRecordListDTO.getEduCertDesc() != null)
        {
            query.append("AND   x.emp_id IN (SELECT                             ");
            query.append("                         a.emp_id                     ");
            query.append("                   FROM  TAEDUUSRCERT a               ");
            query.append("                         ,TAEDUCERT b                 ");
            query.append("                   WHERE 1=1                          ");
            query.append("                   AND   a.comp_no = b.comp_no        ");
            query.append("                   AND   a.educert_id = b.educert_id  ");
            query.append("                   AND   a.eduusrcert_status = 'I'    ");
            query.getAndQuery("a.comp_no", conditionMap);
            query.getLikeQuery("b.description", lovEduTrainRecordListDTO.getEduCertDesc());
            query.append("                  )                                   ");
        }
        if(!"".equals(lovEduTrainRecordListDTO.getEqCtgId()) && lovEduTrainRecordListDTO.getEqCtgId() != null)
        {
            query.append("AND emp_id IN (SELECT");
            query.append("                     z.emp_id");
            query.append("               FROM  TAEDUWORKTABLE z                                     ");
            query.append("             ,(SELECT                                             ");
            query.append("                     a.comp_no                                    ");
            query.append("                     ,a.worktable_id                              ");
            query.append("                     ,a.eqctg_id                                  ");
            query.append("                     ,a.emp_id                                    ");
            query.append("               FROM  TAEDUWORKEQCTG a                             ");
            query.append("               WHERE 1=1                                          ");
            query.getAndQuery("a.eqctg_id", lovEduTrainRecordListDTO.getEqCtgId());
//            query.append("               GROUP BY a.comp_no, a.worktable_id, a.eqctg_id, a.emp_id   ");
            query.append("             ) zz                                                 ");
            query.append("       WHERE 1=1                                                  ");
            query.append("       AND   z.comp_no = zz.comp_no                               ");
            query.append("       AND   z.worktable_id = zz.worktable_id                     ");
            query.append("       AND   z.emp_id = zz.emp_id                                 ");
            query.getAndQuery("z.comp_no", user.getCompNo());
            query.append("              )                                                   ");
        }
        if(!"".equals(lovEduTrainRecordListDTO.getEqCtgDesc()) && lovEduTrainRecordListDTO.getEqCtgDesc() != null)
        {
            query.append("AND emp_id IN (SELECT                                                     ");
            query.append("                     z.emp_id                                             ");
            query.append("               FROM  TAEDUWORKTABLE z                                     ");
            query.append("                     ,(SELECT                                             ");
            query.append("                             a.comp_no                                    ");
            query.append("                             ,a.worktable_id                              ");
            query.append("                             ,a.eqctg_id                                  ");
            query.append("                             ,a.emp_id                                    ");
            query.append("                       FROM  TAEDUWORKEQCTG a                             ");
            query.append("                       WHERE 1=1                                          ");
            query.getAndQuery("a.comp_no", user.getCompNo());
            query.append("                       AND   a.eqctg_id IN (SELECT                        ");
            query.append("                                                  aa.eqctg_id             ");
            query.append("                                            FROM  TAEQCTG aa              ");
            query.append("                                            WHERE 1=1                     ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.getAndQuery("aa.description", lovEduTrainRecordListDTO.getEqCtgDesc());
            query.append("                                           )                              ");
            query.append("                       GROUP BY a.comp_no, a.worktable_id, a.eqctg_id, a.emp_id   ");
            query.append("                      ) zz                                                ");
            query.append("               WHERE 1=1                                                  ");
            query.append("               AND   z.comp_no = zz.comp_no                               ");
            query.append("               AND   z.worktable_id = zz.worktable_id                     ");
            query.append("               AND   z.emp_id = zz.emp_id                                 ");
            query.getAndQuery("z.comp_no", user.getCompNo());
            query.append("              )                                                           ");
        }
        if(!"".equals(lovEduTrainRecordListDTO.getWrkGroup())||lovEduTrainRecordListDTO.getWrkGroup()==null)
		{
        	query.append("AND emp_id IN (SELECT aa.emp_id 		");
        	query.append("                         FROM TAWRKGROUP aa, TAEMPWRKSPC bb		");
        	query.append("                         WHERE aa.comp_no =bb.comp_no		");
        	query.append("                         AND aa.emp_id= bb.emp_id		");
        	query.append("                         AND aa.wrkspc_type=bb.wrkspc_type		");
        	query.getAndQuery("aa.wrk_group", lovEduTrainRecordListDTO.getWrkGroup());
        	query.append("                         )		");

		}
        
        return query.toString();
    }
    
    public List findCertList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("      ''                AS seqNo              ");
        query.append("      ,y.description    AS eduUserCertDesc    ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','','"+user.getLangId()+"') AS eduUsrCertTypeDesc         ");
        query.append("      ,SFACODE_TO_DESC(x.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','','"+user.getLangId()+"')   AS eduUsrCertStatusDesc ");
        query.append("      ,x.educert_id     AS eduCertId          ");
        query.append("FROM  TAEDUUSRCERT x                          ");
        query.append("      ,TAEDUCERT y                            ");
        query.append("WHERE 1=1                                     ");
        query.append("AND   x.comp_no = y.comp_no                   ");
        query.append("AND   x.educert_id = y.educert_id             ");
        query.append("AND   x.eduusrcert_status = 'I'               ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.emp_id", lovEduTrainRecordListDTO.getSelectEmpId());
        query.getAndQuery("x.educert_id", lovEduTrainRecordListDTO.getEduCertId());
        query.getLikeQuery("y.description", lovEduTrainRecordListDTO.getEduCertDesc());
        query.append("ORDER BY y.description DESC                   ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findWorkList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                            ");
        query.append("      ''                        AS seqNo                          ");
        query.append("      ,x.workHistDesc           AS workHistDesc                   ");
        query.append("      ,(SELECT                                                    ");
        query.append("              b.full_desc                                         ");
        query.append("        FROM  TAEQCTG b                                           ");
        query.append("        WHERE 1=1                                                 ");
        query.append("        AND   b.eqctg_id = x.eqCtgId                              ");
        query.append("      )                         AS eqCtgDesc                      ");
        query.append("      ,x.workStartDate          AS workStartDate                  ");
        query.append("      ,x.workEndDate            AS workEndDate                    ");
        query.append("      ,x.workTime               AS workTime                       ");
        query.append("      ,x.workDate               AS workDate                       ");
        query.append("      ,x.eqCtgId                AS eqCtgId                        ");
        query.append("      ,x.empId                  AS empId                          ");
        query.append("      ,x.workTableId            AS workTableId                    ");
        query.append("FROM  (SELECT                                                     ");
        query.append("             (SELECT                                              ");
        query.append("                    a.full_desc                                   ");
        query.append("              FROM  TAEQLOC a                                     ");
        query.append("              WHERE 1=1                                           ");
        query.append("              AND   a.comp_no = z.comp_no                         ");
        query.append("              AND   a.eqloc_id = z.eqloc_id                       ");
        query.append("             )                         AS workHistDesc            ");
        query.append("             ,z.work_start_date        AS workStartDate           ");
        query.append("             ,z.work_end_date          AS workEndDate             ");
        query.append("             ,z.total_work_time        AS workTime                ");
        query.append("             ,TO_CHAR(TO_DATE(NVL(z.work_end_date, TO_CHAR(SYSDATE, 'YYYYMMDD')), 'YYYYMMDD') ");
        query.append("              - TO_DATE(z.work_start_date, 'YYYYMMDD')) AS workDate                           ");
        query.append("             ,zz.eqctg_id              AS eqCtgId                 ");
        query.append("             ,z.emp_id                 AS empId                   ");
        query.append("             ,z.worktable_id           AS workTableId             ");
        query.append("       FROM  TAEDUWORKTABLE z                                     ");
        query.append("             ,(SELECT                                             ");
        query.append("                     a.comp_no                                    ");
        query.append("                     ,a.worktable_id                              ");
        query.append("                     ,a.eqctg_id                                  ");
        query.append("                     ,a.emp_id                                    ");
        query.append("               FROM  TAEDUWORKEQCTG a                             ");
        query.append("               WHERE 1=1                                          ");
//        query.append("               GROUP BY a.comp_no, a.worktable_id, a.eqctg_id, a.emp_id   ");
        query.append("             ) zz                                                 ");
        query.append("       WHERE 1=1                                                  ");
        query.append("       AND   z.comp_no = zz.comp_no                               ");
        query.append("       AND   z.worktable_id = zz.worktable_id                     ");
        query.append("       AND   z.emp_id = zz.emp_id                                 ");
        query.getAndQuery("z.comp_no", user.getCompNo());
        query.getAndQuery("z.emp_id", lovEduTrainRecordListDTO.getSelectEmpId());
        query.append("       UNION ALL                                                  ");
        query.append("       SELECT                                                     ");
        query.append("             y.description             AS workHistDesc            ");
        query.append("             ,y.work_start_date        AS workStartDate           ");
        query.append("             ,y.work_end_date          AS workEndDate             ");
        query.append("             ,y.work_time              AS workTime                ");
        query.append("             ,y.work_date              AS workDate                ");
        query.append("             ,y.eqctg_id               AS eqCtgId                 ");
        query.append("             ,y.emp_id                 AS empId                   ");
        query.append("             ,y.workhisttime_id        AS workTableId             ");
        query.append("       FROM  TAEDUWORKHISTTIME y                                  ");
        query.append("       WHERE 1=1                                                  ");
        query.getAndQuery("y.comp_no", user.getCompNo());
        query.getAndQuery("y.emp_id", lovEduTrainRecordListDTO.getSelectEmpId());
        query.append("      ) x                                                         ");
        query.append("WHERE 1=1                                                         ");
        query.getAndQuery("eqCtgId", lovEduTrainRecordListDTO.getEqCtgId());
        if(!"".equals(lovEduTrainRecordListDTO.getEqCtgDesc()) && lovEduTrainRecordListDTO.getEqCtgDesc() != null)
        {
            query.append("AND   eqCtgId IN (SELECT              ");
            query.append("                        aa.eqctg_id   ");
            query.append("                  FROM  TAEQCTG aa    ");
            query.append("                  WHERE 1=1           ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.getAndQuery("aa.description", lovEduTrainRecordListDTO.getEqCtgDesc());
            query.append("                 )                    ");
        }
        /*
        if(!"".equals(lovEduTrainRecordListDTO.getEqCtgId()) && lovEduTrainRecordListDTO.getEqCtgId() != null)
        {
            query.append("AND   eqCtgId IN (SELECT                                                                      ");
            query.append("                        a1.eqctg_id       AS eqctg_id                                         ");
            query.append("                  FROM  TAEQCTG a1                                                            ");
            query.append("                  WHERE 1=1                                                                   ");
            query.append("                  AND   a1.eqctg_id != '" + lovEduTrainRecordListDTO.getEqCtgId() + "'        ");
            query.append("                  START WITH a1.eqctg_id = '" + lovEduTrainRecordListDTO.getEqCtgId() + "'    ");
            query.append("                  CONNECT BY PRIOR a1.eqctg_id = a1.p_eqctg_id                                ");
            query.append("                  UNION ALL                                                                   ");
            query.append("                  SELECT                                                                      ");
            query.append("                        a2.eqctg_id       AS eqctg_id                                         ");
            query.append("                  FROM  TAEQCTG a2                                                            ");
            query.append("                  WHERE 1=1                                                                   ");
            query.append("                  START WITH a2.eqctg_id = '" + lovEduTrainRecordListDTO.getEqCtgId() + "'    ");
            query.append("                  CONNECT BY PRIOR a2.p_eqctg_id = a2.eqctg_id                                ");
            query.append("                 )                                                                            ");
        }
        */
        query.append("ORDER BY x.eqCtgId, x.workStartDate DESC                                     ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }


    public List findWrkgrpList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                    		");
        query.append("        ''                                                            seqNo               		");
        query.append("       ,x.comp_no                                                     compNo              		");
        query.append("       ,x.wrkgroup_id                                                 wrkgroupId          		");
        query.append("       ,x.wrk_group                                                   wrkGroup            		");
        query.append("       ,SFACODE_TO_DESC(x.wrk_group,'WRK_GROUP','SYS','','ko')        wrkGroupDesc        		");
        query.append("       ,x.wrkspc_type                                                 wrkspcType          		");
        query.append("       ,SFACODE_TO_DESC(x.wrkspc_type,'WRKSPC_TYPE','SYS','','ko')    wrkspcTypeDesc      		");
        query.append("       ,y.wrkspc_grade                                                wrkscpGrade         		");
        query.append("       ,SFACODE_TO_DESC(y.wrkspc_grade,'WRKSPC_GRADE','SYS','','ko')  wrkspcGradeDesc     		");
        query.append("FROM TAWRKGROUP x   INNER JOIN TAEMPWRKSPC y          											");
        query.append("ON x.emp_id=y.emp_id AND x.wrkspc_type=y.wrkspc_type AND x.comp_no=y.comp_no              		");
        query.append("WHERE 1=1     		");
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.emp_id", lovEduTrainRecordListDTO.getSelectEmpId());
        query.getAndQuery("x.wrk_group", lovEduTrainRecordListDTO.getWrkGroup());
        query.append("ORDER BY x.wrkgroup_id DESC                   ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
	@Override
	public String findTotalCount(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user,
			Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT                                                                                    ");
		query.append("       COUNT(1)                                                                          	");   
		query.append("FROM  TAEMP x                         ");
	    query.append("      ,TADEPT y                       ");
	    query.append("WHERE 1=1                             ");
	    query.append("AND   x.comp_no = y.comp_no           ");
	    query.append("AND   x.dept_id = y.dept_id           ");
	    query.append("AND   x.is_join = 'Y'                 ");
		query.append(this.getWhere(lovEduTrainRecordListDTO,user,conditionMap));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}
