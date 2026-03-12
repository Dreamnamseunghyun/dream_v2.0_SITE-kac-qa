package enhance.kac.edu.mng.tch.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.tch.dao.EduMngTchInfoListDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;

/**
 * 교관관리 - 목록 dao
 * @author  hyosung
 * @version EduMngTchInfoListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduMngTchInfoListDAOTarget"
 * @spring.txbn id="eduMngTchInfoListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngTchInfoListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngTchInfoListDAO
{
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                            ");
        query.append("      ''                                AS isDelCheck             ");
        query.append("      ,''                               AS seqNo                  ");
        query.append("      ,(SELECT                                                    ");
        query.append("              a.full_desc                                         ");
        query.append("        FROM  TAEQLOC a                                           ");
        query.append("        WHERE 1=1                                                 ");
        query.append("        AND   a.comp_no = x.comp_no                               ");
        query.append("        AND   a.eqloc_id = x.eqloc_id                             ");
        query.append("      )                                 AS eqLocDesc              ");
        query.append("      ,(SELECT                                                    ");
        query.append("              b.full_desc                                         ");
        query.append("        FROM  TAEQCTG b                                           ");
        query.append("        WHERE 1=1                                                 ");
        query.append("        AND   b.comp_no = y.comp_no                               ");
        query.append("        AND   b.eqctg_id = y.eqctg_id                             ");
        query.append("      )                                 AS eqCtgDesc              ");
        query.append("      ,x.work_start_date                AS workStartDate          ");
        query.append("      ,x.work_end_date                  AS workEndDate            ");
        query.append("      ,y.eqctg_id                       AS eqCtgId                ");
        query.append("      ,x.eqloc_id                       AS eqLocId                ");
        query.append("      ,x.emp_id                         AS empId                  ");
        query.append("      ,x.worktable_id                   AS workTableId            ");
        query.append("FROM  TAEDUWORKTABLE x                                            ");
        query.append("      ,(SELECT                                                    ");
        query.append("              c.comp_no                                           ");
        query.append("              ,c.worktable_id                                     ");
        query.append("              ,c.eqctg_id                                         ");
        query.append("              ,c.emp_id                                           ");
        query.append("        FROM  TAEDUWORKEQCTG c                                    ");
        query.append("        WHERE 1=1                                                 ");
        query.getAndQuery("c.comp_no", compNo);
//        query.append("        GROUP BY c.comp_no, c.worktable_id, c.eqctg_id, c.emp_id  ");
        query.append("      ) y                                                         ");
        query.append("WHERE 1=1                                                         ");
        query.append("AND   x.comp_no = y.comp_no(+)                                    ");
        query.append("AND   x.worktable_id = y.worktable_id(+)                          ");
        query.append("AND   x.emp_id = y.emp_id(+)                                      ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduMngTchCommonDTO.getEmpId());
        if(eduMngTchCommonDTO.getEmpId() == null || "".equals(eduMngTchCommonDTO.getEmpId()))
        {
            query.append("AND   x.emp_id IN (SELECT             ");
            query.append("                         aa.emp_id    ");
            query.append("                   FROM  TAEDUTCH aa  ");
            query.append("                   WHERE 1=1          ");
            query.getAndQuery("aa.comp_no", compNo);
            query.getAndQuery("aa.edutch_id", eduMngTchCommonDTO.getEduTchId());
            query.append("                  )                   ");
        }
        query.append("ORDER BY x.work_start_date DESC, y.eqctg_id                       ");
        
        return getJdbcTemplate().queryForList(query.toString(eduMngTchInfoCommonDTO.getIsLoadMaxCount(),eduMngTchInfoCommonDTO.getFirstRow()));
    }
    
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEDUTCHHIST		  	             ");
    	query.append("WHERE  comp_no               =  '"+compNo+"'   ");
    	query.append("  AND  edutchhist_id         =   '"+id+"'      ");
    	query.append("AND 1=2");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public String  findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduMngTchInfoCommonDTO.getCompNo();
        
        query.append("SELECT                                                            ");
        query.append("      COUNT(1)                                                    ");
        query.append("FROM  TAEDUWORKTABLE x                                            ");
        query.append("      ,(SELECT                                                    ");
        query.append("              c.comp_no                                           ");
        query.append("              ,c.worktable_id                                     ");
        query.append("              ,c.eqctg_id                                         ");
        query.append("              ,c.emp_id                                           ");
        query.append("        FROM  TAEDUWORKEQCTG c                                    ");
        query.append("        WHERE 1=1                                                 ");
        query.getAndQuery("c.comp_no", compNo);
//        query.append("        GROUP BY c.comp_no, c.worktable_id, c.eqctg_id, c.emp_id  ");
        query.append("      ) y                                                         ");
        query.append("WHERE 1=1                                                         ");
        query.append("AND   x.comp_no = y.comp_no(+)                                    ");
        query.append("AND   x.worktable_id = y.worktable_id(+)                          ");
        query.append("AND   x.emp_id = y.emp_id(+)                                      ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.emp_id", eduMngTchCommonDTO.getEmpId());
        if(eduMngTchCommonDTO.getEmpId() == null || "".equals(eduMngTchCommonDTO.getEmpId()))
        {
            query.append("AND   x.emp_id IN (SELECT             ");
            query.append("                         aa.emp_id    ");
            query.append("                   FROM  TAEDUTCH aa  ");
            query.append("                   WHERE 1=1          ");
            query.getAndQuery("aa.comp_no", compNo);
            query.getAndQuery("aa.edutch_id", eduMngTchCommonDTO.getEduTchId());
            query.append("                  )                   ");
        }
    
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
