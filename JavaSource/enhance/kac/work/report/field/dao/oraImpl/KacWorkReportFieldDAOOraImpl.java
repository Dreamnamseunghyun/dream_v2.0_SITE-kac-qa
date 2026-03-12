package enhance.kac.work.report.field.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.work.report.field.dao.KacWorkReportFieldDAO;
import enhance.kac.work.report.field.dto.KacWorkReportFieldDTO;

/**
 * 근무보고(현장) DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacWorkReportFieldDAOTarget"
 * @spring.txbn id="kacWorkReportFieldDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacWorkReportFieldDAOOraImpl extends BaseJdbcDaoSupportOra implements KacWorkReportFieldDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacWorkReportFieldDTO
     * @return List
     */
    public List findList(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                                                ");
        query.append("       ''                                                                                          AS SEQNO           ");
        query.append("     , ''                                                                                          AS ISDELCHECK      ");
        query.append("     , A.WRKRPTFIELD_ID                                                                            AS WRKRPTFIELDID   ");
        query.append("     , A.WORK_DATE                                                                                 AS WORKDATE        ");
        query.append("     , A.EQLOC_ID                                                                                  AS EQLOCID         ");
        query.append("     , (SELECT X.FULL_DESC FROM TAEQLOC X WHERE X.COMP_NO = A.COMP_NO AND X.EQLOC_ID = A.EQLOC_ID) AS EQLOCDESC       ");
        query.append("     , A.WRKTIME_TYPE                                                                              AS WORKTYPE        ");
        query.append("     , (SELECT SFACODE_TO_DESC(A.WRKTIME_TYPE, 'WRKTIME_TYPE', 'SYS', A.COMP_NO, '"+user.getLangId()+"') FROM DUAL)  AS WORKTYPEDESC    ");
        query.append("     , A.EMP_ID                                                                                    AS EMPID           ");
        query.append("     , (SELECT X.EMP_NAME FROM TAEMP X WHERE X.COMP_NO = A.COMP_NO AND X.EMP_ID = A.EMP_ID)        AS EMPNAME         ");
        query.append("     , A.WOWRK_NUM                                                                                 AS EMPCNT          ");
        query.append("     , A.UPD_DATE                                                                                  AS UPDDATETIME     ");
        query.append("     , A.REMARK                                                                                    AS REMARK          ");
        query.append("FROM TAWRKRPTFIELD A                                                                                                  ");
        query.append("WHERE 1 = 1                                                                                                           ");
        query.append(this.getWhere(kacWorkReportFieldDTO, user));
        query.getOrderByQuery("a.WORK_DATE", kacWorkReportFieldDTO.getOrderBy(), kacWorkReportFieldDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacWorkReportFieldDTO.getIsLoadMaxCount(), kacWorkReportFieldDTO.getFirstRow()));

    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacWorkReportFieldDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("a.comp_no", user.getCompNo());
        
        if(!"".equals(kacWorkReportFieldDTO.getWrkRptFieldId())){
            query.getAndQuery("a.WRKRPTFIELD_ID", kacWorkReportFieldDTO.getWrkRptFieldId());
            return query.toString();
        }
        
        //중복검사용
        query.getAndQuery("a.WRKRPTFIELD_ID", "-"+kacWorkReportFieldDTO.getNotWrkRptFieldId());
        
        //현장명
        query.getEqLocLevelQuery("a.eqloc_id", kacWorkReportFieldDTO.getFilterEqLocId(), kacWorkReportFieldDTO.getFilterEqLocDesc(), user.getCompNo());
        
        //근무일자
        query.getAndDateQuery("a.WORK_DATE", CommonUtil.getRowDateToNum(kacWorkReportFieldDTO.getFilterFromWorkDate()), CommonUtil.getRowDateToNum(kacWorkReportFieldDTO.getFilterToWorkDate()));
        
        //근무형태
        query.getCodeLikeQuery("a.wrktime_type", "SFACODE_TO_DESC(A.WRKTIME_TYPE, 'WORKTYPEDESC', 'SYS', A.COMP_NO, '"+user.getLangId()+"') ", kacWorkReportFieldDTO.getFilterWorkType(), kacWorkReportFieldDTO.getFilterWorkTypeDesc());
        
        return query.toString();
    }

	public String findTotalCount(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                           				");
        query.append("       COUNT(1)                  				");
        query.append("FROM TAWRKRPTFIELD a                          ");
        query.append("WHERE 1=1 									");
        query.append(this.getWhere(kacWorkReportFieldDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
	
    public int deleteList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAWRKRPTFIELD     ");
        query.append("WHERE WRKRPTFIELD_ID   = ?    ");
        query.append("  AND comp_no          = ?    ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertDetail(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAWRKRPTFIELD (                           "); 
        query.append("   COMP_NO        , WRKRPTFIELD_ID    , WORK_DATE     ");
        query.append("  , EQLOC_ID      , WRKTIME_TYPE      , EMP_ID        ");
        query.append("  , WOWRK_NUM     , UPD_DATE          , REMARK        ");
        query.append(") VALUES (                                            "); 
        query.append("    ?             , ?                 , ?             ");
        query.append("  , ?             , ?                 , ?             ");
        query.append("  , ?             , TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS')                 , ?             ");
        query.append(")                                                     ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                , kacWorkReportFieldDTO.getWrkRptFieldId()
                , CommonUtil.getRowDateToNum(kacWorkReportFieldDTO.getWorkDate())
                , kacWorkReportFieldDTO.getEqLocId()
                , kacWorkReportFieldDTO.getWorkType()
                , kacWorkReportFieldDTO.getEmpId()
                , CommonUtil.getRowMoneyToNum(kacWorkReportFieldDTO.getEmpCnt())
                , kacWorkReportFieldDTO.getRemark()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int updateDetail(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAWRKRPTFIELD SET      ");
        query.append("  WORK_DATE           = ?     ");
        query.append("  ,EQLOC_ID           = ?     ");
        query.append("  ,WRKTIME_TYPE       = ?     ");
        query.append("  ,EMP_ID             = ?     ");
        query.append("  ,WOWRK_NUM          = ?     ");
        query.append("  ,UPD_DATE           = TO_CHAR(SYSDATE,'YYYY-MM-DD HH24:MI:SS')  ");
        query.append("  ,REMARK             = ?     ");
        query.append("WHERE  comp_no        = ?     ");
        query.append("  AND  WRKRPTFIELD_ID = ?     ");
        
        Object[] objects = new Object[] {
                CommonUtil.getRowDateToNum(kacWorkReportFieldDTO.getWorkDate())
                , kacWorkReportFieldDTO.getEqLocId()
                , kacWorkReportFieldDTO.getWorkType()
                , kacWorkReportFieldDTO.getEmpId()
                , CommonUtil.getRowMoneyToNum(kacWorkReportFieldDTO.getEmpCnt())
                , kacWorkReportFieldDTO.getRemark()
                , user.getCompNo()
                , kacWorkReportFieldDTO.getWrkRptFieldId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
}