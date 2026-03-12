package dream.invt.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.invt.list.dao.InvtListDAO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * dao
 * @author  kim21017
 * @version $Id: InvtListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtListDAOTarget"
 * @spring.txbn id="invtListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtListDAOOraImpl extends BaseJdbcDaoSupportOra implements InvtListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: InvtListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @return List
     */
    public List findList(InvtCommonDTO invtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT													");
        query.append("       '' seqNo											");
        query.append("       ,'' isDelCheck										");
        query.append("       ,invtlist_no invtlistNo							");
        query.append("       ,x.description										");
        query.append("       ,invt_categ invtCateg								");
        query.append("       ,SFACODE_TO_DESC(invt_categ,'INVT_CATEG','SYS','','"+user.getLangId()+"') invtCategDesc	");
        query.append("       ,invt_Type invtTypeId								");
        query.append("       ,SFACODE_TO_DESC(invt_Type,'INVT_TYPE','SYS','','"+user.getLangId()+"') invtTypeDesc	");
        query.append("       ,(SELECT full_desc                                 ");
        query.append("         FROM   TAEQCTG                                   ");
        query.append("         WHERE  comp_no = x.comp_no                       ");
        query.append("           AND  eqctg_id = x.eqctg_id) eqCtgDesc			");
        query.append("       ,(SELECT full_desc                                 ");
        query.append("          FROM  TAEQLOC                                   ");
        query.append("          WHERE comp_no = x.comp_no                       ");
        query.append("            AND eqloc_id = x.eqloc_id) eqLocDesc			");
        query.append("       ,x.eqloc_id eqlocId								");
        query.append("       ,x.eqctg_id eqctgId								");
        query.append("       ,x.equip_id equipId								");
        query.append("       ,y.description equipDesc							");
        query.append("       ,x.dept_id deptId									");
        query.append("       ,(SELECT a.description								");
        query.append("         FROM   TADEPT a									");
        query.append("         WHERE  a.dept_id = x.dept_id) deptDesc			");
        query.append("       ,emp_id empId										");
        query.append("       ,(SELECT a.emp_name								");
        query.append("         FROM   TAEMP a									");
        query.append("         WHERE  a.emp_id = x.emp_id) empDesc				");
        query.append("       ,plan_amt planAmt									");
        query.append("       ,plan_sdate planSdate								");
        query.append("       ,plan_edate planEdate								");
        query.append("       ,SFACODE_TO_DESC(invtlist_status,'INVTLIST_STATUS','SYS','','"+user.getLangId()+"') invtStatusDesc	");
        query.append("       ,invtlist_id invtlistId							");
        query.append("       ,end_date endDate									");
        query.append("       ,x.remark            								");
        query.append("       ,BUSINESS_TYPE  businessType						");
        query.append("       ,SFACODE_TO_DESC(BUSINESS_TYPE,'BUSINESS_TYPE','SYS','','"+user.getLangId()+"') businessTypeDesc	");
        query.append("       ,ORDER_YEARMON orderYearmon						");
//        query.append("       ,DEL_METHOD delMethod								");
        query.append("       ,SFACODE_TO_DESC(DEL_METHOD,'DEL_METHOD','SYS','','"+user.getLangId()+"') delMethod	");
        query.append("       ,BUSINESS_OVERVIEW businessOverview				");
        query.append("       ,BUSINESS_INFO businessInfo						");
        query.append("       ,IS_AIRPORTDEV isAirportdev						");
        query.append("       ,IS_KACLOC isKacloc								");
//        query.append("       ,CONT_TYPE contType								");
        query.append("       ,SFACODE_TO_DESC(CONT_TYPE,'CONT_TYPE','SYS','','"+user.getLangId()+"') contType	");
//        query.append("       ,CONTWORK_TYPE contworkType						");
        query.append("       ,SFACODE_TO_DESC(CONTWORK_TYPE,'CONTWORK_TYPE','SYS','','"+user.getLangId()+"') contworkType	");
//        query.append("       ,COWORK_TYPE coworkType							");
        query.append("       ,SFACODE_TO_DESC(COWORK_TYPE,'COWORK_TYPE','SYS','','"+user.getLangId()+"') coworkType	");
        query.append("       ,EQDESC_DETAIL eqdescDetail						");
        query.append("       ,EQDESC 											");
        query.append("       ,MAIN_SPEC mainSpec								");
        query.append("       ,USAGE 											");
        query.append("       ,QTY 												");
//        query.append("       ,UOM_TYPE UOM										");
        query.append("       ,SFACODE_TO_DESC(UOM_TYPE,'UOM_TYPE','SYS','','"+user.getLangId()+"') UOM	");
        query.append("       ,CONT_AMOUNT contAmount 							");
        query.append("       ,MONETARY_BASE monetaryBase						");
        query.append("       ,ETC 												");
        query.append("       ,EXEC_BALANCE execBalance							");
        query.append("       ,YEAR_AMOUNT yearAmount							");
        query.append("       ,TOT_BOOKAMOUNT totBookamount						");
        query.append("       ,CONTACT_NUM contactNum							");
//        query.append("       ,AGREEMENT_TYPE isAgreement						");
        query.append("       ,SFACODE_TO_DESC(AGREEMENT_TYPE,'AGREEMENT_TYPE','SYS','','"+user.getLangId()+"') isAgreement	");
        query.append("       ,PLANNED_PRICE plannedPrice						");
        query.append("       ,BUSINESS_AMOUNT businessAmount					");
        query.append("       ,(SELECT sum(actual_amt)											");
        query.append("         FROM tainvtphase a												");
        query.append("         WHERE  1=1														");
        query.append("         AND a.invtlist_id = x.invtlist_id 								");
        query.append("         AND a.comp_no = x.comp_no										");
        query.getStringEqualQuery("a.invtphase_status", "C");
        query.append("         GROUP BY a.comp_no , a.invtlist_id) actualAmt					");
        query.append("       ,(SELECT round(sum((CASE WHEN a.invtphase_status='C' THEN 1 ELSE 0 END))/sum(1)*100,2)||'%'		");
        query.append("         FROM tainvtphase a												");
        query.append("         WHERE  1=1														");
        query.append("         AND a.invtlist_id = x.invtlist_id 								");
        query.append("         AND a.comp_no = x.comp_no										");
        query.append("         GROUP BY a.comp_no , a.invtlist_id) actualRate					");
        query.append("FROM   TAINVTLIST x LEFT OUTER JOIN TAEQUIPMENT y 		");
        query.append("                  ON x.equip_id = y.equip_id				");
        query.append("WHERE  1=1               									");
        query.append(this.getWhere(invtCommonDTO, user));
        query.getOrderByQuery("x.invtlist_id DESC", invtCommonDTO.getOrderBy(), invtCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(invtCommonDTO.getIsLoadMaxCount(), invtCommonDTO.getFirstRow()));
    }
    
    
    public String  findTotalCount(InvtCommonDTO invtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = invtCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TAINVTLIST x LEFT OUTER JOIN TAEQUIPMENT y         ");
        query.append("                  ON x.equip_id = y.equip_id              ");
        query.append("WHERE  1 = 1                                              ");
        query.append(this.getWhere(invtCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: InvtListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(InvtCommonDTO invtCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        if (!"".equals(invtCommonDTO.getInvtlistId()))
        {
        	query.getAndNumKeyQuery("x.invtlist_id", invtCommonDTO.getInvtlistId());
            return query.toString();
        }

        query.getLikeQuery("x.description", invtCommonDTO.getDescription());
        query.getCodeLikeQuery("x.invtlist_status", "SFACODE_TO_DESC(invtlist_status,'INVTLIST_STATUS','SYS','','"+user.getLangId()+"')", invtCommonDTO.getInvtlistStatus(), invtCommonDTO.getInvtlistStatusDesc());
        query.getCodeLikeQuery("x.dept_id", "(SELECT a.description FROM TADEPT a WHERE a.dept_id = x.dept_id)",invtCommonDTO.getDeptId(), invtCommonDTO.getDeptDesc());
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = x.emp_id)",invtCommonDTO.getEmpId(), invtCommonDTO.getEmpDesc());
        query.getCodeLikeQuery("x.invt_categ", "SFACODE_TO_DESC(invt_categ,'INVT_CATEG','SYS','','"+user.getLangId()+"')",invtCommonDTO.getInvtCateg(), invtCommonDTO.getInvtCategDesc());
        query.getEqLocLevelQuery("x.eqloc_id", invtCommonDTO.getEqlocId(), invtCommonDTO.getEqlocDesc(), user.getCompNo());
        query.getEqCtgLevelQuery("x.eqctg_id", invtCommonDTO.getEqctgId(), invtCommonDTO.getEqctgDesc(), user.getCompNo());
        query.getCodeLikeQuery("x.equip_id", "y.description", invtCommonDTO.getEquipId(), invtCommonDTO.getEquipDesc());
        query.getLikeQuery("(SELECT a.description FROM TAINVTPRCTP a WHERE a.invtprctp_id = x.invtprctp_id)", invtCommonDTO.getInvtprctpDesc());

        return query.toString();
    }

	@Override
	public int deletePhase(String invtlist_id, User loginUser) {
		QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAINVTPHASE                                            ");
        query.append("WHERE  comp_no  = ?                                       	");
        query.append("  AND  invtlist_id  = ?                                       ");      
        
        Object[] objects = new Object[] {   
                loginUser.getCompNo(),
                invtlist_id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public int deleteInvtList(String invtlist_id, User loginUser) {
		QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAINVTLIST                                             ");
        query.append("WHERE  comp_no  = ?                                       	");
        query.append("  AND  invtlist_id  = ?                                       ");      
        
        Object[] objects = new Object[] {   
                loginUser.getCompNo(),
                invtlist_id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
	}
  
}