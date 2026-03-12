package enhance.daewoong.scheduler.batch.dao;

/**
 * 대웅제약 인터페이스 DAO
 * @author  kim21017
 * @version $Id: DaewoongSchedulerBatchDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface DaewoongSchedulerBatchDAO
{
    public void MERGE_TXDWHP_POPEQ() throws Exception;
    public void MERGE_TXDWHP_POPEQACT() throws Exception;
}