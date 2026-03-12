package enhance.daewoong.scheduler.batch.dao.oraImpl;

import java.io.IOException;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.daewoong.scheduler.batch.dao.DaewoongSchedulerBatchDAO;

/**
 * 대웅제약 인터페이스 DAO
 * @author  kim21017
 * @version $Id: DaewoongSchedulerBatchDAOSqlImpl.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="daewoongSchedulerBatchDAOTarget"
 * @spring.txbn id="daewoongSchedulerBatchDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DaewoongSchedulerBatchDAOOraImpl extends BaseJdbcDaoSupportOra implements DaewoongSchedulerBatchDAO
{
    public void MERGE_TXDWHP_POPEQ() throws IOException
    {
        QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TXDWHP_POPEQ a													");
        query.append("USING(    SELECT															");
        query.append("                eqpid, eqpcd, eqpnm, plantcd, deptcd						");
        query.append("                , partcd, workgroup, prcsortno, eqplogicqty, stdsetup		");
        query.append("                , stdrun, stdcleanup, eqpgrade, planeqpyn, vireqpyn		");
        query.append("                , assyeqpyn, loadtm, cleanstbtm, workafcleantm, gmpcd		");
        query.append("                , useyn, regdate, regid, moddate, modid					");
        query.append("          FROM TXDWHP_POPEQ@DBLK_POP) b									");
        query.append("ON(   a.eqpid = b.eqpid													");
        query.append("  )																		");
        query.append("WHEN MATCHED THEN															");
        query.append("	UPDATE SET																");
        query.append("         a.eqpcd = b.eqpcd												");
        query.append("         ,a.eqpnm = b.eqpnm												");
        query.append("         ,a.plantcd = b.plantcd											");
        query.append("         ,a.deptcd = b.deptcd												");
        query.append("         ,a.partcd = b.partcd												");
        query.append("         ,a.workgroup = b.workgroup										");
        query.append("         ,a.prcsortno = b.prcsortno										");
        query.append("         ,a.eqplogicqty = b.eqplogicqty									");
        query.append("         ,a.stdsetup = b.stdsetup											");
        query.append("         ,a.stdrun = b.stdrun												");
        query.append("         ,a.stdcleanup = b.stdcleanup										");
        query.append("         ,a.eqpgrade = b.eqpgrade											");
        query.append("         ,a.planeqpyn = planeqpyn											");
        query.append("         ,a.vireqpyn = vireqpyn											");
        query.append("         ,a.assyeqpyn = assyeqpyn											");
        query.append("         ,a.loadtm = loadtm												");
        query.append("         ,a.cleanstbtm = cleanstbtm										");
        query.append("         ,a.workafcleantm = workafcleantm									");
        query.append("         ,a.gmpcd = gmpcd													");
        query.append("         ,a.useyn = useyn													");
        query.append("         ,a.regdate = regdate												");
        query.append("         ,a.regid = regid													");
        query.append("         ,a.moddate = moddate												");
        query.append("         ,a.modid = modid													");
        query.append("WHEN NOT MATCHED THEN														");
        query.append("INSERT																	");
        query.append("(																			");
        query.append("			eqpid, eqpcd, eqpnm, plantcd, deptcd							");
        query.append("			, partcd, workgroup, prcsortno, eqplogicqty, stdsetup			");
        query.append("			, stdrun, stdcleanup, eqpgrade, planeqpyn, vireqpyn				");
        query.append("			, assyeqpyn, loadtm, cleanstbtm, workafcleantm, gmpcd			");
        query.append("			, useyn, regdate, regid, moddate, modid							");
        query.append(") VALUES (																");
        query.append("			b.eqpid, b.eqpcd, b.eqpnm, b.plantcd, b.deptcd					");
        query.append("			, b.partcd, b.workgroup, b.prcsortno, b.eqplogicqty, b.stdsetup	");
        query.append("			, b.stdrun, b.stdcleanup, b.eqpgrade, b.planeqpyn, b.vireqpyn	");
        query.append("			, b.assyeqpyn, b.loadtm, b.cleanstbtm, b.workafcleantm, b.gmpcd	");
        query.append("			, b.useyn, b.regdate, b.regid, b.moddate, b.modid				");
        query.append(")																			");
        
        getJdbcTemplate().update(query.toString());
        
    }
    public void MERGE_TXDWHP_POPEQACT() throws IOException
    {
        QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TXDWHP_POPEQACT a													");
        query.append("USING(    SELECT																");
        query.append("                resultid, orderid, ordertype, orderno, batchno				");
        query.append("                , prodcd, rpdonm, processcd, processnm, unit					");
        query.append("                , eqpid, eqpcd, eqpnm, workse, detailworkse					");
        query.append("                , worksttm, workentm, compyn, orderqty, resultqty				");
        query.append("                , mancnt, sumworktime, laborhr, plantcd, plantnm				");
        query.append("                , deptcd, deptnm, partcd, partnm, workgroup					");
        query.append("                , workgroupnm, dntmrsnyn, dntmcd, dntmreason, oth_ordercd		");
        query.append("                , othordercontent, manageryn, ifsendtxno, useyn, regdate		");
        query.append("                , regid, moddate, modid										");
        query.append("          FROM TXDWHP_POPEQACT@DBLK_POP										");
        query.append("          WHERE worksttm >=add_months(sysdate,-1) ) b							");
        query.append("ON(   a.resultid = b.resultid													");
        query.append("  )																			");
        query.append("WHEN MATCHED THEN																");
        query.append("	UPDATE SET																	");
        query.append("         a.orderid = b.orderid												");
        query.append("         ,a.ordertype = b.ordertype											");
        query.append("         ,a.orderno = b.orderno												");
        query.append("         ,a.batchno = b.batchno												");
        query.append("         ,a.prodcd = b.prodcd													");
        query.append("         ,a.prodnm = b.rpdonm													");
        query.append("         ,a.processcd = b.processcd											");
        query.append("         ,a.processnm = b.processnm											");
        query.append("         ,a.unit = b.unit														");
        query.append("         ,a.eqpid = b.eqpid													");
        query.append("         ,a.eqpcd = b.eqpcd													");
        query.append("         ,a.eqpnm = b.eqpnm													");
        query.append("         ,a.workse = b.workse													");
        query.append("         ,a.detailworkse = b.detailworkse										");
        query.append("         ,a.worksttm = b.worksttm												");
        query.append("         ,a.workentm = b.workentm												");
        query.append("         ,a.compyn = b.compyn													");
        query.append("         ,a.orderqty = b.orderqty												");
        query.append("         ,a.resultqty = b.resultqty											");
        query.append("         ,a.mancnt = b.mancnt													");
        query.append("         ,a.sumworktime = b.sumworktime										");
        query.append("         ,a.laborhr = b.laborhr												");
        query.append("         ,a.plantcd = b.plantcd												");
        query.append("         ,a.plantnm = b.plantnm												");
        query.append("         ,a.deptcd = b.deptcd													");
        query.append("         ,a.deptnm = b.deptnm													");
        query.append("         ,a.partcd = b.partcd													");
        query.append("         ,a.partnm = b.partnm													");
        query.append("         ,a.workgroup = b.workgroup											");
        query.append("         ,a.workgroupnm = b.workgroupnm										");
        query.append("         ,a.dntmrsnyn = b.dntmrsnyn											");
        query.append("         ,a.dntmcd = b.dntmcd													");
        query.append("         ,a.dntmreason = b.dntmreason											");
        query.append("         ,a.oth_ordercd = b.oth_ordercd										");
        query.append("         ,a.othordercontent = b.othordercontent								");
        query.append("         ,a.manageryn = b.manageryn											");
        query.append("         ,a.ifsendtxno = b.ifsendtxno											");
        query.append("         ,a.useyn = b.useyn													");
        query.append("         ,a.regdate = b.regdate												");
        query.append("         ,a.regid = b.regid													");
        query.append("         ,a.moddate = b.moddate												");
        query.append("         ,a.modid = b.modid													");
        query.append("WHEN NOT MATCHED THEN															");
        query.append("INSERT																		");
        query.append("(																				");
        query.append("                resultid, orderid, ordertype, orderno, batchno				");
        query.append("                , prodcd, prodnm, processcd, processnm, unit					");
        query.append("                , eqpid, eqpcd, eqpnm, workse, detailworkse					");
        query.append("                , worksttm, workentm, compyn, orderqty, resultqty				");
        query.append("                , mancnt, sumworktime, laborhr, plantcd, plantnm				");
        query.append("                , deptcd, deptnm, partcd, partnm, workgroup					");
        query.append("                , workgroupnm, dntmrsnyn, dntmcd, dntmreason, oth_ordercd		");
        query.append("                , othordercontent, manageryn, ifsendtxno, useyn, regdate		");
        query.append("                , regid, moddate, modid										");
        query.append(") VALUES (																	");
        query.append("                b.resultid, b.orderid, b.ordertype, b.orderno, b.batchno		");
        query.append("                , b.prodcd, b.rpdonm, b.processcd, b.processnm, b.unit		");
        query.append("                , b.eqpid, b.eqpcd, b.eqpnm, b.workse, b.detailworkse			");
        query.append("                , b.worksttm, b.workentm, b.compyn, b.orderqty, b.resultqty	");
        query.append("                , b.mancnt, b.sumworktime, b.laborhr, b.plantcd, b.plantnm	");
        query.append("                , b.deptcd, b.deptnm, b.partcd, b.partnm, b.workgroup			");
        query.append("          , b.workgroupnm, b.dntmrsnyn, b.dntmcd, b.dntmreason, b.oth_ordercd	");
        query.append("           , b.othordercontent, b.manageryn, b.ifsendtxno, b.useyn, b.regdate	");
        query.append("                , b.regid, b.moddate, b.modid									");
        query.append(")																				");
        
        getJdbcTemplate().update(query.toString());
    }
}