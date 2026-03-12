package dream.note.dayrpt.service;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptRadioInsPmListDTO;

/**
 * 작업 목록 service
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 */
public interface MaWoDayRptRadioInsPmListService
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
     * @version $Id: MaWoDayRptRadioInsPmListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptCommonDTO
     * @param maWoDayRptRadioInsPmListDTO 
     */
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptRadioInsPmListDTO maWoDayRptRadioInsPmListDTO, User user);
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaWoDayRptRadioInsPmListService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, String compNo) throws Exception;
}
