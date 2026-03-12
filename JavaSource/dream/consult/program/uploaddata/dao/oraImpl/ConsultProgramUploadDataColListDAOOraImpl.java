package dream.consult.program.uploaddata.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.consult.program.uploaddata.dao.ConsultProgramUploadDataColListDAO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 컬럼 - List DAO implements
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="consultProgramUploadDataColListDAOTarget"
 * @spring.txbn id="consultProgramUploadDataColListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class ConsultProgramUploadDataColListDAOOraImpl  extends BaseJdbcDaoSupportOra implements ConsultProgramUploadDataColListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param consultProgramUploadDataColListDTO
     * @return List
     */
    public List findList(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("   ''                     AS seqNo                ");
        query.append("  ,''                     AS isDelCheck           ");
        query.append("  , x.excelcolumn_id      AS excelColId           ");
        query.append("  , x.exceltab_id         AS excelTabId           ");
        query.append("  , x.ord_no              AS ordNo                ");
        query.append("  , x.excel_col_name      AS excelColName         ");
        query.append("  , x.is_key              AS isKeyId              ");
        query.append("  , SFACODE_TO_DESC(x.is_key,'IS_USE','SYS','','"+user.getLangId()+"') AS isKey     ");
        query.append("  , x.is_system              AS isSystemId              ");
        query.append("  , SFACODE_TO_DESC(x.is_system,'IS_USE','SYS','','"+user.getLangId()+"') AS isSystem     ");
        query.append("  , x.is_editable              AS isEditableId              ");
        query.append("  , SFACODE_TO_DESC(x.is_editable,'IS_USE','SYS','','"+user.getLangId()+"') AS isEditable     ");
        query.append("  , x.is_system_display              AS isSystemDisplayId              ");
        query.append("  , SFACODE_TO_DESC(x.is_system_display,'IS_USE','SYS','','"+user.getLangId()+"') AS isSystemDisplay     ");
        query.append("  , x.table_col_name      AS tableColName         ");
        query.append("  , x.description         AS excelColComments     ");
        query.append("  , x.table_col_type      AS tableColTypeId       ");
        query.append("  , SFACODE_TO_DESC(x.table_col_type,'DATA_TYPE','SYS','','"+user.getLangId()+"') AS tableColType       ");
        query.append("  , x.table_col_size      AS tableColSize         ");
        query.append("  , x.REMARK              AS REMARK               ");
        query.append("  , x.upd_date            AS updDate              ");
        query.append("  , x.upd_by              AS updBy                ");
        query.append("  , x.is_use              AS isUse                ");
        query.append("FROM TAEXCELCOL x                                 ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.is_system", "N");
        query.getAndNumKeyQuery("x.exceltab_id", consultProgramUploadDataCommonDTO.getExcelTabId());
        
        if (!"".equals(consultProgramUploadDataColListDTO.getExcelColId()))
        {
            query.getAndQuery("x.excelcolumn_id", consultProgramUploadDataColListDTO.getExcelColId());
        }
        query.getOrderByQuery("x.ord_no", consultProgramUploadDataCommonDTO.getOrderBy(), consultProgramUploadDataCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(consultProgramUploadDataCommonDTO.getIsLoadMaxCount(), consultProgramUploadDataCommonDTO.getFirstRow()));

    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param consultProgramUploadDataColListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param consultProgramUploadDataColListDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAEXCELCOL      ");
        query.append("WHERE excelcolumn_id = ?    ");
        query.getAndQuery("is_system", "N");

        Object[] objects = new Object[] {   
                 id
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String findTotalCount(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO,
            ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                      ");
        query.append("       COUNT(1)             ");
        query.append("FROM   TAEXCELCOL x         ");
        query.append("WHERE  1=1                  ");
        query.getAndQuery("x.is_system", "N");
        query.getAndNumKeyQuery("x.exceltab_id", consultProgramUploadDataCommonDTO.getExcelTabId());
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }    
}
