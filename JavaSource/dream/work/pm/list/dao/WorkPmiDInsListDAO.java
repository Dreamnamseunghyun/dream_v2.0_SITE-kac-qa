package dream.work.pm.list.dao;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;

/**
 * WorkPmiDIns Page - List DAO
 * @author youngjoo38
 * @version $Id: WorkPmiDInsListDAO.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 *
 */
public interface WorkPmiDInsListDAO
{
    /**
     * FIND LIST
     * @param workPmiDInsCommonDTO
     * @param user
     * @return
     * @throws Exception
     */

    
    public List findList(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception;
    
    /**
     * DELETE LIST
     * @param id
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception;
    /**
     * FIND TOTAL LIST
     * @param workPmiDInsCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String findTotalCount(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception;

    /**
     * 양식 Excel 다운로드(선택행)
     */
    public List pmCklistExcelExport(String selectId, String compNo) throws Exception;

    /**
     * 양식 Excel 헤더 정의
     */
    public List getPmCklistHeader(String[] id, int[] width, String[] value) throws Exception;

    public List pmCkresultExcelExport(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user);


}
