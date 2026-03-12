package dream.work.pmi.func.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pmi.func.dao.WorkPmiFuncUserDetailDAO;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
import dream.work.pmi.func.dto.WorkPmiFuncUserDetailDTO;

/**
 * WorkPmiFuncUser Page - Detail DAO implements
 * @author hyosung
 * @version $Id: WorkPmiFuncUserDetailDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiFuncUserDetailDAOTarget"
 * @spring.txbn id="workPmiFuncUserDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiFuncUserDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiFuncUserDetailDAO
{
	
    public WorkPmiFuncUserDetailDTO findWorkPmiFuncUserDetail(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) 
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT 																");
		query.append("         x.comp_no           						compNo				");
		query.append("        ,x.pmifuncuser_id      					pmifuncuserId		");
		query.append("        ,x.eqctg_id                 				eqctgId				");
		query.append("        ,x.emp_id               					empId				");
        query.append("		  ,(SELECT  a.eqloc_id 											");
        query.append("			FROM 	TAEDUWORKTABLE a  									");
        query.append("    		  	INNER JOIN TADAILYWORKTABLE y ON a.comp_no = y.comp_no AND a.worktable_id = y.worktable_id  ");
        query.append(" 		    WHERE 	y.emp_id = x.emp_id  								");
        query.append(" 			AND 	y.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')			");
        query.getAndQuery("y.comp_no", compNo);
        query.append(" 		   )										eqLocId				");
        query.append("		  ,(SELECT 	z.full_desc 										");
        query.append("			FROM 	TAEDUWORKTABLE a  									");
        query.append("    		  	INNER JOIN TADAILYWORKTABLE y ON a.comp_no = y.comp_no AND a.worktable_id = y.worktable_id  ");
        query.append("			 	INNER JOIN TAEQLOC z ON a.comp_no = y.comp_no AND a.eqloc_id = z.eqloc_id					");
        query.append(" 		    WHERE 	y.emp_id = x.emp_id  											");
        query.append(" 	 	 	AND 	y.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')		 				");
        query.getAndQuery("y.comp_no", compNo);
        query.append(" 	 	 	)										eqLocDesc		 	");
//		query.append("		  ,(SELECT a.eqloc_id 											");
//		query.append("          FROM   TAEDUWORKTABLE a 									");
//		query.append("          WHERE  1=1  												");
//		query.append("          AND    a.emp_id = x.emp_id) 			eqlocId        		");
//		query.append("        ,(SELECT b.full_desc 											");
//		query.append("          FROM   TAEDUWORKTABLE a INNER JOIN TAEQLOC b  				");
//		query.append("         		ON a.comp_no = b.comp_no 								");
//		query.append("          	AND a.eqloc_id = b.eqloc_id 							");
//		query.append("          WHERE 1=1  													");
//		query.append("          AND   a.emp_id = x.emp_id) 				eqlocDesc 			");
		query.append("        ,(SELECT A.full_desc											");
		query.append("        FROM TAEQCTG A												");
		query.append("        WHERE A.comp_no=x.comp_no										");
		query.append("        AND A.eqctg_id=x.eqctg_id)       			 eqctgDesc			");
		query.append("        ,(SELECT A.emp_name 											");
		query.append("        FROM TAEMP A 													");
		query.append("        WHERE A.comp_no=x.comp_no										");
		query.append("        AND A.emp_id=x.emp_id)    				 empName			");
		query.append("        ,x.remark				    				 remark				");
		query.append("FROM TAPMIFUNCUSER x													");
		query.append("WHERE 1=1																");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.pmifuncuser_id", workPmiFuncUserCommonDTO.getPmifuncuserId());
    
        
        WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO = 
        		(WorkPmiFuncUserDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkPmiFuncUserDetailDTO()));
        
        return workPmiFuncUserDetailDTO;
        
    }
    

    public int insertWorkPmiFuncUserDetail(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	String compNo=user.getCompNo();
    	query.append("INSERT INTO TAPMIFUNCUSER 												");
    	query.append("(       comp_no         ,pmifuncuser_id          							");
    	query.append("        ,eqctg_id       ,emp_id                  ,REMARK					");
    	query.append(")VALUES(																	");
    	query.append("        ?               ,?                       							");
    	query.append("       ,?               ,?                       ,?						");
    	query.append(")																			");

    	Object[] objects = new Object[] {
    			compNo
    			,workPmiFuncUserDetailDTO.getPmifuncuserId()
    			,workPmiFuncUserDetailDTO.getEqctgId()
    			,workPmiFuncUserDetailDTO.getEmpId()
    			,workPmiFuncUserDetailDTO.getRemark()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    
    
    public int updateWorkPmiFuncUserDetail(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	String compNo=user.getCompNo();
    	
    	query.append("UPDATE TAPMIFUNCUSER SET								");
    	query.append("        eqctg_id           	=               ?		");
    	query.append("        ,emp_id             	=              	?		");
    	query.append("        ,REMARK             	=             	?		");
    	query.append("WHERE 1=1												");
    	query.append("AND comp_no             		=               ?		");
    	query.append("AND pmifuncuser_id      		=               ?		");

    	Object[] objects = new Object[] {
    		workPmiFuncUserDetailDTO.getEqctgId()
    		,workPmiFuncUserDetailDTO.getEmpId()
    		,workPmiFuncUserDetailDTO.getRemark()
    		,compNo
    		,workPmiFuncUserDetailDTO.getPmifuncuserId()
    	};
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
  
    public String[][] valEqloc(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO, User user) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT 										");
    	query.append("		 b.eqloc_id 		 eqlocId 			");
    	query.append("		,b.full_desc 		 eqlocDesc 			");
    	query.append("FROM  TAEDUWORKTABLE A INNER JOIN TAEQLOC b	");
    	query.append("    ON A.comp_no = b.comp_no 					");
    	query.append("    AND A.eqloc_id = b.eqloc_id 				");
    	query.append("WHERE 1=1 									");
    	query.append("AND 	A.comp_no = ? 							");
    	query.append("AND 	A.emp_id = ? 							");


    	Object[] objects = new Object[] {
    			user.getCompNo()
    			,workPmiFuncUserDetailDTO.getEmpId()
    	};
    	
    	return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString(), objects));
    }
}