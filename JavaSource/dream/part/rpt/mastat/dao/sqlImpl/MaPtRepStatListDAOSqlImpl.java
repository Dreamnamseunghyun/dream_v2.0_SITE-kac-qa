package dream.part.rpt.mastat.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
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
public class MaPtRepStatListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtRepStatListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtRepStatCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.getDate("repair_date", "repairDate, ");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no) deptDesc,   ");
        query.append("		STUFF((SELECT ',' + c.full_desc						");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c		");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND b.eqloc_id = c.eqloc_id					");
        query.append("				AND a.wkor_id = y.wkor_id					");
        query.append("				AND a.comp_no = y.comp_no					");
        query.append("			FOR XML PATH('')), 1, 1, '') AS line,			");
        query.append("		STUFF((SELECT ',' + c.description					");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQCTG c		");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND b.eqctg_id = c.eqctg_id					");
        query.append("				AND a.wkor_id = y.wkor_id					");
        query.append("				AND a.comp_no = y.comp_no					");
        query.append("			FOR XML PATH('')), 1, 1, '') AS eqType,			");
        query.append("		STUFF((SELECT ',' + b.description					");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b					");
        query.append("			WHERE a.comp_no = b.comp_no						");
        query.append("				AND a.equip_id = b.equip_id					");
        query.append("				AND a.wkor_id = y.wkor_id					");
        query.append("				AND a.comp_no = y.comp_no					");
        query.append("			FOR XML PATH('')), 1, 1, '') AS eqDesc,			");
        query.append("      (SELECT description FROM TAPARTS                    ");
        query.append("       WHERE comp_no = x.comp_no                          ");
        query.append("         AND part_id = x.part_id)             partDesc,   ");
        query.append("      (SELECT pt_size FROM TAPARTS                        ");
        query.append("       WHERE comp_no = x.comp_no                          ");
        query.append("         AND part_id = x.part_id)             ptSize,     ");
        query.append("       dbo.SFAIDTODESC(y.vendor_id, '', 'VENDOR', x.comp_no)    vendorDesc, ");
        query.append("       (ISNULL(repair_qty, 0))                   repairQty,  ");
        query.append("       (ISNULL(unit_price, 0))                   unitPrice,  ");
        query.append("       (ISNULL(tot_price, 0))                    totPrice,   ");
        query.append("       y.perform                              perform,    ");
        query.append("       dbo.SFAIDTODESC(inspector, '', 'EMP', x.comp_no) inspectorName ");
        query.append("FROM   TAPTREPAIRLIST x LEFT OUTER JOIN                   ");
        query.append("       TAWORKORDER y                                      ");
        query.append("		ON  x.comp_no = y.comp_no                           ");
        query.append("  	AND x.wkor_id = y.wkor_id                           ");
        query.append("WHERE  1=1					                           	");
        query.append("  AND  x.comp_no = '"+compNo+"'                           ");
        query.append("  AND  x.ptrepairlist_status in('V','L')   --외주수리,사내수리    ");
        query.append(this.getWhere(maPtRepStatCommonDTO));
        query.append("ORDER BY repair_date Desc ");
        
        return getJdbcTemplate().queryForList(query.toString());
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
        QuerySqlBuffer query = new QuerySqlBuffer();
      
        // 부서
        query.getDeptLevelQuery("x.dept_id", maPtRepStatCommonDTO.getFilterDeptId(),maPtRepStatCommonDTO.getFilterDeptDesc(), maPtRepStatCommonDTO.getCompNo());
        
        //입고일자
        String startDate = maPtRepStatCommonDTO.getFilterStartDate();
        String endDate = maPtRepStatCommonDTO.getFilterEndDate();
        query.getAndDateQuery("x.repair_date", startDate, endDate);

        return query.toString();
    }

    /* (non-Javadoc)
     * @see dream.part.rpt.mastat.dao.MaPtRepStatListDAO#findTotalCount(dream.part.rpt.mastat.dto.MaPtRepStatCommonDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(MaPtRepStatCommonDTO maPtRepStatCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
}