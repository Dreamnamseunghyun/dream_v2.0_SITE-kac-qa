package dream.rcm.pmtask.service;

import java.util.List;

import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import dream.rcm.pmtask.dto.RcmPmtaskCndtListDTO;


/**
 * 답변 목록
 * @author  kim21017
 * @version $Id: RcmPmtaskCndtListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface RcmPmtaskCndtListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: RcmPmtaskCndtListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskCommonDTO
     * @param rcmPmtaskCndtListDTO
     * @throws Exception
     */
    public List findList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskCndtListDTO rcmPmtaskCndtListDTO);

	/**
	 * Delete List
	 * @param deleteRows
	 * @return
	 */
	public int deleteList(String[] deleteRows);

}
