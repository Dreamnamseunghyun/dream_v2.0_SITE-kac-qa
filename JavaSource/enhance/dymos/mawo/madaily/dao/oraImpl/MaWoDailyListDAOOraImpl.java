package enhance.dymos.mawo.madaily.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaWoDailyListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoDailyListDAO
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
        QueryBuffer query = new QueryBuffer();
        
            query.append("SELECT            ");
            query.append("        ''                                                            seqNo,              ");
            query.append("        ''                                                            isDelCheck,         ");
            query.getDate("a.wo_date", "woDate,");
//            query.append("        a.wo_date woDate,     ");
            query.append("        (SELECT description                                                               ");
            query.append("          FROM TADEPT                                                                 ");
            query.append("         WHERE comp_no = a.comp_no                                                        ");
            query.append("             AND dept_id = a.wo_dept)                                 woDept,     ");
//            query.append("        a.wodaylist_status wodaylistStatus,       ");
            query.append("        SFACODE_TO_DESC(a.wodaylist_status,'WODAYLIST_STATUS','SYS','','"+user.getLangId()+"') wodaylistStatus,   ");
            query.append("        NVL(y.totCnt,0) totCnt,      ");
            query.append("        NVL(y.pmCnt,0) pmCnt,      ");
            query.append("        NVL(y.bmCnt,0) bmCnt,      ");
            query.append("        NVL(y.cmCnt,0) cmCnt,      ");
            query.append("        a.remark,      ");
            query.append("        a.wodaylist_id wodaylistId        ");
            query.append("FROM   TAWODAYLIST a, (SELECT                                                                             ");
            query.append("        x.wkor_date workDate,        ");
            query.append("        x.dept_id,        ");
            query.append("        COUNT(1) totCnt,      ");
            query.append("        SUM(DECODE(x.wo_type, 'PMW', 1, 0)) pmCnt,     ");
            query.append("        SUM(DECODE(x.wo_type, 'BM', 1, 0)) bmCnt,     ");
            query.append("        SUM(DECODE(x.wo_type, 'CM', 1, 0)) cmCnt,      ");
            query.append("        x.wo_type   woType,                            ");
            query.append("        x.pm_type  pmType,                            ");
            query.append("        x.wkor_id  wkorId,                            ");
            query.append("        x.eqloc_id,                                        ");
            query.append("        x.pm_id      ");
            query.append("FROM TAWORKORDER x                                    ");
            query.append("WHERE 1 = 1          ");
            query.getAndQuery("x.comp_no", maWoDailyCommonDTO.getCompNo());
            query.getAndDateQuery("x.wkor_date", maWoDailyCommonDTO.getStartDate(), maWoDailyCommonDTO.getEndDate());
            query.append("GROUP BY x.comp_no, x.wkor_date, dept_id,wo_type, pm_type, wkor_id,eqloc_id,pm_id) y      ");
            query.append("WHERE a.wo_date = y.workDate (+)                  ");
            query.append("  AND a.wo_dept = y.dept_id(+)        ");
            query.append(this.getWhere(maWoDailyCommonDTO));
            
            query.getOrderByQuery("a.wo_date DESC,wodaylist_id DESC", maWoDailyCommonDTO.getOrderBy(), maWoDailyCommonDTO.getDirection());
            
            return getJdbcTemplate().queryForList(query.toString(maWoDailyCommonDTO.getIsLoadMaxCount(), maWoDailyCommonDTO.getFirstRow()));
    }
    
    
    public String  findTotalCount(MaWoDailyCommonDTO maWoDailyCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoDailyCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TAWODAYLIST a, (SELECT                                                                             ");
        query.append("        x.wkor_date workDate,        ");
        query.append("        x.dept_id,        ");
        query.append("        COUNT(1) totCnt,      ");
        query.append("        SUM(DECODE(x.wo_type, 'PMW', 1, 0)) pmCnt,     ");
        query.append("        SUM(DECODE(x.wo_type, 'BM', 1, 0)) bmCnt,     ");
        query.append("        SUM(DECODE(x.wo_type, 'CM', 1, 0)) cmCnt,      ");
        query.append("        x.wo_type   woType,                            ");
        query.append("        x.pm_type  pmType,                            ");
        query.append("        x.wkor_id  wkorId,                            ");
        query.append("        x.eqloc_id,                                        ");
        query.append("        x.pm_id      ");
        query.append("FROM TAWORKORDER x                                    ");
        query.append("WHERE 1 = 1          ");
        query.getAndQuery("x.comp_no", maWoDailyCommonDTO.getCompNo());
        query.getAndDateQuery("x.wkor_date", maWoDailyCommonDTO.getStartDate(), maWoDailyCommonDTO.getEndDate());
        query.append("GROUP BY x.comp_no, x.wkor_date, dept_id,wo_type, pm_type, wkor_id,eqloc_id,pm_id) y      ");
        query.append("WHERE a.wo_date = y.workDate (+)                  ");
        query.append("  AND a.wo_dept = y.dept_id(+)        ");
        query.append(this.getWhere(maWoDailyCommonDTO));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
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
        QueryBuffer query = new QueryBuffer();
      
        
        // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maWoDailyCommonDTO.getWodaylistId()))
        {
            query.getAndQuery("a.wodaylist_id", maWoDailyCommonDTO.getWodaylistId());
            return query.toString();
        }
        
        query.getAndQuery("a.comp_no", maWoDailyCommonDTO.getCompNo());
        query.getAndDateQuery("a.wo_date", maWoDailyCommonDTO.getStartDate(), maWoDailyCommonDTO.getEndDate());
        query.getCodeLikeQuery("a.wo_dept", "(SELECT description FROM TADEPT WHERE comp_no = a.comp_no AND dept_id = a.wo_dept)", maWoDailyCommonDTO.getDeptId(), maWoDailyCommonDTO.getDeptDesc());
        
        //작업종류
        query.getCodeLikeQuery("y.woType", "SFACODE_TO_DESC(y.woType,'WO_TYPE','SYS','"+maWoDailyCommonDTO.getCompNo()+"','"+maWoDailyCommonDTO.getUserLang()+"')", maWoDailyCommonDTO.getFilterWoTypeId(), maWoDailyCommonDTO.getFilterWoTypeDesc());
        //작업종류
        query.getCodeLikeQuery("y.pmType", "SFACODE_TO_DESC(y.pmType,y.woType||'_TYPE','SYS','"+maWoDailyCommonDTO.getCompNo()+"','"+maWoDailyCommonDTO.getUserLang()+"')", maWoDailyCommonDTO.getFilterPmTypeId(), maWoDailyCommonDTO.getFilterPmTypeDesc());
        //작업분류
        query.getCodeLikeQuery("(SELECT work_kind FROM TAPMLST WHERE y.pm_id=pm_id)", "SFACODE_TO_DESC((SELECT work_kind FROM TAPMLST WHERE y.pm_id=pm_id),'WORK_KIND','SYS','"+maWoDailyCommonDTO.getCompNo()+"','"+maWoDailyCommonDTO.getUserLang()+"')", maWoDailyCommonDTO.getFilterWorkKindId(), maWoDailyCommonDTO.getFilterWorkKindDesc());
        
        //위치
        query.getCodeLikeQuery("y.eqloc_id", "(SELECT description FROM TAEQLOC WHERE eqloc_id=y.eqloc_id)", maWoDailyCommonDTO.getFilterEqLocId(), maWoDailyCommonDTO.getFilterEqLocDesc());
        //종류
        query.getCodeLikeQuery("(SELECT eqctg_id FROM TAEQUIPMENT WHERE eqloc_id=y.eqloc_id)", "(SELECT description FROM TAEQCTG WHERE eqctg_id=(SELECT eqctg_id FROM TAEQUIPMENT WHERE eqloc_id =y.eqloc_id))", maWoDailyCommonDTO.getFilterEqCtgId(), maWoDailyCommonDTO.getFilterEqCtgDesc());
        return query.toString();
    }


    public int deleteList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAWODAYLIST           ");
        query.append("WHERE wodaylist_id     = "+id+"       ");
//        query.append("  AND comp_no  = '"+compNo+"'     ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }
    
    public int deleteActList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAWODAYACT           ");
        query.append("WHERE wodaylist_id     = "+id+"       ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }
    
}