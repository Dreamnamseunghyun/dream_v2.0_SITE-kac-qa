package dream.work.pm.std.dao;

import java.util.List;

import common.bean.User;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecListDTO;

/**
 * 설비제원(스펙) 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrSpecListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkPmStdSpecListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrSpecListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrSpecListDTO
     * @param loginUser
     * @return List
     */
    public List findSpecList(MaStdPointCommonDTO maStdPointCommonDTO, WorkPmStdSpecListDTO workPmStdSpecListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrSpecListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
}