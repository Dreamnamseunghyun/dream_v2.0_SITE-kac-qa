package dream.consult.program.uploaddata.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.DateUtil;
import common.util.QueryBuffer;
import dream.consult.program.uploaddata.dao.ConsultProgramUploadDataColDetailDAO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColDetailDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 컬럼 - Detail DAO implements
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="consultProgramUploadDataColDetailDAOTarget"
 * @spring.txbn id="consultProgramUploadDataColDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class ConsultProgramUploadDataColDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements ConsultProgramUploadDataColDetailDAO
{
	
    public ConsultProgramUploadDataColDetailDTO findDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) 
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT                                            ");
    	query.append("    x.excelcolumn_id      AS excelColId           ");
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
        query.append("AND  x.exceltab_id        = ?                     ");
        query.append("AND  x.excelcolumn_id     = ?                     ");
        
        Object[] objects = new Object[] {
                 consultProgramUploadDataCommonDTO.getExcelTabId()
                ,consultProgramUploadDataColListDTO.getExcelColId()
        };
    
        ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO = 
        		(ConsultProgramUploadDataColDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new ConsultProgramUploadDataColDetailDTO()));
        
        return consultProgramUploadDataColDetailDTO;
        
    }

    public int insertDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO,ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("INSERT INTO TAEXCELCOL (         ");
    	query.append("  exceltab_id    , excelcolumn_id");
    	query.append(", ord_no         , excel_col_name");
    	query.append(", is_key         , table_col_name");
    	query.append(", description    , table_col_type");
    	query.append(", table_col_size , REMARK        ");
    	query.append(", upd_date       , upd_by        ");
        query.append(", is_editable    , is_system     ");
        query.append(", is_system_display, is_use      ");
    	query.append(") VALUES (                       ");
    	query.append("  ?              , ?             ");
    	query.append(", ?              , ?             ");
    	query.append(", ?              , ?             ");
    	query.append(", ?              , ?             ");
    	query.append(", ?              , ?             ");
    	query.append(", TO_CHAR(SYSDATE,'yyyymmdd')              , ?             ");
    	query.append(", ?              , ?             ");
    	query.append(", ?              ,?              ");
    	query.append(")                                ");

    	Object[] objects = new Object[] {
    			   consultProgramUploadDataCommonDTO.getExcelTabId()
    			 , consultProgramUploadDataColDetailDTO.getExcelColId()
                 , consultProgramUploadDataColDetailDTO.getOrdNo()
                 , consultProgramUploadDataColDetailDTO.getExcelColName()
                 ,"N"
                 , consultProgramUploadDataColDetailDTO.getTableColName()
                 , consultProgramUploadDataColDetailDTO.getExcelColComments()
                 , consultProgramUploadDataColDetailDTO.getTableColTypeId()
                 , consultProgramUploadDataColDetailDTO.getTableColSize()
                 , consultProgramUploadDataColDetailDTO.getRemark()
                 , user.getEmpId()
                 ,"Y"
                 ,"N"
                 ,"N"
                 ,consultProgramUploadDataColDetailDTO.getIsUse()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    public int updateDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO,ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	int rtnValue  = 0;

    	query.append("UPDATE TAEXCELCOL SET			   ");
        query.append("  ord_no                  = ?    ");
        query.append(", excel_col_name          = ?    ");
        query.append(", table_col_name          = ?    ");
        query.append(", description             = ?    ");
        query.append(", table_col_type          = ?    ");
        query.append(", table_col_size          = ?    ");
        query.append(", REMARK                  = ?    ");
        query.append(", upd_date                = ?    ");
        query.append(", upd_by                  = ?    ");
        query.append(", is_use                  = ?    ");
    	query.append("WHERE  exceltab_id		= ?	   ");
    	query.append("  AND  excelcolumn_id     = ?	   ");
    	
    	Object[] objects = new Object[] {
    	        consultProgramUploadDataColDetailDTO.getOrdNo()
    	        , consultProgramUploadDataColDetailDTO.getExcelColName()
    	        , consultProgramUploadDataColDetailDTO.getTableColName()
    	        , consultProgramUploadDataColDetailDTO.getExcelColComments()
    	        , consultProgramUploadDataColDetailDTO.getTableColTypeId()
    			, consultProgramUploadDataColDetailDTO.getTableColSize()
    			, consultProgramUploadDataColDetailDTO.getRemark()
    			, DateUtil.getDate()
    			, user.getEmpId()
    			,consultProgramUploadDataColDetailDTO.getIsUse()
    			, consultProgramUploadDataCommonDTO.getExcelTabId()
    			, consultProgramUploadDataColDetailDTO.getExcelColId()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
}