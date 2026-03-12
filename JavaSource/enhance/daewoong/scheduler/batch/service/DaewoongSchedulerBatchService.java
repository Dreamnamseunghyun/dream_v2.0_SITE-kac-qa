package enhance.daewoong.scheduler.batch.service;
/**
 * 대웅제약 인터페이스
 * @author kim21017
 *
 */
public interface DaewoongSchedulerBatchService
{
	/**
	 * 대웅제약 POP 설비 인터페이스
	 * @author  kim21017
	 * @version $Id: DaewoongSchedulerBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void MERGE_TXDWHP_POPEQ() throws Exception;
	/**
	 * 대웅제약 POP 생산실적 인터페이스
	 * @author  kim21017
	 * @version $Id: DaewoongSchedulerBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void MERGE_TXDWHP_POPEQACT() throws Exception;
}
