package enhance.kac.rpt.rins.edit.insreseditins.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.rpt.rins.edit.insreseditins.dao.KacInsResEditInsListDAO;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;

/**
 * @spring.bean id="kacInsResEditInsListDAOTarget"
 * @spring.txbn id="kacInsResEditInsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacInsResEditInsListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacInsResEditInsListDAO
{

    public List findList(InsResEditInsListDTO insResEditInsListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        query.append("SELECT                                                                                ");
        query.append("        ''                                        seqNo                               ");
        query.append("        ,''                                       isDelCheck                          ");
        query.append("        ,a.CHECK_POINT                            checkPoint                          ");
        query.append("        ,(SELECT SFACODE_TO_DESC(a.CHECK_TYPE, 'CHECK_TYPE', 'SYS', '', '" + user.getLangId() + "') FROM DUAL)                     as checkType       ");
        query.append("        ,(SELECT SFACODE_TO_DESC(x.PM_POINT_RSLT_STATUS, 'PM_POINT_RSLT_STATUS', 'SYS', '', '" + user.getLangId() + "') FROM DUAL) as insResult       ");
        query.append("        ,x.PM_POINT_RSLT_STATUS                   insResultId                         ");
        query.append("        ,x.RESULT_VALUE                           insValue                            ");
        query.append("        ,a.CHECK_MIN                              checkMin                            ");
        query.append("        ,a.CHECK_BASIS_VAL                        checkBasisVal                       ");
        query.append("        ,a.CHECK_MAX                              checkMAX                            ");
        query.append("        ,a.UOM                                    uom                                 ");
        query.append("        ,x.ZPMINSPOINT_ID                         zpminspointId                       ");
        query.append("        ,x.ZPMINSLIST_ID                          zpminslistId                        ");
        query.append("        ,x.PM_ID                                  pmId                                ");
        query.append("        ,x.PM_POINT_ID                            pmpointId                           ");
        query.append("FROM     TZPMINSPOINT x                                                               ");
        query.append("LEFT OUTER JOIN TAPMPOINT a ON x.COMP_NO = a.COMP_NO AND x.PM_POINT_ID = a.PM_POINT_ID     ");
        query.append("WHERE  1=1                                                                            ");      
        query.append(this.getWhere(insResEditInsListDTO,user));

        query.getOrderByQuery("zpminspointId", insResEditInsListDTO.getOrderBy(), insResEditInsListDTO.getDirection());

        
        
        return getJdbcTemplate().queryForList(query.toString(insResEditInsListDTO.getIsLoadMaxCount(), insResEditInsListDTO.getFirstRow()));
    }
    
    private String getWhere(InsResEditInsListDTO insResEditInsListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        
        if(!"".equals(insResEditInsListDTO.getZpminspointId()))
        {
        	query.getLikeQuery("x.ZPMINSPOINT_ID", insResEditInsListDTO.getZpminspointId());
            return query.toString();
        }
        
        query.getAndQuery("x.ZPMINSLIST_ID", insResEditInsListDTO.getZpminslistId());
        query.getLikeQuery("x.PM_ID", insResEditInsListDTO.getPmId());
   
        return query.toString();
    }
    
    
    public String  findTotalCount(InsResEditInsListDTO insResEditInsListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = insResEditInsListDTO.getCompNo();
        
        query.append("SELECT                                        ");
        query.append("      count(1)                                ");
        query.append("FROM    TZPMINSPOINT x                        ");
        query.append("WHERE   1=1                                   ");
        query.append(this.getWhere(insResEditInsListDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    @Override
    public InsResEditInsListDTO findDetail(InsResEditInsListDTO insResEditInsListDTO, User user)
    {
        System.out.println(insResEditInsListDTO);
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                ");
        query.append("        x.ZPMINSPOINT_ID                          zpminspointId       ");
        query.append("        ,x.ZPMINSLIST_ID                          zpminslistId        ");
        query.append("        ,x.PM_ID                                  pmId                ");
        query.append("        ,x.PM_POINT_ID                            pmpointId           ");
        query.append("        ,(SELECT SFACODE_TO_DESC(x.PM_POINT_RSLT_STATUS, 'PM_POINT_RSLT_STATUS', 'SYS', '', '" + user.getLangId() + "') FROM DUAL) as insResult       ");
        query.append("        ,x.PM_POINT_RSLT_STATUS                   insResultId         ");
        query.append("        ,x.RESULT_VALUE                           insValue            ");
        query.append("        ,x.REMARK                                 insReason           ");
        query.append("        ,a.check_Type                              checkType           ");
        query.append("		  ,a.check_min||' / '||a.check_basis_val||' / '||a.check_max||' . ('||a.uom||')' 	uom			");
        query.append("FROM     TZPMINSPOINT x                                                               ");
        query.append("LEFT OUTER JOIN TAPMPOINT a ON x.COMP_NO = a.COMP_NO AND x.PM_POINT_ID = a.PM_POINT_ID     ");
        query.append("WHERE   1=1                                                           ");
        query.append(this.getWhere(insResEditInsListDTO,user)); 
    
        InsResEditInsListDTO resultDTO = 
                (InsResEditInsListDTO)getJdbcTemplate().query(query.toString(),  new MwareExtractor(new InsResEditInsListDTO()));
        
        return resultDTO;
    }


    @Override
    public int updateDetail(InsResEditInsListDTO insResEditInsListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        int rtnValue  = 0;

        query.append("UPDATE TZPMINSPOINT SET                       ");
        query.append("  PM_POINT_RSLT_STATUS           = ?         ");
        query.append("  ,RESULT_VALUE                   = ?         ");
        query.append("  ,REMARK                         = ?         ");
        query.append("WHERE  COMP_NO                    = ?         ");
        query.append("  AND  ZPMINSPOINT_ID             = ?         ");
        
        Object[] objects = new Object[] {
                insResEditInsListDTO.getInsResultId(),
                insResEditInsListDTO.getInsValue().replaceAll(",", ""),
                insResEditInsListDTO.getInsReason(),
                user.getCompNo(),
                insResEditInsListDTO.getZpminspointId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }

}