package enhance.daewoong.scheduler.batch.service.spring;

import enhance.daewoong.scheduler.batch.dao.DaewoongSchedulerBatchDAO;
import enhance.daewoong.scheduler.batch.service.DaewoongSchedulerBatchService;

/**
 * 대웅제약 인터페이스 구현
 * @author  kim21017
 * @version $Id: DaewoongSchedulerBatchServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="daewoongSchedulerBatchServiceTarget"
 * @spring.txbn id="daewoongSchedulerBatchService"
 * @spring.property name="daewoongSchedulerBatchDAO" ref="daewoongSchedulerBatchDAO"
 */
public class DaewoongSchedulerBatchServiceImpl implements DaewoongSchedulerBatchService{
	
	private DaewoongSchedulerBatchDAO daewoongSchedulerBatchDAO = null;
	
	public DaewoongSchedulerBatchDAO getDaewoongSchedulerBatchDAO() {
		return daewoongSchedulerBatchDAO;
	}
	public void setDaewoongSchedulerBatchDAO(DaewoongSchedulerBatchDAO daewoongSchedulerBatchDAO) {
		this.daewoongSchedulerBatchDAO = daewoongSchedulerBatchDAO;
	}
	
	public void MERGE_TXDWHP_POPEQ() throws Exception {
		daewoongSchedulerBatchDAO.MERGE_TXDWHP_POPEQ();
	}
	public void MERGE_TXDWHP_POPEQACT() throws Exception {
		daewoongSchedulerBatchDAO.MERGE_TXDWHP_POPEQACT();
	}

}
