package dream.work.pm.list.service;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * WorkPmListDInsPoint Page - List Service
 * @author youngjoo38
 * @version $Id: WorkPmListDInsPointListService.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 */
public interface WorkPmListDInsPointListService
{
    /**
     * FIND LIST
     * @param maPmMstrCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public List findList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) throws Exception;
    /**
     * DELETE LIST
     * @param deleteRows
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, User user) throws Exception;
    
    /**
     * find Total Count
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @return
     */
    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) throws Exception;
    
    /**
     *  input
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     */
    public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO);
    public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO);
    //순서변경
    public List<Map> editListRow(List<Map> gridList, User user) throws Exception;

}
