package dream.work.pm.std.dao;



import dream.work.pm.std.dto.MaStdPartDetailDTO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecDetailDTO;

/**
 * 설비제원(스펙) 상세 dao
 * @author  kim21017
 * @version $Id: WorkPmStdSpecDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface WorkPmStdSpecDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkPmStdSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param compNo
     * @return
     */
    public WorkPmStdSpecDetailDTO findDetail(String equipId, String eqSpecId, String compNo);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmStdSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmStdSpecDetailDTO
     * @param workPmStdCommonDTO
     * @return
     */
    public int updateDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkPmStdSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmStdSpecDetailDTO
     * @param workPmStdCommonDTO
     * @return
     */
    public int insertDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO);
}