package dream.tool.adj.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.tool.adj.dao.MaPttDisListDAO;
import dream.tool.adj.dto.MaPttDisCommonDTO;

/**
 * dao
 * @author  kim21017
 * @version $Id: MaPttDisListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPttDisListDAOTarget"
 * @spring.txbn id="maPttDisListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPttDisListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPttDisListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPttDisListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPttDisCommonDTO
     * @return List
     */
    public List findDisList(MaPttDisCommonDTO maPttDisCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT ''                                             seqNo,          ");
        query.append("       ''                                             isDelCheck,     ");
        query.append("       x.comp_no                                      compNo,     	");
        query.append("       x.ptdisuselist_id    ptDisuseListId,");
        query.append("       dbo.SFAIDTODESC(x.exe_dept, '', 'DEPT', x.comp_no)  deptDesc,       ");
        query.append("       CASE WHEN x.disuse_date='' THEN '' ELSE SUBSTRING(x.disuse_date, 1, 4) END+'-'+SUBSTRING(x.disuse_date, 5, 2)+'-'+SUBSTRING(x.disuse_date, 7, 2) as disUseDate,");
        query.append("       x.description description,");
        query.append("       dbo.SFACODE_TO_DESC(x.ptdisuse_status, 'PTDISUSE_STATUS', 'SYS', x.comp_no,'"+user.getLangId()+"') disStatusDesc, ");
        query.append("       dbo.SFAIDTODESC(x.exe_by, '', 'EMP', x.comp_no) exeByName ,");
        query.append("       (SELECT wname FROM TAWAREHOUSE                      ");
        query.append("        WHERE  comp_no  = x.comp_no                        ");
        query.append("          AND  wcode_id = x.wcode_id)        wcodeName,");
        query.append("       x.remark remark,");
        query.append("       x.ptdisuse_status disStatus");
        query.append("FROM TAPTDISUSELIST x			");
        query.append("WHERE 1=1                    	");

        query.append(this.getWhere(maPttDisCommonDTO,user));
        query.append("ORDER by x.ptdisuselist_id desc       						        ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    @Override
    public String findTotalCount(MaPttDisCommonDTO maPttDisCommonDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPttDisListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPttDisCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPttDisCommonDTO maPttDisCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maPttDisCommonDTO.getCompNo());
        
        if (!"".equals(maPttDisCommonDTO.getPtdisuselistId()))
        {
            query.getAndQuery("x.ptdisuselist_id", maPttDisCommonDTO.getPtdisuselistId());
            return query.toString();
        }

        // 품명/규격
        if(!"".equals(maPttDisCommonDTO.getFilterPartNameSize()))
        {
            query.append(" AND  x.part_id IN (SELECT part_id FROM TAPARTS       ");
            query.append("                    WHERE  comp_no = x.comp_no        ");
            query.getLikeQuery("description", maPttDisCommonDTO.getFilterPartNameSize());
            query.append("                    UNION ALL");      
            query.append("                    SELECT part_id FROM TAPARTS       ");
            query.append("                    WHERE  comp_no = x.comp_no        ");
            query.getLikeQuery("pt_size", maPttDisCommonDTO.getFilterPartNameSize());
            query.append("                    )                                 ");      
        }
        
        query.getCodeLikeQuery("x.exe_dept", "(SELECT a.description FROM TADEPT a WHERE a.dept_id = x.exe_dept) ", maPttDisCommonDTO.getFilterDeptId(), maPttDisCommonDTO.getFilterDeptDesc());

        // 창고명
        if(!"".equals(maPttDisCommonDTO.getFilterWcodeId()))
        {
            query.getLikeQuery("x.wcode_id", maPttDisCommonDTO.getFilterWcodeId());
        }
        else if(!"".equals(maPttDisCommonDTO.getFilterWname()))
        {
            query.append(" AND  x.wcode_id IN (SELECT wcode_id FROM TAWAREHOUSE ");
            query.append("                     WHERE  comp_no = a.comp_no       ");
            query.getLikeQuery("wname", maPttDisCommonDTO.getFilterWname());
            query.append("					   )						        ");
        }
        //query.getCodeLikeQuery("y.part_id", "(SELECT a.description FROM TAPARTS a WHERE a.part_id = y.part_id)", maPttDisCommonDTO.getpart(), maPtIssCommonDTO.getPartDesc());
        query.getCodeLikeQuery("x.exe_by", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = x.rec_by)", maPttDisCommonDTO.getFilterExeBy(), maPttDisCommonDTO.getFilterExeName());
        query.getAndDateQuery("x.disuse_date", maPttDisCommonDTO.getFilterDisStartDate(), maPttDisCommonDTO.getFilterDisEndDate());
        query.getCodeLikeQuery("x.ptdisuse_status", "dbo.SFACODE_TO_DESC(x.ptdisuse_status,'PTDISUSE_STATUS','SYS','','"+user.getLangId()+"')", maPttDisCommonDTO.getPtDisStatus(), maPttDisCommonDTO.getPtDisStatusDesc());

        return query.toString();
    }
    
    /**
     * 상태 조회
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPttRtnDetailDTO
     * @return
     */
    public String findPtDisListStatus(String compNo, String ptdisuselistId)
    {
        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT ptdisuse_status                                   ");
        query.append("FROM   TAPTDISUSELIST x                                    ");
        query.append("WHERE  comp_no      = '"+compNo+"'                        ");
        query.append("  AND  ptdisuselist_id = '"+ptdisuselistId+"'                   ");
        
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    /**
     * delete
     * @author kim21017
     * @version $Id: MaAppLineListDAO.java,v 1.0 2015   5/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteDis(String compNo, String id)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	String disId = id;
    	
    	query.append("DELETE FROM TAPTDISUSELIST			");
    	query.append("WHERE ptdisuselist_id = '"+disId+"'	");

    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAPTDISUSEITEM				");
    	query.append("WHERE ptdisuselist_id = '"+disId+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

}