package dream.work.pm.std.service.spring;

import common.bean.User;
import dream.work.pm.std.dao.MaStWrkInsPrcDetailDAO;
import dream.work.pm.std.dto.MaStWrkInsPrcDetailDTO;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;
import dream.work.pm.std.service.MaStWrkInsPrcDetailService;

/**
 * 표준항목 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maStWrkInsPrcDetailServiceTarget"
 * @spring.txbn id="maStWrkInsPrcDetailService"
 * @spring.property name="maStWrkInsPrcDetailDAO" ref="maStWrkInsPrcDetailDAO"
 */
public class MaStWrkInsPrcDetailServiceImpl implements MaStWrkInsPrcDetailService
{
    private MaStWrkInsPrcDetailDAO maStWrkInsPrcDetailDAO = null;
    
    public MaStWrkInsPrcDetailDAO getMaStWrkInsPrcDetailDAO() 
    {
		return maStWrkInsPrcDetailDAO;
	}

	public void setMaStWrkInsPrcDetailDAO(MaStWrkInsPrcDetailDAO maStWrkInsPrcDetailDAO) 
	{
		this.maStWrkInsPrcDetailDAO = maStWrkInsPrcDetailDAO;
	}

	public MaStWrkInsPrcDetailDTO findDetail(MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser)throws Exception
    {
        return maStWrkInsPrcDetailDAO.findDetail( maStWrkInsPrcListDTO, loginUser);
    }
    
	public int insertDetail(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO, User loginUser) throws Exception
    {        
        return maStWrkInsPrcDetailDAO.insertDetail(maStWrkInsPrcDetailDTO, loginUser);
    }
	
	public int updateDetail(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO, User loginUser) throws Exception
    {        
        return maStWrkInsPrcDetailDAO.updateDetail(maStWrkInsPrcDetailDTO, loginUser);
    }
	
}
