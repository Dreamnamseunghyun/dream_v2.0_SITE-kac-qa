package dream.doc.ctg.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.doc.ctg.dao.DocCtgDetailDAO;
import dream.doc.ctg.dto.DocCtgCommonDTO;
import dream.doc.ctg.dto.DocCtgDetailDTO;


/**
 * 문서분류체계 - 상세 dao
 * 
 * @author ssong
 * @version $Id: DocCtgDetailDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 * @spring.bean id="docCtgDetailDAOTarget"
 * @spring.txbn id="docCtgDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DocCtgDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements DocCtgDetailDAO
{
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param docCtgCommonDTO
     * @return
     */
    public DocCtgDetailDTO findDetail(DocCtgCommonDTO docCtgCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT														");
        query.append("       wcode,												 	");
        query.append("       wname,													");
        query.append("       is_use isUse,											");
        query.append("       remark,    											");
        query.append("       wh_type whType,    									");
        query.append("		 dbo.SFACODE_TO_DESC(wh_type,'WH_TYPE','SYS','','"+user.getLangId()+"')	whTypeDesc,	");
        query.append("       wh_categ whCateg,    									");
        query.append("		 dbo.SFACODE_TO_DESC(wh_categ,'WH_CATEG','SYS','','"+user.getLangId()+"') whCategDesc,	");
        query.append("       wcode_id wcodeId,      								");
        query.append("       out_wcode outWcode,      								");
        query.append("       out_plant outPlant,      								");
        query.append("       comp_no compNo      									");
        query.append("FROM   TAWAREHOUSE											");
        query.append("WHERE  1 = 1       											");
//        query.getAndQuery("wcode_id", docCtgCommonDTO.getWcodeId());

        DocCtgDetailDTO docCtgDetailDTO = 
        		(DocCtgDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new DocCtgDetailDTO()));
        
        return docCtgDetailDTO;
    }
    
    public int insertDetail(DocCtgDetailDTO docCtgDetailDTO) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAWAREHOUSE (                                 ");
        query.append("  wcode,   wname,   is_use,    remark,                    ");
        query.append("  wh_type, wcode_id,comp_no,out_wcode,out_plant,wh_categ  ");
        query.append(")	VALUES (                                                ");
        query.append("  ?,         ?,          ?,          ?,                   ");
        query.append("  ?,         ?,          ? ,?,?,?                         ");
        query.append(")                                                         ");
        
        Object[] objects = new Object[] {
//        		docCtgDetailDTO.getWcode(),
//        		docCtgDetailDTO.getWname(),
//        		docCtgDetailDTO.getIsUse(),
//        		docCtgDetailDTO.getRemark(),
//        		docCtgDetailDTO.getWhType(),
//        		docCtgDetailDTO.getWcodeId(),
//        		docCtgDetailDTO.getCompNo(),
//        		docCtgDetailDTO.getOutWcode(),
//        		docCtgDetailDTO.getOutPlant(),
//        		docCtgDetailDTO.getWhCateg()
        };
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
	}
    
    /**
     * detail stock
     * stock_qty는 업데이트 하지 않는다. 입고확정,취소시 프로시져 통해 변경됨. 
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param docCtgDetailDTO
     * @return
     */
    public int updateDetail(DocCtgDetailDTO docCtgDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAWAREHOUSE SET		   ");
    	query.append("	     wcode        = ?,         ");
    	query.append("	     wname        = ?,         ");
    	query.append("	     is_use       = ?,         ");
    	query.append("	     remark       = ?,         ");
    	query.append("	     out_wcode       = ?,         ");
    	query.append("	     out_plant       = ?,         ");
    	query.append("	     wh_type      = ?,          ");
    	query.append("	     wh_categ      = ?          ");
    	query.append("WHERE  wcode_id     = ?	       ");
    	
    	Object[] objects = new Object[] {
//    			docCtgDetailDTO.getWcode(),
//    			docCtgDetailDTO.getWname(),
//    			docCtgDetailDTO.getIsUse(),
//    			docCtgDetailDTO.getRemark(),
//    			docCtgDetailDTO.getOutWcode(),
//    			docCtgDetailDTO.getOutPlant(),
//    			docCtgDetailDTO.getWhType(),
//    			docCtgDetailDTO.getWhCateg(),
//    			docCtgDetailDTO.getWcodeId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
   
}