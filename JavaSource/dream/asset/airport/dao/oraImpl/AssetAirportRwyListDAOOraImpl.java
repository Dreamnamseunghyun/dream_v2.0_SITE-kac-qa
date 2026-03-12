package dream.asset.airport.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.airport.dao.AssetAirportRwyListDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;

/**
 * 항공등화시설 목록 dao
 * @author  kim21017
 * @version $Id: AssetAirportRwyListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetAirportRwyListDAOTarget"
 * @spring.txbn id="assetAirportRwyListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetAirportRwyListDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetAirportRwyListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetAirportRwyListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetAirportRwyListDTO
     * @param loginUser
     * @return List
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportRwyListDTO assetAirportRwyListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT                                                        ");
        query.append("       ''                             isDelCheck              ");
        query.append("       ,''                            seqNo                   ");
        query.append("       ,x.comp_no                     compNo                  ");
        query.append("       ,x.aairportrwy_id              airportrwyId            ");
        query.append("       ,x.rwy                         rwy                     ");
        query.append("       ,x.apchlgt_type                apchlgtType             ");
        query.append("       ,x.thrlgt_color                thrlgtColor             ");
        query.append("       ,x.vasis_papi                  vasisPapi               ");
        query.append("       ,x.tdzlgt_len                  tdzlgtLen               ");
        query.append("       ,x.center_spec                 centerSpec              ");
        query.append("       ,x.edge_spec                   edgeSpec                ");
        query.append("       ,x.end_color                   endColor                ");
        query.append("       ,x.lgt_spec                    lgtSpec                 ");
        query.append("       ,x.remark                      remark                  ");
        query.append("       ,x.airport_code                  plant                   ");
        query.append("       ,SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+loginUser.getLangId()+"') description        ");
        query.append("FROM TAAIRPORTRWY x                                           ");
        query.append("WHERE 1=1                                                     ");
        query.getAndQuery("x.airport_code", assetAirportCommonDTO.getAirportCode());
        query.append(this.getWhere(assetAirportCommonDTO,assetAirportRwyListDTO,loginUser));
        query.getOrderByQuery("x.aairportrwy_id DESC", assetAirportCommonDTO.getOrderBy(), assetAirportCommonDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetAirportRwyListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("DELETE TAAIRPORTRWY          ");
    	query.append("WHERE 1=1                    ");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("aairportrwy_id", id);

    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportRwyListDTO assetAirportRwyListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	if(!"".equals(assetAirportRwyListDTO.getAirportrwyId())&&assetAirportRwyListDTO.getAirportrwyId()!=null){
    	query.getAndQuery("x.aairportrwy_id", assetAirportRwyListDTO.getAirportrwyId());
    	}
    	
    	return query.toString();
    }
}