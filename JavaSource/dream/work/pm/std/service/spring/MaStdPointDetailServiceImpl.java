package dream.work.pm.std.service.spring;

import java.text.DecimalFormat;

import common.bean.User;
import dream.work.pm.std.dao.MaStdPointDetailDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointDetailDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;
import dream.work.pm.std.service.MaStdPointDetailService;

/**
 * 표준항목 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maStdPointDetailServiceTarget"
 * @spring.txbn id="maStdPointDetailService"
 * @spring.property name="maStdPointDetailDAO" ref="maStdPointDetailDAO"
 */
public class MaStdPointDetailServiceImpl implements MaStdPointDetailService
{
    private MaStdPointDetailDAO maStdPointDetailDAO = null;
    
    public MaStdPointDetailDAO getMaStdPointDetailDAO() 
    {
		return maStdPointDetailDAO;
	}

	public void setMaStdPointDetailDAO(MaStdPointDetailDAO maStdPointDetailDAO) 
	{
		this.maStdPointDetailDAO = maStdPointDetailDAO;
	}

	public MaStdPointDetailDTO findDetail(MaStdPointCommonDTO maStdPointCommonDTO,MaStdPointListDTO maStdPointListDTO, User loginUser)throws Exception
    {
        return maStdPointDetailDAO.findDetail(maStdPointCommonDTO, maStdPointListDTO, loginUser);
    }
    
	public int insertDetail(MaStdPointDetailDTO maStdPointDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO, User loginUser) throws Exception
    {        
	    if(null!=maStdPointDetailDTO.getCheckBasisVal())
        {            
          //하한값이 비어있는지 확인
            if(!"".equals(maStdPointDetailDTO.getCheckBasisVal())&&!"".equals(maStdPointDetailDTO.getMinArith())&&!"".equals(maStdPointDetailDTO.getMinArithType()))
            {
                String checkMin= Calculate(maStdPointDetailDTO.getCheckBasisVal(),maStdPointDetailDTO.getMinArith(),maStdPointDetailDTO.getMinArithType());
                maStdPointDetailDTO.setCheckMin(checkMin);
            }
            
          //하한값이 비어있는지 확인
            if(!"".equals(maStdPointDetailDTO.getCheckBasisVal())&&!"".equals(maStdPointDetailDTO.getMaxArith())&&!"".equals(maStdPointDetailDTO.getMaxArithType()))
            {
                String checkMax= Calculate(maStdPointDetailDTO.getCheckBasisVal(),maStdPointDetailDTO.getMaxArith(),maStdPointDetailDTO.getMaxArithType());
                maStdPointDetailDTO.setCheckMax(checkMax);
            }
        }
        return maStdPointDetailDAO.insertDetail(maStdPointDetailDTO, maStdPointCommonDTO, loginUser);
    }
	
	public int updateDetail(MaStdPointDetailDTO maStdPointDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO, User loginUser) throws Exception
    {
	    if(null!=maStdPointDetailDTO.getCheckBasisVal())
	    {
            
          //하한값이 비어있는지 확인
            if(!"".equals(maStdPointDetailDTO.getCheckBasisVal())&&!"".equals(maStdPointDetailDTO.getMinArith())&&!"".equals(maStdPointDetailDTO.getMinArithType()))
            {
                String checkMin= Calculate(maStdPointDetailDTO.getCheckBasisVal(),maStdPointDetailDTO.getMinArith(),maStdPointDetailDTO.getMinArithType());
                maStdPointDetailDTO.setCheckMin(checkMin);
            }
            
          //하한값이 비어있는지 확인
            if(!"".equals(maStdPointDetailDTO.getCheckBasisVal())&&!"".equals(maStdPointDetailDTO.getMaxArith())&&!"".equals(maStdPointDetailDTO.getMaxArithType()))
            {
                String checkMax= Calculate(maStdPointDetailDTO.getCheckBasisVal(),maStdPointDetailDTO.getMaxArith(),maStdPointDetailDTO.getMaxArithType());
                maStdPointDetailDTO.setCheckMax(checkMax);
            }
	    }
        return maStdPointDetailDAO.updateDetail(maStdPointDetailDTO, maStdPointCommonDTO, loginUser);
    }
	
    public String Calculate(String lastpmResult,String arith, String arithType)
    {
        String value = null;
        
        Double val=null;
        Double arithD= Double.parseDouble(arith);
        Double lastpmResultD= Double.parseDouble(lastpmResult);
        if("P".equals(arithType))
        {
            val = lastpmResultD+arithD;
        }
        else if("M".equals(arithType))
        {
            val=lastpmResultD-arithD;
        }
        else if("T".equals(arithType))
        {
            val=lastpmResultD*arithD;
        }
        else if("D".equals(arithType))
        {
            val=lastpmResultD/arithD;
        }
        
        Double val2 = Double.parseDouble(String.format("%.3f",val));
        //value= Double.toString(val2);
        
        value= formatD(val2);
        return value;
    }


    public String formatD(double number) {
        DecimalFormat df=new DecimalFormat("#.##");
         return df.format(number);


    }
	
    public String[][] validArith(MaStdPointDetailDTO maStdPointDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO, User loginUser) throws Exception
    {
        return maStdPointDetailDAO.validArith(maStdPointDetailDTO, maStdPointCommonDTO, loginUser);
    }
}
