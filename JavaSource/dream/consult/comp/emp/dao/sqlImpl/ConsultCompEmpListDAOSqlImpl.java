package dream.consult.comp.emp.dao.sqlImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.consult.comp.emp.dao.ConsultCompEmpListDAO;
import dream.consult.comp.emp.dto.ConsultCompEmpCommonDTO;

/**
 * 사원 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="consultCompEmpListDAOTarget"
 * @spring.txbn id="consultCompEmpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class ConsultCompEmpListDAOSqlImpl extends BaseJdbcDaoSupportSql implements ConsultCompEmpListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param consultCompEmpCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findEmpList(ConsultCompEmpCommonDTO consultCompEmpCommonDTO, User user) throws IOException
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
        query.getStringEqualQuery("x.comp_no", consultCompEmpCommonDTO.getCompNo());
        
        query.append(this.getWhere(consultCompEmpCommonDTO, user));
        query.append("ORDER by emp_id                                           ");
        
//        List resultList = CommonUtil.jdbcConnForList(MwareConfig.getGlobalDriveName(), MwareConfig.getGlobalUrl(), 
//        		MwareConfig.getGlobalUserName(), MwareConfig.getGlobalPassword(), query.toString());
//        return resultList;
        return getJdbcTemplate().queryForList(query.toString(consultCompEmpCommonDTO.getIsLoadMaxCount(), consultCompEmpCommonDTO.getFirstRow()));
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param consultCompEmpCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(ConsultCompEmpCommonDTO consultCompEmpCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(consultCompEmpCommonDTO.getEmpId()))
        {
            query.getAndQuery("x.emp_id", consultCompEmpCommonDTO.getEmpId());
            return query.toString();
        }
        
        query.getLikeQuery("x.emp_no", consultCompEmpCommonDTO.getFilterEmpNo());
        query.getLikeQuery("x.emp_name", consultCompEmpCommonDTO.getFilterEmpName());

        query.getDeptLevelQuery("x.dept_id", consultCompEmpCommonDTO.getFilterDeptId(), consultCompEmpCommonDTO.getFilterDeptDesc(), consultCompEmpCommonDTO.getCompNo());
        
//        query.getWkCtrLevelQuery("x.wkctr_id", consultCompEmpCommonDTO.getFilterWkCtrId(), consultCompEmpCommonDTO.getFilterWkCtrDesc(), consultCompEmpCommonDTO.getCompNo());
        
        // 근무여부 
        query.getSysCdQuery("x.is_join", consultCompEmpCommonDTO.getFilterIsJoin(), consultCompEmpCommonDTO.getFilterIsJoinDesc(), "IS_JOIN", consultCompEmpCommonDTO.getCompNo(),user.getLangId());
        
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
    
    @Override
    public String findTotalCount(ConsultCompEmpCommonDTO consultCompEmpCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM TAEMP a INNER JOIN TACOMP b      ");
        query.append("ON a.comp_no=b.comp_no                ");
        query.append("WHERE  1=1                                                ");
        query.append(this.getWhere(consultCompEmpCommonDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}