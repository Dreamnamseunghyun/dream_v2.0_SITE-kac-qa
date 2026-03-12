package enhance.kac.asset.list.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.kac.asset.list.dao.KacMaEqMstrDetailDAO;
import enhance.kac.asset.list.dto.KacMaEqBlockDetailDTO;
import enhance.kac.asset.list.dto.KacMaEqFreqDetailDTO;


/**
 * 추가공통설비 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: KacMaEqFreqDetailDAOOraImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="kacmaEqMstrDetailDAOTarget"
 * @spring.txbn id="kacmaEqMstrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacMaEqMstrDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements KacMaEqMstrDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param maEqMstrCommonDTO
     * @return
     */
    public KacMaEqFreqDetailDTO findFreqDetail(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        maEqMstrCommonDTO.setCompNo(user.getCompNo());
        
        query.append("SELECT                                                        ");
        query.append("            x.equip_id                                        ");
        query.append("            ,x.permit_no                      permitNo        ");
        query.append("            ,x.permit_date                    permitDate      ");
        query.append("            ,x.freq_form                      freqForm        ");
        query.append("            ,x.antena_form                    antenaForm      ");
        query.append("            ,x.frequence                      frequence       ");
        query.append("            ,x.output                         outPut          ");
        query.append("            ,x.freq_type                      freqType        ");
        query.append("            ,SFACODE_TO_DESC(x.freq_type,'FREQ_TYPE','USR','"+user.getCompNo()+"','"+user.getLangId()+"') freqTypeDesc");
        query.append("            ,x.call_sign                      callSign        ");
        query.append("            ,x.year_no                        yearNo          ");
        query.append("            ,x.latitude                       latitude        ");
        query.append("            ,x.longigude                      longigude       ");
        query.append("            ,x.distance_th                    distanceTh      ");
        query.append("            ,x.distance_cl                    distanceCl      ");
        query.append("FROM TAEQFREQ x                                               ");
        query.append("WHERE 1=1                                                     ");
        query.getAndQuery("x.comp_no", maEqMstrCommonDTO.getCompNo());
        query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());

         KacMaEqFreqDetailDTO kacAssetListFreqDetailDTO = 
                (KacMaEqFreqDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new KacMaEqFreqDetailDTO()));
        
        return kacAssetListFreqDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id: KacMaEqFreqDetailDTO.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param kacMaEqFreqDetailDTO
     * @return
     */
    public int insertFreqDetail(KacMaEqFreqDetailDTO kacMaEqFreqDetailDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        kacMaEqFreqDetailDTO.setCompNo(user.getCompNo());
        
        query.append("INSERT INTO TAEQFREQ(                                      ");
        query.append("      comp_no            ,equip_id          ,permit_no     ");
        query.append("      ,permit_date       ,freq_form         ,antena_form   ");
        query.append("      ,frequence         ,output            ,freq_type     ");
        query.append("      ,call_sign         ,year_no           ,latitude      ");
        query.append("      ,longigude         ,distance_th       ,distance_cl   ");
        query.append(")VALUES(                                                   ");
        query.append("       ?                 ,?                 ,?             ");
        query.append("       ,?                ,?                 ,?             ");
        query.append("       ,?                ,?                 ,?             ");
        query.append("       ,?                ,?                 ,?             ");
        query.append("       ,?                ,?                 ,?             ");
        query.append(")                                                          ");

        Object[] objects = new Object[] {
                 kacMaEqFreqDetailDTO.getCompNo()
                ,kacMaEqFreqDetailDTO.getEquipId()
                ,kacMaEqFreqDetailDTO.getPermitNo()
                ,kacMaEqFreqDetailDTO.getPermitDate()
                ,kacMaEqFreqDetailDTO.getFreqForm()
                ,kacMaEqFreqDetailDTO.getAntenaForm()
                ,kacMaEqFreqDetailDTO.getFrequence()
                ,kacMaEqFreqDetailDTO.getOutPut()
                ,kacMaEqFreqDetailDTO.getFreqType()
                ,kacMaEqFreqDetailDTO.getCallSign()
                ,kacMaEqFreqDetailDTO.getYearNo()
                ,kacMaEqFreqDetailDTO.getLatitude()
                ,kacMaEqFreqDetailDTO.getLongigude()
                ,kacMaEqFreqDetailDTO.getDistanceTh()
                ,kacMaEqFreqDetailDTO.getDistanceCl()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateFreqDetail(KacMaEqFreqDetailDTO kacMaEqFreqDetailDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        kacMaEqFreqDetailDTO.setCompNo(user.getCompNo());
        
        query.append("UPDATE TAEQFREQ SET                       ");
        query.append("    permit_no           =  ?              ");
        query.append("    ,permit_date        =  ?              ");
        query.append("    ,freq_form          =  ?              ");
        query.append("    ,antena_form        =  ?              ");
        query.append("    ,frequence          =  ?              ");
        query.append("    ,output             =  ?              ");
        query.append("    ,freq_type          =  ?              ");
        query.append("    ,call_sign          =  ?              ");
        query.append("    ,year_no            =  ?              ");
        query.append("    ,latitude           =  ?              ");
        query.append("    ,longigude          =  ?              ");
        query.append("    ,distance_th        =  ?              ");
        query.append("    ,distance_cl        =  ?              ");
        query.append("WHERE 1=1                                 ");
        query.append("      AND comp_no     =   ?               ");
        query.append("      AND equip_id    =   ?               ");

        Object[] objects = new Object[] {
                kacMaEqFreqDetailDTO.getPermitNo()
                ,kacMaEqFreqDetailDTO.getPermitDate()
                ,kacMaEqFreqDetailDTO.getFreqForm()
                ,kacMaEqFreqDetailDTO.getAntenaForm()
                ,kacMaEqFreqDetailDTO.getFrequence()
                ,kacMaEqFreqDetailDTO.getOutPut()
                ,kacMaEqFreqDetailDTO.getFreqType()
                ,kacMaEqFreqDetailDTO.getCallSign()
                ,kacMaEqFreqDetailDTO.getYearNo()
                ,kacMaEqFreqDetailDTO.getLatitude()
                ,kacMaEqFreqDetailDTO.getLongigude()
                ,kacMaEqFreqDetailDTO.getDistanceTh()
                ,kacMaEqFreqDetailDTO.getDistanceCl()
                ,kacMaEqFreqDetailDTO.getCompNo()
                ,kacMaEqFreqDetailDTO.getEquipId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    
    }
    
    /*
     * 장애물 
    */
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param maEqMstrCommonDTO
     * @return
     */
    public KacMaEqBlockDetailDTO findBlockDetail(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        maEqMstrCommonDTO.setCompNo(user.getCompNo());
        
        query.append("SELECT                                                     ");
        query.append("            x.equip_id                                     ");
        query.append("            ,x.eqloc_desc                    eqLocDetail   ");
        query.append("            ,x.block_height                  blockHeight   ");
        query.append("            ,x.block_spec                    blockSpec     ");
        query.append("            ,x.flag_light                    flagLight     ");
        query.append("FROM TAEQBLOCK x                                           ");
        query.append("WHERE 1=1                                                  ");
        query.getAndQuery("x.comp_no", maEqMstrCommonDTO.getCompNo());
        query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());

        KacMaEqBlockDetailDTO kacMaEqBlockDetailDTO = 
                (KacMaEqBlockDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new KacMaEqBlockDetailDTO()));
        
        return kacMaEqBlockDetailDTO;
    }
    
    public int updateBlockDetail(KacMaEqBlockDetailDTO kacMaEqBlockDetailDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        kacMaEqBlockDetailDTO.setCompNo(user.getCompNo());
        
        query.append("UPDATE TAEQBLOCK SET                         ");
        query.append("    eqloc_desc            =  ?               ");
        query.append("    ,block_height         =  ?               ");
        query.append("    ,block_spec           =  ?               ");
        query.append("    ,flag_light           =  ?               ");
        query.append("WHERE 1=1                                    ");
        query.append("      AND comp_no         =  ?               ");
        query.append("      AND equip_id        =  ?               ");

        Object[] objects = new Object[] {
                kacMaEqBlockDetailDTO.getEqLocDetail()
                ,kacMaEqBlockDetailDTO.getBlockHeight()
                ,kacMaEqBlockDetailDTO.getBlockSpec()
                ,kacMaEqBlockDetailDTO.getFlagLight()
                ,kacMaEqBlockDetailDTO.getCompNo()
                ,kacMaEqBlockDetailDTO.getEquipId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    
    }
}