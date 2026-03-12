package enhance.kac.work.rpt.rinseditrpt.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.work.rpt.rinseditrpt.dao.KacRptRinsEditRptDAO;
import enhance.kac.work.rpt.rinseditrpt.dto.KacRptRinsEditRptDTO;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacRptRinsEditRptDAOTarget"
 * @spring.txbn id="kacRptRinsEditRptDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacRptRinsEditRptDAOOraImpl extends BaseJdbcDaoSupportOra implements KacRptRinsEditRptDAO
{
	
	@Override
    public List find(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
                                                                                                           
        query.append("SELECT ''                                                          SEQNO             ");
	    query.append("       ,''                                                         ISDELCHECK        ");
	    query.append("       ,x.ZINSUPDRPT_ID                                            zinsupdrptId      ");
	    query.append("       ,x.TITLE                                                    title             ");
	    query.append("       ,x.CONTENTS                                                 contents          ");
	    query.append("       ,x.dept_id                                                  deptId            ");
	    query.append("       ,(                                                                            ");
	    query.append("         SELECT DESCRIPTION                                                          ");
	    query.append("         FROM   TADEPT                                                               ");
	    query.append("         WHERE  COMP_NO = x.comp_no                                                  ");
	    query.append("         AND    DEPT_ID = x.dept_id                                                  ");
	    query.append("       )                                                           deptDesc          ");
	    query.append("       ,x.appr_status                                              apprStatus        ");
	    query.append("       ,SFACODE_TO_DESC(x.appr_status,'APPR_STATUS','SYS','','"+kacRptRinsEditRptDTO.getUserLang()+"') apprStatusDesc    ");
	    query.append("       ,x.emp_id                                                   empId             ");
	    query.append("       ,(                                                                            ");
	    query.append("         SELECT EMP_NAME                                                             ");
	    query.append("         FROM   TAEMP                                                                ");
	    query.append("         WHERE  COMP_NO = x.comp_no                                                  ");
	    query.append("         AND    emp_id  = x.emp_id                                                   ");
	    query.append("       )                                                           empName           ");
	    query.append("       ,x.req_date                                                 reqDate           ");
	    query.append("       ,x.appr_by                                                  apprById          ");
	    query.append("       ,(                                                                            ");
	    query.append("         SELECT EMP_NAME                                                             ");
	    query.append("         FROM   TAEMP                                                                ");
	    query.append("         WHERE  COMP_NO = x.comp_no                                                  ");
	    query.append("         AND    emp_id  = x.appr_by                                                  ");
	    query.append("       )                                                           apprByName        ");
	    query.append("       ,x.appr_date                                                apprDate          ");
        query.append("       ,x.pm_kind                                                  pmKind            ");
        query.append("FROM   TZINSUPDRPT x                                                                 ");
        query.append("WHERE  1 = 1                                                                         ");
        query.append(this.getWhere(kacRptRinsEditRptDTO, user));
        query.getOrderByQuery("x.ZINSUPDRPT_ID", kacRptRinsEditRptDTO.getOrderBy(), kacRptRinsEditRptDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacRptRinsEditRptDTO.getIsLoadMaxCount(), kacRptRinsEditRptDTO.getFirstRow()));

    }
    
    private String getWhere(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        
        if(!"".equals(kacRptRinsEditRptDTO.getZinsupdrptId()))
        {
            query.getAndQuery("x.ZINSUPDRPT_ID", kacRptRinsEditRptDTO.getZinsupdrptId());
            return query.toString();
        }
        
        /** filter */
        query.getAndDateQuery("x.appr_date", CommonUtil.getRowDateToNum(kacRptRinsEditRptDTO.getFilterReqFromDate()), CommonUtil.getRowDateToNum(kacRptRinsEditRptDTO.getFilterReqToDate()));

        query.getDeptLevelQuery("x.dept_id", kacRptRinsEditRptDTO.getFilterDeptId(), kacRptRinsEditRptDTO.getFilterDeptDesc(), user.getCompNo());
        
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+user.getCompNo()+"')", 
        		kacRptRinsEditRptDTO.getFilterEmpId(), kacRptRinsEditRptDTO.getFilterEmpName());
        
        query.getSysCdQuery("x.appr_status", kacRptRinsEditRptDTO.getFilterApprStatus(), kacRptRinsEditRptDTO.getFilterApprStatusDesc(), "APPR_STATUS", user.getCompNo(), user.getLangId());

        query.getLikeQuery("x.ZINSUPDRPT_ID", kacRptRinsEditRptDTO.getFilterApprNo());
        query.getAndQuery("x.pm_kind", kacRptRinsEditRptDTO.getPmKind());

        return query.toString();
    }

    @Override
	public String findTotalCount(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT COUNT(1)                  				");
        query.append("FROM   TZINSUPDRPT x                          ");
        query.append("WHERE  1=1 									");
        query.append(this.getWhere(kacRptRinsEditRptDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
	
    @Override
    public int delete(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        int rtnValue  = 0;
        
        query.append("DELETE FROM TZINSUPDRPT    		");
        query.append("WHERE  ZINSUPDRPT_ID   	= ?    	");
        query.append("AND    comp_no          	= ?    	");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        
        rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
        
        query = new QueryBuffer();
        query.append("DELETE FROM TZINSUPDRPTPM    		");
        query.append("WHERE  ZINSUPDRPT_ID   	= ?    	");
        query.append("AND    comp_no          	= ?    	");
        
        rtnValue += this.getJdbcTemplate().update(query.toString(), objects);
        return rtnValue ;
    }
    
    @Override
    public int insert(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TZINSUPDRPT                    ");
        query.append("(                                          ");
        query.append("comp_no                                    ");
        query.append(",zinsupdrpt_id                             ");
        query.append(",appr_status                               ");
        query.append(",dept_id                                   ");
        query.append(",emp_id                                    ");
        query.append(",title                                     ");
        query.append(",contents                                  ");
        query.append(",req_date                                  ");
        query.append(",appr_date                                 ");
        query.append(",appr_by                                   ");
        query.append(",pm_kind                                   ");
        query.append(")                                          ");
        query.append("VALUES                                     ");
        query.append("(                                          ");
        query.append("?                                          ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(",?                                         ");
        query.append(")                                          ");
        
        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,kacRptRinsEditRptDTO.getZinsupdrptId()
                ,kacRptRinsEditRptDTO.getApprStatus()
                ,kacRptRinsEditRptDTO.getDeptId()
                ,kacRptRinsEditRptDTO.getEmpId()
                ,kacRptRinsEditRptDTO.getTitle()
                ,kacRptRinsEditRptDTO.getContents()
                ,CommonUtil.getRowDateToNum(kacRptRinsEditRptDTO.getReqDate())
                ,CommonUtil.getRowDateToNum(kacRptRinsEditRptDTO.getApprDate())
                ,kacRptRinsEditRptDTO.getApprById()
                ,kacRptRinsEditRptDTO.getPmKind()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    @Override
    public int update(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
                                                    
        query.append("UPDATE TZINSUPDRPT SET         ");
        query.append("appr_status             =?     ");
        query.append(",dept_id                =?     ");
        query.append(",emp_id                 =?     ");
        query.append(",title                  =?     ");
        query.append(",contents               =?     ");
        query.append(",pm_kind                =?     ");
        query.append("WHERE  comp_no        = ?     ");
        query.append("AND    zinsupdrpt_id 	= ?     ");
        
        Object[] objects = new Object[] {
        		kacRptRinsEditRptDTO.getApprStatus()
        		,kacRptRinsEditRptDTO.getDeptId()
        		,kacRptRinsEditRptDTO.getEmpId()
        		,kacRptRinsEditRptDTO.getTitle()
        		,kacRptRinsEditRptDTO.getContents()
        		,kacRptRinsEditRptDTO.getPmKind()
        		,user.getCompNo()
        		,kacRptRinsEditRptDTO.getZinsupdrptId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

	public int setStatus(AppReqDetailDTO appReqDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TZINSUPDRPT SET                    ");
        query.append("       APPR_STATUS        = ?             ");
        query.append("       ,REQ_DATE          = ?             ");
        query.append("WHERE  zinsupdrpt_id      = ?             ");
        
        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus()
                ,CommonUtil.getRowDateToNum(appReqDetailDTO.getReqDate()) 
                ,appReqDetailDTO.getObjectId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
	
	public int complete(AppReqDetailDTO appReqDetailDTO)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("UPDATE TZINSUPDRPT SET                    ");
		query.append("       APPR_DATE          = TO_CHAR(SYSDATE, 'YYYYMMDD')             ");
		query.append("       ,APPR_BY           = ?             ");
		query.append("WHERE  zinsupdrpt_id      = ?             ");
		
		Object[] objects = new Object[] {
				appReqDetailDTO.getReqBy()
				,appReqDetailDTO.getObjectId()
		};
		
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
    
    public List findPminsList(String objectId,User user)
    {
        QueryBuffer query = new QueryBuffer();
                                                                                                           
        query.append("SELECT 													");
        query.append("		c.pminslist_id 						as pminslistId	");
        query.append("		,c.wkor_date						as wkorDate		");
        query.append("		,c.work_time						as workTime		");
        query.append("		,c.start_date						as startDate	");
        query.append("		,c.start_time						as startTime	");
        query.append("		,c.end_date							as endDate		");
        query.append("		,c.end_time  						as endTime		");
        query.append("		,c.zpminslist_id					as zpminslistId	");
        query.append("FROM TZINSUPDRPT A 										");
        query.append("INNER JOIN tzinsupdrptpm b								");
        query.append("ON A.comp_no = b.comp_no									");
        query.append("AND A.zinsupdrpt_id = b.zinsupdrpt_id						");
        query.append("INNER JOIN tzpminslist c									");
        query.append("ON b.comp_no = c.comp_no									");
        query.append("AND b.ZPMLINSLIST_ID = c.zpminslist_id					");
        query.append("WHERE 1 = 1 ");
        query.getAndQuery("A.comp_no",user.getCompNo());
        query.getAndQuery("A.zinsupdrpt_id",objectId);
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findPminsPoint(String zpminslistId,User user) 
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT         		");
        query.append("A.pm_point_rslt_status        insResultId		");
        query.append(",A.result_value               insValue		");
        query.append(",c.PMINSPOINT_ID				pminsPointId    ");
        query.append(",c.pminslist_id				pminslistId     ");
        query.append(",d.pm_point_id				pmpointId       ");
        
        
        query.append("FROM tzpminspoint A                      ");
        query.append("INNER JOIN tzpminslist b		           ");
        query.append("  ON A.comp_no = b.comp_no		       ");
        query.append("  AND A.zpminslist_id = b.zpminslist_id  ");
        query.append("LEFT OUTER JOIN tapminspoint c		   ");
        query.append("  ON b.comp_no = c.comp_no		       ");
        query.append("  AND b.pminslist_id = c.pminslist_id	   ");
        query.append("INNER JOIN tapmpoint d		           ");
        query.append("  ON c.comp_no = d.comp_No		       ");
        query.append("  AND c.pm_point_id = d.pm_point_id      ");
        query.append("  AND d.pm_point_id  =A.pm_point_id      ");
        
    	query.append("WHERE 1=1    ");
        query.getAndQuery("A.comp_no",user.getCompNo());
        query.getAndQuery("A.zpminslist_id",zpminslistId);
	
        return getJdbcTemplate().queryForList(query.toString());

    }

    
	public int updatePminsList(RptRinsEditDTO rptRinsEditDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE tapminslist A 				");
        query.append("set 	A.wkor_date             = ? ");
        query.append("		,A.work_time            = ? ");
        query.append("		,A.start_date           = ? ");
        query.append("		,A.start_time           = ? ");
        query.append("		,A.end_date             = ? ");
        query.append("		,A.end_time             = ? ");
        query.append("		,A.PM_POINT_RSLT_STATUS = ? ");
        query.append("WHERE A.comp_no = ?				");
        query.append("AND A.pminslist_id = ?			");

        
        Object[] objects = new Object[] {
        		rptRinsEditDTO.getWkorDate().replaceAll("-", "")
        		,rptRinsEditDTO.getWorkTime().replace(",", "")
        		,rptRinsEditDTO.getStartDate().replaceAll("-", "")
        		,rptRinsEditDTO.getStartTime().replace(":", "")
        		,rptRinsEditDTO.getEndDate().replaceAll("-", "")
        		,rptRinsEditDTO.getEndTime().replace(":", "")
        		,rptRinsEditDTO.getPmPointRsltStatus()
        		,user.getCompNo()
        		,rptRinsEditDTO.getPminslistId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
	
	public int updatePminspoint(InsResEditInsListDTO insResEditInsListDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE tapminspoint A 		    ");
        query.append("set	A.result_value          = ?	");
        query.append("		,A.pm_point_rslt_status	= ?	");
        query.append("WHERE a.comp_no =?");
        query.append("AND   a.pminspoint_id = ?");
        		
        Object[] objects = new Object[] {
        		insResEditInsListDTO.getInsValue().replace(",", "")
                ,insResEditInsListDTO.getInsResultId()
                ,user.getCompNo()
                ,insResEditInsListDTO.getPminsPointId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}