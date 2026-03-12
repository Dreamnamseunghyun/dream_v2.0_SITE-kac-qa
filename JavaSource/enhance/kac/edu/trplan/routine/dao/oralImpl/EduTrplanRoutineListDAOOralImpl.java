package enhance.kac.edu.trplan.routine.dao.oralImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.routine.dao.EduTrplanRoutineListDAO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;

/**
 * 정기교육훈련 - 목록 dao
 * @author  hyosung
 * @version EduTrplanRoutineListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduTrplanRoutineListDAOTarget"
 * @spring.txbn id="eduTrplanRoutineListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanRoutineListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrplanRoutineListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanRoutineCommonDTO
     * @return List
     */
    public List findList(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        

        query.append("SELECT                                                                        ");
        query.append("        ''                                            isDelCheck              ");
        query.append("        ,''                                           seqNo                   ");
        query.append("        ,x.comp_no                                    compNo                  ");             
        query.append("        ,x.eduusrplan_id                              eduUsrPlanId            ");
        query.append("        ,x.educrslst_id                               eduCrsLstId             ");
        query.append("        ,x.description                                description             ");
        query.append("        ,x.emp_id                                     empId                   ");
        query.append("        ,(SELECT a.emp_name                                                   ");
        query.append("        FROM TAEMP a                                                          ");
        query.append("        WHERE a.comp_no=x.comp_no                                             ");
        query.append("        AND   a.emp_id=x.emp_id)                      empName                 ");
        query.append("        ,(SELECT a.dept_id                                                    ");
        query.append("        FROM TAEMP a                                                          ");
        query.append("        WHERE a.comp_no=x.comp_no                                             ");
        query.append("        AND a.emp_id=x.emp_id)                        deptId                  ");
        query.append("        ,(SELECT a.description                                                ");
        query.append("        FROM TADEPT a                                                         ");
        query.append("        WHERE a.comp_no=x.comp_no                                             ");
        query.append("        AND a.dept_id=(SELECT b.dept_id                                       ");
        query.append("                       FROM TAEMP b                                           ");
        query.append("                       WHERE b.comp_no=x.comp_no                              ");
        query.append("                       AND   b.emp_id=x.emp_id))     deptDesc                 ");
        query.append("        ,x.remark                                    remark                   ");
        query.append("FROM TAEDUUSRPLAN x                                                           ");
        query.append("WHERE 1=1 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append("AND x.educrslst_type='L'  ");

        
        query.append(this.getWhere(eduTrplanRoutineCommonDTO, user)); 
        
        query.getOrderByQuery("x.eduusrplan_id", eduTrplanRoutineCommonDTO.getOrderBy(), eduTrplanRoutineCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduTrplanRoutineCommonDTO.getIsLoadMaxCount(),eduTrplanRoutineCommonDTO.getFirstRow()));
    }

    /**
     * Filter 조건
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanRoutineCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        //정기교육훈련ID
        if(!"".equals(eduTrplanRoutineCommonDTO.getEduUsrPlanId())&&eduTrplanRoutineCommonDTO.getEduUsrPlanId()!=null)
        {
            query.getAndQuery("x.eduusrplan_id", eduTrplanRoutineCommonDTO.getEduUsrPlanId());
        }
        
        //성명
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                                         + "FROM TAEMP y "
                                         + "WHERE y.comp_no=x.comp_no "
                                         + "AND y.emp_id=x.emp_id)", eduTrplanRoutineCommonDTO.getFilterEmpId(), eduTrplanRoutineCommonDTO.getFilterEmpName());
     
        //부서
        query.getCodeLikeQuery("x.dept_id","(SELECT y.description "
                                                + "FROM TADEPT y "
                                                + "WHERE y.comp_no=x.comp_no "
                                               + "AND y.dept_id=x.dept_id)", eduTrplanRoutineCommonDTO.getFilterDeptId(), eduTrplanRoutineCommonDTO.getFilterDeptDesc());
        //교육훈련과정
        query.getCodeLikeQuery("x.educrslst_id", "x.description", eduTrplanRoutineCommonDTO.getFilterEduCrsLstId(), eduTrplanRoutineCommonDTO.getFilterDescription());
        //재직여부
        
        
        return query.toString();
    }

    
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanRoutineCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduTrplanRoutineCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM TAEDUUSRPLAN x                                   ");
        query.append("WHERE 1=1 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append("AND x.educrslst_type='B'  ");
        query.append(this.getWhere(eduTrplanRoutineCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

   
}