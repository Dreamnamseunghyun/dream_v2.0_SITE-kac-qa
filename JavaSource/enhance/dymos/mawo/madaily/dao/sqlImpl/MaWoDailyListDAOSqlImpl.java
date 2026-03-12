package enhance.dymos.mawo.madaily.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.mawo.madaily.dao.MaWoDailyListDAO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;

/**
 * 일일작업 - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoDailyListDAOTarget"
 * @spring.txbn id="maWoDailyListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoDailyListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoDailyListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDailyCommonDTO
     * @return List
     */
    public List findList(MaWoDailyCommonDTO maWoDailyCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
            query.append("SELECT            ");
            query.append("        ''                                                            seqNo,              ");
            query.append("        ''                                                            isDelCheck,         ");
            query.getDate("a.wo_date", "woDate,");
//            query.append("        a.wo_date woDate,     ");
            query.append("        (SELECT description                                                               ");
            query.append("          FROM TADEPT                                                                 	");
            query.append("         WHERE comp_no = a.comp_no                                                        ");
            query.append("             AND dept_id = a.wo_dept)                                 woDept,     		");
//            query.append("        a.wodaylist_status wodaylistStatus,       ");
            query.append("        dbo.SFACODE_TO_DESC(a.wodaylist_status,'WODAYLIST_STATUS','SYS','','"+user.getLangId()+"') wodaylistStatus,   ");
            query.append("        ISNULL(y.totCnt,0) totCnt,      													");
            query.append("        ISNULL(y.pmCnt,0) pmCnt,      													");
            query.append("        ISNULL(y.bmCnt,0) bmCnt,      													");
            query.append("        ISNULL(y.cmCnt,0) cmCnt,      													");
            query.append("        a.remark,      																	");
            query.append("        a.wodaylist_id wodaylistId        												");
            query.append("FROM   TAWODAYLIST a LEFT OUTER JOIN (SELECT                                              ");
            query.append("        x.wkor_date workDate,        														");
            query.append("        x.dept_id,        																");
            query.append("        COUNT(1) totCnt,      															");
            query.append("        SUM(CASE x.wo_type WHEN 'PMW' THEN 1 ELSE 0 END) pmCnt,     						");
            query.append("        SUM(CASE x.wo_type WHEN 'BM' THEN 1 ELSE 0 END) bmCnt,     						");
            query.append("        SUM(CASE x.wo_type WHEN 'CM' THEN 1 ELSE 0 END) cmCnt      						");
            query.append("FROM TAWORKORDER x                                    									");
            query.append("WHERE 1 = 1          																		");
            query.getAndQuery("x.comp_no", maWoDailyCommonDTO.getCompNo());
            query.getAndDateQuery("x.wkor_date", maWoDailyCommonDTO.getStartDate(), maWoDailyCommonDTO.getEndDate());
            query.append("GROUP BY x.comp_no, x.wkor_date, dept_id) y      											");
            query.append("	 ON a.wo_date = y.workDate                  											");
            query.append("  AND a.wo_dept = y.dept_id																");
            query.append("WHERE 1=1                  ");
            query.append(this.getWhere(maWoDailyCommonDTO));
            query.append("ORDER BY a.wo_date DESC,wodaylist_id DESC													");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    @Override
    public String findTotalCount(MaWoDailyCommonDTO maWoDailyCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDailyCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaWoDailyCommonDTO maWoDailyCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
      
        // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maWoDailyCommonDTO.getWodaylistId()))
        {
            query.getAndQuery("a.wodaylist_id", maWoDailyCommonDTO.getWodaylistId());
            return query.toString();
        }
        
        query.getAndQuery("a.comp_no", maWoDailyCommonDTO.getCompNo());
        query.getAndDateQuery("a.wo_date", maWoDailyCommonDTO.getStartDate(), maWoDailyCommonDTO.getEndDate());
        query.getCodeLikeQuery("a.wo_dept", "(SELECT description FROM TADEPT WHERE comp_no = a.comp_no AND dept_id = a.wo_dept)", maWoDailyCommonDTO.getDeptId(), maWoDailyCommonDTO.getDeptDesc());
        
        return query.toString();
    }


    public int deleteList(String id, String compNo)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAWODAYLIST           ");
        query.append("WHERE wodaylist_id     = "+id+"       ");
//        query.append("  AND comp_no  = '"+compNo+"'     ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }
    
    public int deleteActList(String id, String compNo)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAWODAYACT           ");
        query.append("WHERE wodaylist_id     = "+id+"       ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }
    
}