package dream.work.pm.list.service;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 검사항목  목록
 * @author  jung7126
 * @version $Id: MaPmMstrPointListService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
 * @since   1.0
 */
public interface MaPmMstrPointListService
{     
    /**
     *  grid find
     * @author  jung7126
     * @version $Id: MaPmMstrPointListService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param loginUser
     * @throws Exception
     */
    public List findPointList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser);
    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser);
    /**
     *  delete
     * @author  jung7126
     * @version $Id: MaPmMstrPointListService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deletePointList(String[] deleteRows, String compNo) throws Exception;
    
    /**
     *  delete
     * @author  jung7126
     * @version $Id: MaPmMstrPointListService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int updatePointList(MaPmMstrCommonDTO maPmMstrCommonDTO, String compNo) throws Exception;
    /**
     *  input
     * @author  kim21017
     * @version $Id: MaPmMstrPointListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     */
    public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO);
    
	public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO);
	
	//순서변경
    public List<Map> editListRow(List<Map> gridList, String pmId, User user) throws Exception;

}
