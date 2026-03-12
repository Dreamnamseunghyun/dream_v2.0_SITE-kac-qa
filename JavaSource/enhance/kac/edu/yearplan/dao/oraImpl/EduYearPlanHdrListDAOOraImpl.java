package enhance.kac.edu.yearplan.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.yearplan.dao.EduYearPlanHdrListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;

/**
 * 교육훈련계획 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduYearPlanHdrListDAOTarget"
 * @spring.txbn id="eduYearPlanHdrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduYearPlanHdrListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduYearPlanHdrListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return List
     */
    public List findStdPointHdrList(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
    { 
        QueryBuffer query = new QueryBuffer(); 
       
        query.append(" SELECT       ");
        query.append("        ''                             isDelCheck        ");
        query.append("        ,''                             seqNo                              ");
        query.append("        ,x.year year        ");
        query.append("        ,x.description title        ");
//        query.append("        ,SFACODE_TO_DESC(x.eduyearplan_status,'EDUYEARPLAN_STATUS','SYS','','"+loginUser.getLangId()+"')          eduStatus  ");
        query.append("        ,x.remark remark        ");
        query.append("        ,x.eduyearplan_id eduId                                             ");
//        query.append("        ,x.remark remark                                                     ");
//        query.append("        ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+loginUser.getLangId()+"')    revisionStatus    ");
//        query.append("        ,x.is_last_version                                     isLastVersion       ");        
        query.append(" FROM  TAEDUYEARPLAN x      ");
        query.append("WHERE  1=1																"); 
        query.append(this.getWhere(eduYearPlanCommonDTO,loginUser));
        query.append("ORDER by x.year DESC, x.eduyearplan_id														");
         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                    ");
        query.append("      COUNT(1)            ");
        query.append(" FROM  TAEDUYEARPLAN x      ");
        query.append("WHERE  1=1                                                                "); 
        query.append(this.getWhere(eduYearPlanCommonDTO,loginUser));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduYearPlanCommonDTO eduYearPlanCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo()); 
        
        if (!"".equals(eduYearPlanCommonDTO.getEduId()))
        {
            query.getAndQuery("x.eduyearplan_id", eduYearPlanCommonDTO.getEduId());
            return query.toString();
        }
        
        if("NOTICE".equals(eduYearPlanCommonDTO.getFilterMainNotice()) && eduYearPlanCommonDTO.getFilterMainNotice() != null)
        {
            query.append("AND   x.year IN (TO_CHAR(ADD_MONTHS(SYSDATE, -12), 'YYYY'), TO_CHAR(SYSDATE, 'YYYY'), TO_CHAR(ADD_MONTHS(SYSDATE, +12), 'YYYY'))      ");
            return query.toString();
        }
        
        query.getAndQuery("x.year", eduYearPlanCommonDTO.getFilterYyyy()); 
        
//        query.getSysCdQuery("x.eduyearplan_status", eduYearPlanCommonDTO.getFilterEduStatus(), eduYearPlanCommonDTO.getFilterEduStatusDesc(), "EDUYEARPLAN_STATUS", user.getCompNo(),user.getLangId());
        
        query.getLikeQuery("x.description", eduYearPlanCommonDTO.getFilterTitle());
        
        //설비유형
        //query.getSysCdQuery("x.eqctg_type", eduYearPlanCommonDTO.getFilterEqCtgId(), eduYearPlanCommonDTO.getFilterEqCtgDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
        //작업형태
    	//query.getSysCdQuery("x.pm_type", eduYearPlanCommonDTO.getFilterPmTypeId(), eduYearPlanCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", user.getCompNo(),user.getLangId());
    	
    	//query.getSysCdQuery("x.wo_type", eduYearPlanCommonDTO.getFilterWoTypeId(), eduYearPlanCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(),user.getLangId());
        //표준명
/*    	query.getLikeQuery("x.description", eduYearPlanCommonDTO.getFilterStWrkDesc());
    	
    	query.getAndQuery("x.stwrk_no", eduYearPlanCommonDTO.getFilterStWrkNo());*/
    	
//    	query.getAndQuery("x.revision_status", eduYearPlanCommonDTO.getRevisionStatus());
//        query.getAndQuery("x.is_last_version", eduYearPlanCommonDTO.getIsLastVersion());
        
        /*
        if(!"".equals(eduYearPlanCommonDTO.getRevNo())){
        	query.append("AND x.revisionhist_id IN (SELECT 	a.revisionhist_id  								");
        	query.append("							FROM 	TAREVISIONHIST a								");
        	query.append("							WHERE 	a.comp_no = x.comp_no							");
        	query.append("					  		AND 	a.revision_object_type = 'PMSTD'				");
        	query.append("					  		AND 	a.rev_no = '"+eduYearPlanCommonDTO.getRevNo()+"'	");
            query.append("						 	)														");
        }
        */
        
        return query.toString();
    }
    
    public int deleteList(String id, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        query.append("DELETE TAEDUYEARPLAN      ");
        query.append("WHERE  comp_no        = ? ");
        query.append("  AND  eduyearplan_id = ? ");

        Object[] objects = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        rtnValue += this.getJdbcTemplate().update(query.toString(),objects);
        
        query = new QueryBuffer();
        query.append("DELETE TAEDUYEARPLANTARGET                      ");
        query.append("WHERE  comp_no         = ?                      ");
        query.append("  AND  eduyearplan_id  = ?                      ");
        
        Object[] objects1 = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        rtnValue += this.getJdbcTemplate().update(query.toString(),objects1);
        
        return rtnValue;
    }
    
	public int insertCopyDetail(String newId, String oldId,String revisionHistId,String revisionStatus, User user, String isCopy)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEDUYEARPLAN										");
    	query.append("(comp_no, 		eduyearplan_id, 	eduyearplan_no, 	description,		");
    	query.append(" year,	        eduyearplan_status, 	remark, 	revisionhist_id, 			");
    	query.append(" revision_status, 			is_last_version             	");
    	query.append(")																");
    	query.append("SELECT														");
    	query.append("	 	comp_no,		?,										");
    	if("Y".equals(isCopy))
    	{
    		// 복사
    		query.append("	'"+newId+"',		"); 
    		query.append("	 '['||(SELECT a.key_name FROM TALANG a WHERE a.key_type='LABEL' AND a.key_no='copied' AND a.lang = '"+user.getLangId()+"')||']'||description,	");
    	}
    	else
    	{
    		// Revision
    		query.append("	eduyearplan_no, 		");	
    		query.append("	description,  	");
    	}
    	query.append("	year, eduyearplan_status,	remark, 	");
    	query.append("	?,		?,                  ? 														");
    	query.append("FROM 	TAEDUYEARPLAN													");
    	query.append("WHERE 1=1															");
    	query.append("AND 	comp_no = ?													");
    	query.append("AND 	eduyearplan_id= ?													");
    	
    	Object[] objects = new Object[] {
    			newId
    			,revisionHistId
    			,revisionStatus
    			,"N"
    			,user.getCompNo()
    			,oldId
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	
	public int insertCopyCrs(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEDUYEARPLANCRS (       ");
    	query.append("    comp_no                          ");
    	query.append("    ,eduyearplancrs_id               ");
    	query.append("    ,eduyearplan_id                  ");
    	query.append("    ,educrslst_id                    ");
    	query.append("    ,start_date                      ");
    	query.append("    ,end_date                        ");
    	query.append("    ,duration                        ");
    	query.append("    ,remark                          ");
    	query.append(")                                    ");
    	query.append("SELECT                               ");
    	query.append("      comp_no                        ");
    	query.append("      ,SQAEDUYEARPLANCRS_ID.NEXTVAL  ");
    	query.append("      ,?                             ");
    	query.append("      ,educrslst_id                  ");
    	query.append("      ,start_date                    ");
    	query.append("      ,end_date                      ");
    	query.append("      ,duration                      ");
    	query.append("      ,remark                        ");
    	query.append("FROM  TAEDUYEARPLANCRS               ");
    	query.append("WHERE 1=1                            ");
    	query.append("AND   comp_no = ?                    ");
    	query.append("AND   eduyearplan_id = ?             ");
    	
    	Object[] objects = new Object[] {
    			newId
    			,user.getCompNo()
    			,oldId
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
}