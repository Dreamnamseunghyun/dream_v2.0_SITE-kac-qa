package dream.work.pm.list.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import dream.work.pm.list.dao.WorkPmListDInsPointListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListDInsPointDetailDTO;
import dream.work.pm.list.service.WorkPmListDInsPointDetailService;
import dream.work.pm.list.service.WorkPmListDInsPointListService;

/**
 * WorkPmListDInsPoint Page - List Service implements
 * @author youngjoo38
 * @version $Id: WorkPmListDInsPointListServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmListDInsPointListServiceTarget"
 * @spring.txbn id="workPmListDInsPointListService"
 * @spring.property name="workPmListDInsPointListDAO" ref="workPmListDInsPointListDAO"
 */
public class WorkPmListDInsPointListServiceImpl implements WorkPmListDInsPointListService
{
    private WorkPmListDInsPointListDAO workPmListDInsPointListDAO = null;

    private WorkPmListDInsPointDetailService workPmListDInsPointDetailService;
    
    public WorkPmListDInsPointListDAO getWorkPmListDInsPointListDAO() {
        return workPmListDInsPointListDAO;
    }

    public void setWorkPmListDInsPointListDAO(WorkPmListDInsPointListDAO workPmListDInsPointListDAO) {
        this.workPmListDInsPointListDAO = workPmListDInsPointListDAO;
    }    
    
    public List findList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) throws Exception
    {      
        return workPmListDInsPointListDAO.findList(maPmMstrCommonDTO,user);
    }

    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + workPmListDInsPointListDAO.deleteList(id, user);
            }
        return result;
    }

    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)  throws Exception
    {
        return workPmListDInsPointListDAO.findTotalCount(maPmMstrCommonDTO, user);
    }
    
    public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO)
    {   
		int result = 0;
		
		String[] multiKey = maPmMstrCommonDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			maPmMstrCommonDTO.setPmPointId((workPmListDInsPointListDAO.getNextSequence("SQAPM_POINT_ID")));
			result += workPmListDInsPointListDAO.inputList(maPmMstrCommonDTO, multiKey[i]);
		}
		
		return result;
    }
    
    public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO) 
	{
		int result = 0;
		
		String[] multiKey = maPmMstrCommonDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			maPmMstrCommonDTO.setPmPointId((workPmListDInsPointListDAO.getNextSequence("SQAPM_POINT_ID")));
			result += workPmListDInsPointListDAO.inputFinfoList(maPmMstrCommonDTO, multiKey[i]);
		}
		
		return result;
	}
    
    //순서변경
    public List<Map> editListRow(List<Map> gridList, User user) throws Exception 
    {

        WorkPmListDInsPointDetailDTO workPmListDInsPointDetailDTO  = null;
        
        WorkPmListDInsPointDetailService workPmListDInsPointDetailService = (WorkPmListDInsPointDetailService)CommonUtil.getBean("workPmListDInsPointDetailService");
        WorkPmListDInsPointListService workPmListDInsPointListService = (WorkPmListDInsPointListService)CommonUtil.getBean("workPmListDInsPointListService");
        
        MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();

        for (Map<String, Object> map : gridList) {
            // DTO 변환
            workPmListDInsPointDetailDTO = (WorkPmListDInsPointDetailDTO)CommonUtil.makeDTO(map, WorkPmListDInsPointDetailDTO.class);


            // 편집 유형에 따른 분기 처리
            switch (workPmListDInsPointDetailDTO.getNativeeditor()) {
                case "inserted":
                    // 삽입 로직이 필요한 경우 추가
                    break;
                case "updated":
                    // 업데이트 로직
                    if (CommonUtil.isNullCheck(workPmListDInsPointDetailDTO.getPmPointId())) {
                        workPmListDInsPointDetailService.insertDetail(workPmListDInsPointDetailDTO, user);
                    } else {
                        maPmMstrCommonDTO.setPmPointId(workPmListDInsPointDetailDTO.getPmPointId());
                        WorkPmListDInsPointDetailDTO detailDTO = workPmListDInsPointDetailService.findDetail(maPmMstrCommonDTO, user);
                        detailDTO.setStepNum(workPmListDInsPointDetailDTO.getStepNum());
                        workPmListDInsPointDetailService.updateDetail(detailDTO, user);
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


}
