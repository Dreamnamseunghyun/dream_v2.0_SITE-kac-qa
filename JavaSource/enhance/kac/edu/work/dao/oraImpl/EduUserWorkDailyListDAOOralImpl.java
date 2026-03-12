package enhance.kac.edu.work.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.work.dao.EduUserWorkDailyListDAO;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;

/**
 * 개인별근무표일정 목록 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduUserWorkDailyListDAOTarget"
 * @spring.txbn id="eduUserWorkDailyListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduUserWorkDailyListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduUserWorkDailyListDAO
{
    public List findList(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      ''                        AS isDelCheck     ");
        query.append("      ,''                       AS seqNo          ");
        query.append("      ,x.work_date              AS workDate       ");
        query.append("      ,SFACODE_TO_DESC(x.work_type,'WORK_TIME_TYPE','SYS','','"+user.getLangId()+"')  AS workTypeDesc       ");
        query.append("      ,x.work_time              AS workTime       ");
        query.append("      ,x.work_type              AS workType       ");
        query.append("      ,x.assign_type            AS assignType     ");
        query.append("      ,x.emp_id                 AS empId          ");
        query.append("      ,x.worktable_id           AS workTableId    ");
        query.append("FROM  TADAILYWORKTABLE x                          ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.worktable_id", eduUserWorkCommonDTO.getWorkTableId()); 
        query.getAndQuery("x.emp_id", eduUserWorkCommonDTO.getEmpId()); 
        query.getAndQuery("x.work_date", eduUserWorkCommonDTO.getWorkDate()); 
        query.append("ORDER BY x.work_date                              ");
        
        return getJdbcTemplate().queryForList(query.toString(eduUserWorkCommonDTO.getIsLoadMaxCount(),eduUserWorkCommonDTO.getFirstRow()));
    }
    
    public String findTotalCount(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduUserWorkCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM  TADAILYWORKTABLE x                                  ");
        query.append("WHERE 1=1                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.worktable_id", eduUserWorkCommonDTO.getWorkTableId()); 
        query.getAndQuery("x.emp_id", eduUserWorkCommonDTO.getEmpId()); 
        query.getAndQuery("x.work_date", eduUserWorkCommonDTO.getWorkDate()); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}