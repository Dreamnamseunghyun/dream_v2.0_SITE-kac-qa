package dream.part.list.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.list.dao.LovPartsListDAO;
import dream.part.list.dto.LovPartsListDTO;

/**
 * 자재검색 팝업
 * @author  kim21017
 * @version $Id: LovPartsListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="lovPartsListDAOTarget"
 * @spring.txbn id="lovPartsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovPartsListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovPartsListDAO
{
    /**
     * 자재 검색
     * @author  kim21017
     * @version $Id: LovPartsListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
     * @since   1.0
     * 
     * @param lovPartsListDTO
     * @param loginUser
     * @return
     */
    public List findPartsList(LovPartsListDTO lovPartsListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT															");
        query.append("       part_id partId,											");
        query.append("       part_no partNo,											");
        query.append("       description || (case when pt_size is null then '' else ',' || pt_size end )  || (case when vendor_code is null then '' else ',' || vendor_code end) partDesc,	");
        query.append("       maker maker,												");
        query.append("       model model,												");
        query.append("       plf_type plfType,											");
        query.append("       SFACODE_TO_DESC(plf_type,'PLF_TYPE','SYS','','"+loginUser.getLangId()+"') plfTypeDesc,	");
        query.append("       last_price									 lastPrice,		");
        query.append("       vendor_code								 vendorCode,	");
        query.append("       is_serial_part		isSerial							");
        query.append("FROM TAPARTS														");
        query.append("WHERE 1=1															");
        query.getAndQuery("part_categ", "SPPT");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        if(!"".equals(lovPartsListDTO.getDeptId())||!"".equals(lovPartsListDTO.getDeptDesc())){
        	query.append("AND part_id IN (SELECT part_id 										");
        	query.append("					FROM TAPTUSEDDEPT									");
        	query.append("					WHERE 1=1											");
        	query.getAndQuery("comp_no", loginUser.getCompNo());
        	query.getDeptLevelQuery("dept_id", lovPartsListDTO.getDeptId(),lovPartsListDTO.getDeptDesc(), loginUser.getCompNo());
        	query.append("					)													");
        }
        query.getLikeQuery("part_no", lovPartsListDTO.getPartNo());
        query.getLikeQuery("full_desc", lovPartsListDTO.getPartDesc());//부품명/규격 
        query.getLikeQuery("model", lovPartsListDTO.getFilterModel());
        query.getLikeQuery("maker", lovPartsListDTO.getFilterMaker());
        query.getLikeQuery("remark", lovPartsListDTO.getFilterRemark());
        query.getLikeQuery("vendor_code", lovPartsListDTO.getFilterVendorPtCode());
     // 자재그룹
        query.getSysCdQuery("part_group", lovPartsListDTO.getFilterPartGroup(), lovPartsListDTO.getFilterPartGroupDesc(), "PART_GROUP", loginUser.getCompNo(),loginUser.getLangId());
        
        query.getOrderByQuery("part_id", lovPartsListDTO.getOrderBy(), lovPartsListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(lovPartsListDTO.getIsLoadMaxCount(), lovPartsListDTO.getFirstRow()));
    }
    /**
     * 자재 검색 AC LOV
     * @author  kim21017
     * @version $Id: LovPartsListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
     * @since   1.0
     * 
     * @param lovPartsListDTO
     * @param loginUser
     * @param columnMap
     * @param conditionMap
     * @return
     */
    public List findPartsAcList(LovPartsListDTO lovPartsListDTO, User loginUser, Map<String, String> columnMap,
			Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();

    	query.append("SELECT															");
        query.append("       part_id 		AS part_id									");
        query.append("       ,part_no 		AS part_no									");
        query.append("       ,description 	AS description								");
        query.append("       ,full_desc 	AS full_desc								");
        query.append("       ,(SELECT                                                   ");
        query.append("               pt.description                                     ");
        query.append("         FROM  TAPARTS pt                                         ");
        query.append("         WHERE 1=1                                                ");
        query.append("         AND   pt.comp_no = x.comp_no                             ");
        query.append("         AND   pt.part_id = x.p_part_id                           ");
        query.append("       )              AS parentPart                               ");
        query.append("       ,maker 		AS maker									");
        query.append("       ,model 		AS model									");
        query.append("       ,plf_type 		AS plf_type									");
        query.append("       ,(SELECT 		");
        query.append("             nvl((select aa.key_name 	");
        query.append("              from talang aa	");
        query.append("              where  lang = '"+loginUser.getLangId()+"'	");
        query.append("                  and x.key_type = aa.key_type	");
        query.append("                  and x.key_no = aa.key_no), description) as description	");
        query.append("        FROM TACDSYSD x	");
        query.append("        WHERE x.CDSYSD_NO = x.plf_type	");
        query.append("             AND x.list_type='PLF_TYPE') plf_type_desc	");
//        query.append("       ,SFACODE_TO_DESC(plf_type,'PLF_TYPE','SYS','','"+loginUser.getLangId()+"') AS plf_type_desc	");
        query.append("       ,last_price	AS last_price								");
        query.append("       ,vendor_code	AS vendor_code								");
        query.append("       ,pt_size		AS pt_size									");
        query.append("       ,description||', '||pt_size AS partNameSize				");
        query.append("       ,is_serial_part AS is_serial_part							");
        query.append("FROM TAPARTS x														");
        query.append("WHERE 1=1															");
        query.getAndQuery("part_categ", conditionMap);
        query.getAndQuery("comp_no", conditionMap);
        if(!"".equals(lovPartsListDTO.getDeptId())||!"".equals(lovPartsListDTO.getDeptDesc())){
        	query.append("AND part_id IN (SELECT part_id 										");
        	query.append("					FROM TAPTUSEDDEPT									");
        	query.append("					WHERE 1=1											");
        	query.getAndQuery("comp_no", conditionMap);
        	query.getDeptLevelQuery("dept_id", lovPartsListDTO.getDeptId(),lovPartsListDTO.getDeptDesc(), String.valueOf(conditionMap.get("comp_no")));
        	query.append("					)													");
        }
        query.getLikeQuery("part_no", lovPartsListDTO.getPartNo());
        query.getLikeQuery("full_desc", lovPartsListDTO.getPartDesc());//부품명/규격 
        query.getLikeQuery("model", lovPartsListDTO.getFilterModel());
        query.getLikeQuery("maker", lovPartsListDTO.getFilterMaker());
        query.getLikeQuery("remark", lovPartsListDTO.getFilterRemark());
        query.getLikeQuery("vendor_code", lovPartsListDTO.getFilterVendorPtCode());
     // 자재그룹
        query.getSysCdQuery("part_group", lovPartsListDTO.getFilterPartGroup(), lovPartsListDTO.getFilterPartGroupDesc(), "PART_GROUP", String.valueOf(conditionMap.get("comp_no")),loginUser.getLangId());
        
        query.getOrderByQuery("part_id ", lovPartsListDTO.getOrderBy(), lovPartsListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(lovPartsListDTO.getIsLoadMaxCount(),lovPartsListDTO.getFirstRow()));
    }
    

    public String  findTotalCount(LovPartsListDTO lovPartsListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = lovPartsListDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM   TAPARTS x                                  ");
        query.append("WHERE  1 = 1                                          ");
        query.getAndQuery("part_categ", conditionMap);
        query.getAndQuery("comp_no", conditionMap);
        if(!"".equals(lovPartsListDTO.getDeptId())||!"".equals(lovPartsListDTO.getDeptDesc())){
            query.append("AND part_id IN (SELECT part_id                                        ");
            query.append("                  FROM TAPTUSEDDEPT                                   ");
            query.append("                  WHERE 1=1                                           ");
            query.getAndQuery("comp_no", conditionMap);
            query.getDeptLevelQuery("dept_id", lovPartsListDTO.getDeptId(),lovPartsListDTO.getDeptDesc(), String.valueOf(conditionMap.get("comp_no")));
            query.append("                  )                                                   ");
        }
        query.getLikeQuery("part_no", lovPartsListDTO.getPartNo());
        query.getLikeQuery("full_desc", lovPartsListDTO.getPartDesc());//부품명/규격 
        query.getLikeQuery("model", lovPartsListDTO.getFilterModel());
        query.getLikeQuery("maker", lovPartsListDTO.getFilterMaker());
        query.getLikeQuery("remark", lovPartsListDTO.getFilterRemark());
        query.getLikeQuery("vendor_code", lovPartsListDTO.getFilterVendorPtCode());
     // 자재그룹
        query.getSysCdQuery("part_group", lovPartsListDTO.getFilterPartGroup(), lovPartsListDTO.getFilterPartGroupDesc(), "PART_GROUP", String.valueOf(conditionMap.get("comp_no")),user.getLangId());
        
        

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
  
}
