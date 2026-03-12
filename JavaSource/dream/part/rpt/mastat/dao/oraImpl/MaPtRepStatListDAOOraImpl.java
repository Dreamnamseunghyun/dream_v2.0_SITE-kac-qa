package dream.part.rpt.mastat.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.rpt.mastat.dao.MaPtRepStatListDAO;
import dream.part.rpt.mastat.dto.MaPtRepStatCommonDTO;

/**
 * 자재수리내역 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtRepStatListDAOTarget"
 * @spring.txbn id="maPtRepStatListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtRepStatListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtRepStatListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRepStatCommonDTO
     * @return List
     */
    public List findList(MaPtRepStatCommonDTO maPtRepStatCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtRepStatCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.getDate("repair_date", "repairDate, ");
        query.append("       SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no) deptDesc,   ");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.full_desc))				");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c		");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND b.eqloc_id = c.eqloc_id					");
        query.append("				AND a.wkor_id = y.wkor_id					");
        query.append("				AND a.comp_no = y.comp_no					");
        query.append("			GROUP By a.comp_no, a.wkor_id	) AS line,		");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.description))			");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQCTG c		");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND b.eqctg_id = c.eqctg_id					");
        query.append("				AND a.wkor_id = y.wkor_id					");
        query.append("				AND a.comp_no = y.comp_no					");
        query.append("			GROUP By a.comp_no, a.wkor_id	) AS eqType,	");
        query.append("		(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)			");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b					");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND a.wkor_id = y.wkor_id					");
        query.append("				AND a.comp_no = y.comp_no					");
        query.append("			GROUP By a.comp_no, a.wkor_id	) AS eqDesc,	");
        query.append("      (SELECT description FROM TAPARTS                    ");
        query.append("       WHERE comp_no = x.comp_no                          ");
        query.append("         AND part_id = x.part_id)             partDesc,   ");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = x.comp_no                         ");
        query.append("         AND   pt.part_id = (SELECT aa.p_part_id FROM TAPARTS aa WHERE aa.part_id = x.part_id)      ");
        query.append("       )              AS parentPart,                           ");
        query.append("      (SELECT pt_size FROM TAPARTS                        ");
        query.append("       WHERE comp_no = x.comp_no                          ");
        query.append("         AND part_id = x.part_id)             ptSize,     ");
        query.append("       SFAIDTODESC(y.vendor_id, '', 'VENDOR', x.comp_no)    vendorDesc, ");
        query.append("       (NVL(repair_qty, 0))                   repairQty,  ");
        query.append("       (NVL(unit_price, 0))                   unitPrice,  ");
        query.append("       (NVL(tot_price, 0))                    totPrice,   ");
        query.append("       y.perform                              perform,    ");
        query.append("       SFAIDTODESC(inspector, '', 'EMP', x.comp_no) inspectorName ");
        query.append("FROM   TAPTREPAIRLIST x,                                  ");
        query.append("       TAWORKORDER y                                      ");
        query.append("WHERE  x.comp_no = y.comp_no(+)                           ");
        query.append("  AND  x.wkor_id = y.wkor_id(+)                           ");
        query.append("  AND  x.comp_no = '"+compNo+"'                           ");
        query.append("  and  x.ptrepairlist_status in('V','L')   --외주수리,사내수리    ");
        query.append(this.getWhere(maPtRepStatCommonDTO));
        query.append("ORDER BY repair_date Desc ");
        
        return getJdbcTemplate().queryForList(query.toString(maPtRepStatCommonDTO.getIsLoadMaxCount(), maPtRepStatCommonDTO.getFirstRow()));
    }
    
    public String findTotalCount(MaPtRepStatCommonDTO maPtRepStatCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                               ");
        query.append("      count(1)                                       ");
        query.append("FROM   TAPTREPAIRLIST x,                                  ");
        query.append("       TAWORKORDER y                                      ");
        query.append("WHERE  x.comp_no = y.comp_no(+)                           ");
        query.append("  AND  x.wkor_id = y.wkor_id(+)                           ");
        query.append("  AND  x.comp_no = '"+compNo+"'                           ");
        query.append("  and  x.ptrepairlist_status in('V','L')   --외주수리,사내수리    ");
        query.append(this.getWhere(maPtRepStatCommonDTO));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRepStatCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtRepStatCommonDTO maPtRepStatCommonDTO)
    {        
        QueryBuffer query = new QueryBuffer();
      
        // 부서
        query.getDeptLevelQuery("x.dept_id", maPtRepStatCommonDTO.getFilterDeptId(),maPtRepStatCommonDTO.getFilterDeptDesc(), maPtRepStatCommonDTO.getCompNo());
        
        //입고일자
        String startDate = maPtRepStatCommonDTO.getFilterStartDate();
        String endDate = maPtRepStatCommonDTO.getFilterEndDate();
        query.getAndDateQuery("x.repair_date", startDate, endDate);

        return query.toString();
    }
}