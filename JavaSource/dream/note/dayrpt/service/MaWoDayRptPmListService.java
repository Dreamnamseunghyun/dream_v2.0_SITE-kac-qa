package dream.note.dayrpt.service;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptPmListDTO;

/**
 * 작업 목록 service
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 */
public interface MaWoDayRptPmListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id:$
     * @param maWoDayRptDetailDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user);
    /**
     *  input
     * @author  kim21017
     * @version $Id: MaWoDayRptPmListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptCommonDTO
     * @param maWoDayRptPmListDTO 
     */
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptPmListDTO maWoDayRptPmListDTO, User user);
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaWoDayRptPmListService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, String compNo) throws Exception;
    
    
	public String findTotalCount(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user);
	
	public String findTotalHeaderCount(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user);
}
