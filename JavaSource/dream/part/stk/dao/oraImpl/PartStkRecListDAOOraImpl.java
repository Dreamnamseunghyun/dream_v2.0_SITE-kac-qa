package dream.part.stk.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.stk.dao.PartStkRecListDAO;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.PartStkRecListDTO;

/**
 * 현재고 - 재활용 DAO
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="partStkRecListDAOTarget"
 * @spring.txbn id="partStkRecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class PartStkRecListDAOOraImpl extends BaseJdbcDaoSupportOra implements PartStkRecListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param partStkRecListDTO
     * @return List
     */
    public List findRecList(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
       /* 
        query.append("SELECT 														");
        query.append("       a.comp_no           		 	  compNo			");
        query.append("       ,a.recptstock_id                recptstockId		");
        query.append("       ,a.werks                        werks				");
        query.append("       ,A.LGORT                        lgort				");
        query.append("       ,a.matnr                        matnr				");
        query.append("       ,a.maktx                        maktx				");
        query.append("       ,a.z_spdat                      zSpdate			");
        query.append("       ,a.z_seqNo                      zSeqNo				");
        query.append("       ,a.sakto                        sakto				");
        query.append("       ,a.z_frdat                      zFrdat				");
        query.append("       ,a.z_usdat                      zUsdat				");
        query.append("       ,a.z_lgort                      zLgort				");
        query.append("       ,a.z_werks                      zWerks			    ");
        query.append("       ,a.z_stat                       zStat				");
        query.append("       ,a.verpr                        verpr				");
        query.append("       ,a.peinh                        peinh				");
        query.append("       ,a.z_remk                       zRemk				");
        query.append("       ,a.e_rtntyp                     eRtntyp			");
        query.append("       ,a.e_rtnmsg                     eRtnmsg			");
        query.append("       ,a.cre_date                 	  creDate			");
        query.append("       ,a.cre_time                     creTime			");
        query.append("       ,a.recptstock_status            reptstockStatus    ");
        query.append("       ,a.part_id                      partId				");
        query.append(" FROM TXRECPTSTOCK a										");
        query.append(" WHERE 1=1												");
        query.getAndQuery("a.comp_no", compNo);
        query.append(" AND a.recptstock_status='R'		");*/
        
        query.append("SELECT                                                          		");
        query.append("        ''         isDelCheck                                   		");
        query.append("        ,A.seqno seqNo                                      			");
        query.append("        ,A.recptstock_id recptstockId                            		");
        query.append("        ,c.description plantDesc            							");
        query.append("        ,z.wname wname            									");
        query.append("        ,y.part_no partNo                                        		");
        query.append("        ,y.description partDesc                                       ");
        query.append("FROM TARECPTSTOCK A INNER JOIN TAPARTS y ON A.part_id =  y.part_id    ");
        query.append("         INNER JOIN TAWAREHOUSE z ON A.wcode_id = z.wcode_id			");
        query.append("         INNER JOIN TAPLANT c ON z.plant = c.plant   					");
        query.append("WHERE 1 = 1                                           				");
        query.append("  AND  recptstock_status = 'R'										");
        query.append(this.getWhere(partStkRecListDTO,maPtStckDetailDTO, user));
        
        query.getOrderByQuery("a.recptstock_id DESC", partStkRecListDTO.getOrderBy(), partStkRecListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(partStkRecListDTO.getIsLoadMaxCount(), partStkRecListDTO.getFirstRow()));
    }
    
    public String  findTotalCount(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = partStkRecListDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM TARECPTSTOCK A INNER JOIN TAPARTS y ON A.part_id =  y.part_id          		");
        query.append("         INNER JOIN TAWAREHOUSE z ON A.wcode_id = z.wcode_id						");
        query.append("         INNER JOIN TAPLANT c ON z.plant = c.plant   		");
        query.append("WHERE  1 = 1                                              ");
        
        query.append(this.getWhere(partStkRecListDTO,maPtStckDetailDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
   
    
    private String getWhere(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        //회사
        query.getAndQuery("a.comp_no", compNo);
        //partNo
        query.getAndQuery("y.part_no", maPtStckDetailDTO.getPartNo());
        //창고명
        query.getAndQuery("z.wcode", maPtStckDetailDTO.getWcode());
        
        if (!"".equals(partStkRecListDTO.getRecptstockId()))
        {
        	query.getAndNumKeyQuery("a.recptstock_id", partStkRecListDTO.getRecptstockId());
            return query.toString();
        }

        return query.toString();
    }


}