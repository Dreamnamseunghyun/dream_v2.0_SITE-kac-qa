package dream.work.pm.std.service;


import dream.work.pm.std.dto.MaStdPartDetailDTO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecDetailDTO;

/**
 * 설비제원(스펙) 상세
 * @author  kim210117
 * @version $Id: MaEqMstrSpecDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface WorkPmStdSpecDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrSpecDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param compNo
     * @return
     * @throws Exception
     */
    public WorkPmStdSpecDetailDTO findDetail(String equipId, String eqSpecId,String compNo)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrSpecDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrSpecDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrSpecDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrSpecDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO) throws Exception;
}
