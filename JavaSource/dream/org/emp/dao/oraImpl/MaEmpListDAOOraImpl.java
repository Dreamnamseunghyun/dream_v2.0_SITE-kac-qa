package dream.org.emp.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaEmpListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEmpListDAO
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
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT ''                                     seqNo,      ");
        query.append("       ''                                     isDelCheck, ");
        query.append("       x.comp_no                              compNo,     ");
        query.append("       x.emp_id                               empId,      "); 
        query.append("       x.emp_no                               empNo,      "); 
        query.append("       x.emp_name                             empName,    "); 
        query.append("       SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)     deptDesc,  "); 
        query.append("		 (SELECT description								");
        query.append("		  FROM TAWKCTR										");
        query.append("		  WHERE comp_no = x.comp_no							");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,				");
        query.append("       x.grade								position,	");
        query.append("       x.occ_group							occGroup,   "); 
        query.append("       x.occ_affil							occAffil,	"); 
        query.append("       x.position								grade,      "); 
        query.append("       x.m_phone                              mphone,     "); 
        query.append("       x.e_mail                               email,      ");
        query.append("		 NVL((SELECT DISTINCT('Y')							");
        query.append("		  	  FROM 	 TAUSER									");
        query.append("		  	  WHERE  comp_no = x.comp_no					");
        query.append("		  	  AND 	 emp_id = x.emp_id) 					");
        query.append("		 , 'N')									isCreLoginUser,	");
        query.getDate("x.join_date", "joinDate,");
        query.append("       SFACODE_TO_DESC(x.is_join, 'IS_JOIN', 'SYS', x.comp_no,'"+user.getLangId()+"') isJoin,"); 
        query.getDate("x.retire_date", "retireDate");
        query.append("      , SFACODE_TO_DESC(x.is_direct, 'IS_USE', 'SYS',x.comp_no, '"+user.getLangId()+"') isDirectDesc  ");
        query.append("FROM   TAEMP x                                            ");
        query.append("WHERE  1=1                                                "); 
        query.getStringEqualQuery("x.comp_no", maEmpCommonDTO.getCompNo());
        
        query.append(this.getWhere(maEmpCommonDTO, user));
       
        
        query.getOrderByQuery("emp_id", maEmpCommonDTO.getOrderBy(), maEmpCommonDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString(maEmpCommonDTO.getIsLoadMaxCount(),maEmpCommonDTO.getFirstRow()));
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
        QueryBuffer query = new QueryBuffer();
        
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
        // 직렬
        query.getLikeQuery("x.occ_affil", maEmpCommonDTO.getFilterOccAffil());
        // 입사일자
        query.getAndDateQuery("x.join_date", maEmpCommonDTO.getFilterStartDate(), maEmpCommonDTO.getFilterEndDate());
        
        if ("Y".equals(maEmpCommonDTO.getFilterIsCreLoginUser()))
        {
        	query.append("AND EXISTS (SELECT 1 						");
        	query.append("            FROM 	TAUSER 					");
        	query.append("            WHERE emp_id = x.emp_id 		");
        	query.append("           )            					");

        } else if ("N".equals(maEmpCommonDTO.getFilterIsCreLoginUser()))
        {
        	query.append("AND NOT EXISTS (SELECT 1 					");
        	query.append("            	  FROM 	TAUSER 				");
        	query.append("            	  WHERE emp_id = x.emp_id 	");
        	query.append("           	 )            				");
        }
        
        // 현장배치자여부 
        query.getSysCdQuery("x.is_direct", maEmpCommonDTO.getFilterIsDirect(), maEmpCommonDTO.getFilterIsDirectDesc(), "IS_USE", user.getCompNo(), user.getLangId());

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
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAEMP                             ");
        query.append("WHERE  comp_no  = ?                      ");
        query.append("  AND  emp_id   = ?                      ");

        Object[] objects = new Object[] {   
                compNo,
                empId
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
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
        QueryBuffer query = new QueryBuffer();
        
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
        QueryBuffer query = new QueryBuffer();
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