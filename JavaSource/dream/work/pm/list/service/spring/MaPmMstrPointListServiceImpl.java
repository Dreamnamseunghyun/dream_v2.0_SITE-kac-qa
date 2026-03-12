package dream.work.pm.list.service.spring;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import dream.work.pm.list.dao.MaPmMstrPointListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.form.MaPmMstrPointListForm;
import dream.work.pm.list.service.MaPmMstrPointDetailService;
import dream.work.pm.list.service.MaPmMstrPointListService;
import dream.work.pm.list.service.WorkPmListDInsPointDetailService;
import dream.work.pm.list.service.WorkPmListDInsPointListService;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 검사항목 목록
 * @author jung7126
 * @version $Id: MaPmMstrPointListServiceImpl.java,v 1.0 2015/12/02 09:12:51 jung7126 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPmMstrPointListServiceTarget"
 * @spring.txbn id="maPmMstrPointListService"
 * @spring.property name="maPmMstrPointListDAO" ref="maPmMstrPointListDAO"
 */
public class MaPmMstrPointListServiceImpl implements MaPmMstrPointListService
{
    private MaPmMstrPointListDAO maPmMstrPointListDAO = null;


	public List findPointList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {      
        return maPmMstrPointListDAO.findPointList(maPmMstrCommonDTO, loginUser);
    }

	public MaPmMstrPointListDAO getMaPmMstrPointListDAO() {
		return maPmMstrPointListDAO;
	}

	public void setMaPmMstrPointListDAO(MaPmMstrPointListDAO maPmMstrPointListDAO) {
		this.maPmMstrPointListDAO = maPmMstrPointListDAO;
	}
	
	public int deletePointList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maPmMstrPointListDAO.deletePointList(id, compNo);
                
                result = result + maPmMstrPointListDAO.deleteStEqPointList(id, compNo);
            }
        
        return result;
    }
	
	public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO)
    {   
		int result = 0;
		
		String[] multiKey = maPmMstrCommonDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			maPmMstrCommonDTO.setPmPointId((maPmMstrPointListDAO.getNextSequence("SQAPM_POINT_ID")));
			result += maPmMstrPointListDAO.inputList(maPmMstrCommonDTO, multiKey[i]);
			
			result += maPmMstrPointListDAO.inputStdPointList(maPmMstrCommonDTO, multiKey[i]);
		}
		
		return result;
    }


    public int updatePointList(MaPmMstrCommonDTO maPmMstrCommonDTO, String compNo) throws Exception
    {
        //비행점검 데이터의 설비와, 비행점검종류를 받는다.
        List equipList = maPmMstrPointListDAO.findStdList(maPmMstrCommonDTO, compNo);
        
        
        Hashtable menuPathTable = new Hashtable();
        
        int pageMenuSize = equipList.size();

        Map tempMap = null;
        
        // List 수만큼 반복한다.
        for (int i=0; i<pageMenuSize; i++)
        {
            tempMap = (Map)equipList.get(i);
            
            // 해당 row map 의 user_group 과 object_type 을 추출한다.
            String pmpointId = String.valueOf(tempMap.get("PMPOINTID"));
            String lastpmResult = String.valueOf(tempMap.get("LASTPMRESULT"));
            String minArith = String.valueOf(tempMap.get("MINARITH"));
            String maxArith = String.valueOf(tempMap.get("MAXARITH"));            
            String minArithType     = (String)tempMap.get("MINARITHTYPE");
            String maxArithType     = (String)tempMap.get("MAXARITHTYPE");
            
            String minVal = null;
            String maxVal= null;
            //하한값 수정
            if(!"".equals(minArith)&&!"".equals(minArithType))
            {
               minVal= Calculate(lastpmResult,minArith,minArithType);
               
            }
             
            if(!"".equals(maxArith)&&!"".equals(maxArithType))
            {
               maxVal= Calculate(lastpmResult,maxArith,maxArithType);
               
            }
            maPmMstrPointListDAO.updateCheckData(pmpointId,minVal,maxVal,lastpmResult,compNo);

        }
        return 0;
        //return maPmMstrPointListDAO.updateDetail(maPmMstrCommonDTO, compNo);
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

	@Override
	public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO) 
	{
		int result = 0;
		
		String[] multiKey = maPmMstrCommonDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			maPmMstrCommonDTO.setPmPointId((maPmMstrPointListDAO.getNextSequence("SQAPM_POINT_ID")));
			result += maPmMstrPointListDAO.inputFinfoList(maPmMstrCommonDTO, multiKey[i]);
		}
		
		return result;
	}

    @Override
    public List<Map> editListRow(List<Map> gridList, String pmId, User user) throws Exception
    {
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO  = null;
        
        MaPmMstrPointDetailService maPmMstrPointDetailService = (MaPmMstrPointDetailService)CommonUtil.getBean("maPmMstrPointDetailService");
        
        MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
        


        for (Map<String, Object> map : gridList) {
            // DTO 변환
            maPmMstrPointDetailDTO = (MaPmMstrPointDetailDTO)CommonUtil.makeDTO(map, MaPmMstrPointDetailDTO.class);


            // 편집 유형에 따른 분기 처리
            switch (maPmMstrPointDetailDTO.getNativeeditor()) {
                case "inserted":
                    // 삽입 로직이 필요한 경우 추가
                    break;
                case "updated":
                    // 업데이트 로직
                    if (CommonUtil.isNullCheck(maPmMstrPointDetailDTO.getPmPointId())) {
                        maPmMstrPointDetailService.insertDetail(maPmMstrPointDetailDTO, maPmMstrCommonDTO);
                    } else {
                                          
                        String wkOrId = pmId;
                        String pmPointId = maPmMstrPointDetailDTO.getPmPointId();
                        
                        MaPmMstrPointDetailDTO detailDTO = maPmMstrPointDetailService.findDetail(wkOrId, pmPointId, user);
                        maPmMstrCommonDTO.setCompNo(user.getCompNo());
                        detailDTO.setStepNum(maPmMstrPointDetailDTO.getStepNum());
                        maPmMstrPointDetailService.updateDetail(detailDTO,maPmMstrCommonDTO);
                    }
                    break;
                case "deleted":
                    // 삭제 로직이 필요한 경우 추가
                    break;
            }
            
        }
        // 메시지를 리스트에 추가하여 반환
        List<Map> resultList = new ArrayList<>(gridList);

        return resultList;
        
    }

    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser) {
        return maPmMstrPointListDAO.findTotalCount(maPmMstrCommonDTO, loginUser);
    }

}

