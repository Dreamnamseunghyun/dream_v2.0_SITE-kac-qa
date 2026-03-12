package enhance.kac.edu.mng.past.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.past.dao.EduMngPastListDAO;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngPastListDAOTarget"
 * @spring.txbn id="eduMngPastListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngPastListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngPastListDAO
{
    public List findList(EduMngPastCommonDTO eduMngPastCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                        AS isDelCheck     ");
        query.append("      ,''                       AS seqNo          ");
        query.append("      ,(SELECT                                            ");
        query.append("              b.description                               ");
        query.append("        FROM  TADEPT b                                    ");
        query.append("        WHERE 1=1                                         ");
        query.append("        AND   b.comp_no = x.comp_no                       ");
        query.append("        AND   b.dept_id = (SELECT                         ");
        query.append("                                 a.dept_id                ");
        query.append("                           FROM  TAEMP a                  ");
        query.append("                           WHERE 1=1                      ");
        query.append("                           AND   a.comp_no = x.comp_no    ");
        query.append("                           AND   a.emp_id = x.emp_id      ");
        query.append("                          )                               ");
        query.append("      )                         AS deptDesc       ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.emp_name                          ");
        query.append("        FROM  TAEMP a                             ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.emp_id = x.emp_id                 ");
        query.append("      )                         AS empName        ");
        query.append("      ,x.description            AS description    ");
        query.append("      ,x.work_start_date        AS workStartDate  ");
        query.append("      ,x.work_end_date          AS workEndDate    ");
        query.append("      ,x.work_date              AS workDate       ");
        query.append("      ,x.work_time              AS workTime       ");
        query.append("      ,(SELECT                                    ");
        query.append("              b.description                       ");
        query.append("        FROM  TAEQCTG b                           ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   b.comp_no = x.comp_no               ");
        query.append("        AND   b.eqctg_id = x.eqctg_id             ");
        query.append("      )                         AS eqCtgDesc      ");
        query.append("      ,(SELECT                                    ");
        query.append("              b.full_desc                         ");
        query.append("        FROM  TAEQCTG b                           ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   b.comp_no = x.comp_no               ");
        query.append("        AND   b.eqctg_id = x.eqctg_id             ");
        query.append("      )                         AS eqCtgFullDesc  ");
        query.append("      ,x.eqctg_id               AS eqCtgId        ");
        query.append("      ,x.emp_id                 AS empId          ");
        query.append("      ,x.workhisttime_id        AS workHistTimeId ");
        query.append("FROM  TAEDUWORKHISTTIME x                         ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngPastCommonDTO, user)); 
        query.getOrderByQuery("x.workhisttime_id", eduMngPastCommonDTO.getOrderBy(), eduMngPastCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduMngPastCommonDTO.getIsLoadMaxCount(),eduMngPastCommonDTO.getFirstRow()));
    }
    
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEDUWORKHISTTIME		  	         ");
    	query.append("WHERE  comp_no               =  '"+compNo+"'   ");
    	query.append("  AND  workhisttime_id       =   '"+id+"'      ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    private String getWhere(EduMngPastCommonDTO eduMngPastCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        if(!"".equals(eduMngPastCommonDTO.getWorkHistTimeId())&&eduMngPastCommonDTO.getWorkHistTimeId()!=null)
        {
            query.getAndQuery("x.workhisttime_id", eduMngPastCommonDTO.getWorkHistTimeId());
            return query.toString();
        }
        
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                                         + "FROM TAEMP y "
                                         + "WHERE y.comp_no=x.comp_no "
                                         + "AND y.emp_id=x.emp_id)", eduMngPastCommonDTO.getFilterEmpId(), eduMngPastCommonDTO.getFilterEmpName());
     
        return query.toString();
    }

    public String  findTotalCount(EduMngPastCommonDTO eduMngPastCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduMngPastCommonDTO.getCompNo();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append("FROM  TAEDUWORKHISTTIME x ");
        query.append("WHERE 1=1                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduMngPastCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
