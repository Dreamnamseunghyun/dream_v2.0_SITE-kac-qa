package enhance.kac.work.report.hq.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.work.report.hq.dao.KacWorkReportHqDAO;
import enhance.kac.work.report.hq.dto.KacWorkReportHqDTO;

/**
 * 근무보고(본사)
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacWorkReportHqDAOTarget"
 * @spring.txbn id="kacWorkReportHqDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacWorkReportHqDAOOraImpl extends BaseJdbcDaoSupportOra implements KacWorkReportHqDAO
{
	
	@Override
    public List find(KacWorkReportHqDTO kacWorkReportHqDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                                            ");
        query.append("       ''																							SEQNO           ");
        query.append("     , ''																							ISDELCHECK      ");
        query.append("     , a.WRKRPTHQ_ID		                                                                        WRKRPTHQID   	");
        query.append("     , a.WORK_DATE                                                                                WORKDATE        ");
        query.append("     , a.WRKTIME_TYPE                                                                             WORKTYPE        ");
        query.append("     , SFACODE_TO_DESC(a.WRKTIME_TYPE, 'WRKTIME_TYPE', 'SYS', a.COMP_NO, '"+user.getLangId()+"') 	WORKTYPEDESC    ");
        query.append("     , a.EMP_ID                                                                                   EMPID           ");
        query.append("     , (SELECT aa.EMP_NAME FROM TAEMP aa WHERE aa.COMP_NO = a.COMP_NO AND aa.EMP_ID = a.EMP_ID)   EMPNAME         ");
        query.append("     , a.REMARK                                                                                   REMARK          ");
        query.append("FROM TAWRKRPTHQ a                                                                                                 ");
        query.append("WHERE 1 = 1                                                                                                       ");
        query.append(this.getWhere(kacWorkReportHqDTO, user));
        query.getOrderByQuery("a.WRKRPTHQ_ID", kacWorkReportHqDTO.getOrderBy(), kacWorkReportHqDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacWorkReportHqDTO.getIsLoadMaxCount(), kacWorkReportHqDTO.getFirstRow()));

    }
    
    private String getWhere(KacWorkReportHqDTO kacWorkReportHqDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("a.comp_no", user.getCompNo());
        
        if(!"".equals(kacWorkReportHqDTO.getWrkRptHqId()))
        {
            query.getAndQuery("a.WRKRPTHQ_ID", kacWorkReportHqDTO.getWrkRptHqId());
            return query.toString();
        }
        
        /** filter */
        // 근무일자
        query.getAndDateQuery("a.WORK_DATE", CommonUtil.getRowDateToNum(kacWorkReportHqDTO.getFilterFromWorkDate()), CommonUtil.getRowDateToNum(kacWorkReportHqDTO.getFilterToWorkDate()));
        
        // 근무형태
        query.getSysCdQuery("a.WRKTIME_TYPE", kacWorkReportHqDTO.getFilterWorkType(), kacWorkReportHqDTO.getFilterWorkTypeDesc(), "WRKTIME_TYPE", user.getCompNo(), user.getLangId());
        
        
        /** param */
        query.getAndQuery("a.WORK_DATE", CommonUtil.getRowDateToNum(kacWorkReportHqDTO.getWorkDate()));
        query.getAndQuery("a.WRKTIME_TYPE", kacWorkReportHqDTO.getWorkType());
        query.getAndQuery("a.WRKRPTHQ_ID", "-"+kacWorkReportHqDTO.getNotRptHqId());
        
        
        return query.toString();
    }

    @Override
	public String findTotalCount(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                           				");
        query.append("       COUNT(1)                  				");
        query.append("FROM TAWRKRPTHQ a                          	");
        query.append("WHERE 1=1 									");
        query.append(this.getWhere(kacWorkReportHqDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
	
    @Override
    public int delete(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAWRKRPTHQ    		");
        query.append("WHERE WRKRPTHQ_ID   		= ?    	");
        query.append("  AND comp_no          	= ?    	");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    @Override
    public int insert(KacWorkReportHqDTO kacWorkReportHqDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAWRKRPTHQ (                	            "); 
        query.append("   COMP_NO        	, WRKRPTHQ_ID   , WORK_DATE     ");
        query.append("  , WRKTIME_TYPE      , EMP_ID      	, REMARK        ");
        query.append(") VALUES (                                            "); 
        query.append("    ?             	, ?             , ?             ");
        query.append("  , ?             	, ?             , ?             ");
        query.append(")                                                     ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                , kacWorkReportHqDTO.getWrkRptHqId()
                , CommonUtil.getRowDateToNum(kacWorkReportHqDTO.getWorkDate())
                , kacWorkReportHqDTO.getWorkType()
                , kacWorkReportHqDTO.getEmpId()
                , kacWorkReportHqDTO.getRemark()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    @Override
    public int update(KacWorkReportHqDTO kacWorkReportHqDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAWRKRPTHQ SET      	");
        query.append("  WORK_DATE           = ?     ");
        query.append("  ,WRKTIME_TYPE       = ?     ");
        query.append("  ,EMP_ID             = ?     ");
        query.append("  ,REMARK             = ?     ");
        query.append("WHERE  comp_no        = ?     ");
        query.append("  AND  WRKRPTHQ_ID 	= ?     ");
        
        Object[] objects = new Object[] {
                CommonUtil.getRowDateToNum(kacWorkReportHqDTO.getWorkDate())
                , kacWorkReportHqDTO.getWorkType()
                , kacWorkReportHqDTO.getEmpId()
                , kacWorkReportHqDTO.getRemark()
                , user.getCompNo()
                , kacWorkReportHqDTO.getWrkRptHqId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
}