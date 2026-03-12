package dream.work.pm.list.service.spring;

import common.bean.User;
import common.util.DateUtil;
import dream.work.pm.list.dao.WorkPmListHInsResultMstrDetailDAO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrDetailDTO;
import dream.work.pm.list.service.WorkPmListHInsResultMstrDetailService;

/**
 * WorkPmListHInsResultMstr Page - Detail Service implements
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrDetailServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmListHInsResultMstrDetailServiceTarget"
 * @spring.txbn id="workPmListHInsResultMstrDetailService"
 * @spring.property name="workPmListHInsResultMstrDetailDAO" ref="workPmListHInsResultMstrDetailDAO"
 */
public class WorkPmListHInsResultMstrDetailServiceImpl implements WorkPmListHInsResultMstrDetailService
{
    private WorkPmListHInsResultMstrDetailDAO workPmListHInsResultMstrDetailDAO = null;
    
    public WorkPmListHInsResultMstrDetailDTO findDetail(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user) throws Exception
    {   
        String pmInsHListId = "";
        WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO = new WorkPmListHInsResultMstrDetailDTO();
        
        if("".equals(workPmListHInsResultMstrCommonDTO.getPmInsHListId()))
        {
            String cnt = workPmListHInsResultMstrDetailDAO.checkList(workPmListHInsResultMstrCommonDTO);
            
            if(cnt == "")
            {
                // Create and 조회
                pmInsHListId = workPmListHInsResultMstrDetailDAO.getNextSequence("SQAPMINSHLIST_ID");
                workPmListHInsResultMstrCommonDTO.setPmInsHListId(pmInsHListId);
                workPmListHInsResultMstrDetailDTO.setPmInsHListId(pmInsHListId);

                // DetailDTO에 자동입력되어야할 값들을 셋팅한다.
                
                workPmListHInsResultMstrDetailDTO.setPmId(workPmListHInsResultMstrCommonDTO.getPopupPmId());
                workPmListHInsResultMstrDetailDTO.setPmInsHListNo(workPmListHInsResultMstrCommonDTO.getPopupWorkPointNo());
                
                workPmListHInsResultMstrDetailDTO.setPmTypeId("HINS");
                
                // 측정시간 
                workPmListHInsResultMstrDetailDTO.setMeasureTime(workPmListHInsResultMstrCommonDTO.getPopupMeasureTime());
                
                // WO상태
                workPmListHInsResultMstrDetailDTO.setWoStatus("P");
                workPmListHInsResultMstrDetailDTO.setWoStatusDesc("P");
                
                // 교대조
                workPmListHInsResultMstrDetailDTO.setShiftTypeId(user.getShiftType());
                workPmListHInsResultMstrDetailDTO.setShiftTypeDesc(user.getShiftTypeDesc());
                
                // 담당부서
                workPmListHInsResultMstrDetailDTO.setDeptId(user.getDeptId());
                workPmListHInsResultMstrDetailDTO.setDeptDesc(user.getDeptDesc());
                
                // 작업그룹
                workPmListHInsResultMstrDetailDTO.setWkCtrId(user.getWkctrId());
                workPmListHInsResultMstrDetailDTO.setWkCtrDesc(user.getWkctrDesc());
                
                // 담당자
                workPmListHInsResultMstrDetailDTO.setEmpId(user.getEmpId());
                workPmListHInsResultMstrDetailDTO.setEmpDesc(user.getEmpName());
                
                // 작업 시작일자 / 작업 종료일자
                workPmListHInsResultMstrDetailDTO.setStartDate(DateUtil.getDate());
                workPmListHInsResultMstrDetailDTO.setEndDate(DateUtil.getDate());
                
                workPmListHInsResultMstrDetailDAO.insertDetail(workPmListHInsResultMstrCommonDTO, workPmListHInsResultMstrDetailDTO, user); // 파라미터 Common 에서 Detail로 변경함.
                // INSERT 해야하는 테이블이 있으면 추가
                // workPmListHInsResultMstrDetailDAO.insert
            }
            else
            {
                workPmListHInsResultMstrCommonDTO.setPmInsHListId(cnt);
            }
            
        }
        
        workPmListHInsResultMstrDetailDTO = workPmListHInsResultMstrDetailDAO.findDetail(workPmListHInsResultMstrCommonDTO, user);
        
        return workPmListHInsResultMstrDetailDTO;
    }
    
    public int insertDetail(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO, User user) throws Exception
    {
         return workPmListHInsResultMstrDetailDAO.insertDetail(workPmListHInsResultMstrCommonDTO, workPmListHInsResultMstrDetailDTO, user);
    }
    
    public int updateDetail(WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO, User user) throws Exception
    {
         return workPmListHInsResultMstrDetailDAO.updateDetail(workPmListHInsResultMstrDetailDTO, user);
    }

    public WorkPmListHInsResultMstrDetailDAO getWorkPmListHInsResultMstrDetailDAO() {
        return workPmListHInsResultMstrDetailDAO;
    }

    public void setWorkPmListHInsResultMstrDetailDAO(WorkPmListHInsResultMstrDetailDAO workPmListHInsResultMstrDetailDAO) {
        this.workPmListHInsResultMstrDetailDAO = workPmListHInsResultMstrDetailDAO;
    }
}
