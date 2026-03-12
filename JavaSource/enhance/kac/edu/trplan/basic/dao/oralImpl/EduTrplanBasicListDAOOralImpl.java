package enhance.kac.edu.trplan.basic.dao.oralImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.trplan.basic.dao.EduTrplanBasicListDAO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;

/**
 * 초기교육훈련 - 목록 dao
 * @author  hyosung
 * @version EduTrplanBasicListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduTrplanBasicListDAOTarget"
 * @spring.txbn id="eduTrplanBasicListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanBasicListDAOOralImpl extends BaseJdbcDaoSupportOra implements EduTrplanBasicListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicCommonDTO
     * @return List
     */
    public List findList(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user)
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
        query.append("AND x.educrslst_type='B'  ");

        
        query.append(this.getWhere(eduTrplanBasicCommonDTO, user)); 
        
        query.getOrderByQuery("x.eduusrplan_id", eduTrplanBasicCommonDTO.getOrderBy(), eduTrplanBasicCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(eduTrplanBasicCommonDTO.getIsLoadMaxCount(),eduTrplanBasicCommonDTO.getFirstRow()));
    }
    
    
    /**
     * Filter 조건
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        //초기교육훈련ID
        if(!"".equals(eduTrplanBasicCommonDTO.getEduUsrPlanId())&&eduTrplanBasicCommonDTO.getEduUsrPlanId()!=null)
        {
            query.getAndQuery("x.eduusrplan_id", eduTrplanBasicCommonDTO.getEduUsrPlanId());
        }
        
        //성명
        query.getCodeLikeQuery("x.emp_id","(SELECT y.emp_name "
                                         + "FROM TAEMP y "
                                         + "WHERE y.comp_no=x.comp_no "
                                         + "AND y.emp_id=x.emp_id)", eduTrplanBasicCommonDTO.getFilterEmpId(), eduTrplanBasicCommonDTO.getFilterEmpName());
     
        //부서
        query.getCodeLikeQuery("x.dept_id","(SELECT y.description "
                                                + "FROM TADEPT y "
                                                + "WHERE y.comp_no=x.comp_no "
                                               + "AND y.dept_id=x.dept_id)", eduTrplanBasicCommonDTO.getFilterDeptId(), eduTrplanBasicCommonDTO.getFilterDeptDesc());
        //교육훈련과정
        query.getCodeLikeQuery("x.educrslst_id", "x.description", eduTrplanBasicCommonDTO.getFilterEduCrsLstId(), eduTrplanBasicCommonDTO.getFilterDescription());
        //재직여부
        
        
        return query.toString();
    }

    
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduTrplanBasicCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM TAEDUUSRPLAN x                                   ");
        query.append("WHERE 1=1 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append("AND x.educrslst_type='B'  ");
        query.append(this.getWhere(eduTrplanBasicCommonDTO, user)); 

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

   
}