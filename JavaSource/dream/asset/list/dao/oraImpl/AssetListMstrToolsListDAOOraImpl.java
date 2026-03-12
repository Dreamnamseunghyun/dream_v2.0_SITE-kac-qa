package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.AssetListMstrToolsListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListMstrToolsListDTO;

/**
 * 구성자재 목록 dao
 * @author  kim21017
 * @version $Id: AssetListMstrToolsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetListMstrToolsListDAOTarget"
 * @spring.txbn id="assetListMstrToolsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetListMstrToolsListDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetListMstrToolsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetListMstrToolsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param maEqMstrCommonDTO
     * @param assetListMstrToolsListDTO
     * @param loginUser
     * @return List
     */
    public List findPartList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListMstrToolsListDTO assetListMstrToolsListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        
        
        query.append("select                                                                              ");
        query.append("    ''                                                                    seqNo  	  ");
        query.append("    ,a.item_no                                                            toolNo    ");
        query.append("    ,a.description                                                        toolName  ");
        query.append("    ,SFACODE_TO_DESC(b.guage_type, 'GUAGE_TYPE','USR',b.comp_no, '"+loginUser.getLangId()+"') as gaugeType ");
        query.append("    ,a.maker                                                              maker     ");
        query.append("    ,a.model_no                                                           model     ");
        query.append("    ,(select aa.last_cplt_date from tapmequip aa where a.comp_no = aa.comp_no and a.equip_id = b.equip_id and rownum = 1) as LASTCPLTDATE ");
        query.append("    ,(select aa.next_plan_date from tapmequip aa where a.comp_no = aa.comp_no and a.equip_id = b.equip_id and rownum = 1) as NEXTPLANDATE ");
        query.append("from taequipment a inner join taeqtool b on a.comp_no =b.comp_no and a.equip_id = b.equip_id ");
        query.append("where 1=1                                                                                   ");
        query.append(this.getWhere(maEqMstrCommonDTO,assetListMstrToolsListDTO,loginUser));
        query.append("ORDER BY a.item_no									");


        
        

        return getJdbcTemplate().queryForList(query.toString());
    }


    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListMstrToolsListDTO assetListMstrToolsListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("a.p_equip_id", maEqMstrCommonDTO.getEquipId());
    	query.getAndQuery("a.comp_no", loginUser.getCompNo());
    	
    	return query.toString();
    }
}