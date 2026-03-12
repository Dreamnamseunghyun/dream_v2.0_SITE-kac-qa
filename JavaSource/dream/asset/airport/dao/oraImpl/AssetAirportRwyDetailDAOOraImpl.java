package dream.asset.airport.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.airport.dao.AssetAirportRwyDetailDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyDetailDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;

/**
 * 항공등화시설 상세 dao
 * @author  kim21017
 * @version $Id: AssetAirportRwyDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetAirportRwyDetailDAOTarget"
 * @spring.txbn id="assetAirportRwyDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetAirportRwyDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetAirportRwyDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportRwyId
     * @param compNo
     * @return
     */
    public AssetAirportRwyDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportRwyListDTO assetAirportRwyListDTO,User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("SELECT                                                        ");
    	query.append("        x.comp_no                     compNo                  ");
        query.append("       ,x.aairportrwy_id              airportrwyId            ");
        query.append("       ,x.plant                       plant                   ");
        query.append("       ,SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+user.getLangId()+"') description ");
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
        query.append("FROM TAAIRPORTRWY x                                           ");
        query.append("WHERE 1=1                                                     ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.aairportrwy_id", assetAirportRwyListDTO.getAirportrwyId());
        query.getAndQuery("x.airport_code", assetAirportCommonDTO.getAirportCode());
        
        AssetAirportRwyDetailDTO assetAirportRwyDetailDTO = 
        		(AssetAirportRwyDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new AssetAirportRwyDetailDTO()));
        
        return assetAirportRwyDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportRwyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(AssetAirportRwyDetailDTO assetAirportRwyDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE  TAAIRPORTRWY SET           ");
    	query.append("      rwy             =   ?        ");
    	query.append("     ,apchlgt_type    =   ?        ");
    	query.append("     ,thrlgt_color    =   ?        ");
    	query.append("     ,vasis_papi      =   ?        ");
    	query.append("     ,tdzlgt_len      =   ?        ");
    	query.append("     ,center_spec     =   ?        ");
    	query.append("     ,edge_spec       =   ?        ");
    	query.append("     ,end_color       =   ?        ");
    	query.append("     ,lgt_spec        =   ?        ");
    	query.append("     ,REMARK          =   ?        ");
    	query.append("WHERE 1=1                          ");
    	query.append("AND comp_no           =   ?        ");
    	query.append("AND aairportrwy_id    =   ?        ");


    	Object[] objects = new Object[] {
    	        assetAirportRwyDetailDTO.getRwy()
    	        ,assetAirportRwyDetailDTO.getApchlgtType()
    	        ,assetAirportRwyDetailDTO.getThrlgtColor()
    	        ,assetAirportRwyDetailDTO.getVasisPapi()
    	        ,assetAirportRwyDetailDTO.getTdzlgtLen()
    	        ,assetAirportRwyDetailDTO.getCenterSpec()
    	        ,assetAirportRwyDetailDTO.getEdgeSpec()
    	        ,assetAirportRwyDetailDTO.getEndColor()
    	        ,assetAirportRwyDetailDTO.getLgtSpec()
    	        ,assetAirportRwyDetailDTO.getRemark()
    	        ,assetAirportCommonDTO.getCompNo()
    	        ,assetAirportRwyDetailDTO.getAirportrwyId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportRwyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetAirportRwyDetailDTO assetAirportRwyDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("INSERT  INTO TAAIRPORTRWY(       ");
    	query.append("         comp_no                 ");
    	query.append("         ,aairportrwy_id         ");
    	query.append("         ,rwy                    ");
    	query.append("         ,apchlgt_type           ");
    	query.append("         ,thrlgt_color           ");
    	query.append("         ,vasis_papi             ");
    	query.append("         ,tdzlgt_len             ");
    	query.append("         ,center_spec            ");
    	query.append("         ,edge_spec              ");
    	query.append("         ,end_color              ");
    	query.append("         ,lgt_spec               ");
    	query.append("         ,REMARK                 ");
    	query.append("         ,airport_code           ");
    	query.append(")VALUES(                     ");
    	query.append("         ?                   ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append(")                            ");

    	
    	Object[] objects = new Object[] {
    	        assetAirportCommonDTO.getCompNo()
    	        ,assetAirportRwyDetailDTO.getAirportrwyId()
    	        ,assetAirportRwyDetailDTO.getRwy()
                ,assetAirportRwyDetailDTO.getApchlgtType()
                ,assetAirportRwyDetailDTO.getThrlgtColor()
                ,assetAirportRwyDetailDTO.getVasisPapi()
                ,assetAirportRwyDetailDTO.getTdzlgtLen()
                ,assetAirportRwyDetailDTO.getCenterSpec()
                ,assetAirportRwyDetailDTO.getEdgeSpec()
                ,assetAirportRwyDetailDTO.getEndColor()
                ,assetAirportRwyDetailDTO.getLgtSpec()
                ,assetAirportRwyDetailDTO.getRemark()
                ,assetAirportCommonDTO.getAirportCode()
        };
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}