package dream.org.emp.dao.sqlImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.org.emp.dao.MaEmpListDAO;
import dream.org.emp.dto.MaEmpCommonDTO;

/**
 * 사원 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maEmpListDAOTarget"
 * @spring.txbn id="maEmpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEmpListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEmpListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findEmpList(MaEmpCommonDTO maEmpCommonDTO, User user) throws IOException
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT ''                                     seqNo,      ");
        query.append("       ''                                     isDelCheck, ");
        query.append("       x.comp_no                              compNo,     ");
        query.append("       x.emp_id                               empId,      "); 
        query.append("       x.emp_no                               empNo,      "); 
        query.append("       x.emp_name                             empName,    "); 
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)     deptDesc,  "); 
        query.append("		 (SELECT description								");
        query.append("		  FROM TAWKCTR										");
        query.append("		  WHERE comp_no = x.comp_no							");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,				");
        query.append("       x.grade,                                           "); 
        query.append("       x.m_phone                              mphone,     "); 
        query.append("       x.e_mail                               email,      "); 
        query.getDate("x.join_date", "joinDate,");
        query.append("       dbo.SFACODE_TO_DESC(x.is_join, 'IS_JOIN', 'SYS', x.comp_no,'"+user.getLangId()+"') isJoin,"); 
        query.getDate("x.retire_date", "retireDate");
        query.append("FROM   TAEMP x                                            ");
        query.append("WHERE  1=1                                                "); 
        query.getStringEqualQuery("x.comp_no", maEmpCommonDTO.getCompNo());
        
        query.append(this.getWhere(maEmpCommonDTO, user));
        query.append("ORDER by emp_id                                           ");
        
//        List resultList = CommonUtil.jdbcConnForList(MwareConfig.getGlobalDriveName(), MwareConfig.getGlobalUrl(), 
//        		MwareConfig.getGlobalUserName(), MwareConfig.getGlobalPassword(), query.toString());
//        return resultList;
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaEmpCommonDTO maEmpCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maEmpCommonDTO.getEmpId()))
        {
            query.getAndQuery("x.emp_id", maEmpCommonDTO.getEmpId());
            return query.toString();
        }
        
        query.getLikeQuery("x.emp_no", maEmpCommonDTO.getFilterEmpNo());
        query.getLikeQuery("x.emp_name", maEmpCommonDTO.getFilterEmpName());

        query.getDeptLevelQuery("x.dept_id", maEmpCommonDTO.getFilterDeptId(), maEmpCommonDTO.getFilterDeptDesc(), maEmpCommonDTO.getCompNo());
        
        query.getWkCtrLevelQuery("x.wkctr_id", maEmpCommonDTO.getFilterWkCtrId(), maEmpCommonDTO.getFilterWkCtrDesc(), maEmpCommonDTO.getCompNo());
        
        // 근무여부 
        query.getSysCdQuery("x.is_join", maEmpCommonDTO.getFilterIsJoin(), maEmpCommonDTO.getFilterIsJoinDesc(), "IS_JOIN", maEmpCommonDTO.getCompNo(),user.getLangId());
        
        return query.toString();
    }

    /**
     * 삭제
     * @author ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param empId
     * @return
     */
    public int deleteEmp(String compNo, String empId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAEMP                             ");
        query.append("WHERE  comp_no  = ?                      ");
        query.append("  AND  emp_id   = ?                      ");

        Object[] objects = new Object[] {   
                compNo,
                empId
                };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * 전문분야 삭제
     * @author ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param empId
     * @return
     */
    public int deleteWrkspcEmp(String compNo, String empId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAEMPWRKSPC         ");
        query.append("WHERE comp_no=    ?        ");
        query.append("AND   emp_id=     ?        ");

        Object[] objects = new Object[] {   
                compNo,
                empId
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public String  findTotalCount(MaEmpCommonDTO maEmpCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maEmpCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM   TAEMP x                                         ");
        query.append("WHERE  1 = 1                                          ");
        query.getAndQuery("x.comp_no", maEmpCommonDTO.getCompNo());
        

        query.append(this.getWhere(maEmpCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}