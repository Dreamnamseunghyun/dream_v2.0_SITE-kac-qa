package enhance.kac.rpt.rins.edit.kacrptrinsedit.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dao.KacRptRinsEditListDAO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;

/**
 * @spring.bean id="kacRptRinsEditListDAOTarget"
 * @spring.txbn id="kacRptRinsEditListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacRptRinsEditListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacRptRinsEditListDAO
{

    public List findList(RptRinsEditDTO rptRinsEditDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        query.append("SELECT                                                                                                ");
        query.append("        ''                                        seqNo                                               ");
        query.append("        ,''                                       isDelCheck                                          ");
        query.append("        ,x.PMINSLIST_ID                           pminslistId                                         ");
        query.append("        ,x.ZPMINSLIST_ID                          zpminslistId                                         ");
        query.append("        ,x.PM_ID                                  pmId                                                ");
        query.append("        ,(SELECT SFACODE_TO_DESC(x.INSUPD_STATUS, 'INSUPD_STATUS', 'SYS', '', '" + user.getLangId() + "') FROM DUAL)      AS status   "); // 상태
        query.append("        ,(SELECT SFACODE_TO_DESC(x.pm_kind, 'PM_KIND', 'SYS', '', '" + user.getLangId() + "') FROM DUAL)                  as pmKind   ");
        query.append("        ,x.EQUIP_ID                               equipId                                             ");
        query.append("        ,(SELECT c.DESCRIPTION                                                                        ");
        query.append("            FROM TAEQUIPMENT c                                                                        ");
        query.append("            WHERE x.EQUIP_ID = c.EQUIP_ID                                                             ");
        query.append("            AND c.COMP_NO = x.COMP_NO)            equipDesc                                           ");
        query.append("        ,x.DESCRIPTION                            insDesc                                             ");
        query.append("        ,x.REMARK                                 modifyReason                                        ");
        query.append("        ,(SELECT ee.EMP_NAME                                                                          ");
        query.append("            FROM TAEMP ee                                                                             ");
        query.append("            WHERE x.UPD_BY = ee.EMP_ID                                                                ");
        query.append("            AND ee.COMP_NO = x.COMP_NO)           modifierName                                        ");
        query.append("        ,y.appr_status      						apprStatus   "); // 상태
        query.append("        ,w.full_desc                              eqlocDesc    ");
        query.append("FROM      TZPMINSLIST x                                                                               ");
        query.append("LEFT OUTER JOIN TZINSUPDRPTPM z ON x.COMP_NO = z.COMP_NO AND x.ZPMINSLIST_ID = z.ZPMLINSLIST_ID                  ");
        query.append("LEFT OUTER JOIN TZINSUPDRPT y ON z.COMP_NO = y.COMP_NO AND z.ZINSUPDRPT_ID = y.ZINSUPDRPT_ID                     ");                           
        query.append("LEFT OUTER JOIN TAEQUIPMENT l ON x.COMP_NO = l.COMP_NO AND x.EQUIP_ID = l.EQUIP_ID                             ");                                                    
        query.append("LEFT OUTER JOIN TAEQLOC w ON l.COMP_NO = w.COMP_NO AND l.EQLOC_ID = w.EQLOC_ID                             ");                                                    
        query.append("WHERE  1=1                                                                                            ");      
        query.append(this.getWhere(rptRinsEditDTO,user));

        query.getOrderByQuery("pminslistId", rptRinsEditDTO.getOrderBy(), rptRinsEditDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString(rptRinsEditDTO.getIsLoadMaxCount(), rptRinsEditDTO.getFirstRow()));
    }
    
    private String getWhere(RptRinsEditDTO rptRinsEditDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        
        if(!"".equals(rptRinsEditDTO.getZpminslistId()))
        {
            query.getAndQuery("x.ZPMINSLIST_ID", rptRinsEditDTO.getZpminslistId());
            return query.toString();
        }
        
        query.getLikeQuery("x.PMINSLIST_ID", rptRinsEditDTO.getFilterPminslistId());
        
        query.getLikeQuery("x.DESCRIPTION", rptRinsEditDTO.getFilterInsDesc());
        
        query.getEqLocLevelQuery("w.EQLOC_ID",rptRinsEditDTO.getFilterEqLocId(), rptRinsEditDTO.getFilterEqLocDesc(), user.getCompNo());
        
        query.getLikeQuery("x.DEPT_ID", rptRinsEditDTO.getFilterDeptId());
        
        query.getLikeQuery("l.EQCTG_ID", rptRinsEditDTO.getFilterEqCtgId());
        
        query.getLikeQuery("x.EQUIP_ID", rptRinsEditDTO.getFilterEquipId());

        query.getAndQuery("x.pm_kind", rptRinsEditDTO.getFilterPmKind());
        
        return query.toString();
    }
    
    
    public String  findTotalCount(RptRinsEditDTO rptRinsEditDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = rptRinsEditDTO.getCompNo();
        
        query.append("SELECT                                                                            ");
        query.append("      count(1)                                                                    ");
        query.append("FROM    TZPMINSLIST x                                                             ");
//        query.append("LEFT OUTER JOIN TZINSUPDRPTPM z ON x.COMP_NO = z.COMP_NO AND x.ZPMINSLIST_ID = z.ZPMLINSLIST_ID                  ");
//        query.append("LEFT OUTER JOIN TZINSUPDRPT y ON z.COMP_NO = y.COMP_NO AND z.ZINSUPDRPT_ID = y.ZINSUPDRPT_ID                     ");  
        query.append("LEFT OUTER JOIN TAEQUIPMENT l ON x.COMP_NO = l.COMP_NO AND x.EQUIP_ID = l.EQUIP_ID                             ");                                                    
        query.append("LEFT OUTER JOIN TAEQLOC w ON l.COMP_NO = w.COMP_NO AND l.EQLOC_ID = w.EQLOC_ID                             ");      
        query.append("WHERE  1=1                                                                        ");      
        query.append(this.getWhere(rptRinsEditDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    public int deleteList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TZPMINSLIST					");
    	query.append("WHERE  ZPMINSLIST_ID  = '"+id+"'             ");
    	query.append("AND  COMP_NO    = '"+compNo+"'				");
    		
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TZPMINSPOINT					");
    	query.append("WHERE  ZPMINSLIST_ID  = '"+id+"'             ");
    	query.append("AND  COMP_NO    = '"+compNo+"'				");
    	
    	rtnValue += this.getJdbcTemplate().update(query.toString());
        	
    	return rtnValue;
    }

    @Override
    public RptRinsEditDTO findDetail(RptRinsEditDTO rptRinsEditDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                                    ");
        query.append("       x.PMINSLIST_ID                     AS pminslistId                                                  ");
        query.append("     , x.PM_ID                            AS pmId                                                         ");
        query.append("     , x.ZPMINSLIST_ID                    AS zpminslistId                                                 ");
        query.append("     , x.DESCRIPTION                      AS insDesc                                                      ");
        query.append("     , (SELECT SFACODE_TO_DESC(x.pm_kind, 'PM_KIND', 'SYS', '', '" + user.getLangId() + "') FROM DUAL)    AS pmKind "); // 점검종류
        query.append("     , (SELECT SFACODE_TO_DESC(x.INSUPD_STATUS, 'INSUPD_STATUS', 'SYS', '', '" + user.getLangId() + "') FROM DUAL) AS status "); // 상태
        query.append("     , x.INSUPD_STATUS                        AS statusId                                                     "); // 점검일자
        query.append("     , (SELECT c.DESCRIPTION                                                                              ");
        query.append("          FROM TAEQUIPMENT c                                                                              ");
        query.append("          WHERE x.EQUIP_ID = c.EQUIP_ID                                                                   ");
        query.append("          AND c.COMP_NO = x.COMP_NO)      AS equipDesc                                                    "); // 시설
        query.append("     , x.EQUIP_ID                        AS equipId                                                     "); // 점검일자
        query.append("     , x.WKOR_DATE                        AS wkorDate                                                     "); // 점검일자
        query.append("     , x.WORK_TIME                        AS workTime                                                     "); // 점검일자
        query.append("     , x.START_DATE                       AS startDate                                                    "); // 점검시작일자
        query.append("     , x.START_TIME                       AS startTime                                                    "); // 점검시작시간
        query.append("     , x.END_DATE                         AS endDate                                                      "); // 점검종료일자
        query.append("     , x.END_TIME                         AS endTime                                                      "); // 점검종료시간
        query.append("     , (SELECT e.EMP_NAME                                                                                 ");
        query.append("          FROM TAEMP e                                                                                    ");
        query.append("          WHERE x.EMP_ID = e.EMP_ID                                                                       ");
        query.append("          AND e.COMP_NO = x.COMP_NO)      AS empName                                                      "); // 담당자
        query.append("     , x.EMP_ID                         AS empId                                                      "); // 점검종료시간
        query.append("     , (SELECT d.DESCRIPTION                                                                              ");
        query.append("          FROM TADEPT d                                                                                   ");
        query.append("          WHERE x.DEPT_ID = d.DEPT_ID                                                                     ");
        query.append("          AND d.COMP_NO = x.COMP_NO)      AS deptDesc                                                     "); // 담당부서
        query.append("     , x.DEPT_ID                         AS deptId                                                      "); // 점검종료시간
        query.append("     , (SELECT ee.EMP_NAME                                                                                ");
        query.append("          FROM TAEMP ee                                                                                   ");
        query.append("          WHERE x.UPD_BY = ee.EMP_ID                                                                      ");
        query.append("          AND ee.COMP_NO = x.COMP_NO)     AS modifierName                                                 "); // 수정자
        query.append("     , x.UPD_BY                         AS modifierId                                                      "); // 점검종료시간
        query.append("     , (SELECT dd.DESCRIPTION                                                                             ");
        query.append("          FROM TADEPT dd                                                                                  ");
        query.append("          WHERE x.UPD_DEPT_ID = dd.DEPT_ID                                                                ");
        query.append("          AND dd.COMP_NO = x.COMP_NO)     AS modifierDeptDesc                                             "); // 수정부서
        query.append("     , x.UPD_DEPT_ID                      AS modifierDeptId                                                      "); // 점검종료시간
        query.append("     , x.REMARK                           AS modifyReason                                                 "); // 수정사유
        query.append("     , x.CONTENT                          AS modifyContent                                                "); // 변경내용
        query.append("FROM TZPMINSLIST x                                                                                        "); 
        query.append("WHERE  1=1                                                                                                ");
        query.append(this.getWhere(rptRinsEditDTO,user));   
        
        RptRinsEditDTO resultDTO = 
                (RptRinsEditDTO)getJdbcTemplate().query(query.toString(),  new MwareExtractor(new RptRinsEditDTO()));
        
        return resultDTO;
    }

    @Override
    public int updateDetail(RptRinsEditDTO rptRinsEditDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        int rtnValue  = 0;

        // 모든 필드를 포함해 업데이트 쿼리 작성
        query.append("UPDATE TZPMINSLIST x SET ");
        query.append("       x.PMINSLIST_ID = ?, ");
        query.append("       x.PM_ID = ?, ");
        query.append("       x.ZPMINSLIST_ID = ?, ");
        query.append("       x.DESCRIPTION = ?, ");
        query.append("       x.WKOR_DATE = ?, ");       // 점검일자
        query.append("       x.WORK_TIME = ?, ");       // 점검일자
        query.append("       x.START_DATE = ?, ");      // 점검시작일자
        query.append("       x.START_TIME = ?, ");      // 점검시작시간
        query.append("       x.END_DATE = ?, ");        // 점검종료일자
        query.append("       x.END_TIME = ?, ");        // 점검종료시간
        query.append("       x.UPD_BY = ?, ");          // 수정자
        query.append("       x.UPD_DEPT_ID = ?, ");     // 수정부서
        query.append("       x.REMARK = ?, ");          // 수정사유
        query.append("       x.CONTENT = ?, ");         // 변경내용
        query.append("       x.UPD_DATE = TO_CHAR(SYSDATE,'yyyyMMdd') "); // 수정일
        query.append("WHERE  x.COMP_NO = ? ");
        query.append("AND    x.ZPMINSLIST_ID = ?");

        // 모든 값을 배열에 담아 순서대로 업데이트
        Object[] objects = new Object[] {
            rptRinsEditDTO.getPminslistId(),
            rptRinsEditDTO.getPmId(),
            rptRinsEditDTO.getZpminslistId(),
            rptRinsEditDTO.getInsDesc(),
            rptRinsEditDTO.getWkorDate().replace("-", ""),
            rptRinsEditDTO.getWorkTime(),
            rptRinsEditDTO.getStartDate().replace("-", ""),
            rptRinsEditDTO.getStartTime(),
            rptRinsEditDTO.getEndDate().replace("-", ""),
            rptRinsEditDTO.getEndTime(),
            rptRinsEditDTO.getModifierId(),
            rptRinsEditDTO.getModifierDeptId(),
            rptRinsEditDTO.getModifyReason(),
            rptRinsEditDTO.getModifyContent(),
            user.getCompNo(),
            rptRinsEditDTO.getZpminslistId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }

	@Override
	public String checkPoint(RptRinsEditDTO rptRinsEditDTO, User user) 
	{
		QueryBuffer query = new QueryBuffer();
		query.append("SELECT NVL(val,0)												");
		query.append("	FROM (SELECT TO_CHAR(SUM(DECODE(DECODE(y.check_type,'SEN',x.pm_point_rslt_status,'VAL',x.result_value),null,1,0))) val	");
		query.append("			FROM TZPMINSPOINT x RIGHT OUTER JOIN TAPMPOINT y	"); 
		query.append("		   	  ON x.comp_no = y.comp_no							");
		query.append("			 AND x.pm_point_id = y.pm_point_id					"); //똑같네
		query.append("		   WHERE 1=1											");
		query.getStringEqualQuery("x.comp_no", user.getCompNo());
		query.getStringEqualQuery("x.zpminslist_id", rptRinsEditDTO.getZpminslistId()); //and y.is_active 필요
		query.getAndQuery("y.is_active", "Y");
        query.append("AND x.pm_point_rslt_status IN ('GD','BD')"); // 정상, 이상 결과값인 경우만 체크
		query.append("		  )														");
		
		return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
	}

	@Override
	public int confirmDetail(RptRinsEditDTO rptRinsEditDTO, User user) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE tzpminslist A 		");
		query.append("set     A.insupd_status =? 		");
		query.append("WHERE 1=1		");
		query.append("AND A.comp_no = ? 		");
		query.append("AND A.zpminslist_id = ?		");

		 Object[] objects = new Object[] {
		            "C"
		            ,user.getCompNo()
		            ,rptRinsEditDTO.getZpminslistId()
		        };
		        
		 return getJdbcTemplate().update(query.toString(), objects);
	}

}